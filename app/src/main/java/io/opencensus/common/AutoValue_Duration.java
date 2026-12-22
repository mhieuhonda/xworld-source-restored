package io.opencensus.common;

/* JADX INFO: loaded from: classes6.dex */
final class AutoValue_Duration extends Duration {
    private final int nanos;
    private final long seconds;

    public AutoValue_Duration(long j10, int i10) {
        this.seconds = j10;
        this.nanos = i10;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Duration) {
            Duration duration = (Duration) obj;
            if (this.seconds == duration.getSeconds() && this.nanos == duration.getNanos()) {
                return true;
            }
        }
        return false;
    }

    @Override // io.opencensus.common.Duration
    public int getNanos() {
        return this.nanos;
    }

    @Override // io.opencensus.common.Duration
    public long getSeconds() {
        return this.seconds;
    }

    public int hashCode() {
        long j10 = this.seconds;
        return this.nanos ^ (((int) (((long) 1000003) ^ (j10 ^ (j10 >>> 32)))) * 1000003);
    }

    public String toString() {
        return "Duration{seconds=" + this.seconds + ", nanos=" + this.nanos + "}";
    }
}
