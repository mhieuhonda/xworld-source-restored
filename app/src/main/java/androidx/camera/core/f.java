package androidx.camera.core;

import androidx.camera.core.CameraState;

/* JADX INFO: loaded from: classes.dex */
public final class f extends CameraState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CameraState.Type f2522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CameraState.a f2523b;

    public f(CameraState.Type type, CameraState.a aVar) {
        if (type == null) {
            throw new NullPointerException("Null type");
        }
        this.f2522a = type;
        this.f2523b = aVar;
    }

    public boolean equals(Object obj) {
        CameraState.a aVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof CameraState) {
            CameraState cameraState = (CameraState) obj;
            if (this.f2522a.equals(cameraState.getType()) && ((aVar = this.f2523b) != null ? aVar.equals(cameraState.getError()) : cameraState.getError() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.CameraState
    public CameraState.a getError() {
        return this.f2523b;
    }

    @Override // androidx.camera.core.CameraState
    public CameraState.Type getType() {
        return this.f2522a;
    }

    public int hashCode() {
        int iHashCode = (this.f2522a.hashCode() ^ 1000003) * 1000003;
        CameraState.a aVar = this.f2523b;
        return iHashCode ^ (aVar == null ? 0 : aVar.hashCode());
    }

    public String toString() {
        return "CameraState{type=" + this.f2522a + ", error=" + this.f2523b + "}";
    }
}
