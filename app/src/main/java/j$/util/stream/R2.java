package j$.util.stream;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class R2 extends F2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long[] f29362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f29363d;

    @Override // j$.util.stream.AbstractC1296m2, j$.util.stream.InterfaceC1320r2
    public final void c(long j10) {
        if (j10 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f29362c = new long[(int) j10];
    }

    @Override // j$.util.stream.AbstractC1296m2, j$.util.stream.InterfaceC1320r2
    public final void end() {
        int i10 = 0;
        Arrays.sort(this.f29362c, 0, this.f29363d);
        long j10 = this.f29363d;
        InterfaceC1320r2 interfaceC1320r2 = this.f29536a;
        interfaceC1320r2.c(j10);
        if (!this.f29256b) {
            while (i10 < this.f29363d) {
                interfaceC1320r2.accept(this.f29362c[i10]);
                i10++;
            }
        } else {
            while (i10 < this.f29363d && !interfaceC1320r2.f()) {
                interfaceC1320r2.accept(this.f29362c[i10]);
                i10++;
            }
        }
        interfaceC1320r2.end();
        this.f29362c = null;
    }

    @Override // j$.util.stream.InterfaceC1316q2, java.util.function.LongConsumer
    public final void accept(long j10) {
        long[] jArr = this.f29362c;
        int i10 = this.f29363d;
        this.f29363d = i10 + 1;
        jArr[i10] = j10;
    }
}
