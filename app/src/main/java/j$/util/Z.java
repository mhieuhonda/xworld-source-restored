package j$.util;

import j$.util.Spliterator;
import j$.util.function.IntConsumer$CC;
import java.util.NoSuchElementException;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final class Z implements PrimitiveIterator$OfInt, IntConsumer, B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f29041a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f29042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Spliterator.OfInt f29043c;

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return IntConsumer$CC.$default$andThen(this, intConsumer);
    }

    @Override // j$.util.M
    public final void forEachRemaining(IntConsumer intConsumer) {
        Objects.requireNonNull(intConsumer);
        while (hasNext()) {
            intConsumer.accept(nextInt());
        }
    }

    @Override // java.util.Iterator
    public final Integer next() {
        if (n0.f29194a) {
            n0.a(Z.class, "{0} calling PrimitiveIterator.OfInt.nextInt()");
            throw null;
        }
        return Integer.valueOf(nextInt());
    }

    @Override // j$.util.PrimitiveIterator$OfInt, java.util.Iterator, j$.util.B
    public final void forEachRemaining(Consumer consumer) {
        if (consumer instanceof IntConsumer) {
            forEachRemaining((IntConsumer) consumer);
            return;
        }
        Objects.requireNonNull(consumer);
        if (n0.f29194a) {
            n0.a(Z.class, "{0} calling PrimitiveIterator.OfInt.forEachRemainingInt(action::accept)");
            throw null;
        }
        Objects.requireNonNull(consumer);
        forEachRemaining((IntConsumer) new G(consumer, 0));
    }

    public Z(Spliterator.OfInt ofInt) {
        this.f29043c = ofInt;
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i10) {
        this.f29041a = true;
        this.f29042b = i10;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f29041a) {
            this.f29043c.tryAdvance((IntConsumer) this);
        }
        return this.f29041a;
    }

    @Override // j$.util.PrimitiveIterator$OfInt
    public final int nextInt() {
        if (!this.f29041a && !hasNext()) {
            throw new NoSuchElementException();
        }
        this.f29041a = false;
        return this.f29042b;
    }
}
