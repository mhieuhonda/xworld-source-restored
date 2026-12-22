package io.opencensus.metrics.export;

import io.opencensus.metrics.data.Exemplar;
import io.opencensus.metrics.export.Distribution;

/* JADX INFO: loaded from: classes6.dex */
final class AutoValue_Distribution_Bucket extends Distribution.Bucket {
    private final long count;
    private final Exemplar exemplar;

    public AutoValue_Distribution_Bucket(long j10, Exemplar exemplar) {
        this.count = j10;
        this.exemplar = exemplar;
    }

    public boolean equals(Object obj) {
        Exemplar exemplar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof Distribution.Bucket) {
            Distribution.Bucket bucket = (Distribution.Bucket) obj;
            if (this.count == bucket.getCount() && ((exemplar = this.exemplar) != null ? exemplar.equals(bucket.getExemplar()) : bucket.getExemplar() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // io.opencensus.metrics.export.Distribution.Bucket
    public long getCount() {
        return this.count;
    }

    @Override // io.opencensus.metrics.export.Distribution.Bucket
    public Exemplar getExemplar() {
        return this.exemplar;
    }

    public int hashCode() {
        long j10 = this.count;
        int i10 = ((int) (((long) 1000003) ^ (j10 ^ (j10 >>> 32)))) * 1000003;
        Exemplar exemplar = this.exemplar;
        return (exemplar == null ? 0 : exemplar.hashCode()) ^ i10;
    }

    public String toString() {
        return "Bucket{count=" + this.count + ", exemplar=" + this.exemplar + "}";
    }
}
