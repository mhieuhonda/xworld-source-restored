package androidx.compose.ui.node;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f9664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9665b;

    public t(int i10) {
        this.f9664a = new int[i10];
    }

    public final boolean a(int i10, int i11) {
        int[] iArr = this.f9664a;
        int i12 = iArr[i10];
        int i13 = iArr[i11];
        return i12 < i13 || (i12 == i13 && iArr[i10 + 1] <= iArr[i11 + 1]);
    }

    public final int b(int i10, int i11, int i12) {
        int i13 = i10 - i12;
        while (i10 < i11) {
            if (a(i10, i11)) {
                i13 += i12;
                d(i13, i10);
            }
            i10 += i12;
        }
        int i14 = i13 + i12;
        d(i14, i11);
        return i14;
    }

    public final void c(int i10, int i11, int i12) {
        if (i10 < i11) {
            int iB = b(i10, i11, i12);
            c(i10, iB - i12, i12);
            c(iB + i12, i11, i12);
        }
    }

    public final void d(int i10, int i11) {
        int[] iArr = this.f9664a;
        u0.f(iArr, i10, i11);
        u0.f(iArr, i10 + 1, i11 + 1);
        u0.f(iArr, i10 + 2, i11 + 2);
    }

    public final int get(int i10) {
        return this.f9664a[i10];
    }

    public final int getSize() {
        return this.f9665b;
    }

    public final boolean isNotEmpty() {
        return this.f9665b != 0;
    }

    public final int pop() {
        int[] iArr = this.f9664a;
        int i10 = this.f9665b - 1;
        this.f9665b = i10;
        return iArr[i10];
    }

    public final void pushDiagonal(int i10, int i11, int i12) {
        int i13 = this.f9665b;
        int i14 = i13 + 3;
        int[] iArr = this.f9664a;
        if (i14 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.f9664a = iArrCopyOf;
        }
        int[] iArr2 = this.f9664a;
        iArr2[i13] = i10 + i12;
        iArr2[i13 + 1] = i11 + i12;
        iArr2[i13 + 2] = i12;
        this.f9665b = i14;
    }

    public final void pushRange(int i10, int i11, int i12, int i13) {
        int i14 = this.f9665b;
        int i15 = i14 + 4;
        int[] iArr = this.f9664a;
        if (i15 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.f9664a = iArrCopyOf;
        }
        int[] iArr2 = this.f9664a;
        iArr2[i14] = i10;
        iArr2[i14 + 1] = i11;
        iArr2[i14 + 2] = i12;
        iArr2[i14 + 3] = i13;
        this.f9665b = i15;
    }

    public final void sortDiagonals() {
        int i10 = this.f9665b;
        if (i10 % 3 != 0) {
            throw new IllegalStateException("Array size not a multiple of 3");
        }
        if (i10 > 3) {
            c(0, i10 - 3, 3);
        }
    }
}
