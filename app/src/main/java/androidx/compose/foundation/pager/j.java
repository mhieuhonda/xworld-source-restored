package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent$Interval$CC;
import androidx.compose.foundation.lazy.layout.l;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class j implements l.a {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f5935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ub.o f5936b;

    public j(Function1<? super Integer, ? extends Object> function1, @NotNull ub.o oVar) {
        this.f5935a = function1;
        this.f5936b = oVar;
    }

    @NotNull
    public final ub.o getItem() {
        return this.f5936b;
    }

    @Override // androidx.compose.foundation.lazy.layout.l.a
    public Function1<Integer, Object> getKey() {
        return this.f5935a;
    }

    @Override // androidx.compose.foundation.lazy.layout.l.a
    @NotNull
    public /* bridge */ /* synthetic */ Function1 getType() {
        return LazyLayoutIntervalContent$Interval$CC.b(this);
    }
}
