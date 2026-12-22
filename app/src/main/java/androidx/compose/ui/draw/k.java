package androidx.compose.ui.draw;

import androidx.compose.ui.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class k extends m.c implements androidx.compose.ui.node.n {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Function1 f8478n;

    public k(@NotNull Function1<? super a4.d, Unit> function1) {
        this.f8478n = function1;
    }

    @Override // androidx.compose.ui.node.n
    public void draw(@NotNull a4.d dVar) {
        this.f8478n.invoke(dVar);
    }

    @NotNull
    public final Function1<a4.d, Unit> getOnDraw() {
        return this.f8478n;
    }

    @Override // androidx.compose.ui.node.n
    public /* bridge */ /* synthetic */ void onMeasureResultChanged() {
        androidx.compose.ui.node.m.a(this);
    }

    public final void setOnDraw(@NotNull Function1<? super a4.d, Unit> function1) {
        this.f8478n = function1;
    }
}
