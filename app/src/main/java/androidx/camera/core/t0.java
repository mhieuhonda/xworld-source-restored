package androidx.camera.core;

/* JADX INFO: loaded from: classes.dex */
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3386a;

    public t0(boolean z10) {
        this.f3386a = z10;
    }

    public static t0 create(boolean z10) {
        return new t0(z10);
    }

    public static t0 emptyInstance() {
        return new t0(false);
    }

    public boolean isFocusSuccessful() {
        return this.f3386a;
    }
}
