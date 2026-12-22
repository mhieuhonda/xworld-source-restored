package androidx.datastore.core.okio;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f13199a;

    public a(boolean z10) {
        this.f13199a = new AtomicBoolean(z10);
    }

    public final boolean get() {
        return this.f13199a.get();
    }

    public final void set(boolean z10) {
        this.f13199a.set(z10);
    }
}
