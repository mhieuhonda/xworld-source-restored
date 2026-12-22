package pro.xworld.app.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes8.dex */
public class ImpView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f43130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f43131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f43132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f43133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ViewTreeObserver.OnScrollChangedListener f43134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ViewTreeObserver.OnGlobalLayoutListener f43135f;

    public class a implements ViewTreeObserver.OnScrollChangedListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            ImpView.this.onScroll();
        }
    }

    public class b implements ViewTreeObserver.OnGlobalLayoutListener {
        public b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            boolean zM = ImpView.this.m();
            if ((!zM || ImpView.this.f43130a != 0) && !zM) {
                long unused = ImpView.this.f43130a;
            }
            if (!zM) {
                ImpView.this.j(true);
                ImpView.this.h();
            } else {
                ImpView.this.i();
                ImpView.this.g();
                ImpView.this.j(false);
            }
        }
    }

    public interface c {
        void onViewImpChanged(float f10, long j10);

        void onViewImpEnd(float f10, long j10);

        void onViewImpStart();
    }

    public ImpView(@NonNull Context context) {
        super(context);
        this.f43130a = 0L;
        this.f43132c = false;
        this.f43134e = new a();
        this.f43135f = new b();
        l();
    }

    public static View k(View view) {
        Object parent = view.getParent();
        if (parent == null) {
            return view;
        }
        if (parent instanceof View) {
            return k((View) parent);
        }
        return null;
    }

    public static boolean n(View view) {
        Object parent = view.getParent();
        if (parent == null || !(parent instanceof View)) {
            return true;
        }
        View view2 = (View) parent;
        if (view2.getVisibility() != 0) {
            return false;
        }
        return n(view2);
    }

    public final void g() {
        if (this.f43130a <= 0) {
            return;
        }
        Rect rect = new Rect();
        getLocalVisibleRect(rect);
        int iHeight = rect.height();
        int height = getHeight();
        this.f43131b = Math.min(Math.max(height != 0 ? iHeight / height : 0.0f, this.f43131b), 1.0f);
    }

    public final void h() {
        if (this.f43130a > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f43130a;
            if (jCurrentTimeMillis >= 50 && jCurrentTimeMillis <= 1000000) {
                onViewImpEnd(this.f43131b, jCurrentTimeMillis);
                c cVar = this.f43133d;
                if (cVar != null) {
                    cVar.onViewImpEnd(this.f43131b, jCurrentTimeMillis);
                }
            }
            this.f43130a = 0L;
            this.f43131b = 0.0f;
        }
    }

    public final void i() {
        if (this.f43130a <= 0) {
            this.f43130a = System.currentTimeMillis();
            this.f43131b = 0.0f;
            onViewImpStart();
            c cVar = this.f43133d;
            if (cVar != null) {
                cVar.onViewImpStart();
            }
        }
    }

    public final void j(boolean z10) {
        if (this.f43130a <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f43130a;
        if (jCurrentTimeMillis >= 50 && jCurrentTimeMillis <= 1000000) {
            onViewImpChanged(this.f43131b, jCurrentTimeMillis);
            c cVar = this.f43133d;
            if (cVar != null) {
                cVar.onViewImpChanged(this.f43131b, jCurrentTimeMillis);
            }
        }
    }

    public final void l() {
    }

    public final boolean m() {
        return getWindowVisibility() == 0 && hasWindowFocus() && getLocalVisibleRect(new Rect()) && getVisibility() == 0 && n(this) && k(this) == null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnScrollChangedListener(this.f43134e);
        if (this.f43132c) {
            return;
        }
        this.f43132c = true;
        getViewTreeObserver().addOnGlobalLayoutListener(this.f43135f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f43130a = 0L;
        this.f43131b = 0.0f;
        try {
            getViewTreeObserver().removeOnScrollChangedListener(this.f43134e);
            getViewTreeObserver().removeOnGlobalLayoutListener(this.f43135f);
            this.f43132c = false;
        } catch (Throwable unused) {
        }
    }

    public void onScroll() {
        boolean zM = m();
        if (zM) {
            int i10 = (this.f43130a > 0L ? 1 : (this.f43130a == 0L ? 0 : -1));
        }
        if (!zM) {
            j(true);
            h();
        } else {
            i();
            g();
            j(false);
        }
    }

    public void onViewImpChanged(float f10, long j10) {
    }

    public void onViewImpEnd(float f10, long j10) {
    }

    public void onViewImpStart() {
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        boolean z11 = z10 && m();
        if (z11) {
            int i10 = (this.f43130a > 0L ? 1 : (this.f43130a == 0L ? 0 : -1));
        }
        if (!z11) {
            j(true);
            h();
        } else {
            i();
            g();
            j(false);
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        boolean z10 = i10 == 0 && m();
        if (z10) {
            int i11 = (this.f43130a > 0L ? 1 : (this.f43130a == 0L ? 0 : -1));
        }
        if (z10) {
            i();
            g();
        } else {
            j(true);
            h();
        }
    }

    public void setOnViewImpListener(c cVar) {
        this.f43133d = cVar;
    }

    public ImpView(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f43130a = 0L;
        this.f43132c = false;
        this.f43134e = new a();
        this.f43135f = new b();
        l();
    }

    public ImpView(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f43130a = 0L;
        this.f43132c = false;
        this.f43134e = new a();
        this.f43135f = new b();
        l();
    }
}
