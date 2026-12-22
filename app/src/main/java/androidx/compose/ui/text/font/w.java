package androidx.compose.ui.text.font;

import androidx.compose.ui.text.font.b0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class w {
    public static final int $stable = 0;

    public static /* synthetic */ List filterByClosestWeight$ui_text_release$default(w wVar, List list, b0 b0Var, boolean z10, b0 b0Var2, b0 b0Var3, int i10, Object obj) {
        b0 b0Var4 = null;
        if ((i10 & 4) != 0) {
            b0Var2 = null;
        }
        if ((i10 & 8) != 0) {
            b0Var3 = null;
        }
        int size = list.size();
        int i11 = 0;
        b0 b0Var5 = null;
        while (true) {
            if (i11 >= size) {
                break;
            }
            b0 weight = ((l) list.get(i11)).getWeight();
            if ((b0Var2 == null || weight.compareTo(b0Var2) >= 0) && (b0Var3 == null || weight.compareTo(b0Var3) <= 0)) {
                if (weight.compareTo(b0Var) >= 0) {
                    if (weight.compareTo(b0Var) <= 0) {
                        b0Var4 = weight;
                        b0Var5 = b0Var4;
                        break;
                    }
                    if (b0Var5 == null || weight.compareTo(b0Var5) < 0) {
                        b0Var5 = weight;
                    }
                } else if (b0Var4 == null || weight.compareTo(b0Var4) > 0) {
                    b0Var4 = weight;
                }
            }
            i11++;
        }
        if (!z10 ? b0Var5 != null : b0Var4 == null) {
            b0Var4 = b0Var5;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size2 = list.size();
        for (int i12 = 0; i12 < size2; i12++) {
            Object obj2 = list.get(i12);
            if (Intrinsics.areEqual(((l) obj2).getWeight(), b0Var4)) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<l> filterByClosestWeight$ui_text_release(@NotNull List<? extends l> list, @NotNull b0 b0Var, boolean z10, b0 b0Var2, b0 b0Var3) {
        int size = list.size();
        b0 b0Var4 = null;
        b0 b0Var5 = null;
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                break;
            }
            b0 weight = list.get(i10).getWeight();
            if ((b0Var2 == null || weight.compareTo(b0Var2) >= 0) && (b0Var3 == null || weight.compareTo(b0Var3) <= 0)) {
                if (weight.compareTo(b0Var) >= 0) {
                    if (weight.compareTo(b0Var) <= 0) {
                        b0Var4 = weight;
                        b0Var5 = b0Var4;
                        break;
                    }
                    if (b0Var5 == null || weight.compareTo(b0Var5) < 0) {
                        b0Var5 = weight;
                    }
                } else if (b0Var4 == null || weight.compareTo(b0Var4) > 0) {
                    b0Var4 = weight;
                }
            }
            i10++;
        }
        if (!z10 ? b0Var5 != null : b0Var4 == null) {
            b0Var4 = b0Var5;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size2 = list.size();
        for (int i11 = 0; i11 < size2; i11++) {
            l lVar = list.get(i11);
            if (Intrinsics.areEqual(lVar.getWeight(), b0Var4)) {
                arrayList.add(lVar);
            }
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: matchFont-RetOiIg, reason: not valid java name */
    public final List<l> m3431matchFontRetOiIg(@NotNull m mVar, @NotNull b0 b0Var, int i10) {
        if (mVar instanceof t) {
            return m3432matchFontRetOiIg((t) mVar, b0Var, i10);
        }
        throw new IllegalArgumentException("Only FontFamily instances that presents a list of Fonts can be used");
    }

    @NotNull
    /* JADX INFO: renamed from: matchFont-RetOiIg, reason: not valid java name */
    public final List<l> m3432matchFontRetOiIg(@NotNull t tVar, @NotNull b0 b0Var, int i10) {
        return m3433matchFontRetOiIg(tVar.getFonts(), b0Var, i10);
    }

    @NotNull
    /* JADX INFO: renamed from: matchFont-RetOiIg, reason: not valid java name */
    public final List<l> m3433matchFontRetOiIg(@NotNull List<? extends l> list, @NotNull b0 b0Var, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            l lVar = list.get(i12);
            l lVar2 = lVar;
            if (Intrinsics.areEqual(lVar2.getWeight(), b0Var) && x.m3437equalsimpl0(lVar2.mo3393getStyle_LCdwA(), i10)) {
                arrayList.add(lVar);
            }
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(list.size());
        int size2 = list.size();
        for (int i13 = 0; i13 < size2; i13++) {
            l lVar3 = list.get(i13);
            if (x.m3437equalsimpl0(lVar3.mo3393getStyle_LCdwA(), i10)) {
                arrayList2.add(lVar3);
            }
        }
        if (!arrayList2.isEmpty()) {
            list = arrayList2;
        }
        List<? extends l> list2 = list;
        b0.a aVar = b0.Companion;
        b0 b0Var2 = null;
        if (b0Var.compareTo(aVar.getW400()) < 0) {
            int size3 = list2.size();
            b0 b0Var3 = null;
            int i14 = 0;
            while (true) {
                if (i14 >= size3) {
                    break;
                }
                b0 weight = list2.get(i14).getWeight();
                if (weight.compareTo(b0Var) < 0) {
                    if (b0Var2 == null || weight.compareTo(b0Var2) > 0) {
                        b0Var2 = weight;
                    }
                } else {
                    if (weight.compareTo(b0Var) <= 0) {
                        b0Var3 = weight;
                        b0Var2 = b0Var3;
                        break;
                    }
                    if (b0Var3 == null || weight.compareTo(b0Var3) < 0) {
                        b0Var3 = weight;
                    }
                }
                i14++;
            }
            if (b0Var2 != null) {
                b0Var3 = b0Var2;
            }
            ArrayList arrayList3 = new ArrayList(list2.size());
            int size4 = list2.size();
            while (i11 < size4) {
                l lVar4 = list2.get(i11);
                if (Intrinsics.areEqual(lVar4.getWeight(), b0Var3)) {
                    arrayList3.add(lVar4);
                }
                i11++;
            }
            return arrayList3;
        }
        if (b0Var.compareTo(aVar.getW500()) > 0) {
            int size5 = list2.size();
            b0 b0Var4 = null;
            int i15 = 0;
            while (true) {
                if (i15 >= size5) {
                    break;
                }
                b0 weight2 = list2.get(i15).getWeight();
                if (weight2.compareTo(b0Var) < 0) {
                    if (b0Var2 == null || weight2.compareTo(b0Var2) > 0) {
                        b0Var2 = weight2;
                    }
                } else {
                    if (weight2.compareTo(b0Var) <= 0) {
                        b0Var4 = weight2;
                        b0Var2 = b0Var4;
                        break;
                    }
                    if (b0Var4 == null || weight2.compareTo(b0Var4) < 0) {
                        b0Var4 = weight2;
                    }
                }
                i15++;
            }
            if (b0Var4 == null) {
                b0Var4 = b0Var2;
            }
            ArrayList arrayList4 = new ArrayList(list2.size());
            int size6 = list2.size();
            while (i11 < size6) {
                l lVar5 = list2.get(i11);
                if (Intrinsics.areEqual(lVar5.getWeight(), b0Var4)) {
                    arrayList4.add(lVar5);
                }
                i11++;
            }
            return arrayList4;
        }
        b0 w500 = aVar.getW500();
        int size7 = list2.size();
        b0 b0Var5 = null;
        b0 b0Var6 = null;
        int i16 = 0;
        while (true) {
            if (i16 >= size7) {
                break;
            }
            b0 weight3 = list2.get(i16).getWeight();
            if (w500 == null || weight3.compareTo(w500) <= 0) {
                if (weight3.compareTo(b0Var) < 0) {
                    if (b0Var5 == null || weight3.compareTo(b0Var5) > 0) {
                        b0Var5 = weight3;
                    }
                } else {
                    if (weight3.compareTo(b0Var) <= 0) {
                        b0Var5 = weight3;
                        b0Var6 = b0Var5;
                        break;
                    }
                    if (b0Var6 == null || weight3.compareTo(b0Var6) < 0) {
                        b0Var6 = weight3;
                    }
                }
            }
            i16++;
        }
        if (b0Var6 != null) {
            b0Var5 = b0Var6;
        }
        ArrayList arrayList5 = new ArrayList(list2.size());
        int size8 = list2.size();
        for (int i17 = 0; i17 < size8; i17++) {
            l lVar6 = list2.get(i17);
            if (Intrinsics.areEqual(lVar6.getWeight(), b0Var5)) {
                arrayList5.add(lVar6);
            }
        }
        if (!arrayList5.isEmpty()) {
            return arrayList5;
        }
        b0 w5002 = b0.Companion.getW500();
        int size9 = list2.size();
        b0 b0Var7 = null;
        int i18 = 0;
        while (true) {
            if (i18 >= size9) {
                break;
            }
            b0 weight4 = list2.get(i18).getWeight();
            if (w5002 == null || weight4.compareTo(w5002) >= 0) {
                if (weight4.compareTo(b0Var) < 0) {
                    if (b0Var2 == null || weight4.compareTo(b0Var2) > 0) {
                        b0Var2 = weight4;
                    }
                } else {
                    if (weight4.compareTo(b0Var) <= 0) {
                        b0Var2 = weight4;
                        b0Var7 = b0Var2;
                        break;
                    }
                    if (b0Var7 == null || weight4.compareTo(b0Var7) < 0) {
                        b0Var7 = weight4;
                    }
                }
            }
            i18++;
        }
        if (b0Var7 != null) {
            b0Var2 = b0Var7;
        }
        ArrayList arrayList6 = new ArrayList(list2.size());
        int size10 = list2.size();
        while (i11 < size10) {
            l lVar7 = list2.get(i11);
            if (Intrinsics.areEqual(lVar7.getWeight(), b0Var2)) {
                arrayList6.add(lVar7);
            }
            i11++;
        }
        return arrayList6;
    }
}
