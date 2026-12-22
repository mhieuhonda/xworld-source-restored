package j$.util.stream;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class I2 extends E2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public X2 f29282c;

    @Override // j$.util.stream.AbstractC1291l2, j$.util.stream.InterfaceC1320r2
    public final void c(long j10) {
        X2 x22;
        if (j10 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        if (j10 <= 0) {
            x22 = new X2();
        } else {
            x22 = new X2((int) j10);
        }
        this.f29282c = x22;
    }

    @Override // j$.util.stream.AbstractC1291l2, j$.util.stream.InterfaceC1320r2
    public final void end() {
        int[] iArr = (int[]) this.f29282c.b();
        Arrays.sort(iArr);
        long length = iArr.length;
        InterfaceC1320r2 interfaceC1320r2 = this.f29528a;
        interfaceC1320r2.c(length);
        int i10 = 0;
        if (!this.f29251b) {
            int length2 = iArr.length;
            while (i10 < length2) {
                interfaceC1320r2.accept(iArr[i10]);
                i10++;
            }
        } else {
            int length3 = iArr.length;
            while (i10 < length3) {
                int i11 = iArr[i10];
                if (interfaceC1320r2.f()) {
                    break;
                }
                interfaceC1320r2.accept(i11);
                i10++;
            }
        }
        interfaceC1320r2.end();
    }

    @Override // j$.util.stream.InterfaceC1311p2, j$.util.stream.InterfaceC1320r2
    public final void accept(int i10) {
        this.f29282c.accept(i10);
    }
}
