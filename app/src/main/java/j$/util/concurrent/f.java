package j$.util.concurrent;

import j$.util.Spliterator;
import java.util.Comparator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends o implements Spliterator {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ConcurrentHashMap f29082i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f29083j;

    @Override // j$.util.Spliterator
    public final int characteristics() {
        return 4353;
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ Comparator getComparator() {
        return Spliterator.CC.$default$getComparator(this);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return Spliterator.CC.$default$getExactSizeIfKnown(this);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i10) {
        return Spliterator.CC.$default$hasCharacteristics(this, i10);
    }

    public f(k[] kVarArr, int i10, int i11, int i12, long j10, ConcurrentHashMap concurrentHashMap) {
        super(kVarArr, i10, i11, i12);
        this.f29082i = concurrentHashMap;
        this.f29083j = j10;
    }

    @Override // j$.util.Spliterator
    public final Spliterator trySplit() {
        int i10 = this.f29104f;
        int i11 = this.f29105g;
        int i12 = (i10 + i11) >>> 1;
        if (i12 <= i10) {
            return null;
        }
        k[] kVarArr = this.f29099a;
        this.f29105g = i12;
        long j10 = this.f29083j >>> 1;
        this.f29083j = j10;
        return new f(kVarArr, this.f29106h, i12, i11, j10, this.f29082i);
    }

    @Override // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        consumer.getClass();
        while (true) {
            k kVarA = a();
            if (kVarA == null) {
                return;
            } else {
                consumer.n(new j(kVarA.f29092b, kVarA.f29093c, this.f29082i));
            }
        }
    }

    @Override // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        consumer.getClass();
        k kVarA = a();
        if (kVarA == null) {
            return false;
        }
        consumer.n(new j(kVarA.f29092b, kVarA.f29093c, this.f29082i));
        return true;
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        return this.f29083j;
    }
}
