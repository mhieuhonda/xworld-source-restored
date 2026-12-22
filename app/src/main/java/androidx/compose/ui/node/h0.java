package androidx.compose.ui.node;

import androidx.compose.ui.m;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h0 {
    public static final m.c a(g gVar) {
        int iM3169constructorimpl = y0.m3169constructorimpl(4);
        int iM3169constructorimpl2 = y0.m3169constructorimpl(2);
        m.c child$ui_release = gVar.getNode().getChild$ui_release();
        if (child$ui_release == null || (child$ui_release.getAggregateChildKindSet$ui_release() & iM3169constructorimpl) == 0) {
            return null;
        }
        while (child$ui_release != null && (child$ui_release.getKindSet$ui_release() & iM3169constructorimpl2) == 0) {
            if ((child$ui_release.getKindSet$ui_release() & iM3169constructorimpl) != 0) {
                return child$ui_release;
            }
            child$ui_release = child$ui_release.getChild$ui_release();
        }
        return null;
    }
}
