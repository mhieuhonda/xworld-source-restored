package androidx.camera.video;

/* JADX INFO: loaded from: classes.dex */
public final class k extends f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f3944c;

    public k(long j10, long j11, b bVar) {
        this.f3942a = j10;
        this.f3943b = j11;
        if (bVar == null) {
            throw new NullPointerException("Null audioStats");
        }
        this.f3944c = bVar;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f1) {
            f1 f1Var = (f1) obj;
            if (this.f3942a == f1Var.getRecordedDurationNanos() && this.f3943b == f1Var.getNumBytesRecorded() && this.f3944c.equals(f1Var.getAudioStats())) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.video.f1
    public b getAudioStats() {
        return this.f3944c;
    }

    @Override // androidx.camera.video.f1
    public long getNumBytesRecorded() {
        return this.f3943b;
    }

    @Override // androidx.camera.video.f1
    public long getRecordedDurationNanos() {
        return this.f3942a;
    }

    public int hashCode() {
        long j10 = this.f3942a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        long j11 = this.f3943b;
        return ((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ this.f3944c.hashCode();
    }

    public String toString() {
        return "RecordingStats{recordedDurationNanos=" + this.f3942a + ", numBytesRecorded=" + this.f3943b + ", audioStats=" + this.f3944c + "}";
    }
}
