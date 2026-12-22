package j$.util;

import java.util.PrimitiveIterator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class H implements PrimitiveIterator$OfInt, B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PrimitiveIterator.OfInt f28997a;

    public /* synthetic */ H(PrimitiveIterator.OfInt ofInt) {
        this.f28997a = ofInt;
    }

    public final /* synthetic */ boolean equals(Object obj) {
        PrimitiveIterator.OfInt ofInt = this.f28997a;
        if (obj instanceof H) {
            obj = ((H) obj).f28997a;
        }
        return ofInt.equals(obj);
    }

    @Override // j$.util.M
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f28997a.forEachRemaining(obj);
    }

    @Override // j$.util.PrimitiveIterator$OfInt, java.util.Iterator, j$.util.B
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f28997a.forEachRemaining((Consumer<? super Integer>) consumer);
    }

    @Override // j$.util.PrimitiveIterator$OfInt
    public final /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
        this.f28997a.forEachRemaining(intConsumer);
    }

    @Override // java.util.Iterator
    public final /* synthetic */ boolean hasNext() {
        return this.f28997a.hasNext();
    }

    public final /* synthetic */ int hashCode() {
        return this.f28997a.hashCode();
    }

    @Override // j$.util.PrimitiveIterator$OfInt, java.util.Iterator
    public final /* synthetic */ Integer next() {
        return this.f28997a.next();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        return this.f28997a.next();
    }

    @Override // j$.util.PrimitiveIterator$OfInt
    public final /* synthetic */ int nextInt() {
        return this.f28997a.nextInt();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ void remove() {
        this.f28997a.remove();
    }
}
