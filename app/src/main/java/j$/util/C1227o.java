package j$.util;

import java.util.ListIterator;
import java.util.function.Consumer;

/* JADX INFO: renamed from: j$.util.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1227o implements ListIterator, B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ListIterator f29195a;

    public C1227o(C1228p c1228p, int i10) {
        this.f29195a = c1228p.f29196b.listIterator(i10);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f29195a.hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return this.f29195a.next();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f29195a.hasPrevious();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return this.f29195a.previous();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f29195a.nextIndex();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f29195a.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, j$.util.B
    public final void forEachRemaining(Consumer consumer) {
        Iterator$EL.forEachRemaining(this.f29195a, consumer);
    }
}
