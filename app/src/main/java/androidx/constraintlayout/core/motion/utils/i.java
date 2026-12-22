package androidx.constraintlayout.core.motion.utils;

import java.io.PrintStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f11127a = new int[101];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r4.a[] f11128b = new r4.a[101];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11129c;

    public i() {
        clear();
    }

    public void append(int i10, r4.a aVar) {
        if (this.f11128b[i10] != null) {
            remove(i10);
        }
        this.f11128b[i10] = aVar;
        int[] iArr = this.f11127a;
        int i11 = this.f11129c;
        this.f11129c = i11 + 1;
        iArr[i11] = i10;
        Arrays.sort(iArr);
    }

    public void clear() {
        Arrays.fill(this.f11127a, 999);
        Arrays.fill(this.f11128b, (Object) null);
        this.f11129c = 0;
    }

    public void dump() {
        System.out.println("V: " + Arrays.toString(Arrays.copyOf(this.f11127a, this.f11129c)));
        System.out.print("K: [");
        int i10 = 0;
        while (i10 < this.f11129c) {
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
        return this.f11127a[i10];
    }

    public void remove(int i10) {
        this.f11128b[i10] = null;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int i13 = this.f11129c;
            if (i11 >= i13) {
                this.f11129c = i13 - 1;
                return;
            }
            int[] iArr = this.f11127a;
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
        return this.f11129c;
    }

    public r4.a valueAt(int i10) {
        return this.f11128b[this.f11127a[i10]];
    }
}
