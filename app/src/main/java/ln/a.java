package ln;

import android.os.Build;
import androidx.annotation.NonNull;
import pro.xworld.app.utils.v2;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a f33035a;

    public static a getInstance() {
        synchronized (a.class) {
            try {
                if (f33035a == null) {
                    f33035a = new a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f33035a;
    }

    public boolean isEnable() {
        return v2.INSTANCE.getNormalInstance().getBoolean(v2.SMARTLOOK, false) && Build.VERSION.SDK_INT != 24;
    }

    public void initSmartLook() {
    }

    public void startRecordingIfEnable() {
    }

    public void stopRecordingIfDisable() {
    }

    public void setUserIdentifier(@NonNull String str) {
    }
}
