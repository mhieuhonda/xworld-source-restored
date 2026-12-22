package j$.util;

import j$.util.Spliterator;
import j$.util.function.DoubleConsumer$CC;
import java.util.NoSuchElementException;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final class b0 implements PrimitiveIterator$OfDouble, DoubleConsumer, B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f29050a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f29051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Spliterator.OfDouble f29052c;

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return DoubleConsumer$CC.$default$andThen(this, doubleConsumer);
    }

    @Override // j$.util.M
    public final void forEachRemaining(DoubleConsumer doubleConsumer) {
        Objects.requireNonNull(doubleConsumer);
        while (hasNext()) {
            doubleConsumer.accept(nextDouble());
        }
    }

    @Override // java.util.Iterator
    public final Double next() {
        if (n0.f29194a) {
            n0.a(b0.class, "{0} calling PrimitiveIterator.OfDouble.nextLong()");
            throw null;
        }
        return Double.valueOf(nextDouble());
    }

    @Override // j$.util.PrimitiveIterator$OfDouble, java.util.Iterator, j$.util.B
    public final void forEachRemaining(Consumer consumer) {
        if (consumer instanceof DoubleConsumer) {
            forEachRemaining((DoubleConsumer) consumer);
            return;
        }
        Objects.requireNonNull(consumer);
        if (n0.f29194a) {
            n0.a(b0.class, "{0} calling PrimitiveIterator.OfDouble.forEachRemainingDouble(action::accept)");
            throw null;
        }
        Objects.requireNonNull(consumer);
        forEachRemaining((DoubleConsumer) new D(consumer, 0));
    }

    public b0(Spliterator.OfDouble ofDouble) {
        this.f29052c = ofDouble;
    }

    @Override // java.util.function.DoubleConsumer
    public final void accept(double d10) {
        this.f29050a = true;
        this.f29051b = d10;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f29050a) {
            this.f29052c.tryAdvance((DoubleConsumer) this);
        }
        return this.f29050a;
    }

    @Override // j$.util.PrimitiveIterator$OfDouble
    public final double nextDouble() {
        if (!this.f29050a && !hasNext()) {
            throw new NoSuchElementException();
        }
        this.f29050a = false;
        return this.f29051b;
    }
}
