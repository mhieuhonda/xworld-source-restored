package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.CustomAttribute;
import java.io.PrintStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f11124a = new int[101];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CustomAttribute[] f11125b = new CustomAttribute[101];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11126c;

    public h() {
        clear();
    }

    public void append(int i10, CustomAttribute customAttribute) {
        if (this.f11125b[i10] != null) {
            remove(i10);
        }
        this.f11125b[i10] = customAttribute;
        int[] iArr = this.f11124a;
        int i11 = this.f11126c;
        this.f11126c = i11 + 1;
        iArr[i11] = i10;
        Arrays.sort(iArr);
    }

    public void clear() {
        Arrays.fill(this.f11124a, 999);
        Arrays.fill(this.f11125b, (Object) null);
        this.f11126c = 0;
    }

    public void dump() {
        System.out.println("V: " + Arrays.toString(Arrays.copyOf(this.f11124a, this.f11126c)));
        System.out.print("K: [");
        int i10 = 0;
        while (i10 < this.f11126c) {
            PrintStream printStream = System.out;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i10 == 0 ? "" : ", ");
            sb2.append(valueAt(i10));
            printStream.print(sb2.toString());
            i10++;
        }
        System.out.println("]");
    }

    public int keyAt(int i10) {
        return this.f11124a[i10];
    }

    public void remove(int i10) {
        this.f11125b[i10] = null;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int i13 = this.f11126c;
            if (i11 >= i13) {
                this.f11126c = i13 - 1;
                return;
            }
            int[] iArr = this.f11124a;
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
        return this.f11126c;
    }

    public CustomAttribute valueAt(int i10) {
        return this.f11125b[this.f11124a[i10]];
    }
}
