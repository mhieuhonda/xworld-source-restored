package androidx.camera.core.impl;

import android.util.Size;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class f2 {
    static {
        int i10 = g2.INVALID_ROTATION;
    }

    public static void A(g2 g2Var) {
        boolean zHasTargetAspectRatio = g2Var.hasTargetAspectRatio();
        boolean z10 = g2Var.getTargetResolution(null) != null;
        if (zHasTargetAspectRatio && z10) {
            throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        }
        if (g2Var.getResolutionSelector(null) != null) {
            if (zHasTargetAspectRatio || z10) {
                throw new IllegalArgumentException("Cannot use setTargetResolution or setTargetAspectRatio with setResolutionSelector on the same config.");
            }
        }
    }

    public static int c(g2 g2Var, int i10) {
        return ((Integer) g2Var.retrieveOption(g2.OPTION_APP_TARGET_ROTATION, Integer.valueOf(i10))).intValue();
    }

    public static List d(g2 g2Var) {
        List list = (List) g2Var.retrieveOption(g2.OPTION_CUSTOM_ORDERED_RESOLUTIONS);
        Objects.requireNonNull(list);
        return new ArrayList(list);
    }

    public static List e(g2 g2Var, List list) {
        List list2 = (List) g2Var.retrieveOption(g2.OPTION_CUSTOM_ORDERED_RESOLUTIONS, list);
        if (list2 != null) {
            return new ArrayList(list2);
        }
        return null;
    }

    public static Size f(g2 g2Var) {
        return (Size) g2Var.retrieveOption(g2.OPTION_DEFAULT_RESOLUTION);
    }

    public static Size g(g2 g2Var, Size size) {
        return (Size) g2Var.retrieveOption(g2.OPTION_DEFAULT_RESOLUTION, size);
    }

    public static Size h(g2 g2Var) {
        return (Size) g2Var.retrieveOption(g2.OPTION_MAX_RESOLUTION);
    }

    public static Size i(g2 g2Var, Size size) {
        return (Size) g2Var.retrieveOption(g2.OPTION_MAX_RESOLUTION, size);
    }

    public static int j(g2 g2Var, int i10) {
        return ((Integer) g2Var.retrieveOption(g2.OPTION_MIRROR_MODE, Integer.valueOf(i10))).intValue();
    }

    public static u2.c m(g2 g2Var) {
        return (u2.c) g2Var.retrieveOption(g2.OPTION_RESOLUTION_SELECTOR);
    }

    public static u2.c n(g2 g2Var, u2.c cVar) {
        return (u2.c) g2Var.retrieveOption(g2.OPTION_RESOLUTION_SELECTOR, cVar);
    }

    public static List o(g2 g2Var) {
        return (List) g2Var.retrieveOption(g2.OPTION_SUPPORTED_RESOLUTIONS);
    }

    public static List p(g2 g2Var, List list) {
        return (List) g2Var.retrieveOption(g2.OPTION_SUPPORTED_RESOLUTIONS, list);
    }

    public static int q(g2 g2Var) {
        return ((Integer) g2Var.retrieveOption(g2.OPTION_TARGET_ASPECT_RATIO)).intValue();
    }

    public static Size r(g2 g2Var) {
        return (Size) g2Var.retrieveOption(g2.OPTION_TARGET_RESOLUTION);
    }

    public static Size s(g2 g2Var, Size size) {
        return (Size) g2Var.retrieveOption(g2.OPTION_TARGET_RESOLUTION, size);
    }

    public static int t(g2 g2Var) {
        return ((Integer) g2Var.retrieveOption(g2.OPTION_TARGET_ROTATION)).intValue();
    }

    public static int u(g2 g2Var, int i10) {
        return ((Integer) g2Var.retrieveOption(g2.OPTION_TARGET_ROTATION, Integer.valueOf(i10))).intValue();
    }

    public static boolean v(g2 g2Var) {
        return g2Var.containsOption(g2.OPTION_TARGET_ASPECT_RATIO);
    }
}
