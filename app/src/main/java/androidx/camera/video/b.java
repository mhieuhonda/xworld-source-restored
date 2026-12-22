package androidx.camera.video;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final double AUDIO_AMPLITUDE_NONE = 0.0d;
    public static final int AUDIO_STATE_ACTIVE = 0;
    public static final int AUDIO_STATE_DISABLED = 1;
    public static final int AUDIO_STATE_ENCODER_ERROR = 3;
    public static final int AUDIO_STATE_MUTED = 5;
    public static final int AUDIO_STATE_SOURCE_ERROR = 4;
    public static final int AUDIO_STATE_SOURCE_SILENCED = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f3547a = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(2, 3, 4)));

    public static b b(int i10, Throwable th2, double d10, long j10) {
        return new d(i10, d10, j10, th2);
    }

    public abstract double a();

    public double getAudioAmplitude() {
        return getAudioState() == 1 ? AUDIO_AMPLITUDE_NONE : a();
    }

    public abstract long getAudioBytesRecorded();

    public abstract int getAudioState();

    public abstract Throwable getErrorCause();

    public boolean hasAudio() {
        return getAudioState() == 0;
    }

    public boolean hasError() {
        return f3547a.contains(Integer.valueOf(getAudioState()));
    }
}
