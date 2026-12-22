package d3;

import androidx.camera.core.impl.w1;
import d3.a;
import d3.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends c {

    public static abstract class a extends c.a {
        @Override // d3.c.a
        public abstract g build();

        public abstract a setCompatibleVideoProfile(w1.c cVar);
    }

    public static a builder(String str) {
        return (a) new a.b().setMimeType(str).setProfile(-1);
    }

    public abstract w1.c getCompatibleVideoProfile();
}
