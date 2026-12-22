package androidx.camera.video.internal.encoder;

import android.media.MediaFormat;
import android.util.Size;
import androidx.camera.core.impl.Timebase;
import androidx.camera.video.internal.encoder.e;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes.dex */
public abstract class o1 implements o {

    public static abstract class a {
        public abstract o1 build();

        public abstract a setBitrate(int i10);

        public abstract a setCaptureFrameRate(int i10);

        public abstract a setColorFormat(int i10);

        public abstract a setDataSpace(p1 p1Var);

        public abstract a setEncodeFrameRate(int i10);

        public abstract a setIFrameInterval(int i10);

        public abstract a setInputTimebase(Timebase timebase);

        public abstract a setMimeType(String str);

        public abstract a setProfile(int i10);

        public abstract a setResolution(Size size);
    }

    public static a builder() {
        return new e.b().setProfile(-1).setIFrameInterval(1).setColorFormat(2130708361).setDataSpace(p1.ENCODER_DATA_SPACE_UNSPECIFIED);
    }

    public abstract int getBitrate();

    public abstract int getCaptureFrameRate();

    public abstract int getColorFormat();

    public abstract p1 getDataSpace();

    public abstract int getEncodeFrameRate();

    public abstract int getIFrameInterval();

    @Override // androidx.camera.video.internal.encoder.o
    public abstract Timebase getInputTimebase();

    @Override // androidx.camera.video.internal.encoder.o
    public abstract String getMimeType();

    @Override // androidx.camera.video.internal.encoder.o
    public abstract int getProfile();

    public abstract Size getResolution();

    public abstract a toBuilder();

    @Override // androidx.camera.video.internal.encoder.o
    public MediaFormat toMediaFormat() {
        Size resolution = getResolution();
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(getMimeType(), resolution.getWidth(), resolution.getHeight());
        mediaFormatCreateVideoFormat.setInteger("color-format", getColorFormat());
        mediaFormatCreateVideoFormat.setInteger(IjkMediaMeta.IJKM_KEY_BITRATE, getBitrate());
        mediaFormatCreateVideoFormat.setInteger("frame-rate", getEncodeFrameRate());
        if (getEncodeFrameRate() != getCaptureFrameRate()) {
            mediaFormatCreateVideoFormat.setInteger("operating-rate", getCaptureFrameRate());
            mediaFormatCreateVideoFormat.setInteger(org.apache.commons.logging.h.PRIORITY_KEY, 0);
        }
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", getIFrameInterval());
        if (getProfile() != -1) {
            mediaFormatCreateVideoFormat.setInteger("profile", getProfile());
        }
        p1 dataSpace = getDataSpace();
        if (dataSpace.getStandard() != 0) {
            mediaFormatCreateVideoFormat.setInteger("color-standard", dataSpace.getStandard());
        }
        if (dataSpace.getTransfer() != 0) {
            mediaFormatCreateVideoFormat.setInteger("color-transfer", dataSpace.getTransfer());
        }
        if (dataSpace.getRange() != 0) {
            mediaFormatCreateVideoFormat.setInteger("color-range", dataSpace.getRange());
        }
        return mediaFormatCreateVideoFormat;
    }
}
