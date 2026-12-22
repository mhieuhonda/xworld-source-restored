package j$.util.stream;

import j$.util.C1229q;
import j$.util.Objects;
import j$.util.Spliterator;
import java.util.function.IntFunction;
import java.util.function.Supplier;

/* JADX INFO: renamed from: j$.util.stream.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1231a extends AbstractC1354y1 implements BaseStream {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AbstractC1231a f29408h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AbstractC1231a f29409i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f29410j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AbstractC1231a f29411k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f29412l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f29413m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Spliterator f29414n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f29415o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f29416p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Runnable f29417q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f29418r;

    public abstract F0 A0(AbstractC1231a abstractC1231a, Spliterator spliterator, boolean z10, IntFunction intFunction);

    public abstract boolean B0(Spliterator spliterator, InterfaceC1320r2 interfaceC1320r2);

    public abstract EnumC1267g3 C0();

    public abstract boolean F0();

    public abstract InterfaceC1320r2 G0(int i10, InterfaceC1320r2 interfaceC1320r2);

    public abstract Spliterator J0(AbstractC1231a abstractC1231a, Supplier supplier, boolean z10);

    public AbstractC1231a(Spliterator spliterator, int i10, boolean z10) {
        this.f29409i = null;
        this.f29414n = spliterator;
        this.f29408h = this;
        int i11 = EnumC1262f3.f29469g & i10;
        this.f29410j = i11;
        this.f29413m = (~(i11 << 1)) & EnumC1262f3.f29474l;
        this.f29412l = 0;
        this.f29418r = z10;
    }

    public AbstractC1231a(AbstractC1231a abstractC1231a, int i10) {
        if (abstractC1231a.f29415o) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        abstractC1231a.f29415o = true;
        abstractC1231a.f29411k = this;
        this.f29409i = abstractC1231a;
        this.f29410j = EnumC1262f3.f29470h & i10;
        this.f29413m = EnumC1262f3.e(i10, abstractC1231a.f29413m);
        AbstractC1231a abstractC1231a2 = abstractC1231a.f29408h;
        this.f29408h = abstractC1231a2;
        if (F0()) {
            abstractC1231a2.f29416p = true;
        }
        this.f29412l = abstractC1231a.f29412l + 1;
    }

    public final Object y0(U3 u32) {
        if (this.f29415o) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        this.f29415o = true;
        if (this.f29408h.f29418r) {
            return u32.h(this, H0(u32.u()));
        }
        return u32.e(this, H0(u32.u()));
    }

    public final F0 z0(IntFunction intFunction) {
        if (this.f29415o) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        this.f29415o = true;
        if (this.f29408h.f29418r && this.f29409i != null && F0()) {
            this.f29412l = 0;
            AbstractC1231a abstractC1231a = this.f29409i;
            return D0(abstractC1231a, abstractC1231a.H0(0), intFunction);
        }
        return g0(H0(0), true, intFunction);
    }

    public final Spliterator I0() {
        AbstractC1231a abstractC1231a = this.f29408h;
        if (this != abstractC1231a) {
            throw new IllegalStateException();
        }
        if (this.f29415o) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        this.f29415o = true;
        Spliterator spliterator = abstractC1231a.f29414n;
        if (spliterator != null) {
            abstractC1231a.f29414n = null;
            return spliterator;
        }
        throw new IllegalStateException("source already consumed or closed");
    }

    public final BaseStream sequential() {
        this.f29408h.f29418r = false;
        return this;
    }

    public final BaseStream parallel() {
        this.f29408h.f29418r = true;
        return this;
    }

    @Override // j$.util.stream.BaseStream, java.lang.AutoCloseable
    public final void close() {
        this.f29415o = true;
        this.f29414n = null;
        AbstractC1231a abstractC1231a = this.f29408h;
        Runnable runnable = abstractC1231a.f29417q;
        if (runnable != null) {
            abstractC1231a.f29417q = null;
            runnable.run();
        }
    }

    @Override // j$.util.stream.BaseStream
    public final BaseStream onClose(Runnable runnable) {
        if (this.f29415o) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        Objects.requireNonNull(runnable);
        AbstractC1231a abstractC1231a = this.f29408h;
        Runnable runnable2 = abstractC1231a.f29417q;
        if (runnable2 != null) {
            runnable = new M3(0, runnable2, runnable);
        }
        abstractC1231a.f29417q = runnable;
        return this;
    }

    public Spliterator spliterator() {
        if (this.f29415o) {
            throw new IllegalStateException("stream has already been operated upon or closed");
        }
        this.f29415o = true;
        AbstractC1231a abstractC1231a = this.f29408h;
        if (this == abstractC1231a) {
            Spliterator spliterator = abstractC1231a.f29414n;
            if (spliterator != null) {
                abstractC1231a.f29414n = null;
                return spliterator;
            }
            throw new IllegalStateException("source already consumed or closed");
        }
        return J0(this, new C1229q(3, this), abstractC1231a.f29418r);
    }

    @Override // j$.util.stream.AbstractC1354y1
    public final F0 g0(Spliterator spliterator, boolean z10, IntFunction intFunction) {
        if (this.f29408h.f29418r) {
            return A0(this, spliterator, z10, intFunction);
        }
        InterfaceC1348x0 interfaceC1348x0S0 = s0(h0(spliterator), intFunction);
        v0(spliterator, interfaceC1348x0S0);
        return interfaceC1348x0S0.build();
    }

    @Override // j$.util.stream.BaseStream
    public final boolean isParallel() {
        return this.f29408h.f29418r;
    }

    public final Spliterator H0(int i10) {
        int i11;
        int i12;
        AbstractC1231a abstractC1231a = this.f29408h;
        Spliterator spliteratorE0 = abstractC1231a.f29414n;
        if (spliteratorE0 != null) {
            abstractC1231a.f29414n = null;
            if (abstractC1231a.f29418r && abstractC1231a.f29416p) {
                AbstractC1231a abstractC1231a2 = abstractC1231a.f29411k;
                int i13 = 1;
                while (abstractC1231a != this) {
                    int i14 = abstractC1231a2.f29410j;
                    if (abstractC1231a2.F0()) {
                        if (EnumC1262f3.SHORT_CIRCUIT.j(i14)) {
                            i14 &= ~EnumC1262f3.f29483u;
                        }
                        spliteratorE0 = abstractC1231a2.E0(abstractC1231a, spliteratorE0);
                        if (spliteratorE0.hasCharacteristics(64)) {
                            i11 = (~EnumC1262f3.f29482t) & i14;
                            i12 = EnumC1262f3.f29481s;
                        } else {
                            i11 = (~EnumC1262f3.f29481s) & i14;
                            i12 = EnumC1262f3.f29482t;
                        }
                        i14 = i11 | i12;
                        i13 = 0;
                    }
                    int i15 = i13 + 1;
                    abstractC1231a2.f29412l = i13;
                    abstractC1231a2.f29413m = EnumC1262f3.e(i14, abstractC1231a.f29413m);
                    AbstractC1231a abstractC1231a3 = abstractC1231a2;
                    abstractC1231a2 = abstractC1231a2.f29411k;
                    abstractC1231a = abstractC1231a3;
                    i13 = i15;
                }
            }
            if (i10 != 0) {
                this.f29413m = EnumC1262f3.e(i10, this.f29413m);
            }
            return spliteratorE0;
        }
        throw new IllegalStateException("source already consumed or closed");
    }

    @Override // j$.util.stream.AbstractC1354y1
    public final long h0(Spliterator spliterator) {
        if (EnumC1262f3.SIZED.j(this.f29413m)) {
            return spliterator.getExactSizeIfKnown();
        }
        return -1L;
    }

    @Override // j$.util.stream.AbstractC1354y1
    public final InterfaceC1320r2 v0(Spliterator spliterator, InterfaceC1320r2 interfaceC1320r2) {
        c0(spliterator, w0((InterfaceC1320r2) Objects.requireNonNull(interfaceC1320r2)));
        return interfaceC1320r2;
    }

    @Override // j$.util.stream.AbstractC1354y1
    public final void c0(Spliterator spliterator, InterfaceC1320r2 interfaceC1320r2) {
        Objects.requireNonNull(interfaceC1320r2);
        if (!EnumC1262f3.SHORT_CIRCUIT.j(this.f29413m)) {
            interfaceC1320r2.c(spliterator.getExactSizeIfKnown());
            spliterator.forEachRemaining(interfaceC1320r2);
            interfaceC1320r2.end();
            return;
        }
        d0(spliterator, interfaceC1320r2);
    }

    @Override // j$.util.stream.AbstractC1354y1
    public final boolean d0(Spliterator spliterator, InterfaceC1320r2 interfaceC1320r2) {
        AbstractC1231a abstractC1231a = this;
        while (abstractC1231a.f29412l > 0) {
            abstractC1231a = abstractC1231a.f29409i;
        }
        interfaceC1320r2.c(spliterator.getExactSizeIfKnown());
        boolean zB0 = abstractC1231a.B0(spliterator, interfaceC1320r2);
        interfaceC1320r2.end();
        return zB0;
    }

    @Override // j$.util.stream.AbstractC1354y1
    public final InterfaceC1320r2 w0(InterfaceC1320r2 interfaceC1320r2) {
        Objects.requireNonNull(interfaceC1320r2);
        for (AbstractC1231a abstractC1231a = this; abstractC1231a.f29412l > 0; abstractC1231a = abstractC1231a.f29409i) {
            interfaceC1320r2 = abstractC1231a.G0(abstractC1231a.f29409i.f29413m, interfaceC1320r2);
        }
        return interfaceC1320r2;
    }

    @Override // j$.util.stream.AbstractC1354y1
    public final Spliterator x0(Spliterator spliterator) {
        return this.f29412l == 0 ? spliterator : J0(this, new C1229q(4, spliterator), this.f29408h.f29418r);
    }

    public F0 D0(AbstractC1354y1 abstractC1354y1, Spliterator spliterator, IntFunction intFunction) {
        throw new UnsupportedOperationException("Parallel evaluation is not supported");
    }

    public Spliterator E0(AbstractC1231a abstractC1231a, Spliterator spliterator) {
        return D0(abstractC1231a, spliterator, new j$.time.d(15)).spliterator();
    }
}
