package androidx.camera.core.impl.utils;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile Handler f2970a;

    public static Handler getInstance() {
        if (f2970a != null) {
            return f2970a;
        }
        synchronized (n.class) {
            try {
                if (f2970a == null) {
                    f2970a = androidx.core.os.h.createAsync(Looper.getMainLooper());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f2970a;
    }
}
