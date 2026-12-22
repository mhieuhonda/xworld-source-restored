package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.c0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class n extends androidx.compose.foundation.lazy.layout.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ub.o f5937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f5938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.layout.c f5940d;

    public n(@NotNull ub.o oVar, Function1<? super Integer, ? extends Object> function1, int i10) {
        this.f5937a = oVar;
        this.f5938b = function1;
        this.f5939c = i10;
        c0 c0Var = new c0();
        c0Var.addInterval(i10, new j(function1, oVar));
        this.f5940d = c0Var;
    }

    @Override // androidx.compose.foundation.lazy.layout.l
    @NotNull
    public androidx.compose.foundation.lazy.layout.c getIntervals() {
        return this.f5940d;
    }

    public final Function1<Integer, Object> getKey() {
        return this.f5938b;
    }

    @NotNull
    public final ub.o getPageContent() {
        return this.f5937a;
    }

    public final int getPageCount() {
        return this.f5939c;
    }
}
