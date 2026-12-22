package s5;

import androidx.lifecycle.m1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.reflect.d f45472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f45473b;

    public d(@NotNull kotlin.reflect.d clazz, @NotNull Function1<? super a, m1> initializer) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.f45472a = clazz;
        this.f45473b = initializer;
    }

    @NotNull
    public final kotlin.reflect.d getClazz$lifecycle_viewmodel_release() {
        return this.f45472a;
    }

    @NotNull
    public final Function1<a, m1> getInitializer$lifecycle_viewmodel_release() {
        return this.f45473b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(@NotNull Class<m1> clazz, @NotNull Function1<? super a, m1> initializer) {
        this(tb.a.getKotlinClass(clazz), initializer);
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(initializer, "initializer");
    }
}
