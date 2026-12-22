package androidx.camera.video.internal.encoder;

import android.util.Size;
import androidx.camera.core.impl.Timebase;
import androidx.camera.video.internal.encoder.o1;

/* JADX INFO: loaded from: classes.dex */
public final class e extends o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Timebase f3819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Size f3820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3821e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p1 f3822f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3823g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3824h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3825i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f3826j;

    public static final class b extends o1.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f3827a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f3828b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Timebase f3829c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Size f3830d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Integer f3831e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public p1 f3832f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Integer f3833g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Integer f3834h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Integer f3835i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Integer f3836j;

        @Override // androidx.camera.video.internal.encoder.o1.a
        public o1 build() {
            String str = "";
            if (this.f3827a == null) {
                str = " mimeType";
            }
            if (this.f3828b == null) {
                str = str + " profile";
            }
            if (this.f3829c == null) {
                str = str + " inputTimebase";
            }
            if (this.f3830d == null) {
                str = str + " resolution";
            }
            if (this.f3831e == null) {
                str = str + " colorFormat";
            }
            if (this.f3832f == null) {
                str = str + " dataSpace";
            }
            if (this.f3833g == null) {
                str = str + " captureFrameRate";
            }
            if (this.f3834h == null) {
                str = str + " encodeFrameRate";
            }
            if (this.f3835i == null) {
                str = str + " IFrameInterval";
            }
            if (this.f3836j == null) {
                str = str + " bitrate";
            }
            if (str.isEmpty()) {
                return new e(this.f3827a, this.f3828b.intValue(), this.f3829c, this.f3830d, this.f3831e.intValue(), this.f3832f, this.f3833g.intValue(), this.f3834h.intValue(), this.f3835i.intValue(), this.f3836j.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // androidx.camera.video.internal.encoder.o1.a
        public o1.a setBitrate(int i10) {
            this.f3836j = Integer.valueOf(i10);
            return this;
        }

        @Override // androidx.camera.video.internal.encoder.o1.a
        public o1.a setCaptureFrameRate(int i10) {
            this.f3833g = Integer.valueOf(i10);
            return this;
        }

        @Override // androidx.camera.video.internal.encoder.o1.a
        public o1.a setColorFormat(int i10) {
            this.f3831e = Integer.valueOf(i10);
            return this;
        }

        @Override // androidx.camera.video.internal.encoder.o1.a
        public o1.a setDataSpace(p1 p1Var) {
            if (p1Var == null) {
                throw new NullPointerException("Null dataSpace");
            }
            this.f3832f = p1Var;
            return this;
        }

        @Override // androidx.camera.video.internal.encoder.o1.a
        public o1.a setEncodeFrameRate(int i10) {
            this.f3834h = Integer.valueOf(i10);
            return this;
        }

        @Override // androidx.camera.video.internal.encoder.o1.a
        public o1.a setIFrameInterval(int i10) {
            this.f3835i = Integer.valueOf(i10);
            return this;
        }

        @Override // androidx.camera.video.internal.encoder.o1.a
        public o1.a setInputTimebase(Timebase timebase) {
            if (timebase == null) {
                throw new NullPointerException("Null inputTimebase");
            }
            this.f3829c = timebase;
            return this;
        }

        @Override // androidx.camera.video.internal.encoder.o1.a
        public o1.a setMimeType(String str) {
            if (str == null) {
                throw new NullPointerException("Null mimeType");
            }
            this.f3827a = str;
            return this;
        }

        @Override // androidx.camera.video.internal.encoder.o1.a
        public o1.a setProfile(int i10) {
            this.f3828b = Integer.valueOf(i10);
            return this;
        }

        @Override // androidx.camera.video.internal.encoder.o1.a
        public o1.a setResolution(Size size) {
            if (size == null) {
                throw new NullPointerException("Null resolution");
            }
            this.f3830d = size;
            return this;
        }

        public b() {
        }

        public b(o1 o1Var) {
            this.f3827a = o1Var.getMimeType();
            this.f3828b = Integer.valueOf(o1Var.getProfile());
            this.f3829c = o1Var.getInputTimebase();
            this.f3830d = o1Var.getResolution();
            this.f3831e = Integer.valueOf(o1Var.getColorFormat());
            this.f3832f = o1Var.getDataSpace();
            this.f3833g = Integer.valueOf(o1Var.getCaptureFrameRate());
            this.f3834h = Integer.valueOf(o1Var.getEncodeFrameRate());
            this.f3835i = Integer.valueOf(o1Var.getIFrameInterval());
            this.f3836j = Integer.valueOf(o1Var.getBitrate());
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o1) {
            o1 o1Var = (o1) obj;
            if (this.f3817a.equals(o1Var.getMimeType()) && this.f3818b == o1Var.getProfile() && this.f3819c.equals(o1Var.getInputTimebase()) && this.f3820d.equals(o1Var.getResolution()) && this.f3821e == o1Var.getColorFormat() && this.f3822f.equals(o1Var.getDataSpace()) && this.f3823g == o1Var.getCaptureFrameRate() && this.f3824h == o1Var.getEncodeFrameRate() && this.f3825i == o1Var.getIFrameInterval() && this.f3826j == o1Var.getBitrate()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.video.internal.encoder.o1
    public int getBitrate() {
        return this.f3826j;
    }

    @Override // androidx.camera.video.internal.encoder.o1
    public int getCaptureFrameRate() {
        return this.f3823g;
    }

    @Override // androidx.camera.video.internal.encoder.o1
    public int getColorFormat() {
        return this.f3821e;
    }

    @Override // androidx.camera.video.internal.encoder.o1
    public p1 getDataSpace() {
        return this.f3822f;
    }

    @Override // androidx.camera.video.internal.encoder.o1
    public int getEncodeFrameRate() {
        return this.f3824h;
    }

    @Override // androidx.camera.video.internal.encoder.o1
    public int getIFrameInterval() {
        return this.f3825i;
    }

    @Override // androidx.camera.video.internal.encoder.o1, androidx.camera.video.internal.encoder.o
    public Timebase getInputTimebase() {
        return this.f3819c;
    }

    @Override // androidx.camera.video.internal.encoder.o1, androidx.camera.video.internal.encoder.o
    public String getMimeType() {
        return this.f3817a;
    }

    @Override // androidx.camera.video.internal.encoder.o1, androidx.camera.video.internal.encoder.o
    public int getProfile() {
        return this.f3818b;
    }

    @Override // androidx.camera.video.internal.encoder.o1
    public Size getResolution() {
        return this.f3820d;
    }

    public int hashCode() {
        return ((((((((((((((((((this.f3817a.hashCode() ^ 1000003) * 1000003) ^ this.f3818b) * 1000003) ^ this.f3819c.hashCode()) * 1000003) ^ this.f3820d.hashCode()) * 1000003) ^ this.f3821e) * 1000003) ^ this.f3822f.hashCode()) * 1000003) ^ this.f3823g) * 1000003) ^ this.f3824h) * 1000003) ^ this.f3825i) * 1000003) ^ this.f3826j;
    }

    @Override // androidx.camera.video.internal.encoder.o1
    public o1.a toBuilder() {
        return new b(this);
    }

    public String toString() {
        return "VideoEncoderConfig{mimeType=" + this.f3817a + ", profile=" + this.f3818b + ", inputTimebase=" + this.f3819c + ", resolution=" + this.f3820d + ", colorFormat=" + this.f3821e + ", dataSpace=" + this.f3822f + ", captureFrameRate=" + this.f3823g + ", encodeFrameRate=" + this.f3824h + ", IFrameInterval=" + this.f3825i + ", bitrate=" + this.f3826j + "}";
    }

    public e(String str, int i10, Timebase timebase, Size size, int i11, p1 p1Var, int i12, int i13, int i14, int i15) {
        this.f3817a = str;
        this.f3818b = i10;
        this.f3819c = timebase;
        this.f3820d = size;
        this.f3821e = i11;
        this.f3822f = p1Var;
        this.f3823g = i12;
        this.f3824h = i13;
        this.f3825i = i14;
        this.f3826j = i15;
    }
}
