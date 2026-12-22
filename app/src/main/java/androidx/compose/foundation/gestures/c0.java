package androidx.compose.foundation.gestures;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class c0 {
    public static /* synthetic */ void a(d0 d0Var, float f10, long j10, float f11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: transformBy-d-4ec7I");
        }
        if ((i10 & 1) != 0) {
            f10 = 1.0f;
        }
        if ((i10 & 2) != 0) {
            j10 = z3.f.Companion.m6863getZeroF1C5BW0();
        }
        if ((i10 & 4) != 0) {
            f11 = 0.0f;
        }
        d0Var.mo403transformByd4ec7I(f10, j10, f11);
    }
}
