package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.p;

/* JADX INFO: loaded from: classes.dex */
public abstract class o3 {
    public static final Range<Integer> FRAME_RATE_RANGE_UNSPECIFIED = new Range<>(0, 0);

    public static abstract class a {
        public abstract o3 build();

        public abstract a setDynamicRange(androidx.camera.core.p0 p0Var);

        public abstract a setExpectedFrameRateRange(Range<Integer> range);

        public abstract a setImplementationOptions(Config config);

        public abstract a setOriginalConfiguredResolution(Size size);

        public abstract a setResolution(Size size);

        public abstract a setSessionType(int i10);

        public abstract a setZslDisabled(boolean z10);
    }

    public static a builder(Size size) {
        return new p.b().setResolution(size).setOriginalConfiguredResolution(size).setSessionType(0).setExpectedFrameRateRange(FRAME_RATE_RANGE_UNSPECIFIED).setDynamicRange(androidx.camera.core.p0.SDR).setZslDisabled(false);
    }

    public abstract androidx.camera.core.p0 getDynamicRange();

    public abstract Range<Integer> getExpectedFrameRateRange();

    public abstract Config getImplementationOptions();

    public abstract Size getOriginalConfiguredResolution();

    public abstract Size getResolution();

    public abstract int getSessionType();

    public abstract boolean getZslDisabled();

    public abstract a toBuilder();
}
