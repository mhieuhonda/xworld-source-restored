package androidx.compose.ui.node;

import androidx.compose.ui.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class s1 extends m.c {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f9663n;

    public s1() {
        setAggregateChildKindSet$ui_release(0);
    }

    public final boolean getAttachHasBeenRun() {
        return this.f9663n;
    }

    @Override // androidx.compose.ui.m.c
    public void onAttach() {
        this.f9663n = true;
    }

    @Override // androidx.compose.ui.m.c
    public void onDetach() {
        this.f9663n = false;
    }

    public final void setAttachHasBeenRun(boolean z10) {
        this.f9663n = z10;
    }

    @NotNull
    public String toString() {
        return "<tail>";
    }
}
