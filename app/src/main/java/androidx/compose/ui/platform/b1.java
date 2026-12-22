package androidx.compose.ui.platform;

import android.os.Looper;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b1 {
    public static final boolean a() {
        return Looper.myLooper() == Looper.getMainLooper();
    }
}
