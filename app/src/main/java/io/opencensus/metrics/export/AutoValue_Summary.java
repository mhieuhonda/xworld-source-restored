package io.opencensus.metrics.export;

import io.opencensus.metrics.export.Summary;

/* JADX INFO: loaded from: classes6.dex */
final class AutoValue_Summary extends Summary {
    private final Long count;
    private final Summary.Snapshot snapshot;
    private final Double sum;

    public AutoValue_Summary(Long l10, Double d10, Summary.Snapshot snapshot) {
        this.count = l10;
        this.sum = d10;
        if (snapshot == null) {
            throw new NullPointerException("Null snapshot");
        }
        this.snapshot = snapshot;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Summary) {
            Summary summary = (Summary) obj;
            Long l10 = this.count;
            if (l10 != null ? l10.equals(summary.getCount()) : summary.getCount() == null) {
                Double d10 = this.sum;
                if (d10 != null ? d10.equals(summary.getSum()) : summary.getSum() == null) {
                    if (this.snapshot.equals(summary.getSnapshot())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // io.opencensus.metrics.export.Summary
    public Long getCount() {
        return this.count;
    }

    @Override // io.opencensus.metrics.export.Summary
    public Summary.Snapshot getSnapshot() {
        return this.snapshot;
    }

    @Override // io.opencensus.metrics.export.Summary
    public Double getSum() {
        return this.sum;
    }

    public int hashCode() {
        Long l10 = this.count;
        int iHashCode = ((l10 == null ? 0 : l10.hashCode()) ^ 1000003) * 1000003;
        Double d10 = this.sum;
        return ((iHashCode ^ (d10 != null ? d10.hashCode() : 0)) * 1000003) ^ this.snapshot.hashCode();
    }

    public String toString() {
        return "Summary{count=" + this.count + ", sum=" + this.sum + ", snapshot=" + this.snapshot + "}";
    }
}
