package j$.util.stream;

import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: renamed from: j$.util.stream.s2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1325s2 extends AbstractC1301n2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f29586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f29587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1330t2 f29588d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1325s2(C1330t2 c1330t2, InterfaceC1320r2 interfaceC1320r2) {
        super(interfaceC1320r2);
        this.f29588d = c1330t2;
        this.f29586b = c1330t2.f29594s;
        long j10 = c1330t2.f29595t;
        this.f29587c = j10 < 0 ? LongCompanionObject.MAX_VALUE : j10;
    }

    @Override // j$.util.stream.AbstractC1301n2, j$.util.stream.InterfaceC1320r2
    public final void c(long j10) {
        this.f29543a.c(C2.a(j10, this.f29588d.f29594s, this.f29587c));
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        long j10 = this.f29586b;
        if (j10 == 0) {
            long j11 = this.f29587c;
            if (j11 > 0) {
                this.f29587c = j11 - 1;
                this.f29543a.accept(obj);
                return;
            }
            return;
        }
        this.f29586b = j10 - 1;
    }

    @Override // j$.util.stream.AbstractC1301n2, j$.util.stream.InterfaceC1320r2
    public final boolean f() {
        return this.f29587c == 0 || this.f29543a.f();
    }
}
