package androidx.compose.ui.text.font;

import androidx.compose.runtime.r3;
import androidx.compose.ui.text.font.m;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class n {
    public static /* synthetic */ r3 a(m.b bVar, m mVar, b0 b0Var, int i10, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resolve-DPcqOEQ");
        }
        if ((i12 & 1) != 0) {
            mVar = null;
        }
        if ((i12 & 2) != 0) {
            b0Var = b0.Companion.getNormal();
        }
        if ((i12 & 4) != 0) {
            i10 = x.Companion.m3444getNormal_LCdwA();
        }
        if ((i12 & 8) != 0) {
            i11 = y.Companion.m3454getAllGVVA2EU();
        }
        return bVar.mo3391resolveDPcqOEQ(mVar, b0Var, i10, i11);
    }
}
