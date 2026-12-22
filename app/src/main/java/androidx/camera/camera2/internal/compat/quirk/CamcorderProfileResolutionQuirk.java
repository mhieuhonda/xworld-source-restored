package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Size;
import androidx.camera.camera2.internal.compat.d0;
import androidx.camera.camera2.internal.compat.w0;
import androidx.camera.core.e2;
import androidx.camera.core.impl.c3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CamcorderProfileResolutionQuirk implements c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w0 f1850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f1851b = null;

    public CamcorderProfileResolutionQuirk(d0 d0Var) {
        this.f1850a = d0Var.getStreamConfigurationMapCompat();
    }

    public static boolean a(d0 d0Var) {
        Integer num = (Integer) d0Var.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        return num != null && num.intValue() == 2;
    }

    public List<Size> getSupportedResolutions() {
        if (this.f1851b == null) {
            Size[] outputSizes = this.f1850a.getOutputSizes(34);
            this.f1851b = outputSizes != null ? Arrays.asList((Size[]) outputSizes.clone()) : Collections.EMPTY_LIST;
            e2.d("CamcorderProfileResolutionQuirk", "mSupportedResolutions = " + this.f1851b);
        }
        return new ArrayList(this.f1851b);
    }
}
