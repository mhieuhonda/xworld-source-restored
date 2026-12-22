package io.opencensus.metrics.export;

import io.opencensus.metrics.export.Summary;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class AutoValue_Summary_Snapshot extends Summary.Snapshot {
    private final Long count;
    private final Double sum;
    private final List<Summary.Snapshot.ValueAtPercentile> valueAtPercentiles;

    public AutoValue_Summary_Snapshot(Long l10, Double d10, List<Summary.Snapshot.ValueAtPercentile> list) {
        this.count = l10;
        this.sum = d10;
        if (list == null) {
            throw new NullPointerException("Null valueAtPercentiles");
        }
        this.valueAtPercentiles = list;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Summary.Snapshot) {
            Summary.Snapshot snapshot = (Summary.Snapshot) obj;
            Long l10 = this.count;
            if (l10 != null ? l10.equals(snapshot.getCount()) : snapshot.getCount() == null) {
                Double d10 = this.sum;
                if (d10 != null ? d10.equals(snapshot.getSum()) : snapshot.getSum() == null) {
                    if (this.valueAtPercentiles.equals(snapshot.getValueAtPercentiles())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // io.opencensus.metrics.export.Summary.Snapshot
    public Long getCount() {
        return this.count;
    }

    @Override // io.opencensus.metrics.export.Summary.Snapshot
    public Double getSum() {
        return this.sum;
    }

    @Override // io.opencensus.metrics.export.Summary.Snapshot
    public List<Summary.Snapshot.ValueAtPercentile> getValueAtPercentiles() {
        return this.valueAtPercentiles;
    }

    public int hashCode() {
        Long l10 = this.count;
        int iHashCode = ((l10 == null ? 0 : l10.hashCode()) ^ 1000003) * 1000003;
        Double d10 = this.sum;
        return ((iHashCode ^ (d10 != null ? d10.hashCode() : 0)) * 1000003) ^ this.valueAtPercentiles.hashCode();
    }

    public String toString() {
        return "Snapshot{count=" + this.count + ", sum=" + this.sum + ", valueAtPercentiles=" + this.valueAtPercentiles + "}";
    }
}
