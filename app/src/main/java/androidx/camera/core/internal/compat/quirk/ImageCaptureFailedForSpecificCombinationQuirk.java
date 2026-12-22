package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.b4;
import androidx.camera.core.impl.c3;
import androidx.camera.core.o2;
import androidx.camera.core.q1;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ImageCaptureFailedForSpecificCombinationQuirk implements c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f3055a = new HashSet(Arrays.asList("pixel 4a", "pixel 4a (5g)", "pixel 5", "pixel 5a"));

    public static boolean a() {
        return "oneplus".equalsIgnoreCase(Build.BRAND) && "cph2583".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean b() {
        return "google".equalsIgnoreCase(Build.BRAND) && f3055a.contains(Build.MODEL.toLowerCase());
    }

    public static boolean d() {
        return a() || b();
    }

    public final boolean c(Collection collection) {
        if (collection.size() != 3) {
            return false;
        }
        Iterator it = collection.iterator();
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        while (it.hasNext()) {
            UseCase useCase = (UseCase) it.next();
            if (useCase instanceof o2) {
                z10 = true;
            } else if (useCase instanceof q1) {
                z12 = true;
            } else if (useCase.getCurrentConfig().containsOption(b4.OPTION_CAPTURE_TYPE)) {
                z11 = useCase.getCurrentConfig().getCaptureType() == UseCaseConfigFactory.CaptureType.VIDEO_CAPTURE;
            }
        }
        return z10 && z11 && z12;
    }

    public final boolean e(String str, Collection collection) {
        return str.equals("1") && c(collection);
    }

    public final boolean f(String str, Collection collection) {
        return str.equals("1") && c(collection);
    }

    public boolean shouldForceEnableStreamSharing(String str, Collection<UseCase> collection) {
        if (a()) {
            return e(str, collection);
        }
        if (b()) {
            return f(str, collection);
        }
        return false;
    }
}
