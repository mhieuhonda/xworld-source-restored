package ki;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f30177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f30178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f30179d;

    public b(int i10) throws IllegalArgumentException {
        if (i10 <= 10) {
            a(1, new int[]{10}, new int[]{3}, new int[]{2});
        } else if (i10 <= 20) {
            a(2, new int[]{10, 10}, new int[]{5, 4}, new int[]{2, 2});
        } else {
            a(4, new int[]{10, 10, 10, 10}, new int[]{9, 9, 9, 3}, new int[]{2, 2, 2, 2});
        }
    }

    public final void a(int i10, int[] iArr, int[] iArr2, int[] iArr3) {
        String str;
        boolean z10;
        this.f30176a = i10;
        if (i10 == iArr2.length && i10 == iArr.length && i10 == iArr3.length) {
            z10 = true;
            str = "";
        } else {
            str = "Unexpected parameterset format";
            z10 = false;
        }
        for (int i11 = 0; i11 < this.f30176a; i11++) {
            int i12 = iArr3[i11];
            if (i12 < 2 || (iArr[i11] - i12) % 2 != 0) {
                str = "Wrong parameter K (K >= 2 and H-K even required)!";
                z10 = false;
            }
            if (iArr[i11] < 4 || iArr2[i11] < 2) {
                str = "Wrong parameter H or w (H > 3 and w > 1 required)!";
                z10 = false;
            }
        }
        if (!z10) {
            throw new IllegalArgumentException(str);
        }
        this.f30177b = org.bouncycastle.util.a.clone(iArr);
        this.f30178c = org.bouncycastle.util.a.clone(iArr2);
        this.f30179d = org.bouncycastle.util.a.clone(iArr3);
    }

    public int[] getHeightOfTrees() {
        return org.bouncycastle.util.a.clone(this.f30177b);
    }

    public int[] getK() {
        return org.bouncycastle.util.a.clone(this.f30179d);
    }

    public int getNumOfLayers() {
        return this.f30176a;
    }

    public int[] getWinternitzParameter() {
        return org.bouncycastle.util.a.clone(this.f30178c);
    }

    public b(int i10, int[] iArr, int[] iArr2, int[] iArr3) throws IllegalArgumentException {
        a(i10, iArr, iArr2, iArr3);
    }
}
