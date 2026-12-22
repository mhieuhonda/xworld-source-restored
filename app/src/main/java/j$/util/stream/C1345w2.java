package j$.util.stream;

import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: renamed from: j$.util.stream.w2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1345w2 extends AbstractC1296m2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f29611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f29612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1350x2 f29613d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1345w2(C1350x2 c1350x2, InterfaceC1320r2 interfaceC1320r2) {
        super(interfaceC1320r2);
        this.f29613d = c1350x2;
        this.f29611b = c1350x2.f29616s;
        long j10 = c1350x2.f29617t;
        this.f29612c = j10 < 0 ? LongCompanionObject.MAX_VALUE : j10;
    }

    @Override // j$.util.stream.AbstractC1296m2, j$.util.stream.InterfaceC1320r2
    public final void c(long j10) {
        this.f29536a.c(C2.a(j10, this.f29613d.f29616s, this.f29612c));
    }

    @Override // j$.util.stream.InterfaceC1316q2, java.util.function.LongConsumer
    public final void accept(long j10) {
        long j11 = this.f29611b;
        if (j11 == 0) {
            long j12 = this.f29612c;
            if (j12 > 0) {
                this.f29612c = j12 - 1;
                this.f29536a.accept(j10);
                return;
            }
            return;
        }
        this.f29611b = j11 - 1;
    }

    @Override // j$.util.stream.AbstractC1296m2, j$.util.stream.InterfaceC1320r2
    public final boolean f() {
        return this.f29612c == 0 || this.f29536a.f();
    }
}
