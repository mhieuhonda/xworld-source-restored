package b3;

import android.media.MediaCodecInfo;
import android.util.Range;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static Range<Integer> getQualityRange(MediaCodecInfo.EncoderCapabilities encoderCapabilities) {
        return encoderCapabilities.getQualityRange();
    }
}
