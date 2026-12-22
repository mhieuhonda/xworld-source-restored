package j$.util.stream;

import java.util.function.Function;

/* JADX INFO: renamed from: j$.util.stream.d2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1251d2 extends AbstractC1276i2 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f29451s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Function f29452t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1251d2(AbstractC1281j2 abstractC1281j2, int i10, Function function, int i11) {
        super(abstractC1281j2, i10);
        this.f29451s = i11;
        this.f29452t = function;
    }

    @Override // j$.util.stream.AbstractC1231a
    public final InterfaceC1320r2 G0(int i10, InterfaceC1320r2 interfaceC1320r2) {
        switch (this.f29451s) {
            case 0:
                return new C1298n(this, interfaceC1320r2, 3);
            default:
                return new C1293m(this, interfaceC1320r2);
        }
    }
}
