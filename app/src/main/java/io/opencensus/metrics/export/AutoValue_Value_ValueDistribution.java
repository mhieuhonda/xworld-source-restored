package io.opencensus.metrics.export;

import io.opencensus.metrics.export.Value;

/* JADX INFO: loaded from: classes6.dex */
final class AutoValue_Value_ValueDistribution extends Value.ValueDistribution {
    private final Distribution value;

    public AutoValue_Value_ValueDistribution(Distribution distribution) {
        if (distribution == null) {
            throw new NullPointerException("Null value");
        }
        this.value = distribution;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Value.ValueDistribution) {
            return this.value.equals(((Value.ValueDistribution) obj).getValue());
        }
        return false;
    }

    @Override // io.opencensus.metrics.export.Value.ValueDistribution
    public Distribution getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.value.hashCode() ^ 1000003;
    }

    public String toString() {
        return "ValueDistribution{value=" + this.value + "}";
    }
}
