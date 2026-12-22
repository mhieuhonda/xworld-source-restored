package com.airbnb.lottie;

import android.content.Context;
import androidx.annotation.NonNull;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {
    public static boolean DBG = false;
    public static final String TAG = "LOTTIE";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f17201a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f17202b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f17203c = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static f7.e f17205e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static f7.d f17206f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile f7.g f17207g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile f7.f f17208h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static ThreadLocal f17209i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static AsyncUpdates f17204d = AsyncUpdates.AUTOMATIC;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static a7.a f17210j = new a7.b();

    public static /* synthetic */ File a(Context context) {
        return new File(context.getCacheDir(), "lottie_network_cache");
    }

    public static com.airbnb.lottie.utils.i b() {
        com.airbnb.lottie.utils.i iVar = (com.airbnb.lottie.utils.i) f17209i.get();
        if (iVar != null) {
            return iVar;
        }
        com.airbnb.lottie.utils.i iVar2 = new com.airbnb.lottie.utils.i();
        f17209i.set(iVar2);
        return iVar2;
    }

    public static void beginSection(String str) {
        if (f17201a) {
            b().beginSection(str);
        }
    }

    public static float endSection(String str) {
        if (f17201a) {
            return b().endSection(str);
        }
        return 0.0f;
    }

    public static AsyncUpdates getDefaultAsyncUpdates() {
        return f17204d;
    }

    public static boolean getDisablePathInterpolatorCache() {
        return f17203c;
    }

    public static a7.a getReducedMotionOption() {
        return f17210j;
    }

    public static boolean isTraceEnabled() {
        return f17201a;
    }

    public static f7.f networkCache(@NonNull Context context) {
        f7.f fVar;
        if (!f17202b) {
            return null;
        }
        final Context applicationContext = context.getApplicationContext();
        f7.f fVar2 = f17208h;
        if (fVar2 != null) {
            return fVar2;
        }
        synchronized (f7.f.class) {
            try {
                fVar = f17208h;
                if (fVar == null) {
                    f7.d dVar = f17206f;
                    if (dVar == null) {
                        dVar = new f7.d() { // from class: com.airbnb.lottie.c
                            @Override // f7.d
                            public final File getCacheDir() {
                                return d.a(applicationContext);
                            }
                        };
                    }
                    fVar = new f7.f(dVar);
                    f17208h = fVar;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return fVar;
    }

    @NonNull
    public static f7.g networkFetcher(@NonNull Context context) {
        f7.g gVar;
        f7.g gVar2 = f17207g;
        if (gVar2 != null) {
            return gVar2;
        }
        synchronized (f7.g.class) {
            try {
                gVar = f17207g;
                if (gVar == null) {
                    f7.f fVarNetworkCache = networkCache(context);
                    f7.e bVar = f17205e;
                    if (bVar == null) {
                        bVar = new f7.b();
                    }
                    gVar = new f7.g(fVarNetworkCache, bVar);
                    f17207g = gVar;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return gVar;
    }

    public static void setCacheProvider(f7.d dVar) {
        f7.d dVar2 = f17206f;
        if (dVar2 == null && dVar == null) {
            return;
        }
        if (dVar2 == null || !dVar2.equals(dVar)) {
            f17206f = dVar;
            f17208h = null;
        }
    }

    public static void setDefaultAsyncUpdates(AsyncUpdates asyncUpdates) {
        f17204d = asyncUpdates;
    }

    public static void setDisablePathInterpolatorCache(boolean z10) {
        f17203c = z10;
    }

    public static void setFetcher(f7.e eVar) {
        f7.e eVar2 = f17205e;
        if (eVar2 == null && eVar == null) {
            return;
        }
        if (eVar2 == null || !eVar2.equals(eVar)) {
            f17205e = eVar;
            f17207g = null;
        }
    }

    public static void setNetworkCacheEnabled(boolean z10) {
        f17202b = z10;
    }

    public static void setReducedMotionOption(a7.a aVar) {
        f17210j = aVar;
    }

    public static void setTraceEnabled(boolean z10) {
        if (f17201a == z10) {
            return;
        }
        f17201a = z10;
        if (z10 && f17209i == null) {
            f17209i = new ThreadLocal();
        }
    }
}
