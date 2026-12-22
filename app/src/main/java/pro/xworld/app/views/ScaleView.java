package pro.xworld.app.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import pro.xworld.app.R$anim;

/* JADX INFO: loaded from: classes8.dex */
public class ScaleView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f42024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f42026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f42027d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f42028e;

    public interface a {
        void onClick();
    }

    public ScaleView(Context context) {
        this(context, null);
    }

    public final boolean a(float f10, float f11) {
        return f10 > 0.0f && f10 < ((float) this.f42025b) && f11 > 0.0f && f11 < ((float) this.f42026c);
    }

    public final void b() {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R$anim.anim_scale_normal);
        clearAnimation();
        startAnimation(animationLoadAnimation);
    }

    public final void c() {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R$anim.anim_scale_smaller);
        clearAnimation();
        startAnimation(animationLoadAnimation);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        clearAnimation();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        this.f42025b = getMeasuredWidth();
        this.f42026c = getMeasuredHeight();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    @Override // android.view.View
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r0 = r7.getAction()
            r1 = 1
            if (r0 == 0) goto L48
            if (r0 == r1) goto L28
            r2 = 2
            if (r0 == r2) goto L10
            r7 = 3
            if (r0 == r7) goto L28
            goto L54
        L10:
            float r0 = r7.getX()
            float r7 = r7.getY()
            boolean r7 = r6.a(r0, r7)
            if (r7 != 0) goto L54
            boolean r7 = r6.f42027d
            if (r7 != 0) goto L54
            r6.f42027d = r1
            r6.b()
            goto L54
        L28:
            boolean r7 = r6.f42027d
            if (r7 != 0) goto L54
            r6.f42027d = r1
            r6.b()
            pro.xworld.app.views.ScaleView$a r7 = r6.f42028e
            if (r7 == 0) goto L54
            long r2 = java.lang.System.currentTimeMillis()
            long r4 = r6.f42024a
            long r2 = r2 - r4
            r4 = 800(0x320, double:3.953E-321)
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 > 0) goto L54
            pro.xworld.app.views.ScaleView$a r7 = r6.f42028e
            r7.onClick()
            goto L54
        L48:
            r6.c()
            long r2 = java.lang.System.currentTimeMillis()
            r6.f42024a = r2
            r7 = 0
            r6.f42027d = r7
        L54:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: pro.xworld.app.views.ScaleView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setClick(a aVar) {
        this.f42028e = aVar;
    }

    public ScaleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScaleView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f42024a = 0L;
    }
}
