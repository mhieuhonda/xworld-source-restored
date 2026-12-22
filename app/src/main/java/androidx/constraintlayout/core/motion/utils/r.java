package androidx.constraintlayout.core.motion.utils;

import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class r extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l f11174c;

    public r(String str) {
        this.f11084a = str;
        double[] dArr = new double[str.length() / 2];
        int iIndexOf = str.indexOf(40) + 1;
        int iIndexOf2 = str.indexOf(44, iIndexOf);
        int i10 = 0;
        while (iIndexOf2 != -1) {
            dArr[i10] = Double.parseDouble(str.substring(iIndexOf, iIndexOf2).trim());
            iIndexOf = iIndexOf2 + 1;
            iIndexOf2 = str.indexOf(44, iIndexOf);
            i10++;
        }
        dArr[i10] = Double.parseDouble(str.substring(iIndexOf, str.indexOf(41, iIndexOf)).trim());
        this.f11174c = a(Arrays.copyOf(dArr, i10 + 1));
    }

    public static l a(double[] dArr) {
        int length = (dArr.length * 3) - 2;
        int length2 = dArr.length - 1;
        double d10 = 1.0d / ((double) length2);
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, length, 1);
        double[] dArr3 = new double[length];
        for (int i10 = 0; i10 < dArr.length; i10++) {
            double d11 = dArr[i10];
            int i11 = i10 + length2;
            dArr2[i11][0] = d11;
            double d12 = ((double) i10) * d10;
            dArr3[i11] = d12;
            if (i10 > 0) {
                int i12 = (length2 * 2) + i10;
                dArr2[i12][0] = d11 + 1.0d;
                dArr3[i12] = d12 + 1.0d;
                int i13 = i10 - 1;
                dArr2[i13][0] = (d11 - 1.0d) - d10;
                dArr3[i13] = (d12 - 1.0d) - d10;
            }
        }
        l lVar = new l(dArr3, dArr2);
        System.out.println(" 0 " + lVar.getPos(androidx.camera.video.b.AUDIO_AMPLITUDE_NONE, 0));
        System.out.println(" 1 " + lVar.getPos(1.0d, 0));
        return lVar;
    }

    @Override // androidx.constraintlayout.core.motion.utils.d
    public double get(double d10) {
        return this.f11174c.getPos(d10, 0);
    }

    @Override // androidx.constraintlayout.core.motion.utils.d
    public double getDiff(double d10) {
        return this.f11174c.getSlope(d10, 0);
    }
}
