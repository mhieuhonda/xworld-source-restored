package io.opencensus.common;

/* JADX INFO: loaded from: classes6.dex */
final class AutoValue_Timestamp extends Timestamp {
    private final int nanos;
    private final long seconds;

    public AutoValue_Timestamp(long j10, int i10) {
        this.seconds = j10;
        this.nanos = i10;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Timestamp) {
            Timestamp timestamp = (Timestamp) obj;
            if (this.seconds == timestamp.getSeconds() && this.nanos == timestamp.getNanos()) {
                return true;
            }
        }
        return false;
    }

    @Override // io.opencensus.common.Timestamp
    public int getNanos() {
        return this.nanos;
    }

    @Override // io.opencensus.common.Timestamp
    public long getSeconds() {
        return this.seconds;
    }

    public int hashCode() {
        long j10 = this.seconds;
        return this.nanos ^ (((int) (((long) 1000003) ^ (j10 ^ (j10 >>> 32)))) * 1000003);
    }

    public String toString() {
        return "Timestamp{seconds=" + this.seconds + ", nanos=" + this.nanos + "}";
    }
}
