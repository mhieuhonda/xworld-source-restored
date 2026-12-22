package j$.util.stream;

import j$.util.Spliterator;
import java.util.Comparator;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;

/* JADX INFO: renamed from: j$.util.stream.h3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1272h3 implements Spliterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f29493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC1231a f29494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Supplier f29495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Spliterator f29496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InterfaceC1320r2 f29497e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public BooleanSupplier f29498f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f29499g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AbstractC1243c f29500h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f29501i;

    public abstract void d();

    public abstract AbstractC1272h3 e(Spliterator spliterator);

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i10) {
        return Spliterator.CC.$default$hasCharacteristics(this, i10);
    }

    public AbstractC1272h3(AbstractC1231a abstractC1231a, Supplier supplier, boolean z10) {
        this.f29494b = abstractC1231a;
        this.f29495c = supplier;
        this.f29496d = null;
        this.f29493a = z10;
    }

    public AbstractC1272h3(AbstractC1231a abstractC1231a, Spliterator spliterator, boolean z10) {
        this.f29494b = abstractC1231a;
        this.f29495c = null;
        this.f29496d = spliterator;
        this.f29493a = z10;
    }

    public final void c() {
        if (this.f29496d == null) {
            this.f29496d = (Spliterator) this.f29495c.get();
            this.f29495c = null;
        }
    }

    public final boolean a() {
        AbstractC1243c abstractC1243c = this.f29500h;
        if (abstractC1243c == null) {
            if (this.f29501i) {
                return false;
            }
            c();
            d();
            this.f29499g = 0L;
            this.f29497e.c(this.f29496d.getExactSizeIfKnown());
            return b();
        }
        long j10 = this.f29499g + 1;
        this.f29499g = j10;
        boolean z10 = j10 < abstractC1243c.count();
        if (z10) {
            return z10;
        }
        this.f29499g = 0L;
        this.f29500h.clear();
        return b();
    }

    @Override // j$.util.Spliterator
    public Spliterator trySplit() {
        if (!this.f29493a || this.f29500h != null || this.f29501i) {
            return null;
        }
        c();
        Spliterator spliteratorTrySplit = this.f29496d.trySplit();
        if (spliteratorTrySplit == null) {
            return null;
        }
        return e(spliteratorTrySplit);
    }

    public final boolean b() {
        while (this.f29500h.count() == 0) {
            if (this.f29497e.f() || !this.f29498f.getAsBoolean()) {
                if (this.f29501i) {
                    return false;
                }
                this.f29497e.end();
                this.f29501i = true;
            }
        }
        return true;
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        c();
        return this.f29496d.estimateSize();
    }

    @Override // j$.util.Spliterator
    public final long getExactSizeIfKnown() {
        c();
        if (EnumC1262f3.SIZED.j(this.f29494b.f29413m)) {
            return this.f29496d.getExactSizeIfKnown();
        }
        return -1L;
    }

    @Override // j$.util.Spliterator
    public final int characteristics() {
        c();
        int i10 = this.f29494b.f29413m;
        int i11 = i10 & ((~i10) >> 1) & EnumC1262f3.f29472j & EnumC1262f3.f29468f;
        return (i11 & 64) != 0 ? (i11 & (-16449)) | (this.f29496d.characteristics() & 16448) : i11;
    }

    @Override // j$.util.Spliterator
    public final Comparator getComparator() {
        if (Spliterator.CC.$default$hasCharacteristics(this, 4)) {
            return null;
        }
        throw new IllegalStateException();
    }

    public final String toString() {
        return String.format("%s[%s]", getClass().getName(), this.f29496d);
    }
}
