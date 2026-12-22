package androidx.datastore.preferences.core;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f13230a;

    public b(boolean z10) {
        this.f13230a = new AtomicBoolean(z10);
    }

    public final boolean get() {
        return this.f13230a.get();
    }

    public final void set(boolean z10) {
        this.f13230a.set(z10);
    }
}
