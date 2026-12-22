package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.SurfaceConfig;
import androidx.camera.core.impl.c3;
import androidx.camera.core.impl.p3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class ExtraSupportedSurfaceCombinationsQuirk implements c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p3 f1855a = a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p3 f1856b = b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set f1857c = new HashSet(Arrays.asList("PIXEL 6", "PIXEL 6 PRO", "PIXEL 7", "PIXEL 7 PRO", "PIXEL 8", "PIXEL 8 PRO", "PIXEL 9", "PIXEL 9 PRO", "PIXEL 9 PRO XL", "PIXEL 9 PRO FOLD"));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set f1858d = new HashSet(Arrays.asList("SM-S921", "SC-51E", "SCG25", "SM-S926", "SM-S928", "SC-52E", "SCG26", "SM-S931", "SM-S936", "SM-S937", "SM-S938", "SCG31", "SCG32", "SC-51F", "SC-52F"));

    public static p3 a() {
        p3 p3Var = new p3();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.YUV;
        p3Var.addSurfaceConfig(SurfaceConfig.create(configType, SurfaceConfig.ConfigSize.VGA));
        p3Var.addSurfaceConfig(SurfaceConfig.create(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.PREVIEW));
        p3Var.addSurfaceConfig(SurfaceConfig.create(configType, SurfaceConfig.ConfigSize.MAXIMUM));
        return p3Var;
    }

    public static p3 b() {
        p3 p3Var = new p3();
        SurfaceConfig.ConfigType configType = SurfaceConfig.ConfigType.PRIV;
        p3Var.addSurfaceConfig(SurfaceConfig.create(configType, SurfaceConfig.ConfigSize.PREVIEW));
        p3Var.addSurfaceConfig(SurfaceConfig.create(configType, SurfaceConfig.ConfigSize.VGA));
        p3Var.addSurfaceConfig(SurfaceConfig.create(SurfaceConfig.ConfigType.YUV, SurfaceConfig.ConfigSize.MAXIMUM));
        return p3Var;
    }

    public static boolean d() {
        String str = Build.DEVICE;
        return "heroqltevzw".equalsIgnoreCase(str) || "heroqltetmo".equalsIgnoreCase(str);
    }

    public static boolean e() {
        return d() || f() || g();
    }

    public static boolean f() {
        if (!"google".equalsIgnoreCase(Build.BRAND)) {
            return false;
        }
        return f1857c.contains(Build.MODEL.toUpperCase(Locale.US));
    }

    public static boolean g() {
        if (!"samsung".equalsIgnoreCase(Build.BRAND)) {
            return false;
        }
        String upperCase = Build.MODEL.toUpperCase(Locale.US);
        Iterator it = f1858d.iterator();
        while (it.hasNext()) {
            if (upperCase.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public final List c(String str) {
        ArrayList arrayList = new ArrayList();
        if (str.equals("1")) {
            arrayList.add(f1855a);
        }
        return arrayList;
    }

    public List<p3> getExtraSupportedSurfaceCombinations(String str) {
        return d() ? c(str) : (f() || g()) ? Collections.singletonList(f1856b) : Collections.EMPTY_LIST;
    }
}
