package androidx.compose.foundation.text2.input.internal;

import androidx.compose.ui.text.d0;
import androidx.compose.ui.text.e0;

/* JADX INFO: loaded from: classes.dex */
public final class p {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f6546a = q.m1054constructorimpl(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6547b;

    public final long a(int i10, boolean z10) {
        int i11;
        int iMin;
        int[] iArr = this.f6546a;
        int i12 = this.f6547b;
        if (i12 >= 0) {
            if (z10) {
                int i13 = 0;
                iMin = i10;
                while (i13 < i12) {
                    int i14 = i13 * 3;
                    int i15 = iArr[i14];
                    int i16 = iArr[i14 + 1];
                    int i17 = iArr[i14 + 2];
                    long jB = b(iMin, i15, i16, i17, z10);
                    long jB2 = b(i10, i15, i16, i17, z10);
                    int iMin2 = Math.min(d0.m3328getStartimpl(jB), d0.m3328getStartimpl(jB2));
                    int iMax = Math.max(d0.m3323getEndimpl(jB), d0.m3323getEndimpl(jB2));
                    i13++;
                    iMin = iMin2;
                    i10 = iMax;
                }
            } else {
                int i18 = i12 - 1;
                iMin = i10;
                while (-1 < i18) {
                    int i19 = i18 * 3;
                    int i20 = iArr[i19];
                    int i21 = iArr[i19 + 1];
                    int i22 = iArr[i19 + 2];
                    boolean z11 = z10;
                    long jB3 = b(iMin, i20, i21, i22, z11);
                    long jB4 = b(i10, i20, i21, i22, z11);
                    iMin = Math.min(d0.m3328getStartimpl(jB3), d0.m3328getStartimpl(jB4));
                    i10 = Math.max(d0.m3323getEndimpl(jB3), d0.m3323getEndimpl(jB4));
                    i18--;
                    z10 = z11;
                }
            }
            i11 = i10;
            i10 = iMin;
        } else {
            i11 = i10;
        }
        return e0.TextRange(i10, i11);
    }

    public final long b(int i10, int i11, int i12, int i13, boolean z10) {
        int i14 = z10 ? i12 : i13;
        if (z10) {
            i12 = i13;
        }
        return i10 < i11 ? e0.TextRange(i10) : i10 == i11 ? i14 == 0 ? e0.TextRange(i11, i12 + i11) : e0.TextRange(i11) : i10 < i11 + i14 ? i12 == 0 ? e0.TextRange(i11) : e0.TextRange(i11, i12 + i11) : e0.TextRange((i10 - i14) + i12);
    }

    /* JADX INFO: renamed from: mapFromDest--jx7JFs, reason: not valid java name */
    public final long m1051mapFromDestjx7JFs(int i10) {
        return a(i10, false);
    }

    /* JADX INFO: renamed from: mapFromSource--jx7JFs, reason: not valid java name */
    public final long m1052mapFromSourcejx7JFs(int i10) {
        return a(i10, true);
    }

    public final void recordEditOperation(int i10, int i11, int i12) {
        if (i12 < 0) {
            throw new IllegalArgumentException(("Expected newLen to be ≥ 0, was " + i12).toString());
        }
        int iMin = Math.min(i10, i11);
        int iMax = Math.max(iMin, i11) - iMin;
        if (iMax >= 2 || iMax != i12) {
            int i13 = this.f6547b + 1;
            if (i13 > q.m1060getSizeimpl(this.f6546a)) {
                this.f6546a = q.m1055copyOfS4kM8k(this.f6546a, Math.max(i13 * 2, q.m1060getSizeimpl(this.f6546a) * 2));
            }
            q.m1062setimpl(this.f6546a, this.f6547b, iMin, iMax, i12);
            this.f6547b = i13;
        }
    }
}
