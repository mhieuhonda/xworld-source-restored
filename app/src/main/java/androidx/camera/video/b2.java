package androidx.camera.video;

import android.util.Range;
import androidx.camera.video.m;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class b2 {
    public static final Range<Integer> BITRATE_RANGE_AUTO = new Range<>(0, Integer.MAX_VALUE);
    public static final int ENCODE_FRAME_RATE_AUTO = 0;
    public static final z QUALITY_SELECTOR_AUTO;

    public static abstract class a {
        public abstract a a(int i10);

        public abstract b2 build();

        public abstract a setBitrate(Range<Integer> range);

        public abstract a setEncodeFrameRate(int i10);

        public abstract a setQualitySelector(z zVar);
    }

    static {
        w wVar = w.FHD;
        QUALITY_SELECTOR_AUTO = z.fromOrderedList(Arrays.asList(wVar, w.HD, w.SD), o.higherQualityOrLowerThan(wVar));
    }

    public static a builder() {
        return new m.b().setQualitySelector(QUALITY_SELECTOR_AUTO).setEncodeFrameRate(0).setBitrate(BITRATE_RANGE_AUTO).a(-1);
    }

    public abstract int a();

    public abstract Range<Integer> getBitrate();

    public abstract int getEncodeFrameRate();

    public abstract z getQualitySelector();

    public abstract a toBuilder();
}
