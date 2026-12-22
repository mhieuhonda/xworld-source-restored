package androidx.compose.ui.focus;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class k implements r {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f8538a;

    public k(@NotNull Function1<? super j, Unit> function1) {
        this.f8538a = function1;
    }

    @Override // androidx.compose.ui.focus.r
    public void apply(@NotNull m mVar) {
        this.f8538a.invoke(new j(mVar));
    }

    @NotNull
    public final Function1<j, Unit> getFocusOrderReceiver() {
        return this.f8538a;
    }
}
