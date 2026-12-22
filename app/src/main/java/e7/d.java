package e7;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f24340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f24341b;

    public d(float[] fArr, int[] iArr) {
        this.f24340a = fArr;
        this.f24341b = iArr;
    }

    public final void a(d dVar) {
        int i10 = 0;
        while (true) {
            int[] iArr = dVar.f24341b;
            if (i10 >= iArr.length) {
                return;
            }
            this.f24340a[i10] = dVar.f24340a[i10];
            this.f24341b[i10] = iArr[i10];
            i10++;
        }
    }

    public final int b(float f10) {
        int iBinarySearch = Arrays.binarySearch(this.f24340a, f10);
        if (iBinarySearch >= 0) {
            return this.f24341b[iBinarySearch];
        }
        int i10 = -(iBinarySearch + 1);
        if (i10 == 0) {
            return this.f24341b[0];
        }
        int[] iArr = this.f24341b;
        if (i10 == iArr.length - 1) {
            return iArr[iArr.length - 1];
        }
        float[] fArr = this.f24340a;
        int i11 = i10 - 1;
        float f11 = fArr[i11];
        return com.airbnb.lottie.utils.e.evaluate((f10 - f11) / (fArr[i10] - f11), iArr[i11], iArr[i10]);
    }

    public d copyWithPositions(float[] fArr) {
        int[] iArr = new int[fArr.length];
        for (int i10 = 0; i10 < fArr.length; i10++) {
            iArr[i10] = b(fArr[i10]);
        }
        return new d(fArr, iArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            d dVar = (d) obj;
            if (Arrays.equals(this.f24340a, dVar.f24340a) && Arrays.equals(this.f24341b, dVar.f24341b)) {
                return true;
            }
        }
        return false;
    }

    public int[] getColors() {
        return this.f24341b;
    }

    public float[] getPositions() {
        return this.f24340a;
    }

    public int getSize() {
        return this.f24341b.length;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.f24340a) * 31) + Arrays.hashCode(this.f24341b);
    }

    public void lerp(d dVar, d dVar2, float f10) {
        int[] iArr;
        if (dVar.equals(dVar2)) {
            a(dVar);
            return;
        }
        if (f10 <= 0.0f) {
            a(dVar);
            return;
        }
        if (f10 >= 1.0f) {
            a(dVar2);
            return;
        }
        if (dVar.f24341b.length != dVar2.f24341b.length) {
            throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + dVar.f24341b.length + " vs " + dVar2.f24341b.length + ")");
        }
        int i10 = 0;
        while (true) {
            iArr = dVar.f24341b;
            if (i10 >= iArr.length) {
                break;
            }
            this.f24340a[i10] = com.airbnb.lottie.utils.l.lerp(dVar.f24340a[i10], dVar2.f24340a[i10], f10);
            this.f24341b[i10] = com.airbnb.lottie.utils.e.evaluate(f10, dVar.f24341b[i10], dVar2.f24341b[i10]);
            i10++;
        }
        int length = iArr.length;
        while (true) {
            float[] fArr = this.f24340a;
            if (length >= fArr.length) {
                return;
            }
            int[] iArr2 = dVar.f24341b;
            fArr[length] = fArr[iArr2.length - 1];
            int[] iArr3 = this.f24341b;
            iArr3[length] = iArr3[iArr2.length - 1];
            length++;
        }
    }
}
