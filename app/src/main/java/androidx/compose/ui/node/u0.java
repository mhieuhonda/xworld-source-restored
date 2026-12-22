package androidx.compose.ui.node;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class u0 {
    public static final void a(t tVar, k kVar) {
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < tVar.getSize()) {
            int i13 = i10 + 2;
            int i14 = tVar.get(i10) - tVar.get(i13);
            int i15 = tVar.get(i10 + 1) - tVar.get(i13);
            int i16 = tVar.get(i13);
            i10 += 3;
            while (i11 < i14) {
                kVar.remove(i12, i11);
                i11++;
            }
            while (i12 < i15) {
                kVar.insert(i12);
                i12++;
            }
            while (true) {
                int i17 = i16 - 1;
                if (i16 > 0) {
                    kVar.same(i11, i12);
                    i11++;
                    i12++;
                    i16 = i17;
                }
            }
        }
    }

    public static final boolean b(int i10, int i11, int i12, int i13, k kVar, int[] iArr, int[] iArr2, int i14, int[] iArr3) {
        int iM3098getimpl;
        int i15;
        int i16;
        int i17 = (i11 - i10) - (i13 - i12);
        boolean z10 = i17 % 2 == 0;
        int i18 = -i14;
        for (int i19 = i18; i19 <= i14; i19 += 2) {
            if (i19 == i18 || (i19 != i14 && c.m3098getimpl(iArr2, i19 + 1) < c.m3098getimpl(iArr2, i19 - 1))) {
                iM3098getimpl = c.m3098getimpl(iArr2, i19 + 1);
                i15 = iM3098getimpl;
            } else {
                iM3098getimpl = c.m3098getimpl(iArr2, i19 - 1);
                i15 = iM3098getimpl - 1;
            }
            int i20 = i13 - ((i11 - i15) - i19);
            int i21 = (i14 == 0 || i15 != iM3098getimpl) ? i20 : i20 + 1;
            while (i15 > i10 && i20 > i12) {
                if (!kVar.areItemsTheSame(i15 - 1, i20 - 1)) {
                    break;
                }
                i15--;
                i20--;
            }
            c.m3100setimpl(iArr2, i19, i15);
            if (z10 && (i16 = i17 - i19) >= i18 && i16 <= i14) {
                if (c.m3098getimpl(iArr, i16) >= i15) {
                    fillSnake(i15, i20, iM3098getimpl, i21, true, iArr3);
                    return true;
                }
            }
        }
        return false;
    }

    public static final t c(int i10, int i11, k kVar) {
        int i12 = ((i10 + i11) + 1) / 2;
        t tVar = new t(i12 * 3);
        t tVar2 = new t(i12 * 4);
        tVar2.pushRange(0, i10, 0, i11);
        int i13 = (i12 * 2) + 1;
        int[] iArrM3095constructorimpl = c.m3095constructorimpl(new int[i13]);
        int[] iArrM3095constructorimpl2 = c.m3095constructorimpl(new int[i13]);
        int[] iArrM3149constructorimpl = r1.m3149constructorimpl(new int[5]);
        while (tVar2.isNotEmpty()) {
            int iPop = tVar2.pop();
            int iPop2 = tVar2.pop();
            int iPop3 = tVar2.pop();
            int iPop4 = tVar2.pop();
            k kVar2 = kVar;
            if (e(iPop4, iPop3, iPop2, iPop, kVar2, iArrM3095constructorimpl, iArrM3095constructorimpl2, iArrM3149constructorimpl)) {
                if (r1.m3152getDiagonalSizeimpl(iArrM3149constructorimpl) > 0) {
                    r1.m3147addDiagonalToStackimpl(iArrM3149constructorimpl, tVar);
                }
                tVar2.pushRange(iPop4, r1.m3156getStartXimpl(iArrM3149constructorimpl), iPop2, r1.m3157getStartYimpl(iArrM3149constructorimpl));
                tVar2.pushRange(r1.m3153getEndXimpl(iArrM3149constructorimpl), iPop3, r1.m3154getEndYimpl(iArrM3149constructorimpl), iPop);
            }
            kVar = kVar2;
        }
        tVar.sortDiagonals();
        tVar.pushDiagonal(i10, i11, 0);
        return tVar;
    }

    public static final boolean d(int i10, int i11, int i12, int i13, k kVar, int[] iArr, int[] iArr2, int i14, int[] iArr3) {
        int iM3098getimpl;
        int i15;
        int i16 = (i11 - i10) - (i13 - i12);
        boolean z10 = Math.abs(i16) % 2 == 1;
        int i17 = -i14;
        for (int i18 = i17; i18 <= i14; i18 += 2) {
            if (i18 == i17 || (i18 != i14 && c.m3098getimpl(iArr, i18 + 1) > c.m3098getimpl(iArr, i18 - 1))) {
                iM3098getimpl = c.m3098getimpl(iArr, i18 + 1);
                i15 = iM3098getimpl;
            } else {
                iM3098getimpl = c.m3098getimpl(iArr, i18 - 1);
                i15 = iM3098getimpl + 1;
            }
            int i19 = (i12 + (i15 - i10)) - i18;
            int i20 = (i14 == 0 || i15 != iM3098getimpl) ? i19 : i19 - 1;
            while (i15 < i11 && i19 < i13) {
                if (!kVar.areItemsTheSame(i15, i19)) {
                    break;
                }
                i15++;
                i19++;
            }
            c.m3100setimpl(iArr, i18, i15);
            if (z10) {
                int i21 = i16 - i18;
                if (i21 >= i17 + 1 && i21 <= i14 - 1) {
                    if (c.m3098getimpl(iArr2, i21) <= i15) {
                        fillSnake(iM3098getimpl, i20, i15, i19, false, iArr3);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean e(int i10, int i11, int i12, int i13, k kVar, int[] iArr, int[] iArr2, int[] iArr3) {
        int i14 = i11 - i10;
        int i15 = i13 - i12;
        if (i14 >= 1 && i15 >= 1) {
            int i16 = ((i14 + i15) + 1) / 2;
            int[] iArr4 = iArr;
            c.m3100setimpl(iArr4, 1, i10);
            int[] iArr5 = iArr2;
            c.m3100setimpl(iArr5, 1, i11);
            int i17 = 0;
            while (i17 < i16) {
                if (d(i10, i11, i12, i13, kVar, iArr4, iArr5, i17, iArr3) || b(i10, i11, i12, i13, kVar, iArr, iArr2, i17, iArr3)) {
                    return true;
                }
                i17++;
                iArr4 = iArr;
                iArr5 = iArr2;
            }
        }
        return false;
    }

    public static final void executeDiff(int i10, int i11, @NotNull k kVar) {
        a(c(i10, i11, kVar), kVar);
    }

    public static final void f(int[] iArr, int i10, int i11) {
        int i12 = iArr[i10];
        iArr[i10] = iArr[i11];
        iArr[i11] = i12;
    }

    public static final void fillSnake(int i10, int i11, int i12, int i13, boolean z10, @NotNull int[] iArr) {
        iArr[0] = i10;
        iArr[1] = i11;
        iArr[2] = i12;
        iArr[3] = i13;
        iArr[4] = z10 ? 1 : 0;
    }
}
