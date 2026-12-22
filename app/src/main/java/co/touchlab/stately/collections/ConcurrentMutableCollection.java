package co.touchlab.stately.collections;

import java.util.Collection;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableCollection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public class ConcurrentMutableCollection implements Collection, KMutableCollection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Collection f16911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f16912b;

    public /* synthetic */ ConcurrentMutableCollection(Object obj, Collection collection, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : obj, collection);
    }

    @Override // java.util.Collection
    public boolean add(final Object obj) {
        Boolean boolInvoke;
        Object obj2 = this.f16912b;
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: co.touchlab.stately.collections.ConcurrentMutableCollection.add.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(ConcurrentMutableCollection.this.f16911a.add(obj));
            }
        };
        synchronized (obj2) {
            boolInvoke = function0.invoke();
        }
        return boolInvoke.booleanValue();
    }

    @Override // java.util.Collection
    public boolean addAll(@NotNull final Collection<Object> elements) {
        Boolean boolInvoke;
        Intrinsics.checkNotNullParameter(elements, "elements");
        Object obj = this.f16912b;
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: co.touchlab.stately.collections.ConcurrentMutableCollection.addAll.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(ConcurrentMutableCollection.this.f16911a.addAll(elements));
            }
        };
        synchronized (obj) {
            boolInvoke = function0.invoke();
        }
        return boolInvoke.booleanValue();
    }

    public final <R> R blockCollection(@NotNull final Function1<? super Collection<Object>, ? extends R> f10) {
        R r10;
        Intrinsics.checkNotNullParameter(f10, "f");
        Object obj = this.f16912b;
        Function0<Object> function0 = new Function0<Object>() { // from class: co.touchlab.stately.collections.ConcurrentMutableCollection.blockCollection.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                a aVar = new a(ConcurrentMutableCollection.this.f16911a);
                Object objInvoke = f10.invoke(aVar);
                aVar.set_coll$stately_concurrent_collections(null);
                return objInvoke;
            }
        };
        synchronized (obj) {
            r10 = (R) function0.invoke();
        }
        return r10;
    }

    @Override // java.util.Collection
    public void clear() {
        Object obj = this.f16912b;
        Function0<Unit> function0 = new Function0<Unit>() { // from class: co.touchlab.stately.collections.ConcurrentMutableCollection.clear.1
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
                ConcurrentMutableCollection.this.f16911a.clear();
            }
        };
        synchronized (obj) {
            function0.invoke();
        }
    }

    @Override // java.util.Collection
    public boolean contains(final Object obj) {
        Boolean boolInvoke;
        Object obj2 = this.f16912b;
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: co.touchlab.stately.collections.ConcurrentMutableCollection.contains.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(ConcurrentMutableCollection.this.f16911a.contains(obj));
            }
        };
        synchronized (obj2) {
            boolInvoke = function0.invoke();
        }
        return boolInvoke.booleanValue();
    }

    @Override // java.util.Collection
    public boolean containsAll(@NotNull final Collection<? extends Object> elements) {
        Boolean boolInvoke;
        Intrinsics.checkNotNullParameter(elements, "elements");
        Object obj = this.f16912b;
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: co.touchlab.stately.collections.ConcurrentMutableCollection.containsAll.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(ConcurrentMutableCollection.this.f16911a.containsAll(elements));
            }
        };
        synchronized (obj) {
            boolInvoke = function0.invoke();
        }
        return boolInvoke.booleanValue();
    }

    public int getSize() {
        Integer numInvoke;
        Object obj = this.f16912b;
        Function0<Integer> function0 = new Function0<Integer>() { // from class: co.touchlab.stately.collections.ConcurrentMutableCollection.size.1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf(ConcurrentMutableCollection.this.f16911a.size());
            }
        };
        synchronized (obj) {
            numInvoke = function0.invoke();
        }
        return numInvoke.intValue();
    }

    @NotNull
    public final Object getSyncTarget$stately_concurrent_collections() {
        return this.f16912b;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        Boolean boolInvoke;
        Object obj = this.f16912b;
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: co.touchlab.stately.collections.ConcurrentMutableCollection.isEmpty.1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(ConcurrentMutableCollection.this.f16911a.isEmpty());
            }
        };
        synchronized (obj) {
            boolInvoke = function0.invoke();
        }
        return boolInvoke.booleanValue();
    }

    @Override // java.util.Collection, java.lang.Iterable
    @NotNull
    public Iterator<Object> iterator() {
        ConcurrentMutableIterator concurrentMutableIteratorInvoke;
        Object obj = this.f16912b;
        Function0<ConcurrentMutableIterator> function0 = new Function0<ConcurrentMutableIterator>() { // from class: co.touchlab.stately.collections.ConcurrentMutableCollection.iterator.1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ConcurrentMutableIterator invoke() {
                return new ConcurrentMutableIterator(ConcurrentMutableCollection.this.getSyncTarget$stately_concurrent_collections(), ConcurrentMutableCollection.this.f16911a.iterator());
            }
        };
        synchronized (obj) {
            concurrentMutableIteratorInvoke = function0.invoke();
        }
        return concurrentMutableIteratorInvoke;
    }

    @Override // java.util.Collection
    public boolean remove(final Object obj) {
        Boolean boolInvoke;
        Object obj2 = this.f16912b;
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: co.touchlab.stately.collections.ConcurrentMutableCollection.remove.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(ConcurrentMutableCollection.this.f16911a.remove(obj));
            }
        };
        synchronized (obj2) {
            boolInvoke = function0.invoke();
        }
        return boolInvoke.booleanValue();
    }

    @Override // java.util.Collection
    public boolean removeAll(@NotNull final Collection<? extends Object> elements) {
        Boolean boolInvoke;
        Intrinsics.checkNotNullParameter(elements, "elements");
        Object obj = this.f16912b;
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: co.touchlab.stately.collections.ConcurrentMutableCollection.removeAll.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(ConcurrentMutableCollection.this.f16911a.removeAll(elements));
            }
        };
        synchronized (obj) {
            boolInvoke = function0.invoke();
        }
        return boolInvoke.booleanValue();
    }

    @Override // java.util.Collection
    public boolean retainAll(@NotNull final Collection<? extends Object> elements) {
        Boolean boolInvoke;
        Intrinsics.checkNotNullParameter(elements, "elements");
        Object obj = this.f16912b;
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: co.touchlab.stately.collections.ConcurrentMutableCollection.retainAll.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(ConcurrentMutableCollection.this.f16911a.retainAll(elements));
            }
        };
        synchronized (obj) {
            boolInvoke = function0.invoke();
        }
        return boolInvoke.booleanValue();
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    public ConcurrentMutableCollection(Object obj, @NotNull Collection<Object> del) {
        Intrinsics.checkNotNullParameter(del, "del");
        this.f16911a = del;
        this.f16912b = obj == null ? this : obj;
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return (T[]) CollectionToArray.toArray(this, array);
    }
}
