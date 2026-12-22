package androidx.camera.core.impl;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class d2 {
    public static androidx.camera.core.p0 c(e2 e2Var) {
        return (androidx.camera.core.p0) androidx.core.util.i.checkNotNull((androidx.camera.core.p0) e2Var.retrieveOption(e2.OPTION_INPUT_DYNAMIC_RANGE, androidx.camera.core.p0.UNSPECIFIED));
    }

    public static int d(e2 e2Var) {
        return ((Integer) e2Var.retrieveOption(e2.OPTION_INPUT_FORMAT)).intValue();
    }

    public static int g(e2 e2Var) {
        return ((Integer) e2Var.retrieveOption(e2.OPTION_SECONDARY_INPUT_FORMAT, 0)).intValue();
    }

    public static boolean h(e2 e2Var) {
        return e2Var.containsOption(e2.OPTION_INPUT_DYNAMIC_RANGE);
    }
}
