package androidx.camera.video.internal.audio;

import androidx.camera.video.internal.audio.a;

/* JADX INFO: loaded from: classes.dex */
public final class v extends androidx.camera.video.internal.audio.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3708e;

    public static final class b extends a.AbstractC0026a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Integer f3709a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f3710b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f3711c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Integer f3712d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Integer f3713e;

        @Override // androidx.camera.video.internal.audio.a.AbstractC0026a
        public androidx.camera.video.internal.audio.a a() {
            String str = "";
            if (this.f3709a == null) {
                str = " audioSource";
            }
            if (this.f3710b == null) {
                str = str + " captureSampleRate";
            }
            if (this.f3711c == null) {
                str = str + " encodeSampleRate";
            }
            if (this.f3712d == null) {
                str = str + " channelCount";
            }
            if (this.f3713e == null) {
                str = str + " audioFormat";
            }
            if (str.isEmpty()) {
                return new v(this.f3709a.intValue(), this.f3710b.intValue(), this.f3711c.intValue(), this.f3712d.intValue(), this.f3713e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // androidx.camera.video.internal.audio.a.AbstractC0026a
        public a.AbstractC0026a setAudioFormat(int i10) {
            this.f3713e = Integer.valueOf(i10);
            return this;
        }

        @Override // androidx.camera.video.internal.audio.a.AbstractC0026a
        public a.AbstractC0026a setAudioSource(int i10) {
            this.f3709a = Integer.valueOf(i10);
            return this;
        }

        @Override // androidx.camera.video.internal.audio.a.AbstractC0026a
        public a.AbstractC0026a setCaptureSampleRate(int i10) {
            this.f3710b = Integer.valueOf(i10);
            return this;
        }

        @Override // androidx.camera.video.internal.audio.a.AbstractC0026a
        public a.AbstractC0026a setChannelCount(int i10) {
            this.f3712d = Integer.valueOf(i10);
            return this;
        }

        @Override // androidx.camera.video.internal.audio.a.AbstractC0026a
        public a.AbstractC0026a setEncodeSampleRate(int i10) {
            this.f3711c = Integer.valueOf(i10);
            return this;
        }

        public b() {
        }

        public b(androidx.camera.video.internal.audio.a aVar) {
            this.f3709a = Integer.valueOf(aVar.getAudioSource());
            this.f3710b = Integer.valueOf(aVar.getCaptureSampleRate());
            this.f3711c = Integer.valueOf(aVar.getEncodeSampleRate());
            this.f3712d = Integer.valueOf(aVar.getChannelCount());
            this.f3713e = Integer.valueOf(aVar.getAudioFormat());
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof androidx.camera.video.internal.audio.a) {
            androidx.camera.video.internal.audio.a aVar = (androidx.camera.video.internal.audio.a) obj;
            if (this.f3704a == aVar.getAudioSource() && this.f3705b == aVar.getCaptureSampleRate() && this.f3706c == aVar.getEncodeSampleRate() && this.f3707d == aVar.getChannelCount() && this.f3708e == aVar.getAudioFormat()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.video.internal.audio.a
    public int getAudioFormat() {
        return this.f3708e;
    }

    @Override // androidx.camera.video.internal.audio.a
    public int getAudioSource() {
        return this.f3704a;
    }

    @Override // androidx.camera.video.internal.audio.a
    public int getCaptureSampleRate() {
        return this.f3705b;
    }

    @Override // androidx.camera.video.internal.audio.a
    public int getChannelCount() {
        return this.f3707d;
    }

    @Override // androidx.camera.video.internal.audio.a
    public int getEncodeSampleRate() {
        return this.f3706c;
    }

    public int hashCode() {
        return ((((((((this.f3704a ^ 1000003) * 1000003) ^ this.f3705b) * 1000003) ^ this.f3706c) * 1000003) ^ this.f3707d) * 1000003) ^ this.f3708e;
    }

    @Override // androidx.camera.video.internal.audio.a
    public a.AbstractC0026a toBuilder() {
        return new b(this);
    }

    public String toString() {
        return "AudioSettings{audioSource=" + this.f3704a + ", captureSampleRate=" + this.f3705b + ", encodeSampleRate=" + this.f3706c + ", channelCount=" + this.f3707d + ", audioFormat=" + this.f3708e + "}";
    }

    public v(int i10, int i11, int i12, int i13, int i14) {
        this.f3704a = i10;
        this.f3705b = i11;
        this.f3706c = i12;
        this.f3707d = i13;
        this.f3708e = i14;
    }
}
