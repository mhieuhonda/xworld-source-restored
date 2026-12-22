package androidx.camera.camera2.internal.compat;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import androidx.camera.camera2.internal.compat.q0;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class r0 {
    public static q0.b a(Context context, Handler handler) {
        int i10 = Build.VERSION.SDK_INT;
        return i10 >= 30 ? new u0(context) : i10 >= 29 ? new t0(context) : i10 >= 28 ? s0.b(context) : v0.a(context, handler);
    }
}
