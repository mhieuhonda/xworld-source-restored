package androidx.core.os;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import androidx.annotation.NonNull;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f12502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Method f12503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Method f12504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Method f12505d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Method f12506e;

    public static class a {
        public static void a(String str, int i10) {
            Trace.beginAsyncSection(str, i10);
        }

        public static void b(String str, int i10) {
            Trace.endAsyncSection(str, i10);
        }

        public static boolean c() {
            return Trace.isEnabled();
        }

        public static void d(String str, long j10) {
            Trace.setCounter(str, j10);
        }
    }

    static {
        if (Build.VERSION.SDK_INT < 29) {
            try {
                f12502a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                Class cls = Long.TYPE;
                f12503b = Trace.class.getMethod("isTagEnabled", cls);
                Class cls2 = Integer.TYPE;
                f12504c = Trace.class.getMethod("asyncTraceBegin", cls, String.class, cls2);
                f12505d = Trace.class.getMethod("asyncTraceEnd", cls, String.class, cls2);
                f12506e = Trace.class.getMethod("traceCounter", cls, String.class, cls2);
            } catch (Exception e10) {
                Log.i("TraceCompat", "Unable to initialize via reflection.", e10);
            }
        }
    }

    public static void beginAsyncSection(@NonNull String str, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            a.a(str, i10);
        } else {
            try {
                f12504c.invoke(null, Long.valueOf(f12502a), str, Integer.valueOf(i10));
            } catch (Exception unused) {
            }
        }
    }

    public static void beginSection(@NonNull String str) {
        Trace.beginSection(str);
    }

    public static void endAsyncSection(@NonNull String str, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            a.b(str, i10);
        } else {
            try {
                f12505d.invoke(null, Long.valueOf(f12502a), str, Integer.valueOf(i10));
            } catch (Exception unused) {
            }
        }
    }

    public static void endSection() {
        Trace.endSection();
    }

    public static boolean isEnabled() {
        if (Build.VERSION.SDK_INT >= 29) {
            return a.c();
        }
        try {
            return ((Boolean) f12503b.invoke(null, Long.valueOf(f12502a))).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    public static void setCounter(@NonNull String str, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            a.d(str, i10);
        } else {
            try {
                f12506e.invoke(null, Long.valueOf(f12502a), str, Integer.valueOf(i10));
            } catch (Exception unused) {
            }
        }
    }
}
