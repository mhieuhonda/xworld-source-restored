package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.l;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class e implements l.a {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f5733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f5734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f5735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ub.o f5736d;

    public e(Function1<? super Integer, ? extends Object> function1, @NotNull Function1<? super Integer, ? extends Object> function12, Function1<? super Integer, a0> function13, @NotNull ub.o oVar) {
        this.f5733a = function1;
        this.f5734b = function12;
        this.f5735c = function13;
        this.f5736d = oVar;
    }

    @NotNull
    public final ub.o getItem() {
        return this.f5736d;
    }

    @Override // androidx.compose.foundation.lazy.layout.l.a
    public Function1<Integer, Object> getKey() {
        return this.f5733a;
    }

    public final Function1<Integer, a0> getSpan() {
        return this.f5735c;
    }

    @Override // androidx.compose.foundation.lazy.layout.l.a
    @NotNull
    public Function1<Integer, Object> getType() {
        return this.f5734b;
    }
}
