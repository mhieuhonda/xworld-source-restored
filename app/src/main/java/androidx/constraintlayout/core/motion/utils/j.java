package androidx.constraintlayout.core.motion.utils;

import java.io.PrintStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f11130a = new int[101];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[][] f11131b = new float[101][];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11132c;

    public j() {
        clear();
    }

    public void append(int i10, float[] fArr) {
        if (this.f11131b[i10] != null) {
            remove(i10);
        }
        this.f11131b[i10] = fArr;
        int[] iArr = this.f11130a;
        int i11 = this.f11132c;
        this.f11132c = i11 + 1;
        iArr[i11] = i10;
        Arrays.sort(iArr);
    }

    public void clear() {
        Arrays.fill(this.f11130a, 999);
        Arrays.fill(this.f11131b, (Object) null);
        this.f11132c = 0;
    }

    public void dump() {
        System.out.println("V: " + Arrays.toString(Arrays.copyOf(this.f11130a, this.f11132c)));
        System.out.print("K: [");
        int i10 = 0;
        while (i10 < this.f11132c) {
            PrintStream printStream = System.out;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i10 == 0 ? "" : ", ");
            sb2.append(Arrays.toString(valueAt(i10)));
            printStream.print(sb2.toString());
            i10++;
        }
        System.out.println("]");
    }

    public int keyAt(int i10) {
        return this.f11130a[i10];
    }

    public void remove(int i10) {
        this.f11131b[i10] = null;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int i13 = this.f11132c;
            if (i11 >= i13) {
                this.f11132c = i13 - 1;
                return;
            }
            int[] iArr = this.f11130a;
            if (i10 == iArr[i11]) {
                iArr[i11] = 999;
                i12++;
            }
            if (i11 != i12) {
                iArr[i11] = iArr[i12];
            }
            i12++;
            i11++;
        }
    }

    public int size() {
        return this.f11132c;
    }

    public float[] valueAt(int i10) {
        return this.f11131b[this.f11130a[i10]];
    }
}
