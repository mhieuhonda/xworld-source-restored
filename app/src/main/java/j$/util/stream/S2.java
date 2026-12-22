package j$.util.stream;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class S2 extends G2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f29373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f29374e;

    @Override // j$.util.stream.AbstractC1301n2, j$.util.stream.InterfaceC1320r2
    public final void c(long j10) {
        if (j10 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f29373d = new Object[(int) j10];
    }

    @Override // j$.util.stream.AbstractC1301n2, j$.util.stream.InterfaceC1320r2
    public final void end() {
        int i10 = 0;
        Arrays.sort(this.f29373d, 0, this.f29374e, this.f29264b);
        long j10 = this.f29374e;
        InterfaceC1320r2 interfaceC1320r2 = this.f29543a;
        interfaceC1320r2.c(j10);
        if (!this.f29265c) {
            while (i10 < this.f29374e) {
                interfaceC1320r2.accept(this.f29373d[i10]);
                i10++;
            }
        } else {
            while (i10 < this.f29374e && !interfaceC1320r2.f()) {
                interfaceC1320r2.accept(this.f29373d[i10]);
                i10++;
            }
        }
        interfaceC1320r2.end();
        this.f29373d = null;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Object[] objArr = this.f29373d;
        int i10 = this.f29374e;
        this.f29374e = i10 + 1;
        objArr[i10] = obj;
    }
}
