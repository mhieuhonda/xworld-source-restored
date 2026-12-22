package j$.util.stream;

import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: renamed from: j$.util.stream.y2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1355y2 extends AbstractC1286k2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f29626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f29627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1360z2 f29628d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1355y2(C1360z2 c1360z2, InterfaceC1320r2 interfaceC1320r2) {
        super(interfaceC1320r2);
        this.f29628d = c1360z2;
        this.f29626b = c1360z2.f29632s;
        long j10 = c1360z2.f29633t;
        this.f29627c = j10 < 0 ? LongCompanionObject.MAX_VALUE : j10;
    }

    @Override // j$.util.stream.AbstractC1286k2, j$.util.stream.InterfaceC1320r2
    public final void c(long j10) {
        this.f29524a.c(C2.a(j10, this.f29628d.f29632s, this.f29627c));
    }

    @Override // j$.util.stream.InterfaceC1306o2, j$.util.stream.InterfaceC1320r2
    public final void accept(double d10) {
        long j10 = this.f29626b;
        if (j10 == 0) {
            long j11 = this.f29627c;
            if (j11 > 0) {
                this.f29627c = j11 - 1;
                this.f29524a.accept(d10);
                return;
            }
            return;
        }
        this.f29626b = j10 - 1;
    }

    @Override // j$.util.stream.AbstractC1286k2, j$.util.stream.InterfaceC1320r2
    public final boolean f() {
        return this.f29627c == 0 || this.f29524a.f();
    }
}
