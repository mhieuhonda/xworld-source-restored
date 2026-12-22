package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public abstract class c0 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f1372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f1373e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f1374f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1375g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1376h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f1377i = new int[2];

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = c0.this.f1372d.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c0.this.b();
        }
    }

    public c0(View view) {
        this.f1372d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f1369a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f1370b = tapTimeout;
        this.f1371c = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    public static boolean e(View view, float f10, float f11, float f12) {
        float f13 = -f12;
        return f10 >= f13 && f11 >= f13 && f10 < ((float) (view.getRight() - view.getLeft())) + f12 && f11 < ((float) (view.getBottom() - view.getTop())) + f12;
    }

    public final void a() {
        Runnable runnable = this.f1374f;
        if (runnable != null) {
            this.f1372d.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f1373e;
        if (runnable2 != null) {
            this.f1372d.removeCallbacks(runnable2);
        }
    }

    public void b() {
        a();
        View view = this.f1372d;
        if (view.isEnabled() && !view.isLongClickable() && onForwardingStarted()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            this.f1375g = true;
        }
    }

    public final boolean c(MotionEvent motionEvent) {
        DropDownListView dropDownListView;
        View view = this.f1372d;
        androidx.appcompat.view.menu.p popup = getPopup();
        if (popup != null && popup.isShowing() && (dropDownListView = (DropDownListView) popup.getListView()) != null && dropDownListView.isShown()) {
            MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
            f(view, motionEventObtainNoHistory);
            g(dropDownListView, motionEventObtainNoHistory);
            boolean zOnForwardedEvent = dropDownListView.onForwardedEvent(motionEventObtainNoHistory, this.f1376h);
            motionEventObtainNoHistory.recycle();
            int actionMasked = motionEvent.getActionMasked();
            boolean z10 = (actionMasked == 1 || actionMasked == 3) ? false : true;
            if (zOnForwardedEvent && z10) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean d(android.view.MotionEvent r6) {
        /*
            r5 = this;
            android.view.View r0 = r5.f1372d
            boolean r1 = r0.isEnabled()
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            int r1 = r6.getActionMasked()
            if (r1 == 0) goto L41
            r3 = 1
            if (r1 == r3) goto L3d
            r4 = 2
            if (r1 == r4) goto L1a
            r6 = 3
            if (r1 == r6) goto L3d
            goto L6d
        L1a:
            int r1 = r5.f1376h
            int r1 = r6.findPointerIndex(r1)
            if (r1 < 0) goto L6d
            float r4 = r6.getX(r1)
            float r6 = r6.getY(r1)
            float r1 = r5.f1369a
            boolean r6 = e(r0, r4, r6, r1)
            if (r6 != 0) goto L6d
            r5.a()
            android.view.ViewParent r6 = r0.getParent()
            r6.requestDisallowInterceptTouchEvent(r3)
            return r3
        L3d:
            r5.a()
            goto L6d
        L41:
            int r6 = r6.getPointerId(r2)
            r5.f1376h = r6
            java.lang.Runnable r6 = r5.f1373e
            if (r6 != 0) goto L52
            androidx.appcompat.widget.c0$a r6 = new androidx.appcompat.widget.c0$a
            r6.<init>()
            r5.f1373e = r6
        L52:
            java.lang.Runnable r6 = r5.f1373e
            int r1 = r5.f1370b
            long r3 = (long) r1
            r0.postDelayed(r6, r3)
            java.lang.Runnable r6 = r5.f1374f
            if (r6 != 0) goto L65
            androidx.appcompat.widget.c0$b r6 = new androidx.appcompat.widget.c0$b
            r6.<init>()
            r5.f1374f = r6
        L65:
            java.lang.Runnable r6 = r5.f1374f
            int r1 = r5.f1371c
            long r3 = (long) r1
            r0.postDelayed(r6, r3)
        L6d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.c0.d(android.view.MotionEvent):boolean");
    }

    public final boolean f(View view, MotionEvent motionEvent) {
        view.getLocationOnScreen(this.f1377i);
        motionEvent.offsetLocation(r0[0], r0[1]);
        return true;
    }

    public final boolean g(View view, MotionEvent motionEvent) {
        view.getLocationOnScreen(this.f1377i);
        motionEvent.offsetLocation(-r0[0], -r0[1]);
        return true;
    }

    public abstract androidx.appcompat.view.menu.p getPopup();

    public boolean onForwardingStarted() {
        androidx.appcompat.view.menu.p popup = getPopup();
        if (popup == null || popup.isShowing()) {
            return true;
        }
        popup.show();
        return true;
    }

    public boolean onForwardingStopped() {
        androidx.appcompat.view.menu.p popup = getPopup();
        if (popup == null || !popup.isShowing()) {
            return true;
        }
        popup.dismiss();
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z10;
        boolean z11 = this.f1375g;
        if (z11) {
            z10 = c(motionEvent) || !onForwardingStopped();
        } else {
            z10 = d(motionEvent) && onForwardingStarted();
            if (z10) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f1372d.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f1375g = z10;
        return z10 || z11;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f1375g = false;
        this.f1376h = -1;
        Runnable runnable = this.f1373e;
        if (runnable != null) {
            this.f1372d.removeCallbacks(runnable);
        }
    }
}
