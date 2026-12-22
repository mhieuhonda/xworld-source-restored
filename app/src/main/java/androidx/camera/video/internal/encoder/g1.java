package androidx.camera.video.internal.encoder;

import android.media.MediaCodecInfo;
import j$.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class g1 implements f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaCodecInfo f3849a;
    protected final MediaCodecInfo.CodecCapabilities mCodecCapabilities;

    public g1(MediaCodecInfo mediaCodecInfo, String str) throws InvalidConfigException {
        this.f3849a = mediaCodecInfo;
        try {
            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
            Objects.requireNonNull(capabilitiesForType);
            this.mCodecCapabilities = capabilitiesForType;
        } catch (RuntimeException e10) {
            throw new InvalidConfigException("Unable to get CodecCapabilities for mime: " + str, e10);
        }
    }

    @Override // androidx.camera.video.internal.encoder.f1
    public String getName() {
        return this.f3849a.getName();
    }
}
