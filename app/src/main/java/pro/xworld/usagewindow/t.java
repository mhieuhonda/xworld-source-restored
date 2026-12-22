package pro.xworld.usagewindow;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import android.view.animation.LinearInterpolator;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.usagewindow.FloatWindow;

/* JADX INFO: loaded from: classes8.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f43379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public FloatWindow f43380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public FloatServiceView f43381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f43382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f43383e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ValueAnimator f43384f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f43385g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f43386h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Runnable f43387i;

    public static final class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            t.this.g();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }
    }

    public static final class b implements a0 {
        public b() {
        }

        @Override // pro.xworld.usagewindow.a0
        public void onCollapseClicked() {
            if (t.this.isCollapse()) {
                t.this.h();
            } else {
                t.this.e();
            }
        }
    }

    public static final class c implements FloatWindow.f {
        public c() {
        }

        @Override // pro.xworld.usagewindow.FloatWindow.f
        public void onClicked() {
            if (t.this.isCollapse()) {
                t.this.h();
                return;
            }
            Intent launchIntentForPackage = t.this.getContext().getPackageManager().getLaunchIntentForPackage(t.this.getContext().getPackageName());
            if (launchIntentForPackage == null) {
                return;
            }
            try {
                Field declaredField = launchIntentForPackage.getClass().getDeclaredField("mMiuiFlags");
                Intrinsics.checkNotNullExpressionValue(declaredField, "getDeclaredField(...)");
                declaredField.setAccessible(true);
                declaredField.setInt(launchIntentForPackage, 2);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            if (Build.VERSION.SDK_INT <= 30) {
                e0.setTopApp(t.this.getContext());
            }
            try {
                t.this.getContext().startActivity(launchIntentForPackage);
            } catch (Exception unused) {
            }
        }

        @Override // pro.xworld.usagewindow.FloatWindow.f
        public void onMove(int i10, int i11) {
            System.out.println((Object) "onMove");
        }

        @Override // pro.xworld.usagewindow.FloatWindow.f
        public void onMoveEnd() {
        }

        @Override // pro.xworld.usagewindow.FloatWindow.f
        public void onMoveStart() {
        }
    }

    public t(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f43379a = context;
        this.f43382d = new Handler(Looper.getMainLooper());
        this.f43386h = new b();
        this.f43387i = new Runnable() { // from class: pro.xworld.usagewindow.r
            @Override // java.lang.Runnable
            public final void run() {
                t.j(this.f43376a);
            }
        };
    }

    public static final void f(Resources resources, t tVar, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        int iApplyDimension = (int) TypedValue.applyDimension(1, 52.0f, resources.getDisplayMetrics());
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        FloatWindow floatWindow = tVar.f43380b;
        if (floatWindow != null) {
            floatWindow.updateSize(iIntValue, iApplyDimension);
        }
    }

    public static final void i(Resources resources, t tVar, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        int iApplyDimension = (int) TypedValue.applyDimension(1, 52.0f, resources.getDisplayMetrics());
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        FloatWindow floatWindow = tVar.f43380b;
        if (floatWindow != null) {
            floatWindow.updateSize(iIntValue, iApplyDimension);
        }
    }

    public static final void j(t tVar) {
        tVar.e();
    }

    public final void d() {
        this.f43382d.removeCallbacks(this.f43387i);
        ValueAnimator valueAnimator = this.f43384f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f43384f = null;
    }

    public final void dismiss() {
        d();
        FloatWindow floatWindow = this.f43380b;
        if (floatWindow != null) {
            floatWindow.dismiss();
        }
        this.f43380b = null;
        this.f43381c = null;
    }

    public final void e() {
        this.f43385g = true;
        d();
        final Resources resources = this.f43379a.getResources();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt((int) TypedValue.applyDimension(1, 162.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()));
        this.f43384f = valueAnimatorOfInt;
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.setDuration(300L);
        }
        ValueAnimator valueAnimator = this.f43384f;
        if (valueAnimator != null) {
            valueAnimator.setInterpolator(new LinearInterpolator());
        }
        ValueAnimator valueAnimator2 = this.f43384f;
        if (valueAnimator2 != null) {
            valueAnimator2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: pro.xworld.usagewindow.q
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                    t.f(resources, this, valueAnimator3);
                }
            });
        }
        ValueAnimator valueAnimator3 = this.f43384f;
        if (valueAnimator3 != null) {
            valueAnimator3.start();
        }
        this.f43383e = true;
        FloatServiceView floatServiceView = this.f43381c;
        if (floatServiceView != null) {
            floatServiceView.setCollapse(true);
        }
        FloatWindow floatWindow = this.f43380b;
        if (floatWindow != null) {
            floatWindow.setCanMove(false, true);
        }
    }

    public final void g() {
        this.f43382d.postDelayed(this.f43387i, 2000L);
    }

    @NotNull
    public final Context getContext() {
        return this.f43379a;
    }

    public final void h() {
        d();
        final Resources resources = this.f43379a.getResources();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt((int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 162.0f, resources.getDisplayMetrics()));
        this.f43384f = valueAnimatorOfInt;
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.setDuration(300L);
        }
        ValueAnimator valueAnimator = this.f43384f;
        if (valueAnimator != null) {
            valueAnimator.setInterpolator(new LinearInterpolator());
        }
        ValueAnimator valueAnimator2 = this.f43384f;
        if (valueAnimator2 != null) {
            valueAnimator2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: pro.xworld.usagewindow.s
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                    t.i(resources, this, valueAnimator3);
                }
            });
        }
        ValueAnimator valueAnimator3 = this.f43384f;
        if (valueAnimator3 != null) {
            valueAnimator3.addListener(new a());
        }
        ValueAnimator valueAnimator4 = this.f43384f;
        if (valueAnimator4 != null) {
            valueAnimator4.start();
        }
        this.f43383e = false;
        FloatServiceView floatServiceView = this.f43381c;
        if (floatServiceView != null) {
            floatServiceView.setCollapse(false);
        }
        FloatWindow floatWindow = this.f43380b;
        if (floatWindow != null) {
            floatWindow.setCanMove(false);
        }
    }

    public final boolean isCollapse() {
        return this.f43383e;
    }

    public final void k(String str, String str2, String str3) {
        Resources resources = this.f43379a.getResources();
        FloatWindow floatWindow = new FloatWindow(this.f43379a);
        this.f43380b = floatWindow;
        floatWindow.setFloatWindowListener(new c());
        FloatServiceView floatServiceView = new FloatServiceView(this.f43379a);
        this.f43381c = floatServiceView;
        floatServiceView.show(str, str2, str3);
        FloatServiceView floatServiceView2 = this.f43381c;
        if (floatServiceView2 != null) {
            floatServiceView2.setOnCollapseClickedListener(this.f43386h);
        }
        int i10 = resources.getDisplayMetrics().widthPixels;
        int iApplyDimension = (int) TypedValue.applyDimension(1, 162.0f, resources.getDisplayMetrics());
        int iApplyDimension2 = (int) TypedValue.applyDimension(1, 52.0f, resources.getDisplayMetrics());
        int iApplyDimension3 = (int) TypedValue.applyDimension(1, 86.0f, resources.getDisplayMetrics());
        FloatWindow floatWindow2 = this.f43380b;
        if (floatWindow2 != null) {
            floatWindow2.show(this.f43381c, 0, iApplyDimension3, iApplyDimension, iApplyDimension2, false);
        }
        g();
    }

    public final void setRunningTime(long j10) {
        FloatServiceView floatServiceView;
        if (this.f43385g && (floatServiceView = this.f43381c) != null) {
            floatServiceView.setRunningTime(j10);
        }
    }

    public final void show(String str, @NotNull String title, @NotNull String desc) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.f43383e = false;
        k(str, title, desc);
    }
}
