package androidx.compose.material3;

import androidx.compose.ui.graphics.c5;
import androidx.compose.ui.graphics.g5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c5 f7433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g5 f7434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c5 f7435c;

    public g0() {
        this(null, null, null, 7, null);
    }

    @NotNull
    public final c5 getCheckPath() {
        return this.f7433a;
    }

    @NotNull
    public final g5 getPathMeasure() {
        return this.f7434b;
    }

    @NotNull
    public final c5 getPathToDraw() {
        return this.f7435c;
    }

    public g0(@NotNull c5 c5Var, @NotNull g5 g5Var, @NotNull c5 c5Var2) {
        this.f7433a = c5Var;
        this.f7434b = g5Var;
        this.f7435c = c5Var2;
    }

    public /* synthetic */ g0(c5 c5Var, g5 g5Var, c5 c5Var2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? androidx.compose.ui.graphics.a1.Path() : c5Var, (i10 & 2) != 0 ? androidx.compose.ui.graphics.z0.PathMeasure() : g5Var, (i10 & 4) != 0 ? androidx.compose.ui.graphics.a1.Path() : c5Var2);
    }
}
