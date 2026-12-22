package j$.util.stream;

/* JADX INFO: renamed from: j$.util.stream.v1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1339v1 extends AbstractC1349x1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f29605c;

    public C1339v1(E0 e02, Object obj) {
        super(e02);
        this.f29605c = obj;
    }

    public C1339v1(C1339v1 c1339v1, E0 e02, int i10) {
        super(c1339v1, e02, i10);
        this.f29605c = c1339v1.f29605c;
    }

    @Override // j$.util.stream.AbstractC1349x1
    public final AbstractC1349x1 b(int i10, int i11) {
        return new C1339v1(this, ((E0) this.f29614a).a(i10), i11);
    }

    @Override // j$.util.stream.AbstractC1349x1
    public final void a() {
        ((E0) this.f29614a).e(this.f29615b, this.f29605c);
    }
}
