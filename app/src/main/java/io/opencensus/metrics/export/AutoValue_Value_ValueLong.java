package io.opencensus.metrics.export;

import io.opencensus.metrics.export.Value;

/* JADX INFO: loaded from: classes6.dex */
final class AutoValue_Value_ValueLong extends Value.ValueLong {
    private final long value;

    public AutoValue_Value_ValueLong(long j10) {
        this.value = j10;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof Value.ValueLong) && this.value == ((Value.ValueLong) obj).getValue();
    }

    @Override // io.opencensus.metrics.export.Value.ValueLong
    public long getValue() {
        return this.value;
    }

    public int hashCode() {
        long j10 = this.value;
        return (int) (((long) 1000003) ^ (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        return "ValueLong{value=" + this.value + "}";
    }
}
