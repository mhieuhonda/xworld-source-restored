package io.opencensus.common;

/* JADX INFO: loaded from: classes6.dex */
final class AutoValue_ServerStats extends ServerStats {
    private final long lbLatencyNs;
    private final long serviceLatencyNs;
    private final byte traceOption;

    public AutoValue_ServerStats(long j10, long j11, byte b10) {
        this.lbLatencyNs = j10;
        this.serviceLatencyNs = j11;
        this.traceOption = b10;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ServerStats) {
            ServerStats serverStats = (ServerStats) obj;
            if (this.lbLatencyNs == serverStats.getLbLatencyNs() && this.serviceLatencyNs == serverStats.getServiceLatencyNs() && this.traceOption == serverStats.getTraceOption()) {
                return true;
            }
        }
        return false;
    }

    @Override // io.opencensus.common.ServerStats
    public long getLbLatencyNs() {
        return this.lbLatencyNs;
    }

    @Override // io.opencensus.common.ServerStats
    public long getServiceLatencyNs() {
        return this.serviceLatencyNs;
    }

    @Override // io.opencensus.common.ServerStats
    public byte getTraceOption() {
        return this.traceOption;
    }

    public int hashCode() {
        long j10 = this.lbLatencyNs;
        long j11 = ((int) (((long) 1000003) ^ (j10 ^ (j10 >>> 32)))) * 1000003;
        long j12 = this.serviceLatencyNs;
        return this.traceOption ^ (((int) (j11 ^ (j12 ^ (j12 >>> 32)))) * 1000003);
    }

    public String toString() {
        return "ServerStats{lbLatencyNs=" + this.lbLatencyNs + ", serviceLatencyNs=" + this.serviceLatencyNs + ", traceOption=" + ((int) this.traceOption) + "}";
    }
}
