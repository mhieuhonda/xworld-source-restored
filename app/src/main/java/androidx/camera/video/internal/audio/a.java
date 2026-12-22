package androidx.camera.video.internal.audio;

import android.annotation.SuppressLint;
import androidx.camera.video.internal.audio.v;
import com.google.common.net.HttpHeaders;
import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.List;
import pro.xworld.app.webview.webcreator.webindicator.WebIndicator;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final List<Integer> COMMON_SAMPLE_RATES = DesugarCollections.unmodifiableList(Arrays.asList(192000, 48000, Integer.valueOf(f3.b.DEFAULT_AUDIO_SAMPLE_RATE), 24000, 22050, 16000, 12000, 11025, Integer.valueOf(WebIndicator.MAX_UNIFORM_SPEED_DURATION), 4800));

    /* JADX INFO: renamed from: androidx.camera.video.internal.audio.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0026a {
        public abstract a a();

        public final a build() {
            a aVarA = a();
            String str = "";
            if (aVarA.getAudioSource() == -1) {
                str = " audioSource";
            }
            if (aVarA.getCaptureSampleRate() <= 0) {
                str = str + " captureSampleRate";
            }
            if (aVarA.getEncodeSampleRate() <= 0) {
                str = str + " encodeSampleRate";
            }
            if (aVarA.getChannelCount() <= 0) {
                str = str + " channelCount";
            }
            if (aVarA.getAudioFormat() == -1) {
                str = str + " audioFormat";
            }
            if (str.isEmpty()) {
                return aVarA;
            }
            throw new IllegalArgumentException("Required settings missing or non-positive:" + str);
        }

        public abstract AbstractC0026a setAudioFormat(int i10);

        public abstract AbstractC0026a setAudioSource(int i10);

        public abstract AbstractC0026a setCaptureSampleRate(int i10);

        public abstract AbstractC0026a setChannelCount(int i10);

        public abstract AbstractC0026a setEncodeSampleRate(int i10);
    }

    @SuppressLint({HttpHeaders.RANGE})
    public static AbstractC0026a builder() {
        return new v.b().setAudioSource(-1).setCaptureSampleRate(-1).setEncodeSampleRate(-1).setChannelCount(-1).setAudioFormat(-1);
    }

    public abstract int getAudioFormat();

    public abstract int getAudioSource();

    public int getBytesPerFrame() {
        return u.getBytesPerFrame(getAudioFormat(), getChannelCount());
    }

    public abstract int getCaptureSampleRate();

    public abstract int getChannelCount();

    public abstract int getEncodeSampleRate();

    public abstract AbstractC0026a toBuilder();
}
