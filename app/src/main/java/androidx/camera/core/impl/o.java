package androidx.camera.core.impl;

import androidx.camera.core.impl.n3;

/* JADX INFO: loaded from: classes.dex */
public final class o extends n3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f2811a;

    public o(Throwable th2) {
        if (th2 == null) {
            throw new NullPointerException("Null error");
        }
        this.f2811a = th2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n3.a) {
            return this.f2811a.equals(((n3.a) obj).getError());
        }
        return false;
    }

    @Override // androidx.camera.core.impl.n3.a
    public Throwable getError() {
        return this.f2811a;
    }

    public int hashCode() {
        return this.f2811a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "ErrorWrapper{error=" + this.f2811a + "}";
    }
}
