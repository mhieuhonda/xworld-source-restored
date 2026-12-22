package j$.util;

import java.util.PrimitiveIterator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class K implements PrimitiveIterator$OfLong, B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PrimitiveIterator.OfLong f29001a;

    public /* synthetic */ K(PrimitiveIterator.OfLong ofLong) {
        this.f29001a = ofLong;
    }

    public final /* synthetic */ boolean equals(Object obj) {
        PrimitiveIterator.OfLong ofLong = this.f29001a;
        if (obj instanceof K) {
            obj = ((K) obj).f29001a;
        }
        return ofLong.equals(obj);
    }

    @Override // j$.util.M
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f29001a.forEachRemaining(obj);
    }

    @Override // j$.util.PrimitiveIterator$OfLong, java.util.Iterator, j$.util.B
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f29001a.forEachRemaining((Consumer<? super Long>) consumer);
    }

    @Override // j$.util.PrimitiveIterator$OfLong
    public final /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        this.f29001a.forEachRemaining(longConsumer);
    }

    @Override // java.util.Iterator
    public final /* synthetic */ boolean hasNext() {
        return this.f29001a.hasNext();
    }

    public final /* synthetic */ int hashCode() {
        return this.f29001a.hashCode();
    }

    @Override // j$.util.PrimitiveIterator$OfLong, java.util.Iterator
    public final /* synthetic */ Long next() {
        return this.f29001a.next();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        return this.f29001a.next();
    }

    @Override // j$.util.PrimitiveIterator$OfLong
    public final /* synthetic */ long nextLong() {
        return this.f29001a.nextLong();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ void remove() {
        this.f29001a.remove();
    }
}
