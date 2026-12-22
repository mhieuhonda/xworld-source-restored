package pro.xworld.app.views;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes8.dex */
public class FloatingMagnetView extends FrameLayout {
    public static final int MARGIN_EDGE = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f41873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f41874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f41875c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f41876d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f41877e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f41878f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f41879g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f41880h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f41881i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f41882j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f41883k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f41884l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f41885m;
    protected b mMoveAnimator;
    protected int mScreenWidth;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f41886n;

    public interface a {
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Handler f41887a = new Handler(Looper.getMainLooper());

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f41888b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f41889c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f41890d;

        public b() {
        }

        public void b(float f10, float f11) {
            this.f41888b = f10;
            this.f41889c = f11;
            this.f41890d = System.currentTimeMillis();
            this.f41887a.post(this);
        }

        public final void c() {
            this.f41887a.removeCallbacks(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FloatingMagnetView.this.getRootView() == null || FloatingMagnetView.this.getRootView().getParent() == null) {
                return;
            }
            float fMin = Math.min(1.0f, (System.currentTimeMillis() - this.f41890d) / 400.0f);
            FloatingMagnetView.this.h((this.f41888b - FloatingMagnetView.this.getX()) * fMin, (this.f41889c - FloatingMagnetView.this.getY()) * fMin);
            if (fMin < 1.0f) {
                this.f41887a.post(this);
            }
        }
    }

    public FloatingMagnetView(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void a(FloatingMagnetView floatingMagnetView, boolean z10) {
        floatingMagnetView.updateSize();
        floatingMagnetView.moveToEdge(floatingMagnetView.f41880h, z10);
    }

    public final void c(MotionEvent motionEvent) {
        this.f41875c = getX();
        this.f41876d = getY();
        this.f41873a = motionEvent.getRawX();
        this.f41874b = motionEvent.getRawY();
        this.f41877e = System.currentTimeMillis();
    }

    public final void d() {
        this.f41881i = 0.0f;
    }

    public void dealClickEvent() {
    }

    public void dealDownEvent() {
    }

    public void dealUpEvent() {
    }

    public final void e() {
        this.mMoveAnimator = new b();
        this.f41879g = getStatusBarHeight();
        setClickable(true);
    }

    public final void f(MotionEvent motionEvent) {
        c(motionEvent);
        updateSize();
        this.mMoveAnimator.c();
    }

    public final void g(boolean z10) {
        if (z10) {
            this.f41881i = getY();
        }
    }

    public int getStatusBarHeight() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public final void h(float f10, float f11) {
        setX(getX() + f10);
        setY(getY() + f11);
    }

    public final void i(MotionEvent motionEvent) {
        if (this.f41882j) {
            float rawX = (this.f41875c + motionEvent.getRawX()) - this.f41873a;
            if (rawX < 0.0f) {
                rawX = 0.0f;
            }
            int i10 = this.mScreenWidth;
            if (rawX > i10) {
                rawX = i10;
            }
            setX(rawX);
            float rawY = (this.f41876d + motionEvent.getRawY()) - this.f41874b;
            int i11 = this.f41879g;
            int i12 = this.f41884l;
            if (rawY < i11 + i12) {
                rawY = i11 + i12;
            }
            if (rawY > (this.f41878f - getHeight()) - this.f41885m) {
                rawY = (this.f41878f - getHeight()) - this.f41885m;
            }
            setY(rawY);
        }
    }

    public boolean isNearestLeft() {
        boolean z10 = getX() < ((float) (this.mScreenWidth / 2));
        this.f41880h = z10;
        return z10;
    }

    public boolean isOnClickEvent() {
        return System.currentTimeMillis() - this.f41877e < 150;
    }

    public void moveToEdge() {
        if (this.f41882j) {
            moveToEdge(isNearestLeft(), false);
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (getParent() != null) {
            final boolean z10 = configuration.orientation == 2;
            g(z10);
            ((ViewGroup) getParent()).post(new Runnable() { // from class: pro.xworld.app.views.w
                @Override // java.lang.Runnable
                public final void run() {
                    FloatingMagnetView.a(this.f42909a, z10);
                }
            });
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            return actionMasked != 1 && actionMasked == 2 && Math.abs(this.f41886n - motionEvent.getX()) >= ((float) ViewConfiguration.get(getContext()).getScaledTouchSlop());
        }
        this.f41886n = motionEvent.getX();
        f(motionEvent);
        return false;
    }

    public void onRemove() {
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            f(motionEvent);
            dealDownEvent();
        } else if (action == 1) {
            d();
            if (this.f41883k) {
                moveToEdge();
            }
            if (isOnClickEvent()) {
                dealClickEvent();
            } else {
                dealUpEvent();
            }
        } else if (action == 2) {
            i(motionEvent);
        }
        return true;
    }

    public void setAutoMoveToEdge(boolean z10) {
        this.f41883k = z10;
    }

    public void setMagnetViewListener(a aVar) {
    }

    public void setScrollBottomMargin(int i10) {
        this.f41885m = i10;
    }

    public void setScrollTopMargin(int i10) {
        this.f41884l = i10;
    }

    public void updateDragState(boolean z10) {
        this.f41882j = z10;
    }

    public void updateSize() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            this.mScreenWidth = viewGroup.getWidth() - getWidth();
            this.f41878f = viewGroup.getHeight();
        }
    }

    public FloatingMagnetView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FloatingMagnetView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f41880h = true;
        this.f41882j = true;
        this.f41883k = true;
        this.f41884l = 0;
        this.f41885m = 0;
        e();
    }

    public void moveToEdge(boolean z10, boolean z11) {
        float f10 = z10 ? 0.0f : this.mScreenWidth;
        float y10 = getY();
        if (!z11) {
            float f11 = this.f41881i;
            if (f11 != 0.0f) {
                d();
                y10 = f11;
            }
        }
        this.mMoveAnimator.b(f10, Math.min(Math.max(0.0f, y10), this.f41878f - getHeight()));
    }
}
