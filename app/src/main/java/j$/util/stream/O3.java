package j$.util.stream;

import j$.util.Spliterator;
import java.util.Comparator;
import java.util.function.Consumer;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
public final class O3 implements Spliterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Spliterator f29331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Spliterator f29332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f29333c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f29334d;

    @Override // j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return Spliterator.CC.$default$getExactSizeIfKnown(this);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i10) {
        return Spliterator.CC.$default$hasCharacteristics(this, i10);
    }

    public O3(Spliterator spliterator, Spliterator spliterator2) {
        this.f29331a = spliterator;
        this.f29332b = spliterator2;
        this.f29334d = spliterator2.estimateSize() + spliterator.estimateSize() < 0;
    }

    @Override // j$.util.Spliterator
    public final Spliterator trySplit() {
        Spliterator spliteratorTrySplit = this.f29333c ? this.f29331a : this.f29332b.trySplit();
        this.f29333c = false;
        return spliteratorTrySplit;
    }

    @Override // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        boolean z10 = this.f29333c;
        Spliterator spliterator = this.f29332b;
        if (z10) {
            boolean zTryAdvance = this.f29331a.tryAdvance(consumer);
            if (zTryAdvance) {
                return zTryAdvance;
            }
            this.f29333c = false;
            return spliterator.tryAdvance(consumer);
        }
        return spliterator.tryAdvance(consumer);
    }

    @Override // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        if (this.f29333c) {
            this.f29331a.forEachRemaining(consumer);
        }
        this.f29332b.forEachRemaining(consumer);
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        boolean z10 = this.f29333c;
        Spliterator spliterator = this.f29332b;
        if (z10) {
            long jEstimateSize = spliterator.estimateSize() + this.f29331a.estimateSize();
            return jEstimateSize >= 0 ? jEstimateSize : LongCompanionObject.MAX_VALUE;
        }
        return spliterator.estimateSize();
    }

    @Override // j$.util.Spliterator
    public final int characteristics() {
        boolean z10 = this.f29333c;
        Spliterator spliterator = this.f29332b;
        if (z10) {
            return this.f29331a.characteristics() & spliterator.characteristics() & (~((this.f29334d ? 16448 : 0) | 5));
        }
        return spliterator.characteristics();
    }

    @Override // j$.util.Spliterator
    public final Comparator getComparator() {
        if (this.f29333c) {
            throw new IllegalStateException();
        }
        return this.f29332b.getComparator();
    }
}
