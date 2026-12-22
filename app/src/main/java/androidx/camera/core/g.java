package androidx.camera.core;

import androidx.camera.core.CameraState;

/* JADX INFO: loaded from: classes.dex */
public final class g extends CameraState.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Throwable f2555b;

    public g(int i10, Throwable th2) {
        this.f2554a = i10;
        this.f2555b = th2;
    }

    public boolean equals(Object obj) {
        Throwable th2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof CameraState.a) {
            CameraState.a aVar = (CameraState.a) obj;
            if (this.f2554a == aVar.getCode() && ((th2 = this.f2555b) != null ? th2.equals(aVar.getCause()) : aVar.getCause() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.CameraState.a
    public Throwable getCause() {
        return this.f2555b;
    }

    @Override // androidx.camera.core.CameraState.a
    public int getCode() {
        return this.f2554a;
    }

    public int hashCode() {
        int i10 = (this.f2554a ^ 1000003) * 1000003;
        Throwable th2 = this.f2555b;
        return i10 ^ (th2 == null ? 0 : th2.hashCode());
    }

    public String toString() {
        return "StateError{code=" + this.f2554a + ", cause=" + this.f2555b + "}";
    }
}
