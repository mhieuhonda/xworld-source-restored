package androidx.compose.animation.core;

import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class e1 implements d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f4410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f4411b;

    public e1(@NotNull Function1<Object, n> function1, @NotNull Function1<n, Object> function12) {
        this.f4410a = function1;
        this.f4411b = function12;
    }

    @Override // androidx.compose.animation.core.d1
    @NotNull
    public Function1<n, Object> getConvertFromVector() {
        return this.f4411b;
    }

    @Override // androidx.compose.animation.core.d1
    @NotNull
    public Function1<Object, n> getConvertToVector() {
        return this.f4410a;
    }
}
