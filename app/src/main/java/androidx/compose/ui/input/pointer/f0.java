package androidx.compose.ui.input.pointer;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class f0 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.compose.ui.layout.s f9183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9184b;

    public static /* synthetic */ void getShareWithSiblings$annotations() {
    }

    public boolean getInterceptOutOfBoundsChildEvents() {
        return false;
    }

    public final androidx.compose.ui.layout.s getLayoutCoordinates$ui_release() {
        return this.f9183a;
    }

    public boolean getShareWithSiblings() {
        return false;
    }

    /* JADX INFO: renamed from: getSize-YbymL2g, reason: not valid java name */
    public final long m2853getSizeYbymL2g() {
        androidx.compose.ui.layout.s sVar = this.f9183a;
        return sVar != null ? sVar.mo2997getSizeYbymL2g() : o4.u.Companion.m5767getZeroYbymL2g();
    }

    public final boolean isAttached$ui_release() {
        return this.f9184b;
    }

    public abstract void onCancel();

    /* JADX INFO: renamed from: onPointerEvent-H0pRuoY */
    public abstract void mo2832onPointerEventH0pRuoY(@NotNull q qVar, @NotNull PointerEventPass pointerEventPass, long j10);

    public final void setAttached$ui_release(boolean z10) {
        this.f9184b = z10;
    }

    public final void setLayoutCoordinates$ui_release(androidx.compose.ui.layout.s sVar) {
        this.f9183a = sVar;
    }
}
