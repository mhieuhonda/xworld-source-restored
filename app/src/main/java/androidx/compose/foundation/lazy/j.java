package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.l;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class j implements l.a {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f5553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f5554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ub.o f5555c;

    public j(Function1<? super Integer, ? extends Object> function1, @NotNull Function1<? super Integer, ? extends Object> function12, @NotNull ub.o oVar) {
        this.f5553a = function1;
        this.f5554b = function12;
        this.f5555c = oVar;
    }

    @NotNull
    public final ub.o getItem() {
        return this.f5555c;
    }

    @Override // androidx.compose.foundation.lazy.layout.l.a
    public Function1<Integer, Object> getKey() {
        return this.f5553a;
    }

    @Override // androidx.compose.foundation.lazy.layout.l.a
    @NotNull
    public Function1<Integer, Object> getType() {
        return this.f5554b;
    }
}
