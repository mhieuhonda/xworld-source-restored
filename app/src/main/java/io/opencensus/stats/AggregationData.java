package io.opencensus.stats;

import androidx.camera.video.b;
import io.opencensus.common.Function;
import io.opencensus.internal.Utils;
import io.opencensus.metrics.data.Exemplar;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AggregationData {

    public static abstract class CountData extends AggregationData {
        public CountData() {
            super();
        }

        public static CountData create(long j10) {
            return new AutoValue_AggregationData_CountData(j10);
        }

        public abstract long getCount();

        @Override // io.opencensus.stats.AggregationData
        public final <T> T match(Function<? super SumDataDouble, T> function, Function<? super SumDataLong, T> function2, Function<? super CountData, T> function3, Function<? super DistributionData, T> function4, Function<? super LastValueDataDouble, T> function5, Function<? super LastValueDataLong, T> function6, Function<? super AggregationData, T> function7) {
            return function3.apply(this);
        }
    }

    public static abstract class DistributionData extends AggregationData {
        public DistributionData() {
            super();
        }

        @Deprecated
        public static DistributionData create(double d10, long j10, double d11, double d12, double d13, List<Long> list, List<Exemplar> list2) {
            return create(d10, j10, d13, list, list2);
        }

        public abstract List<Long> getBucketCounts();

        public abstract long getCount();

        public abstract List<Exemplar> getExemplars();

        @Deprecated
        public double getMax() {
            return b.AUDIO_AMPLITUDE_NONE;
        }

        public abstract double getMean();

        @Deprecated
        public double getMin() {
            return b.AUDIO_AMPLITUDE_NONE;
        }

        public abstract double getSumOfSquaredDeviations();

        @Override // io.opencensus.stats.AggregationData
        public final <T> T match(Function<? super SumDataDouble, T> function, Function<? super SumDataLong, T> function2, Function<? super CountData, T> function3, Function<? super DistributionData, T> function4, Function<? super LastValueDataDouble, T> function5, Function<? super LastValueDataLong, T> function6, Function<? super AggregationData, T> function7) {
            return function4.apply(this);
        }

        public static DistributionData create(double d10, long j10, double d11, List<Long> list, List<Exemplar> list2) {
            List listUnmodifiableList = DesugarCollections.unmodifiableList(new ArrayList((Collection) Utils.checkNotNull(list, "bucketCounts")));
            Iterator it = listUnmodifiableList.iterator();
            while (it.hasNext()) {
                Utils.checkNotNull((Long) it.next(), "bucketCount");
            }
            Utils.checkNotNull(list2, "exemplars");
            Iterator<Exemplar> it2 = list2.iterator();
            while (it2.hasNext()) {
                Utils.checkNotNull(it2.next(), "exemplar");
            }
            return new AutoValue_AggregationData_DistributionData(d10, j10, d11, listUnmodifiableList, DesugarCollections.unmodifiableList(new ArrayList(list2)));
        }

        @Deprecated
        public static DistributionData create(double d10, long j10, double d11, double d12, double d13, List<Long> list) {
            return create(d10, j10, d13, list, Collections.EMPTY_LIST);
        }

        public static DistributionData create(double d10, long j10, double d11, List<Long> list) {
            return create(d10, j10, d11, list, Collections.EMPTY_LIST);
        }
    }

    public static abstract class LastValueDataDouble extends AggregationData {
        public LastValueDataDouble() {
            super();
        }

        public static LastValueDataDouble create(double d10) {
            return new AutoValue_AggregationData_LastValueDataDouble(d10);
        }

        public abstract double getLastValue();

        @Override // io.opencensus.stats.AggregationData
        public final <T> T match(Function<? super SumDataDouble, T> function, Function<? super SumDataLong, T> function2, Function<? super CountData, T> function3, Function<? super DistributionData, T> function4, Function<? super LastValueDataDouble, T> function5, Function<? super LastValueDataLong, T> function6, Function<? super AggregationData, T> function7) {
            return function5.apply(this);
        }
    }

    public static abstract class LastValueDataLong extends AggregationData {
        public LastValueDataLong() {
            super();
        }

        public static LastValueDataLong create(long j10) {
            return new AutoValue_AggregationData_LastValueDataLong(j10);
        }

        public abstract long getLastValue();

        @Override // io.opencensus.stats.AggregationData
        public final <T> T match(Function<? super SumDataDouble, T> function, Function<? super SumDataLong, T> function2, Function<? super CountData, T> function3, Function<? super DistributionData, T> function4, Function<? super LastValueDataDouble, T> function5, Function<? super LastValueDataLong, T> function6, Function<? super AggregationData, T> function7) {
            return function6.apply(this);
        }
    }

    @Deprecated
    public static abstract class MeanData extends AggregationData {
        public MeanData() {
            super();
        }

        public static MeanData create(double d10, long j10) {
            return new AutoValue_AggregationData_MeanData(d10, j10);
        }

        public abstract long getCount();

        public abstract double getMean();

        @Override // io.opencensus.stats.AggregationData
        public final <T> T match(Function<? super SumDataDouble, T> function, Function<? super SumDataLong, T> function2, Function<? super CountData, T> function3, Function<? super DistributionData, T> function4, Function<? super LastValueDataDouble, T> function5, Function<? super LastValueDataLong, T> function6, Function<? super AggregationData, T> function7) {
            return function7.apply(this);
        }
    }

    public static abstract class SumDataDouble extends AggregationData {
        public SumDataDouble() {
            super();
        }

        public static SumDataDouble create(double d10) {
            return new AutoValue_AggregationData_SumDataDouble(d10);
        }

        public abstract double getSum();

        @Override // io.opencensus.stats.AggregationData
        public final <T> T match(Function<? super SumDataDouble, T> function, Function<? super SumDataLong, T> function2, Function<? super CountData, T> function3, Function<? super DistributionData, T> function4, Function<? super LastValueDataDouble, T> function5, Function<? super LastValueDataLong, T> function6, Function<? super AggregationData, T> function7) {
            return function.apply(this);
        }
    }

    public static abstract class SumDataLong extends AggregationData {
        public SumDataLong() {
            super();
        }

        public static SumDataLong create(long j10) {
            return new AutoValue_AggregationData_SumDataLong(j10);
        }

        public abstract long getSum();

        @Override // io.opencensus.stats.AggregationData
        public final <T> T match(Function<? super SumDataDouble, T> function, Function<? super SumDataLong, T> function2, Function<? super CountData, T> function3, Function<? super DistributionData, T> function4, Function<? super LastValueDataDouble, T> function5, Function<? super LastValueDataLong, T> function6, Function<? super AggregationData, T> function7) {
            return function2.apply(this);
        }
    }

    public abstract <T> T match(Function<? super SumDataDouble, T> function, Function<? super SumDataLong, T> function2, Function<? super CountData, T> function3, Function<? super DistributionData, T> function4, Function<? super LastValueDataDouble, T> function5, Function<? super LastValueDataLong, T> function6, Function<? super AggregationData, T> function7);

    private AggregationData() {
    }
}
