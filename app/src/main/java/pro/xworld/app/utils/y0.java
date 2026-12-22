package pro.xworld.app.utils;

import android.R;
import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes8.dex */
public class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f41598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f41600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f41601d;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Activity f41602a;

        public a(Activity activity) {
            this.f41602a = activity;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            y0.this.d(this.f41602a);
        }
    }

    public interface b {
        void onKeyboardHide();

        void onKeyboardShow();
    }

    public y0(Activity activity) {
        View childAt = ((FrameLayout) activity.findViewById(R.id.content)).getChildAt(0);
        this.f41598a = childAt;
        childAt.getViewTreeObserver().addOnGlobalLayoutListener(new a(activity));
    }

    public static int c(Activity activity) {
        Rect rect = new Rect();
        activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        return g.getScreenHeightWithoutNavigationbar(activity) - rect.bottom;
    }

    public static y0 getKeyboardStateObserver(Activity activity) {
        return new y0(activity);
    }

    public final int b() {
        Rect rect = new Rect();
        this.f41598a.getWindowVisibleDisplayFrame(rect);
        return rect.bottom - rect.top;
    }

    public final void d(Activity activity) {
        int iB = b();
        if (iB != this.f41599b) {
            int height = this.f41598a.getRootView().getHeight();
            if (height - iB > height / 4) {
                if (this.f41601d == 0) {
                    this.f41601d = c(activity);
                }
                b bVar = this.f41600c;
                if (bVar != null) {
                    bVar.onKeyboardShow();
                }
            } else {
                b bVar2 = this.f41600c;
                if (bVar2 != null) {
                    bVar2.onKeyboardHide();
                }
            }
            this.f41599b = iB;
        }
    }

    public int getSoftKeyboardHeight() {
        return this.f41601d;
    }

    public void setKeyboardVisibilityListener(b bVar) {
        this.f41600c = bVar;
    }
}
