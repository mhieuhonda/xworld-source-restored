package pl.droidsonroids.gif;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f37661a;

    public static Context a() {
        if (f37661a == null) {
            try {
                f37661a = (Context) Class.forName("android.app.ActivityThread").getDeclaredMethod("currentApplication", null).invoke(null, null);
            } catch (Exception e10) {
                throw new IllegalStateException("LibraryLoader not initialized. Call LibraryLoader.initialize() before using library classes.", e10);
            }
        }
        return f37661a;
    }

    public static void b() {
        try {
            System.loadLibrary("pl_droidsonroids_gif");
        } catch (UnsatisfiedLinkError unused) {
            pl.droidsonroids.relinker.b.loadLibrary(a(), "pl_droidsonroids_gif");
        }
    }

    public static void initialize(@NonNull Context context) {
        f37661a = context.getApplicationContext();
    }
}
