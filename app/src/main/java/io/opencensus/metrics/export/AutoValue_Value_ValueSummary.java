package io.opencensus.metrics.export;

import io.opencensus.metrics.export.Value;

/* JADX INFO: loaded from: classes6.dex */
final class AutoValue_Value_ValueSummary extends Value.ValueSummary {
    private final Summary value;

    public AutoValue_Value_ValueSummary(Summary summary) {
        if (summary == null) {
            throw new NullPointerException("Null value");
        }
        this.value = summary;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Value.ValueSummary) {
            return this.value.equals(((Value.ValueSummary) obj).getValue());
        }
        return false;
    }

    @Override // io.opencensus.metrics.export.Value.ValueSummary
    public Summary getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.value.hashCode() ^ 1000003;
    }

    public String toString() {
        return "ValueSummary{value=" + this.value + "}";
    }
}
