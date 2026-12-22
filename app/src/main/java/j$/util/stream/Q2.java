package j$.util.stream;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class Q2 extends E2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f29353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f29354d;

    @Override // j$.util.stream.AbstractC1291l2, j$.util.stream.InterfaceC1320r2
    public final void c(long j10) {
        if (j10 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f29353c = new int[(int) j10];
    }

    @Override // j$.util.stream.AbstractC1291l2, j$.util.stream.InterfaceC1320r2
    public final void end() {
        int i10 = 0;
        Arrays.sort(this.f29353c, 0, this.f29354d);
        long j10 = this.f29354d;
        InterfaceC1320r2 interfaceC1320r2 = this.f29528a;
        interfaceC1320r2.c(j10);
        if (!this.f29251b) {
            while (i10 < this.f29354d) {
                interfaceC1320r2.accept(this.f29353c[i10]);
                i10++;
            }
        } else {
            while (i10 < this.f29354d && !interfaceC1320r2.f()) {
                interfaceC1320r2.accept(this.f29353c[i10]);
                i10++;
            }
        }
        interfaceC1320r2.end();
        this.f29353c = null;
    }

    @Override // j$.util.stream.InterfaceC1311p2, j$.util.stream.InterfaceC1320r2
    public final void accept(int i10) {
        int[] iArr = this.f29353c;
        int i11 = this.f29354d;
        this.f29354d = i11 + 1;
        iArr[i11] = i10;
    }
}
