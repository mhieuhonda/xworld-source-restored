package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.IntFunction;

/* JADX INFO: renamed from: j$.util.stream.t2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1330t2 extends AbstractC1271h2 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ long f29594s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ long f29595t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1330t2(AbstractC1281j2 abstractC1281j2, int i10, long j10, long j11) {
        super(abstractC1281j2, i10);
        this.f29594s = j10;
        this.f29595t = j11;
    }

    @Override // j$.util.stream.AbstractC1231a
    public final Spliterator E0(AbstractC1231a abstractC1231a, Spliterator spliterator) {
        long jH0 = abstractC1231a.h0(spliterator);
        if (jH0 > 0 && spliterator.hasCharacteristics(16384)) {
            Spliterator spliteratorX0 = abstractC1231a.x0(spliterator);
            long j10 = this.f29594s;
            return new B3(spliteratorX0, j10, C2.c(j10, this.f29595t));
        }
        if (EnumC1262f3.ORDERED.j(abstractC1231a.f29413m)) {
            return ((F0) new B2(this, abstractC1231a, spliterator, new T(18), this.f29594s, this.f29595t).invoke()).spliterator();
        }
        Spliterator spliteratorX02 = abstractC1231a.x0(spliterator);
        long j11 = this.f29594s;
        long j12 = this.f29595t;
        if (j11 <= jH0) {
            long jMin = jH0 - j11;
            if (j12 >= 0) {
                jMin = Math.min(j12, jMin);
            }
            j12 = jMin;
            j11 = 0;
        }
        return new H3(spliteratorX02, j11, j12);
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
            return AbstractC1354y1.X(abstractC1354y1, C2.b(abstractC1231a.C0(), spliterator, this.f29594s, this.f29595t), true, intFunction);
        }
        if (!EnumC1262f3.ORDERED.j(((AbstractC1231a) abstractC1354y1).f29413m)) {
            Spliterator spliteratorX0 = abstractC1354y1.x0(spliterator);
            long j11 = this.f29594s;
            long j12 = this.f29595t;
            if (j11 <= jH0) {
                long j13 = jH0 - j11;
                jMin = j12 >= 0 ? Math.min(j12, j13) : j13;
                j10 = 0;
            } else {
                jMin = j12;
                j10 = j11;
            }
            return AbstractC1354y1.X(this, new H3(spliteratorX0, j10, jMin), true, intFunction);
        }
        return (F0) new B2(this, abstractC1354y1, spliterator, intFunction, this.f29594s, this.f29595t).invoke();
    }

    @Override // j$.util.stream.AbstractC1231a
    public final InterfaceC1320r2 G0(int i10, InterfaceC1320r2 interfaceC1320r2) {
        return new C1325s2(this, interfaceC1320r2);
    }
}
