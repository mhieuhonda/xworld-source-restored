package io.opencensus.metrics.export;

import androidx.camera.video.b;
import io.opencensus.common.Function;
import io.opencensus.internal.Utils;
import io.opencensus.metrics.data.Exemplar;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class Distribution {

    public static abstract class BucketOptions {

        public static abstract class ExplicitOptions extends BucketOptions {
            public ExplicitOptions() {
                super();
            }

            private static void checkBucketBoundsAreSorted(List<Double> list) {
                if (list.size() >= 1) {
                    double dDoubleValue = ((Double) Utils.checkNotNull(list.get(0), "bucketBoundary")).doubleValue();
                    Utils.checkArgument(dDoubleValue > b.AUDIO_AMPLITUDE_NONE, "bucket boundary should be > 0");
                    int i10 = 1;
                    while (i10 < list.size()) {
                        double dDoubleValue2 = ((Double) Utils.checkNotNull(list.get(i10), "bucketBoundary")).doubleValue();
                        Utils.checkArgument(dDoubleValue < dDoubleValue2, "bucket boundaries not sorted.");
                        i10++;
                        dDoubleValue = dDoubleValue2;
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static ExplicitOptions create(List<Double> list) {
                Utils.checkNotNull(list, "bucketBoundaries");
                List listUnmodifiableList = DesugarCollections.unmodifiableList(new ArrayList(list));
                checkBucketBoundsAreSorted(listUnmodifiableList);
                return new AutoValue_Distribution_BucketOptions_ExplicitOptions(listUnmodifiableList);
            }

            public abstract List<Double> getBucketBoundaries();

            @Override // io.opencensus.metrics.export.Distribution.BucketOptions
            public final <T> T match(Function<? super ExplicitOptions, T> function, Function<? super BucketOptions, T> function2) {
                return function.apply(this);
            }
        }

        public static BucketOptions explicitOptions(List<Double> list) {
            return ExplicitOptions.create(list);
        }

        public abstract <T> T match(Function<? super ExplicitOptions, T> function, Function<? super BucketOptions, T> function2);

        private BucketOptions() {
        }
    }

    public static Distribution create(long j10, double d10, double d11, BucketOptions bucketOptions, List<Bucket> list) {
        Utils.checkArgument(j10 >= 0, "count should be non-negative.");
        Utils.checkArgument(d11 >= b.AUDIO_AMPLITUDE_NONE, "sum of squared deviations should be non-negative.");
        if (j10 == 0) {
            Utils.checkArgument(d10 == b.AUDIO_AMPLITUDE_NONE, "sum should be 0 if count is 0.");
            Utils.checkArgument(d11 == b.AUDIO_AMPLITUDE_NONE, "sum of squared deviations should be 0 if count is 0.");
        }
        Utils.checkNotNull(bucketOptions, "bucketOptions");
        List listUnmodifiableList = DesugarCollections.unmodifiableList(new ArrayList((Collection) Utils.checkNotNull(list, "buckets")));
        Utils.checkListElementNotNull(listUnmodifiableList, "bucket");
        return new AutoValue_Distribution(j10, d10, d11, bucketOptions, listUnmodifiableList);
    }

    public abstract BucketOptions getBucketOptions();

    public abstract List<Bucket> getBuckets();

    public abstract long getCount();

    public abstract double getSum();

    public abstract double getSumOfSquaredDeviations();

    public static abstract class Bucket {
        public static Bucket create(long j10) {
            Utils.checkArgument(j10 >= 0, "bucket count should be non-negative.");
            return new AutoValue_Distribution_Bucket(j10, null);
        }

        public abstract long getCount();

        public abstract Exemplar getExemplar();

        public static Bucket create(long j10, Exemplar exemplar) {
            Utils.checkArgument(j10 >= 0, "bucket count should be non-negative.");
            Utils.checkNotNull(exemplar, "exemplar");
            return new AutoValue_Distribution_Bucket(j10, exemplar);
        }
    }
}
