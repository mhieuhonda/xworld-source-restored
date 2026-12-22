package j$.util;

import j$.util.Spliterator;
import java.util.Iterator;
import java.util.function.Consumer;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
public class k0 implements Spliterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Collection f29181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Iterator f29182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f29184d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f29185e;

    @Override // j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return Spliterator.CC.$default$getExactSizeIfKnown(this);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i10) {
        return Spliterator.CC.$default$hasCharacteristics(this, i10);
    }

    public k0(java.util.Collection collection, int i10) {
        this.f29181a = collection;
        this.f29182b = null;
        this.f29183c = (i10 & 4096) == 0 ? i10 | 16448 : i10;
    }

    public k0(Iterator it, long j10, int i10) {
        this.f29181a = null;
        this.f29182b = it;
        this.f29184d = j10;
        this.f29183c = (i10 & 4096) == 0 ? i10 | 16448 : i10;
    }

    public k0(Iterator it, int i10) {
        this.f29181a = null;
        this.f29182b = it;
        this.f29184d = LongCompanionObject.MAX_VALUE;
        this.f29183c = i10 & (-16449);
    }

    @Override // j$.util.Spliterator
    public final Spliterator trySplit() {
        long size;
        Iterator it = this.f29182b;
        if (it == null) {
            it = this.f29181a.iterator();
            this.f29182b = it;
            size = this.f29181a.size();
            this.f29184d = size;
        } else {
            size = this.f29184d;
        }
        if (size <= 1 || !it.hasNext()) {
            return null;
        }
        int i10 = this.f29185e + 1024;
        if (i10 > size) {
            i10 = (int) size;
        }
        if (i10 > 33554432) {
            i10 = 33554432;
        }
        Object[] objArr = new Object[i10];
        int i11 = 0;
        do {
            objArr[i11] = it.next();
            i11++;
            if (i11 >= i10) {
                break;
            }
        } while (it.hasNext());
        this.f29185e = i11;
        long j10 = this.f29184d;
        if (j10 != LongCompanionObject.MAX_VALUE) {
            this.f29184d = j10 - ((long) i11);
        }
        return new d0(objArr, 0, i11, this.f29183c);
    }

    @Override // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        consumer.getClass();
        Iterator it = this.f29182b;
        if (it == null) {
            it = this.f29181a.iterator();
            this.f29182b = it;
            this.f29184d = this.f29181a.size();
        }
        Iterator$EL.forEachRemaining(it, consumer);
    }

    @Override // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        consumer.getClass();
        if (this.f29182b == null) {
            this.f29182b = this.f29181a.iterator();
            this.f29184d = this.f29181a.size();
        }
        if (!this.f29182b.hasNext()) {
            return false;
        }
        consumer.accept(this.f29182b.next());
        return true;
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        if (this.f29182b == null) {
            this.f29182b = this.f29181a.iterator();
            long size = this.f29181a.size();
            this.f29184d = size;
            return size;
        }
        return this.f29184d;
    }

    @Override // j$.util.Spliterator
    public final int characteristics() {
        return this.f29183c;
    }

    @Override // j$.util.Spliterator
    public java.util.Comparator getComparator() {
        if (Spliterator.CC.$default$hasCharacteristics(this, 4)) {
            return null;
        }
        throw new IllegalStateException();
    }
}
