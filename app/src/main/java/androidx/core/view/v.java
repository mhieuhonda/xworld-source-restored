package androidx.core.view;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f12741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f12742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f12743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public VelocityTracker f12744e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f12745f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12746g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12747h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12748i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f12749j;

    public interface a {
        float getCurrentVelocity(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10);
    }

    public interface b {
        void calculateFlingVelocityThresholds(Context context, int[] iArr, MotionEvent motionEvent, int i10);
    }

    public v(@NonNull Context context, @NonNull w wVar) {
        this(context, wVar, new b() { // from class: androidx.core.view.t
            @Override // androidx.core.view.v.b
            public final void calculateFlingVelocityThresholds(Context context2, int[] iArr, MotionEvent motionEvent, int i10) {
                v.c(context2, iArr, motionEvent, i10);
            }
        }, new a() { // from class: androidx.core.view.u
            @Override // androidx.core.view.v.a
            public final float getCurrentVelocity(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10) {
                return v.f(velocityTracker, motionEvent, i10);
            }
        });
    }

    public static void c(Context context, int[] iArr, MotionEvent motionEvent, int i10) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        iArr[0] = u1.getScaledMinimumFlingVelocity(context, viewConfiguration, motionEvent.getDeviceId(), i10, motionEvent.getSource());
        iArr[1] = u1.getScaledMaximumFlingVelocity(context, viewConfiguration, motionEvent.getDeviceId(), i10, motionEvent.getSource());
    }

    public static float f(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10) {
        m1.addMovement(velocityTracker, motionEvent);
        m1.computeCurrentVelocity(velocityTracker, 1000);
        return m1.getAxisVelocity(velocityTracker, i10);
    }

    public final boolean d(MotionEvent motionEvent, int i10) {
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        if (this.f12747h == source && this.f12748i == deviceId && this.f12746g == i10) {
            return false;
        }
        this.f12742c.calculateFlingVelocityThresholds(this.f12740a, this.f12749j, motionEvent, i10);
        this.f12747h = source;
        this.f12748i = deviceId;
        this.f12746g = i10;
        return true;
    }

    public final float e(MotionEvent motionEvent, int i10) {
        if (this.f12744e == null) {
            this.f12744e = VelocityTracker.obtain();
        }
        return this.f12743d.getCurrentVelocity(this.f12744e, motionEvent, i10);
    }

    public void onMotionEvent(@NonNull MotionEvent motionEvent, int i10) {
        boolean zD = d(motionEvent, i10);
        if (this.f12749j[0] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = this.f12744e;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f12744e = null;
                return;
            }
            return;
        }
        float fE = e(motionEvent, i10) * this.f12741b.getScaledScrollFactor();
        float fSignum = Math.signum(fE);
        if (zD || (fSignum != Math.signum(this.f12745f) && fSignum != 0.0f)) {
            this.f12741b.stopDifferentialMotionFling();
        }
        float fAbs = Math.abs(fE);
        int[] iArr = this.f12749j;
        if (fAbs < iArr[0]) {
            return;
        }
        float fMax = Math.max(-r6, Math.min(fE, iArr[1]));
        this.f12745f = this.f12741b.startDifferentialMotionFling(fMax) ? fMax : 0.0f;
    }

    public v(Context context, w wVar, b bVar, a aVar) {
        this.f12746g = -1;
        this.f12747h = -1;
        this.f12748i = -1;
        this.f12749j = new int[]{Integer.MAX_VALUE, 0};
        this.f12740a = context;
        this.f12741b = wVar;
        this.f12742c = bVar;
        this.f12743d = aVar;
    }
}
