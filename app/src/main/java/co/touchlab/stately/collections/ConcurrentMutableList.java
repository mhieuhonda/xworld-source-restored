package co.touchlab.stately.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class ConcurrentMutableList extends ConcurrentMutableCollection implements List, KMutableList {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f16915c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConcurrentMutableList(Object obj, @NotNull List<Object> del) {
        super(obj, del);
        Intrinsics.checkNotNullParameter(del, "del");
        this.f16915c = del;
    }

    @Override // java.util.List
    public void add(final int i10, final Object obj) {
        Object syncTarget$stately_concurrent_collections = getSyncTarget$stately_concurrent_collections();
        Function0<Unit> function0 = new Function0<Unit>() { // from class: co.touchlab.stately.collections.ConcurrentMutableList.add.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ConcurrentMutableList.this.f16915c.add(i10, obj);
            }
        };
        synchronized (syncTarget$stately_concurrent_collections) {
            function0.invoke();
        }
    }

    @Override // java.util.List
    public boolean addAll(final int i10, @NotNull final Collection<Object> elements) {
        Boolean boolInvoke;
        Intrinsics.checkNotNullParameter(elements, "elements");
        Object syncTarget$stately_concurrent_collections = getSyncTarget$stately_concurrent_collections();
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: co.touchlab.stately.collections.ConcurrentMutableList.addAll.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(ConcurrentMutableList.this.f16915c.addAll(i10, elements));
            }
        };
        synchronized (syncTarget$stately_concurrent_collections) {
            boolInvoke = function0.invoke();
        }
        return boolInvoke.booleanValue();
    }

    public final <R> R block(@NotNull final Function1<? super List<Object>, ? extends R> f10) {
        R r10;
        Intrinsics.checkNotNullParameter(f10, "f");
        Object syncTarget$stately_concurrent_collections = getSyncTarget$stately_concurrent_collections();
        Function0<Object> function0 = new Function0<Object>() { // from class: co.touchlab.stately.collections.ConcurrentMutableList.block.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                b bVar = new b(ConcurrentMutableList.this.f16915c);
                Object objInvoke = f10.invoke(bVar);
                bVar.setList$stately_concurrent_collections(new ArrayList());
                return objInvoke;
            }
        };
        synchronized (syncTarget$stately_concurrent_collections) {
            r10 = (R) function0.invoke();
        }
        return r10;
    }

    @Override // java.util.List
    public Object get(final int i10) {
        Object objInvoke;
        Object syncTarget$stately_concurrent_collections = getSyncTarget$stately_concurrent_collections();
        Function0<Object> function0 = new Function0<Object>() { // from class: co.touchlab.stately.collections.ConcurrentMutableList.get.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConcurrentMutableList.this.f16915c.get(i10);
            }
        };
        synchronized (syncTarget$stately_concurrent_collections) {
            objInvoke = function0.invoke();
        }
        return objInvoke;
    }

    @Override // java.util.List
    public int indexOf(final Object obj) {
        Integer numInvoke;
        Object syncTarget$stately_concurrent_collections = getSyncTarget$stately_concurrent_collections();
        Function0<Integer> function0 = new Function0<Integer>() { // from class: co.touchlab.stately.collections.ConcurrentMutableList.indexOf.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf(ConcurrentMutableList.this.f16915c.indexOf(obj));
            }
        };
        synchronized (syncTarget$stately_concurrent_collections) {
            numInvoke = function0.invoke();
        }
        return numInvoke.intValue();
    }

    @Override // java.util.List
    public int lastIndexOf(final Object obj) {
        Integer numInvoke;
        Object syncTarget$stately_concurrent_collections = getSyncTarget$stately_concurrent_collections();
        Function0<Integer> function0 = new Function0<Integer>() { // from class: co.touchlab.stately.collections.ConcurrentMutableList.lastIndexOf.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf(ConcurrentMutableList.this.f16915c.lastIndexOf(obj));
            }
        };
        synchronized (syncTarget$stately_concurrent_collections) {
            numInvoke = function0.invoke();
        }
        return numInvoke.intValue();
    }

    @Override // java.util.List
    @NotNull
    public ListIterator<Object> listIterator() {
        ConcurrentMutableListIterator concurrentMutableListIteratorInvoke;
        Object syncTarget$stately_concurrent_collections = getSyncTarget$stately_concurrent_collections();
        Function0<ConcurrentMutableListIterator> function0 = new Function0<ConcurrentMutableListIterator>() { // from class: co.touchlab.stately.collections.ConcurrentMutableList.listIterator.1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ConcurrentMutableListIterator invoke() {
                ConcurrentMutableList concurrentMutableList = ConcurrentMutableList.this;
                return new ConcurrentMutableListIterator(concurrentMutableList, concurrentMutableList.f16915c.listIterator());
            }
        };
        synchronized (syncTarget$stately_concurrent_collections) {
            concurrentMutableListIteratorInvoke = function0.invoke();
        }
        return concurrentMutableListIteratorInvoke;
    }

    @Override // java.util.List
    public final /* bridge */ Object remove(int i10) {
        return removeAt(i10);
    }

    public Object removeAt(final int i10) {
        Object objInvoke;
        Object syncTarget$stately_concurrent_collections = getSyncTarget$stately_concurrent_collections();
        Function0<Object> function0 = new Function0<Object>() { // from class: co.touchlab.stately.collections.ConcurrentMutableList.removeAt.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConcurrentMutableList.this.f16915c.remove(i10);
            }
        };
        synchronized (syncTarget$stately_concurrent_collections) {
            objInvoke = function0.invoke();
        }
        return objInvoke;
    }

    @Override // java.util.List
    public Object set(final int i10, final Object obj) {
        Object objInvoke;
        Object syncTarget$stately_concurrent_collections = getSyncTarget$stately_concurrent_collections();
        Function0<Object> function0 = new Function0<Object>() { // from class: co.touchlab.stately.collections.ConcurrentMutableList.set.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConcurrentMutableList.this.f16915c.set(i10, obj);
            }
        };
        synchronized (syncTarget$stately_concurrent_collections) {
            objInvoke = function0.invoke();
        }
        return objInvoke;
    }

    @Override // java.util.List
    @NotNull
    public List<Object> subList(final int i10, final int i11) {
        ConcurrentMutableList concurrentMutableListInvoke;
        Object syncTarget$stately_concurrent_collections = getSyncTarget$stately_concurrent_collections();
        Function0<ConcurrentMutableList> function0 = new Function0<ConcurrentMutableList>() { // from class: co.touchlab.stately.collections.ConcurrentMutableList.subList.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ConcurrentMutableList invoke() {
                ConcurrentMutableList concurrentMutableList = ConcurrentMutableList.this;
                return new ConcurrentMutableList(concurrentMutableList, concurrentMutableList.f16915c.subList(i10, i11));
            }
        };
        synchronized (syncTarget$stately_concurrent_collections) {
            concurrentMutableListInvoke = function0.invoke();
        }
        return concurrentMutableListInvoke;
    }

    public ConcurrentMutableList() {
        this(null, new ArrayList());
    }

    @Override // java.util.List
    @NotNull
    public ListIterator<Object> listIterator(final int i10) {
        ConcurrentMutableListIterator concurrentMutableListIteratorInvoke;
        Object syncTarget$stately_concurrent_collections = getSyncTarget$stately_concurrent_collections();
        Function0<ConcurrentMutableListIterator> function0 = new Function0<ConcurrentMutableListIterator>() { // from class: co.touchlab.stately.collections.ConcurrentMutableList.listIterator.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ConcurrentMutableListIterator invoke() {
                ConcurrentMutableList concurrentMutableList = ConcurrentMutableList.this;
                return new ConcurrentMutableListIterator(concurrentMutableList, concurrentMutableList.f16915c.listIterator(i10));
            }
        };
        synchronized (syncTarget$stately_concurrent_collections) {
            concurrentMutableListIteratorInvoke = function0.invoke();
        }
        return concurrentMutableListIteratorInvoke;
    }
}
