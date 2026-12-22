package androidx.compose.ui.layout;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class r {
    public static void a(s sVar, s sVar2, float[] fArr) {
        throw new UnsupportedOperationException("transformFrom is not implemented on this LayoutCoordinates");
    }

    public static /* synthetic */ z3.h c(s sVar, s sVar2, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: localBoundingBoxOf");
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return sVar.localBoundingBoxOf(sVar2, z10);
    }
}
