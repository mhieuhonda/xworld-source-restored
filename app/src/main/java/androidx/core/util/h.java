package androidx.core.util;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public class h extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f12547c;

    public h(int i10) {
        super(i10);
        this.f12547c = new Object();
    }

    @Override // androidx.core.util.g, androidx.core.util.f
    public Object acquire() {
        Object objAcquire;
        synchronized (this.f12547c) {
            objAcquire = super.acquire();
        }
        return objAcquire;
    }

    @Override // androidx.core.util.g, androidx.core.util.f
    public boolean release(@NotNull Object instance) {
        boolean zRelease;
        Intrinsics.checkNotNullParameter(instance, "instance");
        synchronized (this.f12547c) {
            zRelease = super.release(instance);
        }
        return zRelease;
    }
}
