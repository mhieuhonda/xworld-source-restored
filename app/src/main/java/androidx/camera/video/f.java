package androidx.camera.video;

import androidx.camera.video.r;

/* JADX INFO: loaded from: classes.dex */
public final class f extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b2 f3588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.camera.video.a f3589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3590c;

    public static final class b extends r.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b2 f3591a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public androidx.camera.video.a f3592b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f3593c;

        @Override // androidx.camera.video.r.a
        public androidx.camera.video.a a() {
            androidx.camera.video.a aVar = this.f3592b;
            if (aVar != null) {
                return aVar;
            }
            throw new IllegalStateException("Property \"audioSpec\" has not been set");
        }

        @Override // androidx.camera.video.r.a
        public b2 b() {
            b2 b2Var = this.f3591a;
            if (b2Var != null) {
                return b2Var;
            }
            throw new IllegalStateException("Property \"videoSpec\" has not been set");
        }

        @Override // androidx.camera.video.r.a
        public r build() {
            String str = "";
            if (this.f3591a == null) {
                str = " videoSpec";
            }
            if (this.f3592b == null) {
                str = str + " audioSpec";
            }
            if (this.f3593c == null) {
                str = str + " outputFormat";
            }
            if (str.isEmpty()) {
                return new f(this.f3591a, this.f3592b, this.f3593c.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // androidx.camera.video.r.a
        public r.a setAudioSpec(androidx.camera.video.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null audioSpec");
            }
            this.f3592b = aVar;
            return this;
        }

        @Override // androidx.camera.video.r.a
        public r.a setOutputFormat(int i10) {
            this.f3593c = Integer.valueOf(i10);
            return this;
        }

        @Override // androidx.camera.video.r.a
        public r.a setVideoSpec(b2 b2Var) {
            if (b2Var == null) {
                throw new NullPointerException("Null videoSpec");
            }
            this.f3591a = b2Var;
            return this;
        }

        public b() {
        }

        public b(r rVar) {
            this.f3591a = rVar.getVideoSpec();
            this.f3592b = rVar.getAudioSpec();
            this.f3593c = Integer.valueOf(rVar.getOutputFormat());
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (this.f3588a.equals(rVar.getVideoSpec()) && this.f3589b.equals(rVar.getAudioSpec()) && this.f3590c == rVar.getOutputFormat()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.video.r
    public androidx.camera.video.a getAudioSpec() {
        return this.f3589b;
    }

    @Override // androidx.camera.video.r
    public int getOutputFormat() {
        return this.f3590c;
    }

    @Override // androidx.camera.video.r
    public b2 getVideoSpec() {
        return this.f3588a;
    }

    public int hashCode() {
        return ((((this.f3588a.hashCode() ^ 1000003) * 1000003) ^ this.f3589b.hashCode()) * 1000003) ^ this.f3590c;
    }

    @Override // androidx.camera.video.r
    public r.a toBuilder() {
        return new b(this);
    }

    public String toString() {
        return "MediaSpec{videoSpec=" + this.f3588a + ", audioSpec=" + this.f3589b + ", outputFormat=" + this.f3590c + "}";
    }

    public f(b2 b2Var, androidx.camera.video.a aVar, int i10) {
        this.f3588a = b2Var;
        this.f3589b = aVar;
        this.f3590c = i10;
    }
}
