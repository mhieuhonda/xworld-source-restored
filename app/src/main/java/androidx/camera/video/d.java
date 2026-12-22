package androidx.camera.video;

/* JADX INFO: loaded from: classes.dex */
public final class d extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f3569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f3570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Throwable f3571e;

    public d(int i10, double d10, long j10, Throwable th2) {
        this.f3568b = i10;
        this.f3569c = d10;
        this.f3570d = j10;
        this.f3571e = th2;
    }

    @Override // androidx.camera.video.b
    public double a() {
        return this.f3569c;
    }

    public boolean equals(Object obj) {
        Throwable th2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f3568b == bVar.getAudioState() && Double.doubleToLongBits(this.f3569c) == Double.doubleToLongBits(bVar.a()) && this.f3570d == bVar.getAudioBytesRecorded() && ((th2 = this.f3571e) != null ? th2.equals(bVar.getErrorCause()) : bVar.getErrorCause() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.video.b
    public long getAudioBytesRecorded() {
        return this.f3570d;
    }

    @Override // androidx.camera.video.b
    public int getAudioState() {
        return this.f3568b;
    }

    @Override // androidx.camera.video.b
    public Throwable getErrorCause() {
        return this.f3571e;
    }

    public int hashCode() {
        int iDoubleToLongBits = (((this.f3568b ^ 1000003) * 1000003) ^ ((int) ((Double.doubleToLongBits(this.f3569c) >>> 32) ^ Double.doubleToLongBits(this.f3569c)))) * 1000003;
        long j10 = this.f3570d;
        int i10 = (iDoubleToLongBits ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        Throwable th2 = this.f3571e;
        return i10 ^ (th2 == null ? 0 : th2.hashCode());
    }

    public String toString() {
        return "AudioStats{audioState=" + this.f3568b + ", audioAmplitudeInternal=" + this.f3569c + ", audioBytesRecorded=" + this.f3570d + ", errorCause=" + this.f3571e + "}";
    }
}
