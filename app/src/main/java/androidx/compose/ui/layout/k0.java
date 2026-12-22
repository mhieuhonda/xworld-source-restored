package androidx.compose.ui.layout;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class k0 {
    public static int a(l0 l0Var, p pVar, List list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new e((n) list.get(i11), IntrinsicMinMax.Max, IntrinsicWidthHeight.Height));
        }
        return l0Var.mo183measure3p2s80s(new q(pVar, pVar.getLayoutDirection()), arrayList, o4.c.Constraints$default(0, i10, 0, 0, 13, null)).getHeight();
    }

    public static int b(l0 l0Var, p pVar, List list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new e((n) list.get(i11), IntrinsicMinMax.Max, IntrinsicWidthHeight.Width));
        }
        return l0Var.mo183measure3p2s80s(new q(pVar, pVar.getLayoutDirection()), arrayList, o4.c.Constraints$default(0, 0, 0, i10, 7, null)).getWidth();
    }

    public static int c(l0 l0Var, p pVar, List list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new e((n) list.get(i11), IntrinsicMinMax.Min, IntrinsicWidthHeight.Height));
        }
        return l0Var.mo183measure3p2s80s(new q(pVar, pVar.getLayoutDirection()), arrayList, o4.c.Constraints$default(0, i10, 0, 0, 13, null)).getHeight();
    }

    public static int d(l0 l0Var, p pVar, List list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new e((n) list.get(i11), IntrinsicMinMax.Min, IntrinsicWidthHeight.Width));
        }
        return l0Var.mo183measure3p2s80s(new q(pVar, pVar.getLayoutDirection()), arrayList, o4.c.Constraints$default(0, 0, 0, i10, 7, null)).getWidth();
    }
}
