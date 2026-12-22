package androidx.camera.core.processing.util;

import androidx.camera.core.processing.util.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    public static abstract class a {
        public abstract d build();

        public abstract a setEglExtensions(String str);

        public abstract a setEglVersion(String str);

        public abstract a setGlExtensions(String str);

        public abstract a setGlVersion(String str);
    }

    public static a builder() {
        return new a.b().setGlVersion("0.0").setEglVersion("0.0").setGlExtensions("").setEglExtensions("");
    }

    public abstract String getEglExtensions();

    public abstract String getEglVersion();

    public abstract String getGlExtensions();

    public abstract String getGlVersion();
}
