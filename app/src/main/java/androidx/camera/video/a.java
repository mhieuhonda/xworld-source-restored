package androidx.camera.video;

import android.util.Range;
import androidx.camera.video.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final int CHANNEL_COUNT_AUTO = -1;
    public static final int CHANNEL_COUNT_MONO = 1;
    public static final int CHANNEL_COUNT_NONE = 0;
    public static final int CHANNEL_COUNT_STEREO = 2;
    public static final int SOURCE_AUTO = -1;
    public static final int SOURCE_CAMCORDER = 5;
    public static final int SOURCE_FORMAT_AUTO = -1;
    public static final int SOURCE_FORMAT_PCM_16BIT = 2;
    public static final Range<Integer> BITRATE_RANGE_AUTO = new Range<>(0, Integer.MAX_VALUE);
    public static final Range<Integer> SAMPLE_RATE_RANGE_AUTO = new Range<>(0, Integer.MAX_VALUE);
    public static final a NO_AUDIO = builder().setChannelCount(0).build();

    /* JADX INFO: renamed from: androidx.camera.video.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0025a {
        public abstract a build();

        public abstract AbstractC0025a setBitrate(Range<Integer> range);

        public abstract AbstractC0025a setChannelCount(int i10);

        public abstract AbstractC0025a setSampleRate(Range<Integer> range);

        public abstract AbstractC0025a setSource(int i10);

        public abstract AbstractC0025a setSourceFormat(int i10);
    }

    public static AbstractC0025a builder() {
        return new c.b().setSourceFormat(-1).setSource(-1).setChannelCount(-1).setBitrate(BITRATE_RANGE_AUTO).setSampleRate(SAMPLE_RATE_RANGE_AUTO);
    }

    public abstract Range<Integer> getBitrate();

    public abstract int getChannelCount();

    public abstract Range<Integer> getSampleRate();

    public abstract int getSource();

    public abstract int getSourceFormat();

    public abstract AbstractC0025a toBuilder();
}
