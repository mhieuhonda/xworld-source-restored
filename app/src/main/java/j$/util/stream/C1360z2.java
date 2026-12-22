package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.IntFunction;

/* JADX INFO: renamed from: j$.util.stream.z2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1360z2 extends AbstractC1352y {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ long f29632s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ long f29633t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1360z2(A a10, int i10, long j10, long j11) {
        super(a10, i10);
        this.f29632s = j10;
        this.f29633t = j11;
    }

    @Override // j$.util.stream.AbstractC1231a
    public final Spliterator E0(AbstractC1231a abstractC1231a, Spliterator spliterator) {
        long jH0 = abstractC1231a.h0(spliterator);
        if (jH0 > 0 && spliterator.hasCharacteristics(16384)) {
            Spliterator.OfDouble ofDouble = (Spliterator.OfDouble) abstractC1231a.x0(spliterator);
            long j10 = this.f29632s;
            return new C1346w3(ofDouble, j10, C2.c(j10, this.f29633t));
        }
        if (EnumC1262f3.ORDERED.j(abstractC1231a.f29413m)) {
            return ((F0) new B2(this, abstractC1231a, spliterator, new T(29), this.f29632s, this.f29633t).invoke()).spliterator();
        }
        Spliterator.OfDouble ofDouble2 = (Spliterator.OfDouble) abstractC1231a.x0(spliterator);
        long j11 = this.f29632s;
        long j12 = this.f29633t;
        if (j11 <= jH0) {
            long jMin = jH0 - j11;
            if (j12 >= 0) {
                jMin = Math.min(j12, jMin);
            }
            j12 = jMin;
            j11 = 0;
        }
        return new D3(ofDouble2, j11, j12);
    }

    @Override // j$.util.stream.AbstractC1231a
    public final F0 D0(AbstractC1354y1 abstractC1354y1, Spliterator spliterator, IntFunction intFunction) {
        long jMin;
        long j10;
        long jH0 = abstractC1354y1.h0(spliterator);
        if (jH0 > 0 && spliterator.hasCharacteristics(16384)) {
            AbstractC1231a abstractC1231a = (AbstractC1231a) abstractC1354y1;
            while (abstractC1231a.f29412l > 0) {
                abstractC1231a = abstractC1231a.f29409i;
            }
            return AbstractC1354y1.Y(abstractC1354y1, C2.b(abstractC1231a.C0(), spliterator, this.f29632s, this.f29633t), true);
        }
        if (!EnumC1262f3.ORDERED.j(((AbstractC1231a) abstractC1354y1).f29413m)) {
            Spliterator.OfDouble ofDouble = (Spliterator.OfDouble) abstractC1354y1.x0(spliterator);
            long j11 = this.f29632s;
            long j12 = this.f29633t;
            if (j11 <= jH0) {
                long j13 = jH0 - j11;
                jMin = j12 >= 0 ? Math.min(j12, j13) : j13;
                j10 = 0;
            } else {
                jMin = j12;
                j10 = j11;
            }
            return AbstractC1354y1.Y(this, new D3(ofDouble, j10, jMin), true);
        }
        return (F0) new B2(this, abstractC1354y1, spliterator, intFunction, this.f29632s, this.f29633t).invoke();
    }

    @Override // j$.util.stream.AbstractC1231a
    public final InterfaceC1320r2 G0(int i10, InterfaceC1320r2 interfaceC1320r2) {
        return new C1355y2(this, interfaceC1320r2);
    }
}
