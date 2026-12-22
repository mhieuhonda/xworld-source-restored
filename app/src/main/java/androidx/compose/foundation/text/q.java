package androidx.compose.foundation.text;

import androidx.compose.ui.text.c;
import androidx.compose.ui.text.f0;
import androidx.compose.ui.text.font.m;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {
    public static final int ceilToIntPx(float f10) {
        return vb.d.roundToInt((float) Math.ceil(f10));
    }

    @NotNull
    /* JADX INFO: renamed from: updateTextDelegate-rm0N8CA, reason: not valid java name */
    public static final p m938updateTextDelegaterm0N8CA(@NotNull p pVar, @NotNull androidx.compose.ui.text.c cVar, @NotNull f0 f0Var, @NotNull o4.e eVar, @NotNull m.b bVar, boolean z10, int i10, int i11, int i12, @NotNull List<c.b> list) {
        m.b bVar2;
        boolean z11;
        int i13;
        int i14;
        int i15;
        List<c.b> list2;
        if (Intrinsics.areEqual(pVar.getText(), cVar) && Intrinsics.areEqual(pVar.getStyle(), f0Var)) {
            z11 = z10;
            if (pVar.getSoftWrap() == z11) {
                i13 = i10;
                if (!androidx.compose.ui.text.style.s.m3754equalsimpl0(pVar.m936getOverflowgIe3tQ8(), i13)) {
                    bVar2 = bVar;
                    i14 = i11;
                    i15 = i12;
                    list2 = list;
                    return new p(cVar, f0Var, i14, i15, z11, i13, eVar, bVar2, list2, null);
                }
                i14 = i11;
                if (pVar.getMaxLines() != i14) {
                    bVar2 = bVar;
                    i15 = i12;
                    list2 = list;
                    return new p(cVar, f0Var, i14, i15, z11, i13, eVar, bVar2, list2, null);
                }
                i15 = i12;
                if (pVar.getMinLines() != i15 || !Intrinsics.areEqual(pVar.getDensity(), eVar)) {
                    bVar2 = bVar;
                    list2 = list;
                    return new p(cVar, f0Var, i14, i15, z11, i13, eVar, bVar2, list2, null);
                }
                list2 = list;
                if (Intrinsics.areEqual(pVar.getPlaceholders(), list2)) {
                    bVar2 = bVar;
                    if (pVar.getFontFamilyResolver() == bVar2) {
                        return pVar;
                    }
                } else {
                    bVar2 = bVar;
                }
                return new p(cVar, f0Var, i14, i15, z11, i13, eVar, bVar2, list2, null);
            }
            bVar2 = bVar;
        } else {
            bVar2 = bVar;
            z11 = z10;
        }
        i13 = i10;
        i14 = i11;
        i15 = i12;
        list2 = list;
        return new p(cVar, f0Var, i14, i15, z11, i13, eVar, bVar2, list2, null);
    }

    /* JADX INFO: renamed from: updateTextDelegate-rm0N8CA$default, reason: not valid java name */
    public static /* synthetic */ p m939updateTextDelegaterm0N8CA$default(p pVar, androidx.compose.ui.text.c cVar, f0 f0Var, o4.e eVar, m.b bVar, boolean z10, int i10, int i11, int i12, List list, int i13, Object obj) {
        if ((i13 & 32) != 0) {
            z10 = true;
        }
        if ((i13 & 64) != 0) {
            i10 = androidx.compose.ui.text.style.s.Companion.m3761getClipgIe3tQ8();
        }
        if ((i13 & 128) != 0) {
            i11 = Integer.MAX_VALUE;
        }
        if ((i13 & 256) != 0) {
            i12 = 1;
        }
        return m938updateTextDelegaterm0N8CA(pVar, cVar, f0Var, eVar, bVar, z10, i10, i11, i12, list);
    }
}
