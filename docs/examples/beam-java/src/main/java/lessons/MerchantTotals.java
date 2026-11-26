package lessons;

import org.apache.beam.sdk.Pipeline;
import org.apache.beam.sdk.testing.PAssert;
import org.apache.beam.sdk.transforms.Create;
import org.apache.beam.sdk.transforms.Sum;
import org.apache.beam.sdk.transforms.windowing.IntervalWindow;
import org.apache.beam.sdk.transforms.windowing.SlidingWindows;
import org.apache.beam.sdk.transforms.windowing.Window;
import org.apache.beam.sdk.values.KV;
import org.apache.beam.sdk.values.PCollection;
import org.apache.beam.sdk.values.TimestampedValue;
import org.joda.time.Duration;
import org.joda.time.Instant;

public final class MerchantTotals {
  public static void main(String[] args) {
    Pipeline pipeline = Pipeline.create();
    PCollection<KV<String, Long>> totals = pipeline
        .apply(Create.of(KV.of("m1", 2500L), KV.of("m1", 4200L), KV.of("m2", 1000L)))
        .apply(Sum.longsPerKey());
    PAssert.that(totals).containsInAnyOrder(KV.of("m1", 6700L), KV.of("m2", 1000L));
    checkSlidingTotals(pipeline);
    pipeline.run().waitUntilFinish();
  }

  private static void checkSlidingTotals(Pipeline pipeline) {
    Instant noon = Instant.parse("2026-08-20T12:00:00Z");
    Duration fiveMinutes = Duration.standardMinutes(5);
    Duration tenMinutes = Duration.standardMinutes(10);
    PCollection<KV<String, Long>> totals = pipeline
        .apply("Timestamped sales", Create.timestamped(
            TimestampedValue.of(KV.of("m1", 10L), noon.plus(Duration.standardMinutes(7))),
            TimestampedValue.of(KV.of("m1", 20L), noon.plus(Duration.standardMinutes(12)))))
        .apply("Sliding windows", Window.into(SlidingWindows.of(tenMinutes).every(fiveMinutes)))
        .apply("Sum in each window", Sum.longsPerKey());

    PAssert.that(totals).inWindow(new IntervalWindow(noon, tenMinutes))
        .containsInAnyOrder(KV.of("m1", 10L));
    PAssert.that(totals).inWindow(new IntervalWindow(noon.plus(fiveMinutes), tenMinutes))
        .containsInAnyOrder(KV.of("m1", 30L));
    PAssert.that(totals).inWindow(new IntervalWindow(noon.plus(tenMinutes), tenMinutes))
        .containsInAnyOrder(KV.of("m1", 20L));
  }
}
