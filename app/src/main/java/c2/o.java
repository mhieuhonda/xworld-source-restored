package c2;

import androidx.camera.camera2.internal.compat.quirk.AutoFlashUnderExposedQuirk;
import androidx.camera.core.impl.g3;

/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f16395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f16396b = false;

    public o(g3 g3Var) {
        this.f16395a = g3Var.get(AutoFlashUnderExposedQuirk.class) != null;
    }

    public void onAePrecaptureFinished() {
        this.f16396b = false;
    }

    public void onAePrecaptureStarted() {
        this.f16396b = true;
    }

    public boolean shouldSetAeModeAlwaysFlash(int i10) {
        return this.f16396b && i10 == 0 && this.f16395a;
    }
}
