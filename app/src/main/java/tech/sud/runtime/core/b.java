package tech.sud.runtime.core;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Looper;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tech.sud.runtime.a.a;
import tech.sud.runtime.component.file.FileOperation;

/* JADX INFO: loaded from: classes8.dex */
public class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static b f46429c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public tech.sud.runtime.core.a f46430a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Activity f46432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f46433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final tech.sud.runtime.component.b.a f46434f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private tech.sud.runtime.component.c.f f46435g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private tech.sud.runtime.component.c.e f46436h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private tech.sud.runtime.component.c.a f46437i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final tech.sud.runtime.component.d.a f46438j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private tech.sud.runtime.component.c.i f46439k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final g f46440l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f46441m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private tech.sud.runtime.component.f.a f46442n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f46444p;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f46431b = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f46443o = 0;

    public static class a implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        b f46452a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f46453b;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            final Application application = activity.getApplication();
            b bVar = this.f46452a;
            if (bVar == null || !activity.equals(bVar.f46432d)) {
                return;
            }
            this.f46452a.a(new Runnable() { // from class: tech.sud.runtime.core.b.a.3
                @Override // java.lang.Runnable
                public void run() {
                    b bVar2 = a.this.f46452a;
                    if (bVar2 != null && !bVar2.f46431b) {
                        bVar2.a();
                        a.this.f46452a = null;
                    }
                    try {
                        application.unregisterActivityLifecycleCallbacks(this);
                    } catch (Exception unused) {
                    }
                }
            });
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            b bVar = this.f46452a;
            if (bVar == null || !activity.equals(bVar.f46432d)) {
                return;
            }
            this.f46452a.a(new Runnable() { // from class: tech.sud.runtime.core.b.a.2
                @Override // java.lang.Runnable
                public void run() {
                    tech.sud.runtime.component.h.f.e("SudNative", "J: onActivityPaused");
                    a aVar = a.this;
                    b bVar2 = aVar.f46452a;
                    if (bVar2 != null && !aVar.f46453b) {
                        bVar2.g();
                    }
                    a.this.f46453b = true;
                }
            });
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            b bVar = this.f46452a;
            if (bVar == null || !activity.equals(bVar.f46432d)) {
                return;
            }
            this.f46452a.a(new Runnable() { // from class: tech.sud.runtime.core.b.a.1
                @Override // java.lang.Runnable
                public void run() {
                    tech.sud.runtime.component.h.f.e("SudNative", "J: onActivityResumed");
                    a aVar = a.this;
                    b bVar2 = aVar.f46452a;
                    if (bVar2 != null && aVar.f46453b) {
                        bVar2.f();
                    }
                    a.this.f46453b = false;
                }
            });
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        private a(b bVar) {
            this.f46453b = false;
            this.f46452a = bVar;
        }
    }

    public b(Activity activity, g gVar, HashMap<String, String> map, tech.sud.runtime.component.d.a aVar) {
        int i10;
        Map.Entry<String, String> next;
        String key;
        b bVar = f46429c;
        if (bVar != null && !bVar.f46431b) {
            tech.sud.runtime.component.h.f.e("SudNative", "J: NativePlayer _currentNativePlayer != null");
            f46429c.a();
        }
        f46429c = this;
        this.f46440l = gVar;
        this.f46432d = activity;
        this.f46441m = activity.getFilesDir().getAbsolutePath();
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        String value = "";
        boolean z10 = false;
        boolean z11 = false;
        boolean zB = false;
        int iA = 0;
        boolean zB2 = false;
        boolean zB3 = false;
        boolean zB4 = false;
        boolean zB5 = false;
        boolean z12 = false;
        boolean zEquals = false;
        boolean zB6 = true;
        boolean zB7 = true;
        Integer numValueOf = null;
        int iA2 = 0;
        while (true) {
            if (!it.hasNext()) {
                if (zB6) {
                    a aVar2 = new a();
                    this.f46433e = aVar2;
                    activity.getApplication().registerActivityLifecycleCallbacks(aVar2);
                } else {
                    this.f46433e = null;
                }
                Context contextD = d();
                String packageName = contextD.getPackageName();
                this.f46440l.a("app.id", packageName);
                try {
                    PackageManager packageManager = contextD.getPackageManager();
                    try {
                        PackageInfo packageInfo = packageManager.getPackageInfo(packageName, 0);
                        this.f46440l.a("app.verName", packageInfo.versionName);
                        this.f46440l.a("app.verCode", Integer.toString(packageInfo.versionCode));
                        i10 = 0;
                        try {
                            this.f46440l.a("app.name", packageManager.getApplicationLabel(packageManager.getApplicationInfo(packageName, 0)).toString());
                        } catch (PackageManager.NameNotFoundException unused) {
                        }
                    } catch (PackageManager.NameNotFoundException unused2) {
                        i10 = 0;
                    }
                } catch (PackageManager.NameNotFoundException unused3) {
                    i10 = 0;
                }
                this.f46438j = aVar;
                if (!aVar.a("@enableConsole")) {
                    aVar.a("@enableConsole", new a.InterfaceC0679a() { // from class: tech.sud.runtime.core.b.1
                        @Override // tech.sud.runtime.a.a.InterfaceC0679a
                        public void a(String str) {
                            b.this.a(str.equals("true") ? b.this.f46430a : null);
                        }
                    });
                }
                e();
                int i11 = iA | (zB2 ? 16 : i10) | (zB3 ? 2 : i10) | (zB4 ? 64 : i10);
                int i12 = z12 ? 128 : i10;
                tech.sud.runtime.component.h.f.b("SudNative", "NativePlayer AdapterLayout");
                this.f46430a = new tech.sud.runtime.core.a(activity, i11 | i12, this.f46440l, zB, iA2, value, aVar, numValueOf);
                this.f46434f = new tech.sud.runtime.component.b.a(activity);
                this.f46435g = new tech.sud.runtime.component.c.f(this.f46440l, activity);
                if (zB5 && zB7) {
                    a(this.f46430a);
                }
                this.f46436h = new tech.sud.runtime.component.c.e(activity);
                this.f46439k = new tech.sud.runtime.component.c.i(this);
                if (zEquals) {
                    return;
                }
                this.f46437i = new tech.sud.runtime.component.c.a(this.f46440l, activity);
                return;
            }
            next = it.next();
            key = next.getKey();
            key.getClass();
            switch (key) {
                case "fps.logTime":
                    iA2 = a(next.getValue());
                    break;
                case "activityLifecycle":
                    zB6 = b(next.getValue());
                    break;
                case "transparent":
                    if (!z10) {
                        iA = a(next.getValue()) & 15;
                        break;
                    } else {
                        break;
                    }
                    break;
                case "jsConsole":
                    zB5 = b(next.getValue());
                    this.f46440l.a(key, next.getValue());
                    break;
                case "useCutout":
                    zB4 = b(next.getValue());
                    break;
                case "cachePath":
                    this.f46441m = next.getValue();
                    break;
                case "keyboardBottomOffset":
                    try {
                        numValueOf = Integer.valueOf(Integer.parseInt(next.getValue()));
                        break;
                    } catch (Exception e10) {
                        e10.printStackTrace();
                        break;
                    }
                    break;
                case "enableOrientation":
                    this.f46444p = b(next.getValue());
                    break;
                case "fullscreen":
                    zB3 = b(next.getValue());
                    z11 = true;
                    break;
                case "immersiveMode":
                    zB2 = b(next.getValue());
                    if (!z11) {
                        zB3 = zB2;
                        break;
                    } else {
                        break;
                    }
                    break;
                case "disableAudioFocus":
                    zEquals = "true".equals(next.getValue());
                    break;
                case "jsConsole.autoCreate":
                    zB7 = b(next.getValue());
                    break;
                case "fps.show":
                    zB = b(next.getValue());
                    break;
                case "sud.frameworkVersion":
                    value = next.getValue();
                    break;
                case "runtime.mode":
                    a(next.getValue());
                    this.f46440l.a(key, next.getValue());
                    z10 = true;
                    iA = 3;
                    break;
                case "sysUIVis":
                    z12 = !b(next.getValue());
                    break;
                default:
                    this.f46440l.a(key, next.getValue());
                    break;
            }
        }
    }

    private void j() {
        if (f46429c == null) {
            return;
        }
        tech.sud.runtime.component.h.f.b("SudNative", "J: Begin destroy NativePlayer");
        k();
        this.f46430a.h();
        this.f46438j.a();
        tech.sud.runtime.component.f.a aVar = this.f46442n;
        if (aVar != null) {
            aVar.c();
            this.f46442n = null;
        }
        tech.sud.runtime.component.c.e eVar = this.f46436h;
        if (eVar != null) {
            eVar.a(this.f46432d);
            this.f46436h = null;
        }
        tech.sud.runtime.component.c.f fVar = this.f46435g;
        if (fVar != null) {
            fVar.a(this.f46432d);
            this.f46435g = null;
        }
        tech.sud.runtime.component.c.i iVar = this.f46439k;
        if (iVar != null) {
            iVar.a();
            this.f46439k = null;
        }
        tech.sud.runtime.component.c.a aVar2 = this.f46437i;
        if (aVar2 != null) {
            aVar2.a();
            this.f46437i = null;
        }
        this.f46440l.a();
        try {
            if (this.f46433e != null) {
                this.f46432d.getApplication().unregisterActivityLifecycleCallbacks(this.f46433e);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (this == f46429c) {
            f46429c = null;
        }
        tech.sud.runtime.component.h.f.b("SudNative", "J: End destroy NativePlayer");
        ViewParent parent = this.f46430a.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f46430a);
        } else {
            this.f46430a.removeAllViews();
        }
    }

    private void k() {
        tech.sud.runtime.component.b.a aVar = this.f46434f;
        if (aVar != null) {
            aVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        k();
    }

    public Object emit(final int i10, final int i11, final int i12, final String str) {
        if (i10 == 1) {
            this.f46440l.b().a();
        } else {
            if (i10 != 18) {
                if (i10 == 26) {
                    this.f46430a.e().a().a(i11);
                    return null;
                }
                switch (i10) {
                    case ConstraintLayout.b.a.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                        return tech.sud.runtime.component.c.c.a((Context) this.f46432d);
                    case 30:
                        if (tech.sud.runtime.component.c.c.a((Context) this.f46432d, str)) {
                            return Boolean.TRUE;
                        }
                        return null;
                    case 31:
                        return tech.sud.runtime.component.c.c.b(this.f46432d);
                    default:
                        switch (i10) {
                            case 33:
                                return "" + ((int) (tech.sud.runtime.component.c.c.a(this.f46432d) * 10000.0f));
                            case 34:
                                if (this.f46436h.a()) {
                                    return Boolean.TRUE;
                                }
                                return null;
                            case 35:
                                return "" + tech.sud.runtime.component.c.f.b(this.f46432d);
                            default:
                                switch (i10) {
                                    case 37:
                                        if (i11 != 1) {
                                            return null;
                                        }
                                        return new tech.sud.runtime.component.g.g(this.f46440l);
                                    case 38:
                                        return this.f46440l.b().b(str);
                                    case 39:
                                        this.f46440l.b().a(i11);
                                        return null;
                                }
                        }
                }
            }
            this.f46430a.c().a(true);
        }
        a(new Runnable() { // from class: tech.sud.runtime.core.b.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    int i13 = i10;
                    if (i13 == 27) {
                        tech.sud.runtime.component.c.c.a(b.this.f46432d, i11 != 0);
                        return;
                    }
                    if (i13 == 28) {
                        tech.sud.runtime.component.c.c.a((Context) b.this.f46432d, i11);
                        return;
                    }
                    if (i13 == 32) {
                        tech.sud.runtime.component.c.c.a(b.this.f46432d, i11 * 1.0E-4f);
                        return;
                    }
                    switch (i13) {
                        case 1:
                            b.this.l();
                            break;
                        case 2:
                            if (b.this.f46434f != null) {
                                b.this.f46434f.a(str);
                            }
                            break;
                        case 3:
                            if (b.this.f46442n != null) {
                                b.this.f46442n.a(str);
                            }
                            break;
                        case 4:
                            if (b.this.f46435g != null) {
                                b.this.f46435g.a();
                            }
                            break;
                        case 5:
                            tech.sud.runtime.component.a.a aVarI = b.this.f46430a.i();
                            if (aVarI != null) {
                                aVarI.a(true);
                            }
                            break;
                        case 6:
                            JSONArray jSONArray = new JSONArray(str);
                            b.this.f46438j.a(jSONArray.opt(0).toString(), jSONArray.opt(1).toString());
                            break;
                        case 7:
                            tech.sud.runtime.component.a.a aVarI2 = b.this.f46430a.i();
                            if (aVarI2 != null) {
                                aVarI2.a(i11, str);
                            }
                            break;
                        case 8:
                            tech.sud.runtime.component.a.a aVarI3 = b.this.f46430a.i();
                            if (aVarI3 != null) {
                                aVarI3.a(i11, i12, str);
                            }
                            break;
                        case 9:
                            if (b.this.f46439k != null) {
                                b.this.f46439k.a(i11, i12);
                            }
                            break;
                        case 10:
                            if (b.this.f46439k != null) {
                                b.this.f46439k.a(i11);
                            }
                            break;
                        case 11:
                            b bVar = b.this;
                            if (!bVar.f46431b) {
                                bVar.f46430a.a().a(b.b(), i11);
                            }
                            break;
                        case 12:
                            b bVar2 = b.this;
                            if (!bVar2.f46431b) {
                                bVar2.f46430a.a().a(i11);
                            }
                            break;
                        case 13:
                            b.this.f46430a.a().a(i11, str);
                            break;
                        case 14:
                            b.this.f46430a.a().b(i11);
                            break;
                        case 15:
                            b.this.f46430a.a().c(i11);
                            break;
                        case 16:
                            b.this.f46430a.a().a(i11, i12);
                            break;
                        case 17:
                            b.this.f46430a.a().a(i11, i12 * 0.01f);
                            break;
                        case 18:
                            b.this.f46430a.c().a(false);
                            JSONArray jSONArray2 = new JSONArray(str);
                            b.this.f46430a.b().a(jSONArray2.opt(0).toString(), i11, (float) jSONArray2.optDouble(1), (float) jSONArray2.optDouble(2), jSONArray2.optBoolean(3));
                            break;
                        case 19:
                            b.this.f46430a.b().b();
                            b.this.a(new Runnable() { // from class: tech.sud.runtime.core.b.2.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    b.this.f46430a.c().b();
                                }
                            }, 500L);
                            break;
                        case 20:
                            b.this.f46430a.b().a(str, i11);
                            break;
                        case 21:
                            b.this.f46430a.b().a(str);
                            break;
                        case 22:
                            b.this.f46430a.d().a(str);
                            break;
                        case 23:
                            b.this.f46430a.d().b(str);
                            break;
                        case 24:
                            if (b.this.f46444p) {
                                tech.sud.runtime.component.c.c.a(b.this.f46432d, i11, i12);
                            }
                            break;
                        case 25:
                            if (b.this.f46444p) {
                                tech.sud.runtime.component.c.c.a(b.this.f46432d, str);
                            }
                            break;
                    }
                } catch (Exception e10) {
                    tech.sud.runtime.component.h.f.e("SudNative", "J: Async emit get: " + e10.getMessage());
                }
            }
        });
        return null;
    }

    public String[] i() {
        return new String[]{"1.2.6", JNIShell.version(0), JNIShell.version(1)};
    }

    public static Context b() {
        b bVar = f46429c;
        if (bVar == null) {
            return null;
        }
        return bVar.f46432d;
    }

    public void a() {
        this.f46431b = true;
        j();
    }

    public Activity c() {
        return this.f46432d;
    }

    public Context d() {
        return c();
    }

    public void e() {
        this.f46440l.a(this, this.f46432d.getResources().getAssets(), this.f46441m);
    }

    public void f() {
        int i10;
        if (f46429c != this || this.f46431b || (i10 = this.f46443o) == 0) {
            return;
        }
        int i11 = i10 - 1;
        this.f46443o = i11;
        if (i11 == 0) {
            this.f46430a.f();
            tech.sud.runtime.component.c.i iVar = this.f46439k;
            if (iVar != null) {
                iVar.c();
            }
            tech.sud.runtime.component.c.a aVar = this.f46437i;
            if (aVar != null) {
                aVar.c();
            }
        }
    }

    public void g() {
        if (f46429c != this || this.f46431b) {
            return;
        }
        if (this.f46443o == 0) {
            this.f46430a.g();
            tech.sud.runtime.component.c.i iVar = this.f46439k;
            if (iVar != null) {
                iVar.b();
            }
            tech.sud.runtime.component.c.a aVar = this.f46437i;
            if (aVar != null) {
                aVar.b();
            }
        }
        this.f46443o++;
    }

    public void h() {
        FileOperation.a(new File(this.f46441m + "/games/"));
    }

    public static int a(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    public static boolean b(String str) {
        if (str.compareToIgnoreCase("YES") == 0 || str.compareToIgnoreCase("TRUE") == 0) {
            return true;
        }
        return Integer.parseInt(str) != 0;
    }

    public void a(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
            return;
        }
        tech.sud.runtime.core.a aVar = this.f46430a;
        if (aVar == null) {
            this.f46432d.runOnUiThread(runnable);
        } else {
            aVar.post(runnable);
        }
    }

    public void b(String str, String str2) {
        if ("WXAudioInterruption_onChange".equals(str)) {
            this.f46440l.b(13, "1".equals(str2) ? 1 : 0);
        }
    }

    public void a(Runnable runnable, long j10) {
        if (j10 == 0) {
            a(runnable);
        } else {
            this.f46430a.postDelayed(runnable, j10);
        }
    }

    public void a(FrameLayout frameLayout) {
        tech.sud.runtime.component.f.a aVar = this.f46442n;
        if (aVar == null && frameLayout != null) {
            tech.sud.runtime.component.f.a aVar2 = new tech.sud.runtime.component.f.a(this.f46432d, frameLayout);
            this.f46442n = aVar2;
            aVar2.b();
        } else {
            if (aVar == null || frameLayout != null) {
                return;
            }
            aVar.b();
            ((FrameLayout) this.f46442n.getParent()).removeView(this.f46442n);
            this.f46442n.c();
            this.f46442n = null;
        }
    }

    public void a(String str, String str2) {
        tech.sud.runtime.component.d.a aVar = this.f46438j;
        if (aVar != null) {
            aVar.b(str, str2);
        }
    }

    public void a(String str, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("cmd", str);
            if (jSONObject != null) {
                jSONObject2.put("data", jSONObject);
            }
            a("RTGlobalEvent", jSONObject2.toString());
        } catch (JSONException unused) {
        }
    }
}
