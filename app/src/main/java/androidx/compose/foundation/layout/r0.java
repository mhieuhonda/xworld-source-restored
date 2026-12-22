package androidx.compose.foundation.layout;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class r0 {
    public static /* synthetic */ androidx.compose.ui.m a(s0 s0Var, androidx.compose.ui.m mVar, float f10, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: weight");
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return s0Var.weight(mVar, f10, z10);
    }
}
