package androidx.camera.core;

import j$.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class s1 {
    public static final long UNDEFINED_CAPTURE_LATENCY = -1;
    public static final s1 UNDEFINED_IMAGE_CAPTURE_LATENCY = new s1(-1, -1);
    public static final long UNDEFINED_PROCESSING_LATENCY = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f3381c;

    public s1(long j10, long j11) {
        this.f3379a = j10;
        this.f3380b = j11;
        this.f3381c = a(j10, j11);
    }

    public final long a(long j10, long j11) {
        if (j10 == -1 || j11 == -1) {
            return -1L;
        }
        return j10 + j11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s1)) {
            return false;
        }
        s1 s1Var = (s1) obj;
        return this.f3379a == s1Var.getCaptureLatencyMillis() && this.f3380b == s1Var.getProcessingLatencyMillis() && this.f3381c == s1Var.getTotalCaptureLatencyMillis();
    }

    public long getCaptureLatencyMillis() {
        return this.f3379a;
    }

    public long getProcessingLatencyMillis() {
        return this.f3380b;
    }

    public long getTotalCaptureLatencyMillis() {
        return this.f3381c;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.f3379a), Long.valueOf(this.f3380b), Long.valueOf(this.f3381c));
    }

    public String toString() {
        return "captureLatencyMillis=" + this.f3379a + ", processingLatencyMillis=" + this.f3380b + ", totalCaptureLatencyMillis=" + this.f3381c;
    }
}
