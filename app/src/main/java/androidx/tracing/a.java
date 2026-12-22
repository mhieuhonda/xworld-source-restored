package androidx.tracing;

import android.os.Build;
import android.os.Trace;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f15258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Method f15259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Method f15260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Method f15261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Method f15262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f15263f;

    public static void a(String str, int i10) {
        try {
            if (f15260c == null) {
                f15260c = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
            }
            f15260c.invoke(null, Long.valueOf(f15258a), str, Integer.valueOf(i10));
        } catch (Exception e10) {
            c("asyncTraceBegin", e10);
        }
    }

    public static void b(String str, int i10) {
        try {
            if (f15261d == null) {
                f15261d = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
            }
            f15261d.invoke(null, Long.valueOf(f15258a), str, Integer.valueOf(i10));
        } catch (Exception e10) {
            c("asyncTraceEnd", e10);
        }
    }

    public static void beginAsyncSection(@NonNull String str, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            c.beginAsyncSection(f(str), i10);
        } else {
            a(f(str), i10);
        }
    }

    public static void beginSection(@NonNull String str) {
        b.beginSection(f(str));
    }

    public static void c(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (!(cause instanceof RuntimeException)) {
                throw new RuntimeException(cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static boolean d() {
        try {
            if (f15259b == null) {
                f15258a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f15259b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f15259b.invoke(null, Long.valueOf(f15258a))).booleanValue();
        } catch (Exception e10) {
            c("isTagEnabled", e10);
            return false;
        }
    }

    public static void e(String str, int i10) {
        try {
            if (f15262e == null) {
                f15262e = Trace.class.getMethod("traceCounter", Long.TYPE, String.class, Integer.TYPE);
            }
            f15262e.invoke(null, Long.valueOf(f15258a), str, Integer.valueOf(i10));
        } catch (Exception e10) {
            c("traceCounter", e10);
        }
    }

    public static void endAsyncSection(@NonNull String str, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            c.endAsyncSection(f(str), i10);
        } else {
            b(f(str), i10);
        }
    }

    public static void endSection() {
        b.endSection();
    }

    public static String f(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }

    public static void forceEnableAppTracing() {
        if (Build.VERSION.SDK_INT < 31) {
            try {
                if (f15263f) {
                    return;
                }
                f15263f = true;
                Trace.class.getMethod("setAppTracingAllowed", Boolean.TYPE).invoke(null, Boolean.TRUE);
            } catch (Exception e10) {
                c("setAppTracingAllowed", e10);
            }
        }
    }

    public static boolean isEnabled() {
        return Build.VERSION.SDK_INT >= 29 ? c.isEnabled() : d();
    }

    public static void setCounter(@NonNull String str, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            c.setCounter(f(str), i10);
        } else {
            e(f(str), i10);
        }
    }
}
