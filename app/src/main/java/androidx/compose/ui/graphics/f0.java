package androidx.compose.ui.graphics;

import android.graphics.BlendMode;
import android.graphics.PorterDuff;
import android.os.Build;
import androidx.compose.ui.graphics.i1;
import androidx.constraintlayout.widget.ConstraintLayout;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class f0 {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BlendMode.values().length];
            try {
                iArr[BlendMode.CLEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BlendMode.SRC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BlendMode.DST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BlendMode.SRC_OVER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[BlendMode.DST_OVER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[BlendMode.SRC_IN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[BlendMode.DST_IN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[BlendMode.SRC_OUT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[BlendMode.DST_OUT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[BlendMode.SRC_ATOP.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[BlendMode.DST_ATOP.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[BlendMode.XOR.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[BlendMode.PLUS.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[BlendMode.MODULATE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[BlendMode.SCREEN.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[BlendMode.OVERLAY.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[BlendMode.DARKEN.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[BlendMode.LIGHTEN.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[BlendMode.COLOR_DODGE.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[BlendMode.COLOR_BURN.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[BlendMode.HARD_LIGHT.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[BlendMode.SOFT_LIGHT.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[BlendMode.DIFFERENCE.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[BlendMode.EXCLUSION.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[BlendMode.MULTIPLY.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[BlendMode.HUE.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[BlendMode.SATURATION.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[BlendMode.COLOR.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[BlendMode.LUMINOSITY.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: isSupported-s9anfk8, reason: not valid java name */
    public static final boolean m2468isSupporteds9anfk8(int i10) {
        return Build.VERSION.SDK_INT >= 29 || i1.m2529equalsimpl0(i10, i1.Companion.m2560getSrcOver0nO6VwU()) || m2470toPorterDuffModes9anfk8(i10) != PorterDuff.Mode.SRC_OVER;
    }

    @NotNull
    /* JADX INFO: renamed from: toAndroidBlendMode-s9anfk8, reason: not valid java name */
    public static final BlendMode m2469toAndroidBlendModes9anfk8(int i10) {
        i1.a aVar = i1.Companion;
        return i1.m2529equalsimpl0(i10, aVar.m2533getClear0nO6VwU()) ? BlendMode.CLEAR : i1.m2529equalsimpl0(i10, aVar.m2556getSrc0nO6VwU()) ? BlendMode.SRC : i1.m2529equalsimpl0(i10, aVar.m2539getDst0nO6VwU()) ? BlendMode.DST : i1.m2529equalsimpl0(i10, aVar.m2560getSrcOver0nO6VwU()) ? BlendMode.SRC_OVER : i1.m2529equalsimpl0(i10, aVar.m2543getDstOver0nO6VwU()) ? BlendMode.DST_OVER : i1.m2529equalsimpl0(i10, aVar.m2558getSrcIn0nO6VwU()) ? BlendMode.SRC_IN : i1.m2529equalsimpl0(i10, aVar.m2541getDstIn0nO6VwU()) ? BlendMode.DST_IN : i1.m2529equalsimpl0(i10, aVar.m2559getSrcOut0nO6VwU()) ? BlendMode.SRC_OUT : i1.m2529equalsimpl0(i10, aVar.m2542getDstOut0nO6VwU()) ? BlendMode.DST_OUT : i1.m2529equalsimpl0(i10, aVar.m2557getSrcAtop0nO6VwU()) ? BlendMode.SRC_ATOP : i1.m2529equalsimpl0(i10, aVar.m2540getDstAtop0nO6VwU()) ? BlendMode.DST_ATOP : i1.m2529equalsimpl0(i10, aVar.m2561getXor0nO6VwU()) ? BlendMode.XOR : i1.m2529equalsimpl0(i10, aVar.m2552getPlus0nO6VwU()) ? BlendMode.PLUS : i1.m2529equalsimpl0(i10, aVar.m2549getModulate0nO6VwU()) ? BlendMode.MODULATE : i1.m2529equalsimpl0(i10, aVar.m2554getScreen0nO6VwU()) ? BlendMode.SCREEN : i1.m2529equalsimpl0(i10, aVar.m2551getOverlay0nO6VwU()) ? BlendMode.OVERLAY : i1.m2529equalsimpl0(i10, aVar.m2537getDarken0nO6VwU()) ? BlendMode.DARKEN : i1.m2529equalsimpl0(i10, aVar.m2547getLighten0nO6VwU()) ? BlendMode.LIGHTEN : i1.m2529equalsimpl0(i10, aVar.m2536getColorDodge0nO6VwU()) ? BlendMode.COLOR_DODGE : i1.m2529equalsimpl0(i10, aVar.m2535getColorBurn0nO6VwU()) ? BlendMode.COLOR_BURN : i1.m2529equalsimpl0(i10, aVar.m2545getHardlight0nO6VwU()) ? BlendMode.HARD_LIGHT : i1.m2529equalsimpl0(i10, aVar.m2555getSoftlight0nO6VwU()) ? BlendMode.SOFT_LIGHT : i1.m2529equalsimpl0(i10, aVar.m2538getDifference0nO6VwU()) ? BlendMode.DIFFERENCE : i1.m2529equalsimpl0(i10, aVar.m2544getExclusion0nO6VwU()) ? BlendMode.EXCLUSION : i1.m2529equalsimpl0(i10, aVar.m2550getMultiply0nO6VwU()) ? BlendMode.MULTIPLY : i1.m2529equalsimpl0(i10, aVar.m2546getHue0nO6VwU()) ? BlendMode.HUE : i1.m2529equalsimpl0(i10, aVar.m2553getSaturation0nO6VwU()) ? BlendMode.SATURATION : i1.m2529equalsimpl0(i10, aVar.m2534getColor0nO6VwU()) ? BlendMode.COLOR : i1.m2529equalsimpl0(i10, aVar.m2548getLuminosity0nO6VwU()) ? BlendMode.LUMINOSITY : BlendMode.SRC_OVER;
    }

    public static final int toComposeBlendMode(@NotNull BlendMode blendMode) {
        switch (a.$EnumSwitchMapping$0[blendMode.ordinal()]) {
            case 1:
                return i1.Companion.m2533getClear0nO6VwU();
            case 2:
                return i1.Companion.m2556getSrc0nO6VwU();
            case 3:
                return i1.Companion.m2539getDst0nO6VwU();
            case 4:
                return i1.Companion.m2560getSrcOver0nO6VwU();
            case 5:
                return i1.Companion.m2543getDstOver0nO6VwU();
            case 6:
                return i1.Companion.m2558getSrcIn0nO6VwU();
            case 7:
                return i1.Companion.m2541getDstIn0nO6VwU();
            case 8:
                return i1.Companion.m2559getSrcOut0nO6VwU();
            case 9:
                return i1.Companion.m2542getDstOut0nO6VwU();
            case 10:
                return i1.Companion.m2557getSrcAtop0nO6VwU();
            case 11:
                return i1.Companion.m2540getDstAtop0nO6VwU();
            case 12:
                return i1.Companion.m2561getXor0nO6VwU();
            case 13:
                return i1.Companion.m2552getPlus0nO6VwU();
            case 14:
                return i1.Companion.m2549getModulate0nO6VwU();
            case 15:
                return i1.Companion.m2554getScreen0nO6VwU();
            case 16:
                return i1.Companion.m2551getOverlay0nO6VwU();
            case 17:
                return i1.Companion.m2537getDarken0nO6VwU();
            case 18:
                return i1.Companion.m2547getLighten0nO6VwU();
            case 19:
                return i1.Companion.m2536getColorDodge0nO6VwU();
            case 20:
                return i1.Companion.m2535getColorBurn0nO6VwU();
            case 21:
                return i1.Companion.m2545getHardlight0nO6VwU();
            case 22:
                return i1.Companion.m2555getSoftlight0nO6VwU();
            case 23:
                return i1.Companion.m2538getDifference0nO6VwU();
            case 24:
                return i1.Companion.m2544getExclusion0nO6VwU();
            case 25:
                return i1.Companion.m2550getMultiply0nO6VwU();
            case 26:
                return i1.Companion.m2546getHue0nO6VwU();
            case 27:
                return i1.Companion.m2553getSaturation0nO6VwU();
            case 28:
                return i1.Companion.m2534getColor0nO6VwU();
            case ConstraintLayout.b.a.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                return i1.Companion.m2548getLuminosity0nO6VwU();
            default:
                return i1.Companion.m2560getSrcOver0nO6VwU();
        }
    }

    @NotNull
    /* JADX INFO: renamed from: toPorterDuffMode-s9anfk8, reason: not valid java name */
    public static final PorterDuff.Mode m2470toPorterDuffModes9anfk8(int i10) {
        i1.a aVar = i1.Companion;
        return i1.m2529equalsimpl0(i10, aVar.m2533getClear0nO6VwU()) ? PorterDuff.Mode.CLEAR : i1.m2529equalsimpl0(i10, aVar.m2556getSrc0nO6VwU()) ? PorterDuff.Mode.SRC : i1.m2529equalsimpl0(i10, aVar.m2539getDst0nO6VwU()) ? PorterDuff.Mode.DST : i1.m2529equalsimpl0(i10, aVar.m2560getSrcOver0nO6VwU()) ? PorterDuff.Mode.SRC_OVER : i1.m2529equalsimpl0(i10, aVar.m2543getDstOver0nO6VwU()) ? PorterDuff.Mode.DST_OVER : i1.m2529equalsimpl0(i10, aVar.m2558getSrcIn0nO6VwU()) ? PorterDuff.Mode.SRC_IN : i1.m2529equalsimpl0(i10, aVar.m2541getDstIn0nO6VwU()) ? PorterDuff.Mode.DST_IN : i1.m2529equalsimpl0(i10, aVar.m2559getSrcOut0nO6VwU()) ? PorterDuff.Mode.SRC_OUT : i1.m2529equalsimpl0(i10, aVar.m2542getDstOut0nO6VwU()) ? PorterDuff.Mode.DST_OUT : i1.m2529equalsimpl0(i10, aVar.m2557getSrcAtop0nO6VwU()) ? PorterDuff.Mode.SRC_ATOP : i1.m2529equalsimpl0(i10, aVar.m2540getDstAtop0nO6VwU()) ? PorterDuff.Mode.DST_ATOP : i1.m2529equalsimpl0(i10, aVar.m2561getXor0nO6VwU()) ? PorterDuff.Mode.XOR : i1.m2529equalsimpl0(i10, aVar.m2552getPlus0nO6VwU()) ? PorterDuff.Mode.ADD : i1.m2529equalsimpl0(i10, aVar.m2554getScreen0nO6VwU()) ? PorterDuff.Mode.SCREEN : i1.m2529equalsimpl0(i10, aVar.m2551getOverlay0nO6VwU()) ? PorterDuff.Mode.OVERLAY : i1.m2529equalsimpl0(i10, aVar.m2537getDarken0nO6VwU()) ? PorterDuff.Mode.DARKEN : i1.m2529equalsimpl0(i10, aVar.m2547getLighten0nO6VwU()) ? PorterDuff.Mode.LIGHTEN : i1.m2529equalsimpl0(i10, aVar.m2549getModulate0nO6VwU()) ? PorterDuff.Mode.MULTIPLY : PorterDuff.Mode.SRC_OVER;
    }
}
