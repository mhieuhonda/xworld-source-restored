package co.touchlab.stately.collections;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public class ConcurrentMutableIterator implements Iterator, KMutableIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f16913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterator f16914b;

    public ConcurrentMutableIterator(@NotNull Object root, @NotNull Iterator<Object> del) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(del, "del");
        this.f16913a = root;
        this.f16914b = del;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        Boolean boolInvoke;
        Object obj = this.f16913a;
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: co.touchlab.stately.collections.ConcurrentMutableIterator.hasNext.1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(ConcurrentMutableIterator.this.f16914b.hasNext());
            }
        };
        synchronized (obj) {
            boolInvoke = function0.invoke();
        }
        return boolInvoke.booleanValue();
    }

    @Override // java.util.Iterator
    public Object next() {
        Object objInvoke;
        Object obj = this.f16913a;
        Function0<Object> function0 = new Function0<Object>() { // from class: co.touchlab.stately.collections.ConcurrentMutableIterator.next.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConcurrentMutableIterator.this.f16914b.next();
            }
        };
        synchronized (obj) {
            objInvoke = function0.invoke();
        }
        return objInvoke;
    }

    @Override // java.util.Iterator
    public void remove() {
        Object obj = this.f16913a;
        Function0<Unit> function0 = new Function0<Unit>() { // from class: co.touchlab.stately.collections.ConcurrentMutableIterator.remove.1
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
                ConcurrentMutableIterator.this.f16914b.remove();
            }
        };
        synchronized (obj) {
            function0.invoke();
        }
    }
}
