package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import java.nio.charset.Charset;
import java.util.UUID;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: io.adjoe.core.net.if, reason: invalid class name */
/* JADX INFO: loaded from: classes6.dex */
public abstract class Cif {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f26213a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f26214b = Pattern.compile("(?:[A-Za-z][A-Za-z\\d_]*\\.)+[A-Za-z][A-Za-z\\d_]*$");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f26215c = Pattern.compile("^[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}$");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LogTag f26216d = f7.f26059a;

    public static String a() {
        return "r".toUpperCase() + "elease";
    }

    public static boolean b(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        return f26214b.matcher(str).matches();
    }

    public static boolean c(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        return f26215c.matcher(str).matches();
    }

    public static boolean d(String str) {
        if (str == null || str.length() < 36) {
            return true;
        }
        try {
            return UUID.fromString(str).equals(new UUID(0L, 0L));
        } catch (Exception e10) {
            o.a(((JoeLogger) e7.f26033a.getValue()).warn("Couldn't format GAID/uuid"), new LogTag[]{f26216d}, e10);
            return false;
        }
    }

    public static boolean a(String str) {
        return str == null || str.isEmpty();
    }

    public static boolean a(String... strArr) {
        for (String str : strArr) {
            if (a(str)) {
                return true;
            }
        }
        return false;
    }
}
