package j$.util;

import j$.util.Spliterator;
import j$.util.function.LongConsumer$CC;
import java.util.NoSuchElementException;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final class a0 implements PrimitiveIterator$OfLong, LongConsumer, B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f29047a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f29048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Spliterator.OfLong f29049c;

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return LongConsumer$CC.$default$andThen(this, longConsumer);
    }

    @Override // j$.util.M
    public final void forEachRemaining(LongConsumer longConsumer) {
        Objects.requireNonNull(longConsumer);
        while (hasNext()) {
            longConsumer.accept(nextLong());
        }
    }

    @Override // java.util.Iterator
    public final Long next() {
        if (n0.f29194a) {
            n0.a(a0.class, "{0} calling PrimitiveIterator.OfLong.nextLong()");
            throw null;
        }
        return Long.valueOf(nextLong());
    }

    @Override // j$.util.PrimitiveIterator$OfLong, java.util.Iterator, j$.util.B
    public final void forEachRemaining(Consumer consumer) {
        if (consumer instanceof LongConsumer) {
            forEachRemaining((LongConsumer) consumer);
            return;
        }
        Objects.requireNonNull(consumer);
        if (n0.f29194a) {
            n0.a(a0.class, "{0} calling PrimitiveIterator.OfLong.forEachRemainingLong(action::accept)");
            throw null;
        }
        Objects.requireNonNull(consumer);
        forEachRemaining((LongConsumer) new J(consumer, 0));
    }

    public a0(Spliterator.OfLong ofLong) {
        this.f29049c = ofLong;
    }

    @Override // java.util.function.LongConsumer
    public final void accept(long j10) {
        this.f29047a = true;
        this.f29048b = j10;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f29047a) {
            this.f29049c.tryAdvance((LongConsumer) this);
        }
        return this.f29047a;
    }

    @Override // j$.util.PrimitiveIterator$OfLong
    public final long nextLong() {
        if (!this.f29047a && !hasNext()) {
            throw new NoSuchElementException();
        }
        this.f29047a = false;
        return this.f29048b;
    }
}
