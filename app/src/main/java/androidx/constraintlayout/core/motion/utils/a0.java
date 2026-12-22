package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.utils.x;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class a0 {
    static {
        String str = x.d.NAME;
    }

    public static int a(String str) {
        str.getClass();
        switch (str) {
            case "transitionEasing":
                return x.d.TYPE_TRANSITION_EASING;
            case "percentWidth":
                return 503;
            case "percentHeight":
                return x.d.TYPE_PERCENT_HEIGHT;
            case "drawPath":
                return 502;
            case "sizePercent":
                return x.d.TYPE_SIZE_PERCENT;
            case "percentX":
                return x.d.TYPE_PERCENT_X;
            case "percentY":
                return x.d.TYPE_PERCENT_Y;
            default:
                return -1;
        }
    }

    public static int b(int i10) {
        if (i10 == 100) {
            return 2;
        }
        if (i10 == 101) {
            return 8;
        }
        switch (i10) {
            case x.d.TYPE_TRANSITION_EASING /* 501 */:
            case 502:
                return 8;
            case 503:
            case x.d.TYPE_PERCENT_HEIGHT /* 504 */:
            case x.d.TYPE_SIZE_PERCENT /* 505 */:
            case x.d.TYPE_PERCENT_X /* 506 */:
            case x.d.TYPE_PERCENT_Y /* 507 */:
                return 4;
            case x.d.TYPE_CURVE_FIT /* 508 */:
                return 2;
            default:
                return -1;
        }
    }
}
