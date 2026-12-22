package androidx.compose.foundation.layout;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class o {
    public static /* synthetic */ androidx.compose.ui.m a(p pVar, androidx.compose.ui.m mVar, float f10, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: weight");
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return pVar.weight(mVar, f10, z10);
    }
}
