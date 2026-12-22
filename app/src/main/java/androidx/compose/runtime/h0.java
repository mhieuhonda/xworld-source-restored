package androidx.compose.runtime;

import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class h0 implements o2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f8057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i0 f8058b;

    public h0(@NotNull Function1<? super j0, ? extends i0> function1) {
        this.f8057a = function1;
    }

    @Override // androidx.compose.runtime.o2
    public void onAbandoned() {
    }

    @Override // androidx.compose.runtime.o2
    public void onForgotten() {
        i0 i0Var = this.f8058b;
        if (i0Var != null) {
            i0Var.dispose();
        }
        this.f8058b = null;
    }

    @Override // androidx.compose.runtime.o2
    public void onRemembered() {
        this.f8058b = (i0) this.f8057a.invoke(EffectsKt.f7869a);
    }
}
