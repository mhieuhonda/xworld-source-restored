package androidx.camera.video.internal.encoder;

import android.media.MediaFormat;
import androidx.camera.core.impl.Timebase;
import androidx.camera.video.internal.encoder.d;
import j$.util.Objects;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements o {

    /* JADX INFO: renamed from: androidx.camera.video.internal.encoder.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0028a {
        public abstract a a();

        public a build() {
            a aVarA = a();
            if (Objects.equals(aVarA.getMimeType(), f3.b.DEFAULT_AUDIO_MIME_TYPE) && aVarA.getProfile() == -1) {
                throw new IllegalArgumentException("Encoder mime set to AAC, but no AAC profile was provided.");
            }
            return aVarA;
        }

        public abstract AbstractC0028a setBitrate(int i10);

        public abstract AbstractC0028a setCaptureSampleRate(int i10);

        public abstract AbstractC0028a setChannelCount(int i10);

        public abstract AbstractC0028a setEncodeSampleRate(int i10);

        public abstract AbstractC0028a setInputTimebase(Timebase timebase);

        public abstract AbstractC0028a setMimeType(String str);

        public abstract AbstractC0028a setProfile(int i10);
    }

    public static AbstractC0028a builder() {
        return new d.b().setProfile(-1);
    }

    public abstract int getBitrate();

    public abstract int getCaptureSampleRate();

    public abstract int getChannelCount();

    public abstract int getEncodeSampleRate();

    @Override // androidx.camera.video.internal.encoder.o
    public abstract Timebase getInputTimebase();

    @Override // androidx.camera.video.internal.encoder.o
    public abstract String getMimeType();

    @Override // androidx.camera.video.internal.encoder.o
    public abstract int getProfile();

    @Override // androidx.camera.video.internal.encoder.o
    public MediaFormat toMediaFormat() {
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(getMimeType(), getEncodeSampleRate(), getChannelCount());
        mediaFormatCreateAudioFormat.setInteger(IjkMediaMeta.IJKM_KEY_BITRATE, getBitrate());
        if (getProfile() != -1) {
            if (getMimeType().equals(f3.b.DEFAULT_AUDIO_MIME_TYPE)) {
                mediaFormatCreateAudioFormat.setInteger("aac-profile", getProfile());
                return mediaFormatCreateAudioFormat;
            }
            mediaFormatCreateAudioFormat.setInteger("profile", getProfile());
        }
        return mediaFormatCreateAudioFormat;
    }
}
