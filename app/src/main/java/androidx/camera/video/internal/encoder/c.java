package androidx.camera.video.internal.encoder;

import android.media.MediaCodecInfo;
import android.util.Range;
import j$.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class c extends g1 implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MediaCodecInfo.AudioCapabilities f3798b;

    public c(MediaCodecInfo mediaCodecInfo, String str) {
        super(mediaCodecInfo, str);
        MediaCodecInfo.AudioCapabilities audioCapabilities = this.mCodecCapabilities.getAudioCapabilities();
        Objects.requireNonNull(audioCapabilities);
        this.f3798b = audioCapabilities;
    }

    @Override // androidx.camera.video.internal.encoder.b
    public Range<Integer> getBitrateRange() {
        return this.f3798b.getBitrateRange();
    }
}
