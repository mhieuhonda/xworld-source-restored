package co.touchlab.stately.collections;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableSet;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class ConcurrentMutableSet extends ConcurrentMutableCollection implements Set, KMutableSet {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f16920c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConcurrentMutableSet(Object obj, @NotNull Set<Object> del) {
        super(obj, del);
        Intrinsics.checkNotNullParameter(del, "del");
        this.f16920c = del;
    }

    public final <R> R block(@NotNull final Function1<? super Set<Object>, ? extends R> f10) {
        R r10;
        Intrinsics.checkNotNullParameter(f10, "f");
        Object syncTarget$stately_concurrent_collections = getSyncTarget$stately_concurrent_collections();
        Function0<Object> function0 = new Function0<Object>() { // from class: co.touchlab.stately.collections.ConcurrentMutableSet.block.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                d dVar = new d(ConcurrentMutableSet.this.f16920c);
                Object objInvoke = f10.invoke(dVar);
                dVar.setSet$stately_concurrent_collections(new LinkedHashSet());
                return objInvoke;
            }
        };
        synchronized (syncTarget$stately_concurrent_collections) {
            r10 = (R) function0.invoke();
        }
        return r10;
    }

    public ConcurrentMutableSet() {
        this(null, new LinkedHashSet());
    }
}
