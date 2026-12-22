package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.c3;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class EncoderNotUsePersistentInputSurfaceQuirk implements c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f3725a = Arrays.asList("SM-N9208", "SM-G920V");

    public static boolean a() {
        return f3725a.contains(Build.MODEL.toUpperCase());
    }
}
