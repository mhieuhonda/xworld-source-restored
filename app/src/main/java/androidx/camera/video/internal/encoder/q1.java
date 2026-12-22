package androidx.camera.video.internal.encoder;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class q1 {
    public static boolean a(r1 r1Var, int i10, int i11) {
        if (r1Var.isSizeSupported(i10, i11)) {
            return true;
        }
        return r1Var.canSwapWidthHeight() && r1Var.isSizeSupported(i11, i10);
    }
}
