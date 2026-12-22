package pro.xworld.app.utils;

import android.R;
import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Activity f41404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f41405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public FrameLayout.LayoutParams f41407d;

    /* JADX INFO: renamed from: pro.xworld.app.utils.a$a, reason: collision with other inner class name */
    public class ViewTreeObserverOnGlobalLayoutListenerC0610a implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC0610a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            a.this.c();
        }
    }

    public a(Activity activity) {
        this.f41404a = activity;
        View childAt = ((FrameLayout) activity.findViewById(R.id.content)).getChildAt(0);
        this.f41405b = childAt;
        childAt.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC0610a());
        this.f41407d = (FrameLayout.LayoutParams) this.f41405b.getLayoutParams();
    }

    public static void assistActivity(Activity activity) {
        new a(activity);
    }

    public final int b() {
        Rect rect = new Rect();
        this.f41405b.getWindowVisibleDisplayFrame(rect);
        return rect.bottom - rect.top;
    }

    public final void c() {
        int iB = b();
        if (iB != this.f41406c) {
            int height = this.f41405b.getRootView().getHeight();
            int i10 = height - iB;
            if (i10 > height / 4) {
                this.f41407d.height = height - i10;
            } else {
                this.f41407d.height = height;
            }
            this.f41405b.requestLayout();
            this.f41406c = iB;
        }
    }
}
