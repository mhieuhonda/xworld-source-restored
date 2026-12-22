package com.tapjoy.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.tapjoy.TJContentActivity;
import com.tapjoy.TJCorePlacement;
import com.tapjoy.TapjoyErrorMessage;
import com.tapjoy.TapjoyLog;
import com.tapjoy.internal.r8;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class u6 extends g7 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static u6 f23221p;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z6 f23222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f23223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q7 f23224f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f23225g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f23226h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f23227i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Context f23228j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public r8 f23229k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Activity f23230l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public a7 f23231m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Handler f23232n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f23233o;

    public class a implements r8.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Activity f23234a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ a7 f23235b;

        public a(Activity activity, a7 a7Var) {
            this.f23234a = activity;
            this.f23235b = a7Var;
        }

        public void a(a8 a8Var) {
            if (!TextUtils.isEmpty(a8Var.f22368h)) {
                ((TJCorePlacement.f) u6.this.f22695b).a(this.f23234a, a8Var.f22368h, com.tapjoy.internal.a.a(a8Var.f22369i));
                u6.this.f22694a = true;
            } else if (!TextUtils.isEmpty(a8Var.f22367g)) {
                g7.a(this.f23234a, a8Var.f22367g);
            }
            this.f23235b.a(u6.this.f23223e, null);
            if (a8Var.f22370j) {
                u6.a(u6.this);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            u6.a(u6.this);
        }
    }

    public u6(z6 z6Var, String str, q7 q7Var, Context context) {
        this.f23222d = z6Var;
        this.f23223e = str;
        this.f23224f = q7Var;
        this.f23228j = context;
    }

    @Override // com.tapjoy.internal.g7
    public boolean a() {
        return this.f23224f.a();
    }

    @Override // com.tapjoy.internal.g7
    public void b() throws Throwable {
        Iterator<b8> it = this.f23224f.f23107a.iterator();
        while (it.hasNext()) {
            for (a8 a8Var : it.next().f22445c) {
                y7 y7Var = a8Var.f22371k;
                if (y7Var != null) {
                    y7Var.b();
                }
                y7 y7Var2 = a8Var.f22372l;
                if (y7Var2 != null) {
                    y7Var2.b();
                }
            }
        }
    }

    @Override // com.tapjoy.internal.g7
    public void a(a7 a7Var) {
        this.f23231m = a7Var;
        Activity activityA = p6.a();
        this.f23230l = activityA;
        if (activityA != null && !activityA.isFinishing()) {
            try {
                a(this.f23230l, a7Var);
                return;
            } catch (WindowManager.BadTokenException unused) {
            }
        }
        Activity activityA2 = com.tapjoy.internal.a.a(this.f23228j);
        this.f23230l = activityA2;
        if (activityA2 != null && !activityA2.isFinishing()) {
            try {
                a(this.f23230l, a7Var);
                return;
            } catch (WindowManager.BadTokenException unused2) {
            }
        }
        com.tapjoy.internal.a.a("Failed to show the content for \"%s\". No usable activity found.", this.f23223e);
        a7Var.a(this.f23223e, this.f22696c, null);
    }

    public final void a(Activity activity, a7 a7Var) {
        if (this.f23225g) {
            TapjoyLog.e("com.tapjoy.internal.u6", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.INTEGRATION_ERROR, "Content is already displayed"));
            return;
        }
        this.f23225g = true;
        this.f23226h = true;
        f23221p = this;
        this.f23229k = new r8(activity, this.f23224f, new a(activity, a7Var));
        Window window = activity.getWindow();
        r8 r8Var = this.f23229k;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1, 17);
        Window.Callback callback = window.getCallback();
        window.setCallback(null);
        window.addContentView(r8Var, layoutParams);
        window.setCallback(callback);
        this.f23227i = SystemClock.elapsedRealtime();
        z6 z6Var = this.f23222d;
        z6Var.f23475g.a(this.f23224f.f23108b);
        a7Var.d(this.f23223e);
        if (this.f23224f.f23109c > 0.0f) {
            this.f23232n = new Handler(Looper.getMainLooper());
            b bVar = new b();
            this.f23233o = bVar;
            this.f23232n.postDelayed(bVar, (long) (this.f23224f.f23109c * 1000.0f));
        }
    }

    public static /* synthetic */ void a(u6 u6Var) {
        a7 a7Var;
        if (u6Var.f23226h) {
            u6Var.f23226h = false;
            Handler handler = u6Var.f23232n;
            if (handler != null) {
                handler.removeCallbacks(u6Var.f23233o);
                u6Var.f23233o = null;
                u6Var.f23232n = null;
            }
            if (f23221p == u6Var) {
                f23221p = null;
            }
            u6Var.f23222d.a(u6Var.f23224f.f23108b, SystemClock.elapsedRealtime() - u6Var.f23227i);
            if (!u6Var.f22694a && (a7Var = u6Var.f23231m) != null) {
                a7Var.a(u6Var.f23223e, u6Var.f22696c, null);
                u6Var.f23231m = null;
            }
            ViewGroup viewGroup = (ViewGroup) u6Var.f23229k.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(u6Var.f23229k);
            }
            u6Var.f23229k = null;
            Activity activity = u6Var.f23230l;
            if (activity instanceof TJContentActivity) {
                activity.finish();
            }
            u6Var.f23230l = null;
        }
    }
}
