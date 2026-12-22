package a2;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.os.Build;
import androidx.camera.camera2.internal.compat.d0;
import androidx.camera.core.p0;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f86a;

    public interface a {
        Set<p0> getDynamicRangeCaptureRequestConstraints(p0 p0Var);

        Set<p0> getSupportedDynamicRanges();

        boolean isExtraLatencyPresent(p0 p0Var);

        DynamicRangeProfiles unwrap();
    }

    public f(a aVar) {
        this.f86a = aVar;
    }

    public static f fromCameraCharacteristics(d0 d0Var) {
        f dynamicRangesCompat = Build.VERSION.SDK_INT >= 33 ? toDynamicRangesCompat(z1.e.a(d0Var.get(CameraCharacteristics.REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES))) : null;
        return dynamicRangesCompat == null ? h.f88a : dynamicRangesCompat;
    }

    public static f toDynamicRangesCompat(DynamicRangeProfiles dynamicRangeProfiles) {
        if (dynamicRangeProfiles == null) {
            return null;
        }
        androidx.core.util.i.checkState(Build.VERSION.SDK_INT >= 33, "DynamicRangeProfiles can only be converted to DynamicRangesCompat on API 33 or higher.");
        return new f(new g(dynamicRangeProfiles));
    }

    public Set<p0> getDynamicRangeCaptureRequestConstraints(p0 p0Var) {
        return this.f86a.getDynamicRangeCaptureRequestConstraints(p0Var);
    }

    public Set<p0> getSupportedDynamicRanges() {
        return this.f86a.getSupportedDynamicRanges();
    }

    public boolean isExtraLatencyPresent(p0 p0Var) {
        return this.f86a.isExtraLatencyPresent(p0Var);
    }

    public DynamicRangeProfiles toDynamicRangeProfiles() {
        androidx.core.util.i.checkState(Build.VERSION.SDK_INT >= 33, "DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.");
        return this.f86a.unwrap();
    }
}
