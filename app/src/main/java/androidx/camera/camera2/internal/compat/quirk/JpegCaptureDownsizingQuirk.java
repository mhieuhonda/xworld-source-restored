package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.compat.d0;
import androidx.camera.core.internal.compat.quirk.SoftwareJpegEncodingPreferredQuirk;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class JpegCaptureDownsizingQuirk implements SoftwareJpegEncodingPreferredQuirk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f1868a = new HashSet(Arrays.asList("redmi note 8 pro"));

    public static boolean a(d0 d0Var) {
        return f1868a.contains(Build.MODEL.toLowerCase(Locale.US)) && ((Integer) d0Var.get(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }
}
