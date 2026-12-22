package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.c3;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Nexus4AndroidLTargetAspectRatioQuirk implements c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f1870a = Arrays.asList("NEXUS 4");

    public static boolean a() {
        "GOOGLE".equalsIgnoreCase(Build.BRAND);
        return false;
    }

    public int getCorrectedAspectRatio() {
        return 2;
    }
}
