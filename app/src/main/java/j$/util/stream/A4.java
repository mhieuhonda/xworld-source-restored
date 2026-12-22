package j$.util.stream;

import j$.util.Spliterator;
import java.util.Comparator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public abstract class A4 implements Spliterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Spliterator f29207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f29208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f29209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f29210d;

    public abstract Spliterator b(Spliterator spliterator);

    @Override // j$.util.Spliterator
    public /* synthetic */ void forEachRemaining(Consumer consumer) {
        Spliterator.CC.$default$forEachRemaining(this, consumer);
    }

    @Override // j$.util.Spliterator
    public final long getExactSizeIfKnown() {
        return -1L;
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i10) {
        return Spliterator.CC.$default$hasCharacteristics(this, i10);
    }

    public A4(Spliterator spliterator) {
        this.f29209c = true;
        this.f29207a = spliterator;
        this.f29208b = new AtomicBoolean();
    }

    public A4(Spliterator spliterator, A4 a42) {
        this.f29209c = true;
        this.f29207a = spliterator;
        a42.getClass();
        this.f29208b = a42.f29208b;
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        return this.f29207a.estimateSize();
    }

    @Override // j$.util.Spliterator
    public final int characteristics() {
        return this.f29207a.characteristics() & (-16449);
    }

    @Override // j$.util.Spliterator
    public final Comparator getComparator() {
        return this.f29207a.getComparator();
    }

    @Override // j$.util.Spliterator
    public Spliterator trySplit() {
        Spliterator spliteratorTrySplit = this.f29207a.trySplit();
        if (spliteratorTrySplit != null) {
            return b(spliteratorTrySplit);
        }
        return null;
    }

    public final boolean a() {
        return (this.f29210d == 0 && this.f29208b.get()) ? false : true;
    }

    @Override // j$.util.Spliterator
    public /* bridge */ /* synthetic */ Spliterator.OfInt trySplit() {
        return (Spliterator.OfInt) trySplit();
    }

    @Override // j$.util.Spliterator
    public /* bridge */ /* synthetic */ Spliterator.OfLong trySplit() {
        return (Spliterator.OfLong) trySplit();
    }

    @Override // j$.util.Spliterator
    public /* bridge */ /* synthetic */ Spliterator.OfDouble trySplit() {
        return (Spliterator.OfDouble) trySplit();
    }

    @Override // j$.util.Spliterator
    public /* bridge */ /* synthetic */ Spliterator.OfPrimitive trySplit() {
        return (Spliterator.OfPrimitive) trySplit();
    }
}
