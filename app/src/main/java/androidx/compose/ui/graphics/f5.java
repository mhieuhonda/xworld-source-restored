package androidx.compose.ui.graphics;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class f5 {
    public static /* synthetic */ boolean a(g5 g5Var, float f10, float f11, c5 c5Var, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSegment");
        }
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        return g5Var.getSegment(f10, f11, c5Var, z10);
    }
}
