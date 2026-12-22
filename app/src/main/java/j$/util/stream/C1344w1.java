package j$.util.stream;

/* JADX INFO: renamed from: j$.util.stream.w1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1344w1 extends AbstractC1349x1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f29610c;

    public C1344w1(F0 f02, Object[] objArr) {
        super(f02);
        this.f29610c = objArr;
    }

    public C1344w1(C1344w1 c1344w1, F0 f02, int i10) {
        super(c1344w1, f02, i10);
        this.f29610c = c1344w1.f29610c;
    }

    @Override // j$.util.stream.AbstractC1349x1
    public final AbstractC1349x1 b(int i10, int i11) {
        return new C1344w1(this, this.f29614a.a(i10), i11);
    }

    @Override // j$.util.stream.AbstractC1349x1
    public final void a() {
        this.f29614a.j(this.f29610c, this.f29615b);
    }
}
