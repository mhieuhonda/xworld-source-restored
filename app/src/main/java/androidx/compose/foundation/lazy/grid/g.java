package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class g implements l.a {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f5473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function2 f5474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f5475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ub.o f5476d;

    public g(Function1<? super Integer, ? extends Object> function1, @NotNull Function2<? super p, ? super Integer, b> function2, @NotNull Function1<? super Integer, ? extends Object> function12, @NotNull ub.o oVar) {
        this.f5473a = function1;
        this.f5474b = function2;
        this.f5475c = function12;
        this.f5476d = oVar;
    }

    @NotNull
    public final ub.o getItem() {
        return this.f5476d;
    }

    @Override // androidx.compose.foundation.lazy.layout.l.a
    public Function1<Integer, Object> getKey() {
        return this.f5473a;
    }

    @NotNull
    public final Function2<p, Integer, b> getSpan() {
        return this.f5474b;
    }

    @Override // androidx.compose.foundation.lazy.layout.l.a
    @NotNull
    public Function1<Integer, Object> getType() {
        return this.f5475c;
    }
}
