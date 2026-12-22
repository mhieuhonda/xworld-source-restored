package androidx.camera.core.impl;

/* JADX INFO: loaded from: classes.dex */
public class w2 extends n3 {
    public w2(Object obj, boolean z10) {
        super(obj, z10);
    }

    public static <T> w2 withInitialError(Throwable th2) {
        return new w2(th2, true);
    }

    public static <T> w2 withInitialState(T t10) {
        return new w2(t10, false);
    }

    public void setError(Throwable th2) {
        c(th2);
    }

    public void setState(Object obj) {
        b(obj);
    }
}
