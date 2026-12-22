package androidx.viewpager2.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewPager2 f15611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f15612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RecyclerView f15613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public VelocityTracker f15614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f15615e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f15616f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f15617g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f15618h;

    public c(ViewPager2 viewPager2, e eVar, RecyclerView recyclerView) {
        this.f15611a = viewPager2;
        this.f15612b = eVar;
        this.f15613c = recyclerView;
    }

    public final void a(long j10, int i10, float f10, float f11) {
        MotionEvent motionEventObtain = MotionEvent.obtain(this.f15618h, j10, i10, f10, f11, 0);
        this.f15614d.addMovement(motionEventObtain);
        motionEventObtain.recycle();
    }

    public boolean b() {
        if (this.f15612b.g()) {
            return false;
        }
        this.f15617g = 0;
        this.f15616f = 0;
        this.f15618h = SystemClock.uptimeMillis();
        c();
        this.f15612b.k();
        if (!this.f15612b.i()) {
            this.f15613c.stopScroll();
        }
        a(this.f15618h, 0, 0.0f, 0.0f);
        return true;
    }

    public final void c() {
        VelocityTracker velocityTracker = this.f15614d;
        if (velocityTracker != null) {
            velocityTracker.clear();
        } else {
            this.f15614d = VelocityTracker.obtain();
            this.f15615e = ViewConfiguration.get(this.f15611a.getContext()).getScaledMaximumFlingVelocity();
        }
    }

    public boolean d() {
        if (!this.f15612b.h()) {
            return false;
        }
        this.f15612b.m();
        VelocityTracker velocityTracker = this.f15614d;
        velocityTracker.computeCurrentVelocity(1000, this.f15615e);
        if (this.f15613c.fling((int) velocityTracker.getXVelocity(), (int) velocityTracker.getYVelocity())) {
            return true;
        }
        this.f15611a.h();
        return true;
    }

    public boolean e(float f10) {
        if (!this.f15612b.h()) {
            return false;
        }
        float f11 = this.f15616f - f10;
        this.f15616f = f11;
        int iRound = Math.round(f11 - this.f15617g);
        this.f15617g += iRound;
        long jUptimeMillis = SystemClock.uptimeMillis();
        boolean z10 = this.f15611a.getOrientation() == 0;
        int i10 = z10 ? iRound : 0;
        int i11 = z10 ? 0 : iRound;
        float f12 = z10 ? this.f15616f : 0.0f;
        float f13 = z10 ? 0.0f : this.f15616f;
        this.f15613c.scrollBy(i10, i11);
        a(jUptimeMillis, 2, f12, f13);
        return true;
    }

    public boolean f() {
        return this.f15612b.h();
    }
}
