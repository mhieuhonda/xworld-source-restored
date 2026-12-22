package tech.sud.runtime.component.c;

import android.os.Build;

/* JADX INFO: loaded from: classes8.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a f46136a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f46137b = false;

    public enum a {
        huawei,
        xiaomi,
        vivo,
        oppo,
        samsung,
        smartisan,
        unknown
    }

    public static a a() {
        a aVar = f46136a;
        if (aVar != null) {
            return aVar;
        }
        f46136a = a.unknown;
        String lowerCase = Build.MANUFACTURER.toLowerCase();
        if (lowerCase.contains("huawei")) {
            f46136a = a.huawei;
        } else if (lowerCase.contains("xiaomi")) {
            f46136a = a.xiaomi;
        } else if (lowerCase.contains("vivo")) {
            f46137b = true;
            f46136a = a.vivo;
        } else if (lowerCase.contains("oppo")) {
            f46137b = true;
            f46136a = a.oppo;
        } else if (lowerCase.contains("samsung")) {
            f46136a = a.samsung;
        } else if (lowerCase.contains("smartisan")) {
            f46136a = a.smartisan;
        }
        return f46136a;
    }

    public static boolean b() {
        return f46136a == a.smartisan;
    }
}
