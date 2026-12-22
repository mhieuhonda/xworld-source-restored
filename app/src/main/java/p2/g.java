package p2;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static boolean mustPlayShutterSound() {
        return Build.VERSION.SDK_INT >= 33 ? h.a() : i.a();
    }
}
