package androidx.compose.ui.semantics;

import androidx.compose.ui.m;
import androidx.compose.ui.node.p1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends m.c implements p1 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f10161n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f10162o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Function1 f10163p;

    public d(boolean z10, boolean z11, @NotNull Function1<? super s, Unit> function1) {
        this.f10161n = z10;
        this.f10162o = z11;
        this.f10163p = function1;
    }

    @Override // androidx.compose.ui.node.p1
    public void applySemantics(@NotNull s sVar) {
        this.f10163p.invoke(sVar);
    }

    public final boolean getMergeDescendants() {
        return this.f10161n;
    }

    @NotNull
    public final Function1<s, Unit> getProperties() {
        return this.f10163p;
    }

    @Override // androidx.compose.ui.node.p1
    public boolean getShouldClearDescendantSemantics() {
        return this.f10162o;
    }

    @Override // androidx.compose.ui.node.p1
    public boolean getShouldMergeDescendantSemantics() {
        return this.f10161n;
    }

    public final boolean isClearingSemantics() {
        return this.f10162o;
    }

    public final void setClearingSemantics(boolean z10) {
        this.f10162o = z10;
    }

    public final void setMergeDescendants(boolean z10) {
        this.f10161n = z10;
    }

    public final void setProperties(@NotNull Function1<? super s, Unit> function1) {
        this.f10163p = function1;
    }
}
