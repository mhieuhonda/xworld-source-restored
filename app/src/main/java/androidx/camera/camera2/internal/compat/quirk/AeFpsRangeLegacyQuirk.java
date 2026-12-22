package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Range;
import androidx.camera.camera2.internal.compat.d0;
import androidx.camera.core.impl.o3;
import androidx.camera.core.internal.compat.quirk.AeFpsRangeQuirk;

/* JADX INFO: loaded from: classes.dex */
public class AeFpsRangeLegacyQuirk implements AeFpsRangeQuirk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Range f1849a;

    public AeFpsRangeLegacyQuirk(d0 d0Var) {
        this.f1849a = c((Range[]) d0Var.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES));
    }

    public static boolean b(d0 d0Var) {
        Integer num = (Integer) d0Var.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        return num != null && num.intValue() == 2;
    }

    public final Range a(Range range) {
        int iIntValue = ((Integer) range.getUpper()).intValue();
        int iIntValue2 = ((Integer) range.getLower()).intValue();
        if (((Integer) range.getUpper()).intValue() >= 1000) {
            iIntValue = ((Integer) range.getUpper()).intValue() / 1000;
        }
        if (((Integer) range.getLower()).intValue() >= 1000) {
            iIntValue2 = ((Integer) range.getLower()).intValue() / 1000;
        }
        return new Range(Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue));
    }

    public final Range c(Range[] rangeArr) {
        Range range = null;
        if (rangeArr != null && rangeArr.length != 0) {
            for (Range range2 : rangeArr) {
                Range rangeA = a(range2);
                if (((Integer) rangeA.getUpper()).intValue() == 30 && (range == null || ((Integer) rangeA.getLower()).intValue() < ((Integer) range.getLower()).intValue())) {
                    range = rangeA;
                }
            }
        }
        return range;
    }

    @Override // androidx.camera.core.internal.compat.quirk.AeFpsRangeQuirk
    public Range<Integer> getTargetAeFpsRange() {
        Range<Integer> range = this.f1849a;
        return range != null ? range : o3.FRAME_RATE_RANGE_UNSPECIFIED;
    }
}
