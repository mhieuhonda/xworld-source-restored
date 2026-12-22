package j$.util.stream;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class H2 extends D2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public V2 f29273c;

    @Override // j$.util.stream.AbstractC1286k2, j$.util.stream.InterfaceC1320r2
    public final void c(long j10) {
        V2 v22;
        if (j10 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        if (j10 <= 0) {
            v22 = new V2();
        } else {
            v22 = new V2((int) j10);
        }
        this.f29273c = v22;
    }

    @Override // j$.util.stream.AbstractC1286k2, j$.util.stream.InterfaceC1320r2
    public final void end() {
        double[] dArr = (double[]) this.f29273c.b();
        Arrays.sort(dArr);
        long length = dArr.length;
        InterfaceC1320r2 interfaceC1320r2 = this.f29524a;
        interfaceC1320r2.c(length);
        int i10 = 0;
        if (!this.f29244b) {
            int length2 = dArr.length;
            while (i10 < length2) {
                interfaceC1320r2.accept(dArr[i10]);
                i10++;
            }
        } else {
            int length3 = dArr.length;
            while (i10 < length3) {
                double d10 = dArr[i10];
                if (interfaceC1320r2.f()) {
                    break;
                }
                interfaceC1320r2.accept(d10);
                i10++;
            }
        }
        interfaceC1320r2.end();
    }

    @Override // j$.util.stream.InterfaceC1306o2, j$.util.stream.InterfaceC1320r2
    public final void accept(double d10) {
        this.f29273c.accept(d10);
    }
}
