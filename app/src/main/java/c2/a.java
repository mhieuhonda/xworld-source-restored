package c2;

import androidx.camera.camera2.internal.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailWithAutoFlashQuirk;
import androidx.camera.core.impl.g3;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f16378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f16379b;

    public a(g3 g3Var) {
        this.f16378a = g3Var.contains(ImageCaptureFailWithAutoFlashQuirk.class);
        this.f16379b = b2.f.get(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class) != null;
    }

    public int getCorrectedAeMode(int i10) {
        if ((this.f16378a || this.f16379b) && i10 == 2) {
            return 1;
        }
        return i10;
    }
}
