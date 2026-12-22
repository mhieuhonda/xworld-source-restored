package androidx.compose.ui.layout;

import androidx.compose.ui.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class z0 extends m.c implements androidx.compose.ui.node.p {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Function1 f9417n;

    public z0(@NotNull Function1<? super s, Unit> function1) {
        this.f9417n = function1;
    }

    @NotNull
    public final Function1<s, Unit> getCallback() {
        return this.f9417n;
    }

    @Override // androidx.compose.ui.node.p
    public void onGloballyPositioned(@NotNull s sVar) {
        this.f9417n.invoke(sVar);
    }

    public final void setCallback(@NotNull Function1<? super s, Unit> function1) {
        this.f9417n = function1;
    }
}
