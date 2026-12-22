package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.c3;

/* JADX INFO: loaded from: classes.dex */
public class CodecStuckOnFlushQuirk implements c3 {
    public static boolean a() {
        return "Nokia".equalsIgnoreCase(Build.BRAND) && "Nokia 1".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean b() {
        return a();
    }

    public boolean isProblematicMimeType(String str) {
        return "video/mp4v-es".equals(str);
    }
}
