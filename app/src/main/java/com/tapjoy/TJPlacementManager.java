package com.tapjoy;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.tapjoy.internal.a;
import com.tapjoy.internal.e7;
import com.tapjoy.internal.n0;
import com.tapjoy.internal.t6;
import com.tapjoy.internal.u6;
import com.tapjoy.internal.w1;

/* JADX INFO: loaded from: classes6.dex */
public class TJPlacementManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n0<String, TJCorePlacement> f22125a = new n0<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f22126b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f22127c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f22128d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f22129e = 3;

    public static TJPlacement a(String str, String str2, String str3, TJPlacementListener tJPlacementListener) {
        TJPlacement tJPlacement;
        synchronized (f22125a) {
            tJPlacement = new TJPlacement(a(str, str2, str3, false, false), tJPlacementListener);
        }
        return tJPlacement;
    }

    public static boolean canCachePlacement() {
        return getCachedPlacementCount() < getCachedPlacementLimit();
    }

    public static boolean canPreRenderPlacement() {
        return getPreRenderedPlacementCount() < getPreRenderedPlacementLimit();
    }

    public static TJPlacement createPlacement(Context context, String str, boolean z10, TJPlacementListener tJPlacementListener) {
        TJCorePlacement tJCorePlacementA = a(str, (String) null, (String) null, z10, false);
        tJCorePlacementA.a(z10);
        tJCorePlacementA.setContext(context);
        return new TJPlacement(tJCorePlacementA, tJPlacementListener);
    }

    public static void decrementPlacementCacheCount() {
        int i10 = f22126b - 1;
        f22126b = i10;
        if (i10 < 0) {
            f22126b = 0;
        }
        printPlacementCacheInformation();
    }

    public static void decrementPlacementPreRenderCount() {
        int i10 = f22127c - 1;
        f22127c = i10;
        if (i10 < 0) {
            f22127c = 0;
        }
    }

    public static void dismissContentShowing(boolean z10) {
        TJAdUnitActivity tJAdUnitActivity;
        if (z10 && (tJAdUnitActivity = TJAdUnitActivity.f21956l) != null) {
            tJAdUnitActivity.a(true);
        }
        e7 e7Var = e7.f22612l;
        if (e7Var != null) {
            e7Var.c();
        }
        u6 u6Var = u6.f23221p;
        if (u6Var != null) {
            t6 t6Var = new t6(u6Var);
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper == null || mainLooper.getThread() != Thread.currentThread()) {
                a.b().post(t6Var);
            } else {
                t6Var.run();
            }
        }
    }

    public static int getCachedPlacementCount() {
        return f22126b;
    }

    public static int getCachedPlacementLimit() {
        return f22128d;
    }

    public static int getPreRenderedPlacementCount() {
        return f22127c;
    }

    public static int getPreRenderedPlacementLimit() {
        return f22129e;
    }

    public static void incrementPlacementCacheCount() {
        int i10 = f22126b + 1;
        f22126b = i10;
        int i11 = f22128d;
        if (i10 > i11) {
            f22126b = i11;
        }
        printPlacementCacheInformation();
    }

    public static void incrementPlacementPreRenderCount() {
        int i10 = f22127c + 1;
        f22127c = i10;
        int i11 = f22129e;
        if (i10 > i11) {
            f22127c = i11;
        }
    }

    public static void printPlacementCacheInformation() {
        StringBuilder sbA = w1.a("Space available in placement cache: ");
        sbA.append(f22126b);
        sbA.append(" out of ");
        sbA.append(f22128d);
        TapjoyLog.i("TJPlacementManager", sbA.toString());
    }

    public static void printPlacementPreRenderInformation() {
        StringBuilder sbA = w1.a("Space available for placement pre-render: ");
        sbA.append(f22127c);
        sbA.append(" out of ");
        sbA.append(f22129e);
        TapjoyLog.i("TJPlacementManager", sbA.toString());
    }

    public static void setCachedPlacementLimit(int i10) {
        f22128d = i10;
    }

    public static void setPreRenderedPlacementLimit(int i10) {
        f22129e = i10;
    }

    public static TJPlacement a(String str, String str2, String str3, TJPlacementListener tJPlacementListener, boolean z10) {
        TJPlacement tJPlacement;
        synchronized (f22125a) {
            tJPlacement = new TJPlacement(a(str, str2, str3, false, z10), tJPlacementListener);
        }
        return tJPlacement;
    }

    public static TJCorePlacement a(String str) {
        TJCorePlacement tJCorePlacement;
        n0<String, TJCorePlacement> n0Var = f22125a;
        synchronized (n0Var) {
            tJCorePlacement = n0Var.get(str);
        }
        return tJCorePlacement;
    }

    public static TJCorePlacement a(String str, String str2, String str3, boolean z10, boolean z11) {
        TJCorePlacement tJCorePlacementA;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(z10 ? "!SYSTEM!" : "");
        sb2.append(!TextUtils.isEmpty(str) ? str : "");
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        sb2.append(str2);
        if (TextUtils.isEmpty(str3)) {
            str3 = "";
        }
        sb2.append(str3);
        sb2.append(Boolean.toString(z11));
        String string = sb2.toString();
        TapjoyLog.d("TJPlacementManager", "TJCorePlacement key=" + string);
        n0<String, TJCorePlacement> n0Var = f22125a;
        synchronized (n0Var) {
            try {
                tJCorePlacementA = a(string);
                if (tJCorePlacementA == null) {
                    tJCorePlacementA = new TJCorePlacement(str, string, z11);
                    n0Var.put(string, tJCorePlacementA);
                    TapjoyLog.d("TJPlacementManager", "Created TJCorePlacement with GUID: " + tJCorePlacementA.b());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return tJCorePlacementA;
    }
}
