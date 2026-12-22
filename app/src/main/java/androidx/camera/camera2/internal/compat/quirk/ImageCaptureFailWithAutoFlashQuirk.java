package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.compat.d0;
import androidx.camera.core.impl.c3;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class ImageCaptureFailWithAutoFlashQuirk implements c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f1861a = Arrays.asList("sm-j700f", "sm-j710f");

    public static boolean a(d0 d0Var) {
        return f1861a.contains(Build.MODEL.toLowerCase(Locale.US)) && ((Integer) d0Var.get(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }
}
