package androidx.compose.foundation.layout;

import androidx.compose.ui.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends m.c implements androidx.compose.ui.node.h1 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f5251n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f5252o;

    public f0(float f10, boolean z10) {
        this.f5251n = f10;
        this.f5252o = z10;
    }

    public final boolean getFill() {
        return this.f5252o;
    }

    public final float getWeight() {
        return this.f5251n;
    }

    public final void setFill(boolean z10) {
        this.f5252o = z10;
    }

    public final void setWeight(float f10) {
        this.f5251n = f10;
    }

    @Override // androidx.compose.ui.node.h1
    @NotNull
    public p0 modifyParentData(@NotNull o4.e eVar, Object obj) {
        p0 p0Var = obj instanceof p0 ? (p0) obj : null;
        if (p0Var == null) {
            p0Var = new p0(0.0f, false, null, 7, null);
        }
        p0Var.setWeight(this.f5251n);
        p0Var.setFill(this.f5252o);
        return p0Var;
    }
}
