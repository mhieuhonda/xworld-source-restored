package io.opencensus.stats;

import io.opencensus.stats.Aggregation;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
final class AutoValue_Aggregation_Mean extends Aggregation.Mean {
    public boolean equals(Object obj) {
        return obj == this || (obj instanceof Aggregation.Mean);
    }

    public int hashCode() {
        return 1;
    }

    public String toString() {
        return "Mean{}";
    }
}
