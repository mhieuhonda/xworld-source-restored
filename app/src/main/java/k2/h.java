package k2;

import androidx.camera.core.ImageCaptureException;
import k2.a1;

/* JADX INFO: loaded from: classes.dex */
public final class h extends a1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageCaptureException f29874b;

    public h(int i10, ImageCaptureException imageCaptureException) {
        this.f29873a = i10;
        if (imageCaptureException == null) {
            throw new NullPointerException("Null imageCaptureException");
        }
        this.f29874b = imageCaptureException;
    }

    @Override // k2.a1.a
    public ImageCaptureException a() {
        return this.f29874b;
    }

    @Override // k2.a1.a
    public int b() {
        return this.f29873a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a1.a) {
            a1.a aVar = (a1.a) obj;
            if (this.f29873a == aVar.b() && this.f29874b.equals(aVar.a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f29873a ^ 1000003) * 1000003) ^ this.f29874b.hashCode();
    }

    public String toString() {
        return "CaptureError{requestId=" + this.f29873a + ", imageCaptureException=" + this.f29874b + "}";
    }
}
