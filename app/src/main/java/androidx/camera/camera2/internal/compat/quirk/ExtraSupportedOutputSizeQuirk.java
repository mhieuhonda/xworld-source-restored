package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.util.Size;
import androidx.camera.core.impl.c3;

/* JADX INFO: loaded from: classes.dex */
public class ExtraSupportedOutputSizeQuirk implements c3 {
    public static boolean b() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto e5 play".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean c() {
        return b();
    }

    public final Size[] a() {
        return new Size[]{new Size(1440, 1080), new Size(960, 720)};
    }

    public Size[] getExtraSupportedResolutions(int i10) {
        return (i10 == 34 && b()) ? a() : new Size[0];
    }

    public <T> Size[] getExtraSupportedResolutions(Class<T> cls) {
        if (StreamConfigurationMap.isOutputSupportedFor(cls) && b()) {
            return a();
        }
        return new Size[0];
    }
}
