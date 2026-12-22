package io.opencensus.stats;

import io.opencensus.stats.AggregationData;

/* JADX INFO: loaded from: classes6.dex */
final class AutoValue_AggregationData_LastValueDataLong extends AggregationData.LastValueDataLong {
    private final long lastValue;

    public AutoValue_AggregationData_LastValueDataLong(long j10) {
        this.lastValue = j10;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof AggregationData.LastValueDataLong) && this.lastValue == ((AggregationData.LastValueDataLong) obj).getLastValue();
    }

    @Override // io.opencensus.stats.AggregationData.LastValueDataLong
    public long getLastValue() {
        return this.lastValue;
    }

    public int hashCode() {
        long j10 = this.lastValue;
        return (int) (((long) 1000003) ^ (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        return "LastValueDataLong{lastValue=" + this.lastValue + "}";
    }
}
