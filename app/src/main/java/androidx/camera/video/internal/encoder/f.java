package androidx.camera.video.internal.encoder;

/* JADX INFO: loaded from: classes.dex */
public final class f extends p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3842c;

    public f(int i10, int i11, int i12) {
        this.f3840a = i10;
        this.f3841b = i11;
        this.f3842c = i12;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p1) {
            p1 p1Var = (p1) obj;
            if (this.f3840a == p1Var.getStandard() && this.f3841b == p1Var.getTransfer() && this.f3842c == p1Var.getRange()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.video.internal.encoder.p1
    public int getRange() {
        return this.f3842c;
    }

    @Override // androidx.camera.video.internal.encoder.p1
    public int getStandard() {
        return this.f3840a;
    }

    @Override // androidx.camera.video.internal.encoder.p1
    public int getTransfer() {
        return this.f3841b;
    }

    public int hashCode() {
        return ((((this.f3840a ^ 1000003) * 1000003) ^ this.f3841b) * 1000003) ^ this.f3842c;
    }

    public String toString() {
        return "VideoEncoderDataSpace{standard=" + this.f3840a + ", transfer=" + this.f3841b + ", range=" + this.f3842c + "}";
    }
}
