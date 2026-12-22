package androidx.appcompat.widget;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.q1;
import androidx.core.view.u1;

/* JADX INFO: loaded from: classes.dex */
public class u0 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static u0 f1536k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static u0 f1537l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f1538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f1539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Runnable f1541d = new Runnable() { // from class: androidx.appcompat.widget.s0
        @Override // java.lang.Runnable
        public final void run() {
            this.f1534a.g(false);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Runnable f1542e = new Runnable() { // from class: androidx.appcompat.widget.t0
        @Override // java.lang.Runnable
        public final void run() {
            this.f1535a.d();
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1543f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1544g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public v0 f1545h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1546i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1547j;

    public u0(View view, CharSequence charSequence) {
        this.f1538a = view;
        this.f1539b = charSequence;
        this.f1540c = u1.getScaledHoverSlop(ViewConfiguration.get(view.getContext()));
        c();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void f(u0 u0Var) {
        u0 u0Var2 = f1536k;
        if (u0Var2 != null) {
            u0Var2.b();
        }
        f1536k = u0Var;
        if (u0Var != null) {
            u0Var.e();
        }
    }

    public static void setTooltipText(View view, CharSequence charSequence) {
        u0 u0Var = f1536k;
        if (u0Var != null && u0Var.f1538a == view) {
            f(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new u0(view, charSequence);
            return;
        }
        u0 u0Var2 = f1537l;
        if (u0Var2 != null && u0Var2.f1538a == view) {
            u0Var2.d();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    public final void b() {
        this.f1538a.removeCallbacks(this.f1541d);
    }

    public final void c() {
        this.f1547j = true;
    }

    public void d() {
        if (f1537l == this) {
            f1537l = null;
            v0 v0Var = this.f1545h;
            if (v0Var != null) {
                v0Var.c();
                this.f1545h = null;
                c();
                this.f1538a.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f1536k == this) {
            f(null);
        }
        this.f1538a.removeCallbacks(this.f1542e);
    }

    public final void e() {
        this.f1538a.postDelayed(this.f1541d, ViewConfiguration.getLongPressTimeout());
    }

    public void g(boolean z10) {
        long longPressTimeout;
        long j10;
        long j11;
        if (this.f1538a.isAttachedToWindow()) {
            f(null);
            u0 u0Var = f1537l;
            if (u0Var != null) {
                u0Var.d();
            }
            f1537l = this;
            this.f1546i = z10;
            v0 v0Var = new v0(this.f1538a.getContext());
            this.f1545h = v0Var;
            v0Var.e(this.f1538a, this.f1543f, this.f1544g, this.f1546i, this.f1539b);
            this.f1538a.addOnAttachStateChangeListener(this);
            if (this.f1546i) {
                j11 = 2500;
            } else {
                if ((q1.getWindowSystemUiVisibility(this.f1538a) & 1) == 1) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j10 = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j10 = 15000;
                }
                j11 = j10 - longPressTimeout;
            }
            this.f1538a.removeCallbacks(this.f1542e);
            this.f1538a.postDelayed(this.f1542e, j11);
        }
    }

    public final boolean h(MotionEvent motionEvent) {
        int x10 = (int) motionEvent.getX();
        int y10 = (int) motionEvent.getY();
        if (!this.f1547j && Math.abs(x10 - this.f1543f) <= this.f1540c && Math.abs(y10 - this.f1544g) <= this.f1540c) {
            return false;
        }
        this.f1543f = x10;
        this.f1544g = y10;
        this.f1547j = false;
        return true;
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f1545h != null && this.f1546i) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f1538a.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                c();
                d();
            }
        } else if (this.f1538a.isEnabled() && this.f1545h == null && h(motionEvent)) {
            f(this);
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f1543f = view.getWidth() / 2;
        this.f1544g = view.getHeight() / 2;
        g(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        d();
    }
}
