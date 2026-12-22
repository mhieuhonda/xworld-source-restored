package j$.util.stream;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class P2 extends D2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double[] f29339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f29340d;

    @Override // j$.util.stream.AbstractC1286k2, j$.util.stream.InterfaceC1320r2
    public final void c(long j10) {
        if (j10 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f29339c = new double[(int) j10];
    }

    @Override // j$.util.stream.AbstractC1286k2, j$.util.stream.InterfaceC1320r2
    public final void end() {
        int i10 = 0;
        Arrays.sort(this.f29339c, 0, this.f29340d);
        long j10 = this.f29340d;
        InterfaceC1320r2 interfaceC1320r2 = this.f29524a;
        interfaceC1320r2.c(j10);
        if (!this.f29244b) {
            while (i10 < this.f29340d) {
                interfaceC1320r2.accept(this.f29339c[i10]);
                i10++;
            }
        } else {
            while (i10 < this.f29340d && !interfaceC1320r2.f()) {
                interfaceC1320r2.accept(this.f29339c[i10]);
                i10++;
            }
        }
        interfaceC1320r2.end();
        this.f29339c = null;
    }

    @Override // j$.util.stream.InterfaceC1306o2, j$.util.stream.InterfaceC1320r2
    public final void accept(double d10) {
        double[] dArr = this.f29339c;
        int i10 = this.f29340d;
        this.f29340d = i10 + 1;
        dArr[i10] = d10;
    }
}
