package j$.util.stream;

import java.util.function.Supplier;

/* JADX INFO: renamed from: j$.util.stream.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1294m0 implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EnumC1323s0 f29534b;

    public /* synthetic */ C1294m0(EnumC1323s0 enumC1323s0, int i10) {
        this.f29533a = i10;
        this.f29534b = enumC1323s0;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f29533a) {
            case 0:
                return new C1309p0(this.f29534b);
            case 1:
                return new C1304o0(this.f29534b);
            default:
                return new C1314q0(this.f29534b);
        }
    }
}
