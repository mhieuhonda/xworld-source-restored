package j$.util.stream;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class J2 extends F2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Z2 f29292c;

    @Override // j$.util.stream.AbstractC1296m2, j$.util.stream.InterfaceC1320r2
    public final void c(long j10) {
        Z2 z22;
        if (j10 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        if (j10 <= 0) {
            z22 = new Z2();
        } else {
            z22 = new Z2((int) j10);
        }
        this.f29292c = z22;
    }

    @Override // j$.util.stream.AbstractC1296m2, j$.util.stream.InterfaceC1320r2
    public final void end() {
        long[] jArr = (long[]) this.f29292c.b();
        Arrays.sort(jArr);
        long length = jArr.length;
        InterfaceC1320r2 interfaceC1320r2 = this.f29536a;
        interfaceC1320r2.c(length);
        int i10 = 0;
        if (!this.f29256b) {
            int length2 = jArr.length;
            while (i10 < length2) {
                interfaceC1320r2.accept(jArr[i10]);
                i10++;
            }
        } else {
            int length3 = jArr.length;
            while (i10 < length3) {
                long j10 = jArr[i10];
                if (interfaceC1320r2.f()) {
                    break;
                }
                interfaceC1320r2.accept(j10);
                i10++;
            }
        }
        interfaceC1320r2.end();
    }

    @Override // j$.util.stream.InterfaceC1316q2, java.util.function.LongConsumer
    public final void accept(long j10) {
        this.f29292c.accept(j10);
    }
}
