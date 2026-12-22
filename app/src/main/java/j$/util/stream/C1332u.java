package j$.util.stream;

/* JADX INFO: renamed from: j$.util.stream.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1332u extends AbstractC1274i0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f29596s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1332u(AbstractC1231a abstractC1231a, int i10, int i11) {
        super(abstractC1231a, i10);
        this.f29596s = i11;
    }

    @Override // j$.util.stream.AbstractC1231a
    public final InterfaceC1320r2 G0(int i10, InterfaceC1320r2 interfaceC1320r2) {
        switch (this.f29596s) {
            case 0:
                return new C1313q(this, interfaceC1320r2, 3);
            case 1:
                return new W(0, interfaceC1320r2);
            case 2:
                return new U(this, interfaceC1320r2, 3);
            case 3:
                return interfaceC1320r2;
            default:
                return new C1244c0(this, interfaceC1320r2, 4);
        }
    }
}
