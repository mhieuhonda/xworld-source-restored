package j$.util;

import java.util.PrimitiveIterator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class E implements PrimitiveIterator$OfDouble, B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PrimitiveIterator.OfDouble f28993a;

    public /* synthetic */ E(PrimitiveIterator.OfDouble ofDouble) {
        this.f28993a = ofDouble;
    }

    public final /* synthetic */ boolean equals(Object obj) {
        PrimitiveIterator.OfDouble ofDouble = this.f28993a;
        if (obj instanceof E) {
            obj = ((E) obj).f28993a;
        }
        return ofDouble.equals(obj);
    }

    @Override // j$.util.M
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f28993a.forEachRemaining(obj);
    }

    @Override // j$.util.PrimitiveIterator$OfDouble, java.util.Iterator, j$.util.B
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f28993a.forEachRemaining((Consumer<? super Double>) consumer);
    }

    @Override // j$.util.PrimitiveIterator$OfDouble
    public final /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
        this.f28993a.forEachRemaining(doubleConsumer);
    }

    @Override // java.util.Iterator
    public final /* synthetic */ boolean hasNext() {
        return this.f28993a.hasNext();
    }

    public final /* synthetic */ int hashCode() {
        return this.f28993a.hashCode();
    }

    @Override // j$.util.PrimitiveIterator$OfDouble, java.util.Iterator
    public final /* synthetic */ Double next() {
        return this.f28993a.next();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        return this.f28993a.next();
    }

    @Override // j$.util.PrimitiveIterator$OfDouble
    public final /* synthetic */ double nextDouble() {
        return this.f28993a.nextDouble();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ void remove() {
        this.f28993a.remove();
    }
}
