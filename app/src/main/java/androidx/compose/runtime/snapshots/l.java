package androidx.compose.runtime.snapshots;

/* JADX INFO: loaded from: classes.dex */
public final class l {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f8297b = new int[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f8298c = new int[16];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f8299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8300e;

    public l() {
        int[] iArr = new int[16];
        int i10 = 0;
        while (i10 < 16) {
            int i11 = i10 + 1;
            iArr[i10] = i11;
            i10 = i11;
        }
        this.f8299d = iArr;
    }

    public static /* synthetic */ int lowestOrDefault$default(l lVar, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return lVar.lowestOrDefault(i10);
    }

    public final int a() {
        int length = this.f8299d.length;
        if (this.f8300e >= length) {
            int i10 = length * 2;
            int[] iArr = new int[i10];
            int i11 = 0;
            while (i11 < i10) {
                int i12 = i11 + 1;
                iArr[i11] = i12;
                i11 = i12;
            }
            kotlin.collections.p.copyInto$default(this.f8299d, iArr, 0, 0, 0, 14, (Object) null);
            this.f8299d = iArr;
        }
        int i13 = this.f8300e;
        this.f8300e = this.f8299d[i13];
        return i13;
    }

    public final int add(int i10) {
        b(this.f8296a + 1);
        int i11 = this.f8296a;
        this.f8296a = i11 + 1;
        int iA = a();
        this.f8297b[i11] = i10;
        this.f8298c[i11] = iA;
        this.f8299d[iA] = i11;
        e(i11);
        return iA;
    }

    public final void b(int i10) {
        int[] iArr = this.f8297b;
        int length = iArr.length;
        if (i10 <= length) {
            return;
        }
        int i11 = length * 2;
        int[] iArr2 = new int[i11];
        int[] iArr3 = new int[i11];
        kotlin.collections.p.copyInto$default(iArr, iArr2, 0, 0, 0, 14, (Object) null);
        kotlin.collections.p.copyInto$default(this.f8298c, iArr3, 0, 0, 0, 14, (Object) null);
        this.f8297b = iArr2;
        this.f8298c = iArr3;
    }

    public final void c(int i10) {
        this.f8299d[i10] = this.f8300e;
        this.f8300e = i10;
    }

    public final void d(int i10) {
        int i11;
        int[] iArr = this.f8297b;
        int i12 = this.f8296a >> 1;
        while (i10 < i12) {
            int i13 = (i10 + 1) << 1;
            int i14 = i13 - 1;
            if (i13 >= this.f8296a || (i11 = iArr[i13]) >= iArr[i14]) {
                if (iArr[i14] >= iArr[i10]) {
                    return;
                }
                f(i14, i10);
                i10 = i14;
            } else {
                if (i11 >= iArr[i10]) {
                    return;
                }
                f(i13, i10);
                i10 = i13;
            }
        }
    }

    public final void e(int i10) {
        int[] iArr = this.f8297b;
        int i11 = iArr[i10];
        while (i10 > 0) {
            int i12 = ((i10 + 1) >> 1) - 1;
            if (iArr[i12] <= i11) {
                return;
            }
            f(i12, i10);
            i10 = i12;
        }
    }

    public final void f(int i10, int i11) {
        int[] iArr = this.f8297b;
        int[] iArr2 = this.f8298c;
        int[] iArr3 = this.f8299d;
        int i12 = iArr[i10];
        iArr[i10] = iArr[i11];
        iArr[i11] = i12;
        int i13 = iArr2[i10];
        iArr2[i10] = iArr2[i11];
        iArr2[i11] = i13;
        iArr3[iArr2[i10]] = i10;
        iArr3[iArr2[i11]] = i11;
    }

    public final int getSize() {
        return this.f8296a;
    }

    public final int lowestOrDefault(int i10) {
        return this.f8296a > 0 ? this.f8297b[0] : i10;
    }

    public final void remove(int i10) {
        int i11 = this.f8299d[i10];
        f(i11, this.f8296a - 1);
        this.f8296a--;
        e(i11);
        d(i11);
        c(i10);
    }

    public final void validate() {
        int i10 = this.f8296a;
        int i11 = 1;
        while (i11 < i10) {
            int i12 = i11 + 1;
            int[] iArr = this.f8297b;
            if (iArr[(i12 >> 1) - 1] > iArr[i11]) {
                throw new IllegalStateException(("Index " + i11 + " is out of place").toString());
            }
            i11 = i12;
        }
    }

    public final void validateHandle(int i10, int i11) {
        int i12 = this.f8299d[i10];
        if (this.f8298c[i12] != i10) {
            throw new IllegalStateException(("Index for handle " + i10 + " is corrupted").toString());
        }
        if (this.f8297b[i12] == i11) {
            return;
        }
        throw new IllegalStateException(("Value for handle " + i10 + " was " + this.f8297b[i12] + " but was supposed to be " + i11).toString());
    }
}
