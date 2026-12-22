package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.utils.x;
import com.google.common.base.Ascii;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class z {
    static {
        String str = x.c.NAME;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static int a(String str) {
        byte b10;
        str.getClass();
        switch (str.hashCode()) {
            case -2033446275:
                b10 = !str.equals(x.c.S_ANIMATE_CIRCLEANGLE_TO) ? (byte) -1 : (byte) 0;
                break;
            case -1532277420:
                b10 = !str.equals(x.c.S_QUANTIZE_MOTION_PHASE) ? (byte) -1 : (byte) 1;
                break;
            case -1529145600:
                b10 = !str.equals(x.c.S_QUANTIZE_MOTIONSTEPS) ? (byte) -1 : (byte) 2;
                break;
            case -1498310144:
                b10 = !str.equals(x.c.S_PATH_ROTATE) ? (byte) -1 : (byte) 3;
                break;
            case -1030753096:
                b10 = !str.equals(x.c.S_QUANTIZE_INTERPOLATOR) ? (byte) -1 : (byte) 4;
                break;
            case -762370135:
                b10 = !str.equals(x.c.S_DRAW_PATH) ? (byte) -1 : (byte) 5;
                break;
            case -232872051:
                b10 = !str.equals(x.c.S_STAGGER) ? (byte) -1 : (byte) 6;
                break;
            case 1138491429:
                b10 = !str.equals(x.c.S_POLAR_RELATIVETO) ? (byte) -1 : (byte) 7;
                break;
            case 1539234834:
                b10 = !str.equals(x.c.S_QUANTIZE_INTERPOLATOR_TYPE) ? (byte) -1 : (byte) 8;
                break;
            case 1583722451:
                b10 = !str.equals(x.c.S_QUANTIZE_INTERPOLATOR_ID) ? (byte) -1 : (byte) 9;
                break;
            case 1639368448:
                b10 = !str.equals(x.c.S_EASING) ? (byte) -1 : (byte) 10;
                break;
            case 1900899336:
                b10 = !str.equals(x.c.S_ANIMATE_RELATIVE_TO) ? (byte) -1 : Ascii.VT;
                break;
            case 2109694967:
                b10 = !str.equals(x.c.S_PATHMOTION_ARC) ? (byte) -1 : Ascii.FF;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                return x.c.TYPE_ANIMATE_CIRCLEANGLE_TO;
            case 1:
                return x.c.TYPE_QUANTIZE_MOTION_PHASE;
            case 2:
                return x.c.TYPE_QUANTIZE_MOTIONSTEPS;
            case 3:
                return x.c.TYPE_PATH_ROTATE;
            case 4:
                return x.c.TYPE_QUANTIZE_INTERPOLATOR;
            case 5:
                return x.c.TYPE_DRAW_PATH;
            case 6:
                return 600;
            case 7:
                return x.c.TYPE_POLAR_RELATIVETO;
            case 8:
                return x.c.TYPE_QUANTIZE_INTERPOLATOR_TYPE;
            case 9:
                return x.c.TYPE_QUANTIZE_INTERPOLATOR_ID;
            case 10:
                return x.c.TYPE_EASING;
            case 11:
                return x.c.TYPE_ANIMATE_RELATIVE_TO;
            case 12:
                return x.c.TYPE_PATHMOTION_ARC;
            default:
                return -1;
        }
    }
}
