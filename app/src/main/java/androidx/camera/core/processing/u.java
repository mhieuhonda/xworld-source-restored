package androidx.camera.core.processing;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public class u implements androidx.core.util.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.core.util.b f3299a;

    @Override // androidx.core.util.b
    public void accept(Object obj) {
        Intrinsics.checkNotNull(this.f3299a, "Listener is not set.");
        this.f3299a.accept(obj);
    }

    public void setListener(androidx.core.util.b bVar) {
        this.f3299a = bVar;
    }
}
