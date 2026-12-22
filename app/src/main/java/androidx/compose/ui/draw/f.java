package androidx.compose.ui.draw;

import androidx.compose.ui.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class f extends m.c implements androidx.compose.ui.node.n {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Function1 f8476n;

    public f(@NotNull Function1<? super a4.i, Unit> function1) {
        this.f8476n = function1;
    }

    @Override // androidx.compose.ui.node.n
    public void draw(@NotNull a4.d dVar) {
        this.f8476n.invoke(dVar);
        dVar.drawContent();
    }

    @NotNull
    public final Function1<a4.i, Unit> getOnDraw() {
        return this.f8476n;
    }

    @Override // androidx.compose.ui.node.n
    public /* bridge */ /* synthetic */ void onMeasureResultChanged() {
        androidx.compose.ui.node.m.a(this);
    }

    public final void setOnDraw(@NotNull Function1<? super a4.i, Unit> function1) {
        this.f8476n = function1;
    }
}
