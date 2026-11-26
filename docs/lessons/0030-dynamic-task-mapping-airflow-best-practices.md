---
icon: lucide/git-branch
---

# Dynamic task mapping, XComs, and Airflow best practices

Dynamic Task Mapping (introduced in Airflow 2.3) allows pipelines to generate tasks at runtime based on upstream data results. Combined with the TaskFlow API (`@task`), it simplifies fan-out/fan-in architectures without requiring manual DAG re-parsing or hardcoded task lists.

---

## Dynamic task mapping architecture

``` mermaid
flowchart TD
    UpstreamTask["1. Discover Shards Task (Queries GCS / Database)"] -->|"Returns list of 50 partition paths"| DynamicFanOut

    subgraph DynamicFanOut["Dynamic Task Mapping (expand)"]
        T1["Process Shard [0]"]
        T2["Process Shard [1]"]
        T3["Process Shard [N...]"]
    end

    DynamicFanOut --> DownstreamReduce["3. Aggregate Summaries Task (Fan-in)"]
```

Using `.expand()` generates individual task instances dynamically at runtime, tracking progress, logs, and retries independently for each element.

---

## TaskFlow API and Dynamic Mapping implementation

Use the [Airflow 2.11 mapped-file DAG](../examples/managed-airflow/mapped_file_checks.py) with the [two-file lab setup](0039-managed-airflow-environments-dags.md#7-dag-3-map-checks-over-a-runtime-file-list). Its graph is one line inside the DAG definition.

```python
report(check_file.expand(object_name=discover()))
```

At parse time Airflow registers the dependency. At run time `discover` returns the names of the NDJSON files. Each mapped `check_file` reads one file, validates its amounts and returns the observed row count. The reducer sums those counts. For two files with three rows each, expect two checks and a report of six rows. A negative amount fails that file's check before the report runs.

---

## XCom mechanics and custom GCS backends

XCom (cross-communication) allows tasks to exchange small amounts of state (metadata, file paths, record counts).
- **Default behavior**: XCom payloads are serialized as JSON and stored in the Airflow Cloud SQL metadata database. Storing DataFrames or large dictionaries bloats the database and degrades scheduler performance.
- **Size policy**: Keep payloads small and enforce a project-specific budget. Limits depend on the Airflow version, backend and serialization; 48 KB is not a universal modern limit.

### GCS XCom backend for large payloads
For exchanging large datasets or complex data structures, configure a custom GCS XCom backend in `airflow.cfg`:

```ini
[core]
xcom_backend = airflow.providers.common.io.xcom.backend.XComObjectStorageBackend

[common.io]
xcom_objectstorage_path = gs://google_cloud_default@my-composer-xcom-bucket/xcom
xcom_objectstorage_threshold = 1048576
```

With this backend, serialized values above the configured threshold go to object storage. The metadata database keeps the reference. Small values stay in the database.

---

## Summary heuristics

1. Use `.expand()` instead of generating static task loops in global DAG scope, allowing the DAG to handle variable workloads dynamically.
2. Set `max_active_tis_per_dag` on dynamically mapped tasks to prevent downstream databases from being overwhelmed by hundreds of concurrent tasks.
3. Never pass raw data payloads or DataFrames through default database XComs; pass GCS URIs or table IDs instead.

---

## Mapping controls orchestration size as well as service load

`.expand()` creates task instances for runtime inputs; it does not distribute a Python loop inside one task across a data-processing engine. One million files mapped individually can overwhelm scheduler/metadata capacity before workers do useful work. Group files into bounded manifests or partitions and map those batches. Check the installed Airflow mapping limit and use pools plus task/DAG concurrency controls.

`expand(a=[1, 2], b=[3, 4])` maps a Cartesian product, which can create four combinations. Use the supported zip mechanism when the intent is paired inputs. `.partial()` binds constant operator arguments while `.expand()` supplies mapped ones. An empty mapped input can skip tasks; define whether empty input is expected, an error or a reason to preserve previous output.

The object-storage backend above requires compatible `common-io`/Google filesystem dependencies and configured credentials; verify it against the managed image before changing environment configuration. It stores large serialized values outside the metadata database, but is not a reason to route bulk analytical data through XCom. Pass a URI/table identifier and a checksum/boundary instead. See the [official backend configuration](https://airflow.apache.org/docs/apache-airflow-providers-common-io/stable/xcom_backend.html).

## Exercise with expected results

Map checks over two three-row fixtures and expect six observed rows. Add a third fixture and expect three mapped instances and nine rows. Then empty the fixture prefix. Here discovery explicitly fails on empty input, so no checks run. Compare that with returning an empty list, which would let Airflow skip the mapped task. Explain how `max_active_tis_per_dag=2` affects scheduling without changing total task count. Finally fail one mapped check and prove the final report cannot falsely publish success.

Source: [Airflow 2.11 dynamic mapping](https://airflow.apache.org/docs/apache-airflow/2.11.0/authoring-and-scheduling/dynamic-task-mapping.html).

| Previous Lesson | Curriculum | Next Lesson |
| :--- | :---: | ---: |
| [0029: Resilient DAGs & Deferrable Operators](0029-resilient-dags-deferrable-operators.md) | [All Lessons (Index)](index.md) | [0031: Workflows vs Cloud Composer](0031-cloud-workflows-vs-composer.md) |
