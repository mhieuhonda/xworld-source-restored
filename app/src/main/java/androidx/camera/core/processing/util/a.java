package androidx.camera.core.processing.util;

import androidx.camera.core.processing.util.d;

/* JADX INFO: loaded from: classes.dex */
public final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3309d;

    public static final class b extends d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f3310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f3311b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f3312c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f3313d;

        @Override // androidx.camera.core.processing.util.d.a
        public d build() {
            String str = "";
            if (this.f3310a == null) {
                str = " glVersion";
            }
            if (this.f3311b == null) {
                str = str + " eglVersion";
            }
            if (this.f3312c == null) {
                str = str + " glExtensions";
            }
            if (this.f3313d == null) {
                str = str + " eglExtensions";
            }
            if (str.isEmpty()) {
                return new a(this.f3310a, this.f3311b, this.f3312c, this.f3313d);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // androidx.camera.core.processing.util.d.a
        public d.a setEglExtensions(String str) {
            if (str == null) {
                throw new NullPointerException("Null eglExtensions");
            }
            this.f3313d = str;
            return this;
        }

        @Override // androidx.camera.core.processing.util.d.a
        public d.a setEglVersion(String str) {
            if (str == null) {
                throw new NullPointerException("Null eglVersion");
            }
            this.f3311b = str;
            return this;
        }

        @Override // androidx.camera.core.processing.util.d.a
        public d.a setGlExtensions(String str) {
            if (str == null) {
                throw new NullPointerException("Null glExtensions");
            }
            this.f3312c = str;
            return this;
        }

        @Override // androidx.camera.core.processing.util.d.a
        public d.a setGlVersion(String str) {
            if (str == null) {
                throw new NullPointerException("Null glVersion");
            }
            this.f3310a = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f3306a.equals(dVar.getGlVersion()) && this.f3307b.equals(dVar.getEglVersion()) && this.f3308c.equals(dVar.getGlExtensions()) && this.f3309d.equals(dVar.getEglExtensions())) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.processing.util.d
    public String getEglExtensions() {
        return this.f3309d;
    }

    @Override // androidx.camera.core.processing.util.d
    public String getEglVersion() {
        return this.f3307b;
    }

    @Override // androidx.camera.core.processing.util.d
    public String getGlExtensions() {
        return this.f3308c;
    }

    @Override // androidx.camera.core.processing.util.d
    public String getGlVersion() {
        return this.f3306a;
    }

    public int hashCode() {
        return ((((((this.f3306a.hashCode() ^ 1000003) * 1000003) ^ this.f3307b.hashCode()) * 1000003) ^ this.f3308c.hashCode()) * 1000003) ^ this.f3309d.hashCode();
    }

    public String toString() {
        return "GraphicDeviceInfo{glVersion=" + this.f3306a + ", eglVersion=" + this.f3307b + ", glExtensions=" + this.f3308c + ", eglExtensions=" + this.f3309d + "}";
    }

    public a(String str, String str2, String str3, String str4) {
        this.f3306a = str;
        this.f3307b = str2;
        this.f3308c = str3;
        this.f3309d = str4;
    }
}
