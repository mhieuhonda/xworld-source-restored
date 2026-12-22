package io.opencensus.metrics.export;

import io.opencensus.metrics.export.Value;

/* JADX INFO: loaded from: classes6.dex */
final class AutoValue_Value_ValueDouble extends Value.ValueDouble {
    private final double value;

    public AutoValue_Value_ValueDouble(double d10) {
        this.value = d10;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof Value.ValueDouble) && Double.doubleToLongBits(this.value) == Double.doubleToLongBits(((Value.ValueDouble) obj).getValue());
    }

    @Override // io.opencensus.metrics.export.Value.ValueDouble
    public double getValue() {
        return this.value;
    }

    public int hashCode() {
        return (int) (((long) 1000003) ^ ((Double.doubleToLongBits(this.value) >>> 32) ^ Double.doubleToLongBits(this.value)));
    }

    public String toString() {
        return "ValueDouble{value=" + this.value + "}";
    }
}
