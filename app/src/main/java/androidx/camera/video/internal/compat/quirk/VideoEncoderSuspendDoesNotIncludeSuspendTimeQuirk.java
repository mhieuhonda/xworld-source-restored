package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.c3;

/* JADX INFO: loaded from: classes.dex */
public class VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk implements c3 {
    public static boolean a() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && Build.VERSION.SDK_INT < 29;
    }
}
