package androidx.camera.video.internal.encoder;

import androidx.camera.core.impl.Timebase;
import androidx.camera.video.internal.encoder.a;

/* JADX INFO: loaded from: classes.dex */
public final class d extends androidx.camera.video.internal.encoder.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Timebase f3803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3806f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3807g;

    public static final class b extends a.AbstractC0028a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f3808a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f3809b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Timebase f3810c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Integer f3811d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Integer f3812e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Integer f3813f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Integer f3814g;

        @Override // androidx.camera.video.internal.encoder.a.AbstractC0028a
        public androidx.camera.video.internal.encoder.a a() {
            String str = "";
            if (this.f3808a == null) {
                str = " mimeType";
            }
            if (this.f3809b == null) {
                str = str + " profile";
            }
            if (this.f3810c == null) {
                str = str + " inputTimebase";
            }
            if (this.f3811d == null) {
                str = str + " bitrate";
            }
            if (this.f3812e == null) {
                str = str + " captureSampleRate";
            }
            if (this.f3813f == null) {
                str = str + " encodeSampleRate";
            }
            if (this.f3814g == null) {
                str = str + " channelCount";
            }
            if (str.isEmpty()) {
                return new d(this.f3808a, this.f3809b.intValue(), this.f3810c, this.f3811d.intValue(), this.f3812e.intValue(), this.f3813f.intValue(), this.f3814g.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // androidx.camera.video.internal.encoder.a.AbstractC0028a
        public a.AbstractC0028a setBitrate(int i10) {
            this.f3811d = Integer.valueOf(i10);
            return this;
        }

        @Override // androidx.camera.video.internal.encoder.a.AbstractC0028a
        public a.AbstractC0028a setCaptureSampleRate(int i10) {
            this.f3812e = Integer.valueOf(i10);
            return this;
        }

        @Override // androidx.camera.video.internal.encoder.a.AbstractC0028a
        public a.AbstractC0028a setChannelCount(int i10) {
            this.f3814g = Integer.valueOf(i10);
            return this;
        }

        @Override // androidx.camera.video.internal.encoder.a.AbstractC0028a
        public a.AbstractC0028a setEncodeSampleRate(int i10) {
            this.f3813f = Integer.valueOf(i10);
            return this;
        }

        @Override // androidx.camera.video.internal.encoder.a.AbstractC0028a
        public a.AbstractC0028a setInputTimebase(Timebase timebase) {
            if (timebase == null) {
                throw new NullPointerException("Null inputTimebase");
            }
            this.f3810c = timebase;
            return this;
        }

        @Override // androidx.camera.video.internal.encoder.a.AbstractC0028a
        public a.AbstractC0028a setMimeType(String str) {
            if (str == null) {
                throw new NullPointerException("Null mimeType");
            }
            this.f3808a = str;
            return this;
        }

        @Override // androidx.camera.video.internal.encoder.a.AbstractC0028a
        public a.AbstractC0028a setProfile(int i10) {
            this.f3809b = Integer.valueOf(i10);
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof androidx.camera.video.internal.encoder.a) {
            androidx.camera.video.internal.encoder.a aVar = (androidx.camera.video.internal.encoder.a) obj;
            if (this.f3801a.equals(aVar.getMimeType()) && this.f3802b == aVar.getProfile() && this.f3803c.equals(aVar.getInputTimebase()) && this.f3804d == aVar.getBitrate() && this.f3805e == aVar.getCaptureSampleRate() && this.f3806f == aVar.getEncodeSampleRate() && this.f3807g == aVar.getChannelCount()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.video.internal.encoder.a
    public int getBitrate() {
        return this.f3804d;
    }

    @Override // androidx.camera.video.internal.encoder.a
    public int getCaptureSampleRate() {
        return this.f3805e;
    }

    @Override // androidx.camera.video.internal.encoder.a
    public int getChannelCount() {
        return this.f3807g;
    }

    @Override // androidx.camera.video.internal.encoder.a
    public int getEncodeSampleRate() {
        return this.f3806f;
    }

    @Override // androidx.camera.video.internal.encoder.a, androidx.camera.video.internal.encoder.o
    public Timebase getInputTimebase() {
        return this.f3803c;
    }

    @Override // androidx.camera.video.internal.encoder.a, androidx.camera.video.internal.encoder.o
    public String getMimeType() {
        return this.f3801a;
    }

    @Override // androidx.camera.video.internal.encoder.a, androidx.camera.video.internal.encoder.o
    public int getProfile() {
        return this.f3802b;
    }

    public int hashCode() {
        return ((((((((((((this.f3801a.hashCode() ^ 1000003) * 1000003) ^ this.f3802b) * 1000003) ^ this.f3803c.hashCode()) * 1000003) ^ this.f3804d) * 1000003) ^ this.f3805e) * 1000003) ^ this.f3806f) * 1000003) ^ this.f3807g;
    }

    public String toString() {
        return "AudioEncoderConfig{mimeType=" + this.f3801a + ", profile=" + this.f3802b + ", inputTimebase=" + this.f3803c + ", bitrate=" + this.f3804d + ", captureSampleRate=" + this.f3805e + ", encodeSampleRate=" + this.f3806f + ", channelCount=" + this.f3807g + "}";
    }

    public d(String str, int i10, Timebase timebase, int i11, int i12, int i13, int i14) {
        this.f3801a = str;
        this.f3802b = i10;
        this.f3803c = timebase;
        this.f3804d = i11;
        this.f3805e = i12;
        this.f3806f = i13;
        this.f3807g = i14;
    }
}
