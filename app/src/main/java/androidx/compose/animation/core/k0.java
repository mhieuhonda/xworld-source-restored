package androidx.compose.animation.core;

import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class k0 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f4437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public z f4438b;

    public /* synthetic */ k0(Object obj, z zVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, zVar);
    }

    @NotNull
    public final z getEasing$animation_core_release() {
        return this.f4438b;
    }

    public final Object getValue$animation_core_release() {
        return this.f4437a;
    }

    public final void setEasing$animation_core_release(@NotNull z zVar) {
        this.f4438b = zVar;
    }

    @NotNull
    public final <V extends n> Pair<V, z> toPair$animation_core_release(@NotNull Function1<Object, ? extends V> function1) {
        return kotlin.m.to(function1.invoke(this.f4437a), this.f4438b);
    }

    public k0(Object obj, z zVar) {
        this.f4437a = obj;
        this.f4438b = zVar;
    }
}
