package j$.util.stream;

import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: renamed from: j$.util.stream.u2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1335u2 extends AbstractC1291l2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f29597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f29598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1340v2 f29599d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1335u2(C1340v2 c1340v2, InterfaceC1320r2 interfaceC1320r2) {
        super(interfaceC1320r2);
        this.f29599d = c1340v2;
        this.f29597b = c1340v2.f29606s;
        long j10 = c1340v2.f29607t;
        this.f29598c = j10 < 0 ? LongCompanionObject.MAX_VALUE : j10;
    }

    @Override // j$.util.stream.AbstractC1291l2, j$.util.stream.InterfaceC1320r2
    public final void c(long j10) {
        this.f29528a.c(C2.a(j10, this.f29599d.f29606s, this.f29598c));
    }

    @Override // j$.util.stream.InterfaceC1311p2, j$.util.stream.InterfaceC1320r2
    public final void accept(int i10) {
        long j10 = this.f29597b;
        if (j10 == 0) {
            long j11 = this.f29598c;
            if (j11 > 0) {
                this.f29598c = j11 - 1;
                this.f29528a.accept(i10);
                return;
            }
            return;
        }
        this.f29597b = j10 - 1;
    }

    @Override // j$.util.stream.AbstractC1291l2, j$.util.stream.InterfaceC1320r2
    public final boolean f() {
        return this.f29598c == 0 || this.f29528a.f();
    }
}
