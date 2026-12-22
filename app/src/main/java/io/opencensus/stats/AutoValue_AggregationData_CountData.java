package io.opencensus.stats;

import io.opencensus.stats.AggregationData;

/* JADX INFO: loaded from: classes6.dex */
final class AutoValue_AggregationData_CountData extends AggregationData.CountData {
    private final long count;

    public AutoValue_AggregationData_CountData(long j10) {
        this.count = j10;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof AggregationData.CountData) && this.count == ((AggregationData.CountData) obj).getCount();
    }

    @Override // io.opencensus.stats.AggregationData.CountData
    public long getCount() {
        return this.count;
    }

    public int hashCode() {
        long j10 = this.count;
        return (int) (((long) 1000003) ^ (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        return "CountData{count=" + this.count + "}";
    }
}
