package androidx.camera.core;

import androidx.camera.core.c3;

/* JADX INFO: loaded from: classes.dex */
public final class k extends c3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c3 f3076b;

    public k(int i10, c3 c3Var) {
        this.f3075a = i10;
        if (c3Var == null) {
            throw new NullPointerException("Null surfaceOutput");
        }
        this.f3076b = c3Var;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c3.b) {
            c3.b bVar = (c3.b) obj;
            if (this.f3075a == bVar.getEventCode() && this.f3076b.equals(bVar.getSurfaceOutput())) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.c3.b
    public int getEventCode() {
        return this.f3075a;
    }

    @Override // androidx.camera.core.c3.b
    public c3 getSurfaceOutput() {
        return this.f3076b;
    }

    public int hashCode() {
        return ((this.f3075a ^ 1000003) * 1000003) ^ this.f3076b.hashCode();
    }

    public String toString() {
        return "Event{eventCode=" + this.f3075a + ", surfaceOutput=" + this.f3076b + "}";
    }
}
