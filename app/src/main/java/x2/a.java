package x2;

import androidx.camera.core.w;
import x2.l;

/* JADX INFO: loaded from: classes.dex */
public final class a extends l.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f47666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f47667b;

    public a(int i10, w wVar) {
        this.f47666a = i10;
        if (wVar == null) {
            throw new NullPointerException("Null cameraIdentifier");
        }
        this.f47667b = wVar;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof l.a) {
            l.a aVar = (l.a) obj;
            if (this.f47666a == aVar.getLifecycleOwnerHash() && this.f47667b.equals(aVar.getCameraIdentifier())) {
                return true;
            }
        }
        return false;
    }

    @Override // x2.l.a
    public w getCameraIdentifier() {
        return this.f47667b;
    }

    @Override // x2.l.a
    public int getLifecycleOwnerHash() {
        return this.f47666a;
    }

    public int hashCode() {
        return ((this.f47666a ^ 1000003) * 1000003) ^ this.f47667b.hashCode();
    }

    public String toString() {
        return "Key{lifecycleOwnerHash=" + this.f47666a + ", cameraIdentifier=" + this.f47667b + "}";
    }
}
