package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.c3;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class LowMemoryQuirk implements c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f3059a = new HashSet(Arrays.asList("SM-A520W", "MOTOG3"));

    public static boolean a() {
        return f3059a.contains(Build.MODEL.toUpperCase(Locale.US));
    }
}
