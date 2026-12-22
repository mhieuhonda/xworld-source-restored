package androidx.compose.ui.layout;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class s0 {
    public static int a(t0 t0Var, p pVar, List list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            List list2 = (List) list.get(i11);
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i12 = 0; i12 < size2; i12++) {
                arrayList2.add(new e((n) list2.get(i12), IntrinsicMinMax.Max, IntrinsicWidthHeight.Height));
            }
            arrayList.add(arrayList2);
        }
        return t0Var.mo1313measure3p2s80s(new q(pVar, pVar.getLayoutDirection()), arrayList, o4.c.Constraints$default(0, i10, 0, 0, 13, null)).getHeight();
    }

    public static int b(t0 t0Var, p pVar, List list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            List list2 = (List) list.get(i11);
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i12 = 0; i12 < size2; i12++) {
                arrayList2.add(new e((n) list2.get(i12), IntrinsicMinMax.Max, IntrinsicWidthHeight.Width));
            }
            arrayList.add(arrayList2);
        }
        return t0Var.mo1313measure3p2s80s(new q(pVar, pVar.getLayoutDirection()), arrayList, o4.c.Constraints$default(0, 0, 0, i10, 7, null)).getWidth();
    }

    public static int c(t0 t0Var, p pVar, List list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            List list2 = (List) list.get(i11);
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i12 = 0; i12 < size2; i12++) {
                arrayList2.add(new e((n) list2.get(i12), IntrinsicMinMax.Min, IntrinsicWidthHeight.Height));
            }
            arrayList.add(arrayList2);
        }
        return t0Var.mo1313measure3p2s80s(new q(pVar, pVar.getLayoutDirection()), arrayList, o4.c.Constraints$default(0, i10, 0, 0, 13, null)).getHeight();
    }

    public static int d(t0 t0Var, p pVar, List list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            List list2 = (List) list.get(i11);
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i12 = 0; i12 < size2; i12++) {
                arrayList2.add(new e((n) list2.get(i12), IntrinsicMinMax.Min, IntrinsicWidthHeight.Width));
            }
            arrayList.add(arrayList2);
        }
        return t0Var.mo1313measure3p2s80s(new q(pVar, pVar.getLayoutDirection()), arrayList, o4.c.Constraints$default(0, 0, 0, i10, 7, null)).getWidth();
    }
}
