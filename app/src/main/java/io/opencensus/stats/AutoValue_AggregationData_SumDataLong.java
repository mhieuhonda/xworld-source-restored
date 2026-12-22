package io.opencensus.stats;

import io.opencensus.stats.AggregationData;

/* JADX INFO: loaded from: classes6.dex */
final class AutoValue_AggregationData_SumDataLong extends AggregationData.SumDataLong {
    private final long sum;

    public AutoValue_AggregationData_SumDataLong(long j10) {
        this.sum = j10;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof AggregationData.SumDataLong) && this.sum == ((AggregationData.SumDataLong) obj).getSum();
    }

    @Override // io.opencensus.stats.AggregationData.SumDataLong
    public long getSum() {
        return this.sum;
    }

    public int hashCode() {
        long j10 = this.sum;
        return (int) (((long) 1000003) ^ (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        return "SumDataLong{sum=" + this.sum + "}";
    }
}
