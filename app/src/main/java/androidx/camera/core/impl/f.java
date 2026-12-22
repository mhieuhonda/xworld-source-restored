package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.UseCaseConfigFactory;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static f create(SurfaceConfig surfaceConfig, int i10, Size size, androidx.camera.core.p0 p0Var, List<UseCaseConfigFactory.CaptureType> list, Config config, int i11, Range<Integer> range, boolean z10) {
        return new g(surfaceConfig, i10, size, p0Var, list, config, i11, range, z10);
    }

    public abstract List<UseCaseConfigFactory.CaptureType> getCaptureTypes();

    public abstract androidx.camera.core.p0 getDynamicRange();

    public abstract int getImageFormat();

    public abstract Config getImplementationOptions();

    public abstract int getSessionType();

    public abstract Size getSize();

    public abstract SurfaceConfig getSurfaceConfig();

    public abstract Range<Integer> getTargetFrameRate();

    public abstract boolean isStrictFrameRateRequired();

    public o3 toStreamSpec(Config config) {
        return o3.builder(getSize()).setSessionType(getSessionType()).setExpectedFrameRateRange(getTargetFrameRate()).setDynamicRange(getDynamicRange()).setImplementationOptions(config).build();
    }
}
