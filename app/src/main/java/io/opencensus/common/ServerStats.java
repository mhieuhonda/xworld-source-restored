package io.opencensus.common;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ServerStats {
    public static ServerStats create(long j10, long j11, byte b10) {
        if (j10 < 0) {
            throw new IllegalArgumentException("'getLbLatencyNs' is less than zero: " + j10);
        }
        if (j11 >= 0) {
            return new AutoValue_ServerStats(j10, j11, b10);
        }
        throw new IllegalArgumentException("'getServiceLatencyNs' is less than zero: " + j11);
    }

    public abstract long getLbLatencyNs();

    public abstract long getServiceLatencyNs();

    public abstract byte getTraceOption();
}
