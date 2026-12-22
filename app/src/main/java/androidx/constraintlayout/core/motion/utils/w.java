package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.utils.x;
import com.google.common.base.Ascii;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class w {
    static {
        String str = x.a.NAME;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static int a(String str) {
        byte b10;
        str.getClass();
        switch (str.hashCode()) {
            case -1310311125:
                b10 = !str.equals("easing") ? (byte) -1 : (byte) 0;
                break;
            case -1249320806:
                b10 = !str.equals("rotationX") ? (byte) -1 : (byte) 1;
                break;
            case -1249320805:
                b10 = !str.equals("rotationY") ? (byte) -1 : (byte) 2;
                break;
            case -1249320804:
                b10 = !str.equals("rotationZ") ? (byte) -1 : (byte) 3;
                break;
            case -1225497657:
                b10 = !str.equals("translationX") ? (byte) -1 : (byte) 4;
                break;
            case -1225497656:
                b10 = !str.equals("translationY") ? (byte) -1 : (byte) 5;
                break;
            case -1225497655:
                b10 = !str.equals("translationZ") ? (byte) -1 : (byte) 6;
                break;
            case -1001078227:
                b10 = !str.equals("progress") ? (byte) -1 : (byte) 7;
                break;
            case -987906986:
                b10 = !str.equals("pivotX") ? (byte) -1 : (byte) 8;
                break;
            case -987906985:
                b10 = !str.equals("pivotY") ? (byte) -1 : (byte) 9;
                break;
            case -908189618:
                b10 = !str.equals("scaleX") ? (byte) -1 : (byte) 10;
                break;
            case -908189617:
                b10 = !str.equals("scaleY") ? (byte) -1 : Ascii.VT;
                break;
            case -880905839:
                b10 = !str.equals(x.a.S_TARGET) ? (byte) -1 : Ascii.FF;
                break;
            case -4379043:
                b10 = !str.equals("elevation") ? (byte) -1 : Ascii.CR;
                break;
            case 92909918:
                b10 = !str.equals("alpha") ? (byte) -1 : Ascii.SO;
                break;
            case 97692013:
                b10 = !str.equals(x.a.S_FRAME) ? (byte) -1 : Ascii.SI;
                break;
            case 579057826:
                b10 = !str.equals("curveFit") ? (byte) -1 : (byte) 16;
                break;
            case 803192288:
                b10 = !str.equals("pathRotate") ? (byte) -1 : (byte) 17;
                break;
            case 1167159411:
                b10 = !str.equals(x.a.S_PIVOT_TARGET) ? (byte) -1 : Ascii.DC2;
                break;
            case 1941332754:
                b10 = !str.equals("visibility") ? (byte) -1 : (byte) 19;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                return x.a.TYPE_EASING;
            case 1:
                return 308;
            case 2:
                return 309;
            case 3:
                return 310;
            case 4:
                return 304;
            case 5:
                return 305;
            case 6:
                return 306;
            case 7:
                return 315;
            case 8:
                return 313;
            case 9:
                return 314;
            case 10:
                return 311;
            case 11:
                return 312;
            case 12:
                return 101;
            case 13:
                return 307;
            case 14:
                return 303;
            case 15:
                return 100;
            case 16:
                return 301;
            case 17:
                return x.a.TYPE_PATH_ROTATE;
            case 18:
                return x.a.TYPE_PIVOT_TARGET;
            case 19:
                return 302;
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
            case 301:
            case 302:
                return 2;
            case 303:
            case 304:
            case 305:
            case 306:
            case 307:
            case 308:
            case 309:
            case 310:
            case 311:
            case 312:
            case 313:
            case 314:
            case 315:
            case x.a.TYPE_PATH_ROTATE /* 316 */:
                return 4;
            case x.a.TYPE_EASING /* 317 */:
            case x.a.TYPE_PIVOT_TARGET /* 318 */:
                return 8;
            default:
                return -1;
        }
    }
}
