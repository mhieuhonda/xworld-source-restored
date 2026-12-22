package androidx.camera.video.internal.encoder;

import android.media.MediaCodecInfo;
import android.util.Range;
import androidx.camera.core.e2;
import androidx.camera.video.internal.encoder.r1;
import j$.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class t1 extends g1 implements r1 {
    public static final r1.a FINDER = new r1.a() { // from class: androidx.camera.video.internal.encoder.s1
        @Override // androidx.camera.video.internal.encoder.r1.a
        public final r1 find(String str) {
            return t1.a(str);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MediaCodecInfo.VideoCapabilities f3907b;

    public t1(MediaCodecInfo mediaCodecInfo, String str) {
        super(mediaCodecInfo, str);
        MediaCodecInfo.VideoCapabilities videoCapabilities = this.mCodecCapabilities.getVideoCapabilities();
        Objects.requireNonNull(videoCapabilities);
        this.f3907b = videoCapabilities;
    }

    public static /* synthetic */ r1 a(String str) {
        try {
            return f3.f.from(new t1(e3.a.findCodecAndGetCodecInfo(str), str), null);
        } catch (InvalidConfigException e10) {
            e2.w("VideoEncoderInfoImpl", "Unable to find a VideoEncoderInfoImpl", e10);
            return null;
        }
    }

    public static IllegalArgumentException b(Throwable th2) {
        return th2 instanceof IllegalArgumentException ? (IllegalArgumentException) th2 : new IllegalArgumentException(th2);
    }

    @Override // androidx.camera.video.internal.encoder.r1
    public boolean canSwapWidthHeight() {
        return true;
    }

    @Override // androidx.camera.video.internal.encoder.r1
    public int getHeightAlignment() {
        return this.f3907b.getHeightAlignment();
    }

    @Override // androidx.camera.video.internal.encoder.r1
    public Range<Integer> getSupportedBitrateRange() {
        return this.f3907b.getBitrateRange();
    }

    @Override // androidx.camera.video.internal.encoder.r1
    public Range<Integer> getSupportedHeights() {
        return this.f3907b.getSupportedHeights();
    }

    @Override // androidx.camera.video.internal.encoder.r1
    public Range<Integer> getSupportedHeightsFor(int i10) {
        try {
            return this.f3907b.getSupportedHeightsFor(i10);
        } catch (Throwable th2) {
            throw b(th2);
        }
    }

    @Override // androidx.camera.video.internal.encoder.r1
    public Range<Integer> getSupportedWidths() {
        return this.f3907b.getSupportedWidths();
    }

    @Override // androidx.camera.video.internal.encoder.r1
    public Range<Integer> getSupportedWidthsFor(int i10) {
        try {
            return this.f3907b.getSupportedWidthsFor(i10);
        } catch (Throwable th2) {
            throw b(th2);
        }
    }

    @Override // androidx.camera.video.internal.encoder.r1
    public int getWidthAlignment() {
        return this.f3907b.getWidthAlignment();
    }

    @Override // androidx.camera.video.internal.encoder.r1
    public boolean isSizeSupported(int i10, int i11) {
        return this.f3907b.isSizeSupported(i10, i11);
    }

    @Override // androidx.camera.video.internal.encoder.r1
    public /* bridge */ /* synthetic */ boolean isSizeSupportedAllowSwapping(int i10, int i11) {
        return q1.a(this, i10, i11);
    }
}
