package androidx.compose.foundation.layout;

import androidx.compose.ui.c;
import androidx.compose.ui.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c1 extends m.c implements androidx.compose.ui.node.h1 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public c.InterfaceC0137c f5236n;

    public c1(@NotNull c.InterfaceC0137c interfaceC0137c) {
        this.f5236n = interfaceC0137c;
    }

    @NotNull
    public final c.InterfaceC0137c getVertical() {
        return this.f5236n;
    }

    public final void setVertical(@NotNull c.InterfaceC0137c interfaceC0137c) {
        this.f5236n = interfaceC0137c;
    }

    @Override // androidx.compose.ui.node.h1
    @NotNull
    public p0 modifyParentData(@NotNull o4.e eVar, Object obj) {
        p0 p0Var = obj instanceof p0 ? (p0) obj : null;
        if (p0Var == null) {
            p0Var = new p0(0.0f, false, null, 7, null);
        }
        p0Var.setCrossAxisAlignment(s.Companion.vertical$foundation_layout_release(this.f5236n));
        return p0Var;
    }
}
