package androidx.compose.ui.input.pointer;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9182b;

    /* JADX WARN: Illegal instructions before constructor call */
    public f() {
        boolean z10 = false;
        this(z10, z10, 3, null);
    }

    public static /* synthetic */ void getDownChange$annotations() {
    }

    public static /* synthetic */ void getPositionChange$annotations() {
    }

    public final boolean getDownChange() {
        return this.f9182b;
    }

    public final boolean getPositionChange() {
        return this.f9181a;
    }

    public final void setDownChange(boolean z10) {
        this.f9182b = z10;
    }

    public final void setPositionChange(boolean z10) {
        this.f9181a = z10;
    }

    public f(boolean z10, boolean z11) {
        this.f9181a = z10;
        this.f9182b = z11;
    }

    public /* synthetic */ f(boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11);
    }
}
