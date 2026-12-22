package androidx.compose.runtime;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class x {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8368a;

    /* JADX WARN: Multi-variable type inference failed */
    public x() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    public final androidx.compose.runtime.tooling.e getObserver() {
        return null;
    }

    public final boolean getRoot() {
        return this.f8368a;
    }

    public final void setObserver(androidx.compose.runtime.tooling.e eVar) {
    }

    public final void setRoot(boolean z10) {
        this.f8368a = z10;
    }

    public x(androidx.compose.runtime.tooling.e eVar, boolean z10) {
        this.f8368a = z10;
    }

    public /* synthetic */ x(androidx.compose.runtime.tooling.e eVar, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : eVar, (i10 & 2) != 0 ? false : z10);
    }
}
