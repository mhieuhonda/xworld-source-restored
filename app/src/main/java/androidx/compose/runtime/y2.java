package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.zetetic.database.sqlcipher.SQLiteDatabase;

/* JADX INFO: loaded from: classes.dex */
public abstract class y2 {
    public static final int A(ArrayList arrayList, int i10, int i11) {
        int size = arrayList.size() - 1;
        int i12 = 0;
        while (i12 <= size) {
            int i13 = (i12 + size) >>> 1;
            int location$runtime_release = ((c) arrayList.get(i13)).getLocation$runtime_release();
            if (location$runtime_release < 0) {
                location$runtime_release += i11;
            }
            int iCompare = Intrinsics.compare(location$runtime_release, i10);
            if (iCompare < 0) {
                i12 = i13 + 1;
            } else {
                if (iCompare <= 0) {
                    return i13;
                }
                size = i13 - 1;
            }
        }
        return -(i12 + 1);
    }

    public static final List B(int[] iArr, Iterable iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(iArr[((Number) it.next()).intValue()]));
        }
        return arrayList;
    }

    public static final int C(int[] iArr, int i10) {
        int i11 = i10 * 5;
        return iArr[i11 + 4] + f(iArr[i11 + 1] >> 28);
    }

    public static final String D(String str, int i10) {
        String strReplace$default = kotlin.text.z.replace$default(kotlin.text.z.replace$default(kotlin.text.z.replace$default(kotlin.text.z.replace$default(kotlin.text.z.replace$default(kotlin.text.z.replace$default(kotlin.text.z.replace$default(kotlin.text.z.replace$default(kotlin.text.z.replace$default(kotlin.text.z.replace$default(str, "androidx.", "a.", false, 4, (Object) null), "compose.", "c.", false, 4, (Object) null), "runtime.", "r.", false, 4, (Object) null), "internal.", "ι.", false, 4, (Object) null), "ui.", "u.", false, 4, (Object) null), "Modifier", "μ", false, 4, (Object) null), "material.", "m.", false, 4, (Object) null), "Function", "λ", false, 4, (Object) null), "OpaqueKey", "κ", false, 4, (Object) null), "MutableState", "σ", false, 4, (Object) null);
        String strSubstring = strReplace$default.substring(0, Math.min(i10, strReplace$default.length()));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static final void E(int[] iArr, int i10, boolean z10) {
        int i11 = (i10 * 5) + 1;
        if (z10) {
            iArr[i11] = iArr[i11] | androidx.core.view.accessibility.b.TYPE_VIEW_TARGETED_BY_SCROLL;
        } else {
            iArr[i11] = iArr[i11] & (-67108865);
        }
    }

    public static final void F(int[] iArr, int i10, int i11) {
        iArr[(i10 * 5) + 4] = i11;
    }

    public static final void G(int[] iArr, int i10, int i11) {
        iArr[i10 * 5] = i11;
    }

    public static final void H(int[] iArr, int i10, int i11) {
        m.runtimeCheck(i11 >= 0);
        iArr[(i10 * 5) + 3] = i11;
    }

    public static final void I(int[] iArr, int i10, boolean z10) {
        int i11 = (i10 * 5) + 1;
        if (z10) {
            iArr[i11] = iArr[i11] | 134217728;
        } else {
            iArr[i11] = iArr[i11] & (-134217729);
        }
    }

    public static final void J(int[] iArr, int i10, int i11) {
        m.runtimeCheck(i11 >= 0 && i11 < 67108863);
        int i12 = (i10 * 5) + 1;
        iArr[i12] = i11 | (iArr[i12] & (-67108864));
    }

    public static final void K(int[] iArr, int i10, int i11) {
        iArr[(i10 * 5) + 2] = i11;
    }

    public static final void a(androidx.collection.a0 a0Var, int i10, int i11) {
        androidx.collection.b0 b0Var = (androidx.collection.b0) a0Var.get(i10);
        if (b0Var == null) {
            b0Var = new androidx.collection.b0(0, 1, null);
            a0Var.set(i10, b0Var);
        }
        b0Var.add(i11);
    }

    public static final void b(int[] iArr, int i10) {
        int i11 = (i10 * 5) + 1;
        iArr[i11] = iArr[i11] | SQLiteDatabase.CREATE_IF_NECESSARY;
    }

    public static final int c(int[] iArr, int i10) {
        int i11 = i10 * 5;
        return i11 >= iArr.length ? iArr.length : iArr[i11 + 4] + f(iArr[i11 + 1] >> 29);
    }

    public static final boolean d(int[] iArr, int i10) {
        return (iArr[(i10 * 5) + 1] & 201326592) != 0;
    }

    public static final boolean e(int[] iArr, int i10) {
        return (iArr[(i10 * 5) + 1] & androidx.core.view.accessibility.b.TYPE_VIEW_TARGETED_BY_SCROLL) != 0;
    }

    public static final int f(int i10) {
        switch (i10) {
            case 0:
                return 0;
            case 1:
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 1;
            case 5:
            case 6:
                return 2;
            default:
                return 3;
        }
    }

    public static final int g(int[] iArr, int i10) {
        return iArr[(i10 * 5) + 4];
    }

    public static final List h(int[] iArr, int i10) {
        return B(iArr, kotlin.ranges.f.step(kotlin.ranges.f.until(4, i10), 5));
    }

    public static final c i(ArrayList arrayList, int i10, int i11) {
        int iA = A(arrayList, i10, i11);
        if (iA >= 0) {
            return (c) arrayList.get(iA);
        }
        return null;
    }

    public static final int j(int[] iArr, int i10) {
        return iArr[(i10 * 5) + 1];
    }

    public static final int k(int[] iArr, int i10) {
        return iArr[(i10 * 5) + 3];
    }

    public static final List l(int[] iArr, int i10) {
        return B(iArr, kotlin.ranges.f.step(kotlin.ranges.f.until(3, i10), 5));
    }

    public static final boolean m(int[] iArr, int i10) {
        return (iArr[(i10 * 5) + 1] & SQLiteDatabase.CREATE_IF_NECESSARY) != 0;
    }

    public static final boolean n(int[] iArr, int i10) {
        return (iArr[(i10 * 5) + 1] & 134217728) != 0;
    }

    public static final boolean o(int[] iArr, int i10) {
        return (iArr[(i10 * 5) + 1] & SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING) != 0;
    }

    public static final void p(int[] iArr, int i10, int i11, boolean z10, boolean z11, boolean z12, int i12, int i13) {
        int i14 = z10 ? 1073741824 : 0;
        int i15 = z11 ? SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING : 0;
        int i16 = z12 ? SQLiteDatabase.CREATE_IF_NECESSARY : 0;
        int i17 = i10 * 5;
        iArr[i17] = i11;
        iArr[i17 + 1] = i14 | i15 | i16;
        iArr[i17 + 2] = i12;
        iArr[i17 + 3] = 0;
        iArr[i17 + 4] = i13;
    }

    public static final boolean q(int[] iArr, int i10) {
        return (iArr[(i10 * 5) + 1] & 1073741824) != 0;
    }

    public static final int r(int[] iArr, int i10) {
        return iArr[i10 * 5];
    }

    public static final List s(int[] iArr, int i10) {
        return B(iArr, kotlin.ranges.f.step(kotlin.ranges.f.until(0, i10), 5));
    }

    public static final int t(ArrayList arrayList, int i10, int i11) {
        int iA = A(arrayList, i10, i11);
        return iA >= 0 ? iA : -(iA + 1);
    }

    public static final int u(int[] iArr, int i10) {
        return iArr[(i10 * 5) + 1] & 67108863;
    }

    public static final List v(int[] iArr, int i10) {
        List listB = B(iArr, kotlin.ranges.f.step(kotlin.ranges.f.until(1, i10), 5));
        ArrayList arrayList = new ArrayList(listB.size());
        int size = listB.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(Integer.valueOf(((Number) listB.get(i11)).intValue() & 67108863));
        }
        return arrayList;
    }

    public static final int w(int[] iArr, int i10) {
        return iArr[(i10 * 5) + 4];
    }

    public static final int x(int[] iArr, int i10) {
        int i11 = i10 * 5;
        return iArr[i11 + 4] + f(iArr[i11 + 1] >> 30);
    }

    public static final int y(int[] iArr, int i10) {
        return iArr[(i10 * 5) + 2];
    }

    public static final List z(int[] iArr, int i10) {
        return B(iArr, kotlin.ranges.f.step(kotlin.ranges.f.until(2, i10), 5));
    }
}
