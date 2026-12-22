package androidx.compose.foundation.layout;

import androidx.compose.ui.c;
import androidx.compose.ui.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class y extends m.c implements androidx.compose.ui.node.h1 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public c.b f5328n;

    public y(@NotNull c.b bVar) {
        this.f5328n = bVar;
    }

    @NotNull
    public final c.b getHorizontal() {
        return this.f5328n;
    }

    public final void setHorizontal(@NotNull c.b bVar) {
        this.f5328n = bVar;
    }

    @Override // androidx.compose.ui.node.h1
    @NotNull
    public p0 modifyParentData(@NotNull o4.e eVar, Object obj) {
        p0 p0Var = obj instanceof p0 ? (p0) obj : null;
        if (p0Var == null) {
            p0Var = new p0(0.0f, false, null, 7, null);
        }
        p0Var.setCrossAxisAlignment(s.Companion.horizontal$foundation_layout_release(this.f5328n));
        return p0Var;
    }
}
