package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.c3;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class PreviewPixelHDRnetQuirk implements c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f1871a = Arrays.asList("sunfish", "bramble", "redfin", "barbet");

    public static boolean a() {
        return "Google".equals(Build.MANUFACTURER) && f1871a.contains(Build.DEVICE.toLowerCase(Locale.getDefault()));
    }
}
