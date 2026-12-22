package kotlin.reflect.jvm.internal;

import j$.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f30613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f30614b;

    public c(@NotNull Function1<? super Class<?>, Object> compute) {
        Intrinsics.checkNotNullParameter(compute, "compute");
        this.f30613a = compute;
        this.f30614b = new ConcurrentHashMap();
    }

    @Override // kotlin.reflect.jvm.internal.a
    public void clear() {
        this.f30614b.clear();
    }

    @Override // kotlin.reflect.jvm.internal.a
    public Object get(@NotNull Class<?> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ConcurrentHashMap concurrentHashMap = this.f30614b;
        V v10 = concurrentHashMap.get(key);
        if (v10 != 0) {
            return v10;
        }
        Object objInvoke = this.f30613a.invoke(key);
        V vPutIfAbsent = concurrentHashMap.putIfAbsent(key, objInvoke);
        return vPutIfAbsent == 0 ? objInvoke : vPutIfAbsent;
    }
}
