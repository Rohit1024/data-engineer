---
icon: lucide/graduation-cap
---

# GCP data engineering curriculum

The curriculum has 54 lessons across 13 modules aligned with the [workspace mission](../mission.md). The [lesson-by-lesson audit](../references/curriculum-audit.md) maps the current modules to their learning outcomes and preserves the earlier findings. Modules 11 and 12 add BigQuery SQL programming with Dataform and a separate BigQuery ML SQL sequence. Module 13 applies ingestion and recovery design to Medallia customer feedback. Use the [lab conventions](../references/lab-conventions.md) for prerequisites, runtime versions and execution scope.

Read in sequence for service foundations. Before your first transformation or deployment lab, revisit [row grain](0041-googlesql-data-modeling.md), [schema contracts](0042-data-contracts-schema-evolution.md) or [cloud identity](0043-platform-iam-networking-infrastructure.md) if those concepts are unfamiliar. Checkboxes mean a lesson is authored; demonstrated understanding belongs in `learning-records/`.

## Where to start

| If you want to | Read in this order | Check yourself |
| --- | --- | --- |
| Follow an order from file to report | [Object identity](0001-cloud-storage-architecture-lifecycle.md) → [row grain and joins](0041-googlesql-data-modeling.md) → [ingestion lab, sections 2, 3 and 9](0037-bigquery-ingestion-etl-elt-lab.md) | Explain how six raw observations yield two current orders. |
| Understand a late streaming result | [Delivery](0005-pubsub-architecture-flow-control.md) → [Beam graph](0014-apache-beam-fundamentals.md) → [event time](0015-beam-event-time-watermarks.md) → [triggers and panes](0016-beam-windowing-triggers.md) | Predict both pane totals in the local TestStream before running it. |
| Repair a failed daily publication | [Source contract](0042-data-contracts-schema-evolution.md) → [warehouse publication](0038-bigquery-etl-architecture-load-transform-export.md) → [repair lab](0040-bigquery-failed-job-recovery-backfill.md) | Prove key, amount and multiplicity match the source for the affected day. |
| Train and score in SQL | [Fact grain](0041-googlesql-data-modeling.md) → [training](0050-bigquery-ml-foundations-training.md) → [evaluation](0051-bigquery-ml-evaluation-prediction.md) → [Dataform scripting](0049-bigquery-scripting-dataform.md) → [gated scoring](0053-bigquery-ml-dataform-pipelines.md) | Explain why an empty evaluation result must block scoring. |

---

## Module 1: Storage foundations and lakehouse architecture
- [x] [0001: Cloud Storage Architecture, Storage Classes & Lifecycle Management](0001-cloud-storage-architecture-lifecycle.md)
- [x] [0002: Bigtable vs Spanner vs Cloud SQL: Selecting the Right Database](0002-bigtable-spanner-cloudsql-selection.md)
- [x] [0003: BigLake & Apache Iceberg Catalogs on Google Cloud](0003-biglake-iceberg-catalogs.md)
- [x] [0004: Data Lake Design Patterns: Medallion Architecture on GCS](0004-data-lake-medallion-gcs.md)

---

## Module 2: Real-time ingestion, messaging and CDC
- [x] [0005: Cloud Pub/Sub Architecture: Topics, Subscriptions & Flow Control](0005-pubsub-architecture-flow-control.md)
- [x] [0006: Pub/Sub Lite retirement and migration choices](0006-pubsub-lite-vs-standard.md)
- [x] [0007: Change Data Capture (CDC) with Datastream & BigQuery Ingestion](0007-change-data-capture-datastream-bigquery.md)
- [x] [0008: BigQuery Data Transfer Service (DTS) & GCS Object Change Notifications](0008-bigquery-data-transfer-service-gcs-notifications.md)

---

## Module 3: Serverless data warehousing with BigQuery
- [x] [0009: BigQuery Internal Architecture: Dremel, Capacitor, Colossus & Jupiter](0009-bigquery-internal-architecture.md)
- [x] [0010: Partitioning, Clustering & Search Indexes for Performance & Cost](0010-partitioning-clustering-search-indexes.md)
- [x] [0011: BigQuery Storage Write API: Streaming Ingestion & Exactly-Once Semantics](0011-bigquery-storage-write-api.md)
- [x] [0012: Materialized Views, BI Engine & Query Acceleration](0012-materialized-views-bi-engine.md)
- [x] [0013: BigQuery Slot Management: On-Demand vs Editions](0013-bigquery-slot-management-editions.md)

---

## Module 4: Stream and batch processing with Apache Beam and Cloud Dataflow
- [x] [0014: Apache Beam Fundamentals: PCollections, PTransforms & Pipelines](0014-apache-beam-fundamentals.md)
- [x] [0015: Streaming Concepts: Event Time, Processing Time, Watermarks & Allowed Lateness](0015-beam-event-time-watermarks.md)
- [x] [0016: Advanced Windowing: Fixed, Sliding, Session Windows & Triggering](0016-beam-windowing-triggers.md)
- [x] [0017: Stateful Processing, Side Inputs & Schema-Aware PCollections](0017-beam-stateful-processing-side-inputs.md)
- [x] [0018: Cloud Dataflow Execution Internals: Streaming Engine, FlexRS & Shuffle](0018-dataflow-execution-internals.md)
- [x] [0019: Dataflow Flex Templates & CI/CD Packaging with Cloud Build](0019-dataflow-flex-templates-cloud-build.md)

---

## Module 5: Distributed compute with Dataproc and Apache Spark
- [x] [0020: Cloud Dataproc Architecture: Master/Worker Topology & Ephemeral Clusters](0020-dataproc-architecture-ephemeral-clusters.md)
- [x] [0021: Serverless Spark batches: runtime, resources and networking](0021-dataproc-serverless-spark.md)
- [x] [0022: PySpark ETL Workloads & BigQuery Storage Connector](0022-pyspark-bigquery-connector.md)
- [x] [0023: Spark Optimization on GCP: Memory Tuning, Dynamic Allocation & Partition Sizing](0023-spark-optimization-memory-tuning-gcp.md)

---

## Module 6: Modern data transformation with Dataform and dbt
- [x] [0024: Dataform Foundations: Repositories, Workspaces & workflow_settings.yaml](0024-dataform-foundations-workflow-settings.md)
- [x] [0025: Writing Dataform SQLX: Declarations, Incremental Tables & Assertions](0025-writing-dataform-sqlx-assertions.md)
- [x] [0026: dbt Core with dbt-bigquery: Models, Seeds, Snapshots & Jinja Macros](0026-dbt-core-bigquery-models-snapshots.md)
- [x] [0027: CI/CD Testing & Deployment for Transformation Pipelines](0027-transformation-pipelines-cicd.md)

---

## Module 7: Enterprise orchestration with Cloud Composer and Workflows
- [x] [0028: Managed Airflow architecture and environment boundaries](0028-cloud-composer-architecture-gke.md)
- [x] [0029: Designing Resilient DAGs: Google Cloud Operators & Deferrable Execution](0029-resilient-dags-deferrable-operators.md)
- [x] [0030: Dynamic Task Mapping, XComs & Airflow Best Practices](0030-dynamic-task-mapping-airflow-best-practices.md)
- [x] [0031: Google Cloud Workflows vs Cloud Composer: When to Use Serverless Orchestration](0031-cloud-workflows-vs-composer.md)

---

## Module 8: Data governance, security, observability and FinOps
- [x] [0032: Governance catalog, discovery and data quality scans](0032-dataplex-architecture-data-quality.md)
- [x] [0033: Fine-Grained Access Control: Column-Level Security & Row-Level Security](0033-fine-grained-access-control-policy-tags-rls.md)
- [x] [0034: Automated PII Masking with Sensitive Data Protection (Cloud DLP)](0034-automated-pii-masking-cloud-dlp.md)
- [x] [0035: End-to-End Pipeline Observability: Cloud Monitoring, Audit Logs & Lineage](0035-pipeline-observability-lineage.md)
- [x] [0036: BigQuery FinOps: Cost Monitoring, Slot Reservations & Query Optimization](0036-bigquery-finops-slot-reservations.md)

---

## Module 9: End-to-end implementation labs

- [x] [0037: BigQuery ingestion lab: batch, streaming, CDC, ETL and ELT](0037-bigquery-ingestion-etl-elt-lab.md)
- [x] [0038: Designing BigQuery ETL architecture: load, transform and export](0038-bigquery-etl-architecture-load-transform-export.md)
- [x] [0039: Managed Service for Apache Airflow: environments, DAGs and BigQuery orchestration](0039-managed-airflow-environments-dags.md)
- [x] [0040: Recovering failed BigQuery pipelines: duplicates, missing rows and safe backfills](0040-bigquery-failed-job-recovery-backfill.md)

---

## Module 10: Modeling, contracts and platform design

- [x] [0041: GoogleSQL and data modeling: grain, joins, nested rows and history](0041-googlesql-data-modeling.md)
- [x] [0042: Data contracts, serialization and schema evolution](0042-data-contracts-schema-evolution.md)
- [x] [0043: Platform identity, networking and infrastructure as code](0043-platform-iam-networking-infrastructure.md)
- [x] [0044: Reliability, replay and disaster recovery objectives](0044-reliability-disaster-recovery.md)
- [x] [0045: Platform architecture capstone: requirements, sizing and trade-offs](0045-platform-architecture-capstone.md)

---

## Module 11: BigQuery SQL programming and Dataform

Learn statement families before control flow, then add procedures, failure handling, and Dataform execution boundaries. Read lessons 0041 and 0025 first if SQL modeling or SQLX is unfamiliar.

- [x] [0046: Statement families: DDL, DML, DCL, load, export, and debugging](0046-bigquery-sql-statement-families.md)
- [x] [0047: IF, CASE, and WHILE: basic and advanced control flow](0047-bigquery-if-case-while.md)
- [x] [0048: Procedures, transactions, dynamic SQL, and debugging](0048-bigquery-procedures-transactions-debugging.md)
- [x] [0049: Use BigQuery scripting in Dataform](0049-bigquery-scripting-dataform.md)

The module includes a [complete Dataform scripting project](../examples/dataform-scripting/workflow_settings.yaml), bounded SQL exercises, failure cases, and expected results. Compilation and cloud execution establish different things.

---

## Module 12: BigQuery ML SQL and pipelines

Build a feature contract and model version, evaluate held-out data, use the model-specific function reference, and automate a gated training and scoring graph. Read module 11 for procedural and Dataform context.

- [x] [0050: ML foundations: model types, features, and training SQL](0050-bigquery-ml-foundations-training.md)
- [x] [0051: Evaluate, predict, and explain with BigQuery ML SQL](0051-bigquery-ml-evaluation-prediction.md)
- [x] [0052: Advanced ML SQL reference: forecasts, segments, embeddings, and monitoring](0052-bigquery-ml-advanced-sql-reference.md)
- [x] [0053: Operate BigQuery ML pipelines with Dataform](0053-bigquery-ml-dataform-pipelines.md)

The module includes a [complete Dataform ML project](../examples/dataform-bqml/workflow_settings.yaml) with synthetic feature data, model training, evaluation, an explicit quality gate, and versioned score output. Specialized examples cover forecasting, clustering, PCA, remote inference, and their limits.

---

## Module 13: SaaS ingestion with Cloud Run functions

Extract customer feedback from Medallia Experience Cloud, land complete raw attempts, and validate a BigQuery snapshot. Then design authentication, checkpoints, replay, and reconciliation for recurring ingestion.

- [x] [0054: Medallia feedback ingestion with GCP Cloud Functions](0054-medallia-cloud-functions-ingestion.md)

The lesson includes a [bounded Python extractor](../examples/medallia-function/main.py), offline failure tests, an explicit BigQuery schema, and warehouse validation SQL. Cloud deployment requires a Medallia sandbox and a disposable GCP project.

| Previous | Lesson catalog | Next |
| --- | :---: | ---: |
| [Workspace home](../index.md) | [All lessons](#gcp-data-engineering-curriculum) | [0001: Cloud Storage](0001-cloud-storage-architecture-lifecycle.md) |
