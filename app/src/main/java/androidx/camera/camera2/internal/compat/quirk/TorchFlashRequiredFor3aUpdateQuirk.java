package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.a0;
import androidx.camera.camera2.internal.compat.d0;
import androidx.camera.core.impl.c3;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class TorchFlashRequiredFor3aUpdateQuirk implements c3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f1874b = Arrays.asList("PIXEL 6A", "PIXEL 6 PRO", "PIXEL 7", "PIXEL 7A", "PIXEL 7 PRO", "PIXEL 8", "PIXEL 8 PRO");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f1875a;

    public TorchFlashRequiredFor3aUpdateQuirk(d0 d0Var) {
        this.f1875a = d0Var;
    }

    public static boolean a(d0 d0Var) {
        return b() && d(d0Var);
    }

    private static boolean b() {
        Iterator it = f1874b.iterator();
        while (it.hasNext()) {
            if (Build.MODEL.toUpperCase(Locale.US).equals((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean c(d0 d0Var) {
        return Build.VERSION.SDK_INT >= 28 && a0.getSupportedAeMode(d0Var, 5) == 5;
    }

    public static boolean d(d0 d0Var) {
        return ((Integer) d0Var.get(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }

    public static boolean e(d0 d0Var) {
        return a(d0Var);
    }

    public boolean isFlashModeTorchRequired() {
        return !c(this.f1875a);
    }
}
