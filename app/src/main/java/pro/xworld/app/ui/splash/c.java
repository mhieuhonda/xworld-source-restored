package pro.xworld.app.ui.splash;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnticipateInterpolator;
import androidx.core.splashscreen.SplashScreenViewProvider;
import androidx.core.splashscreen.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.core.splashscreen.b f40857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f40858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TimeInterpolator f40859c;

    public static final class a implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function0 f40860a;

        public a(Function0 function0) {
            this.f40860a = function0;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator animator) {
            this.f40860a.invoke();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator animator) {
        }
    }

    public c(@NotNull androidx.core.splashscreen.b splashScreen) {
        Intrinsics.checkNotNullParameter(splashScreen, "splashScreen");
        this.f40857a = splashScreen;
        if (Build.VERSION.SDK_INT >= 31) {
            this.f40858b = 600L;
            this.f40859c = new AnticipateInterpolator();
        } else {
            this.f40858b = 300L;
            this.f40859c = new AccelerateInterpolator();
        }
    }

    public static final void d(c cVar, final SplashScreenViewProvider splashScreenViewProvider) {
        Intrinsics.checkNotNullParameter(splashScreenViewProvider, "splashScreenViewProvider");
        Function0 function0 = new Function0() { // from class: pro.xworld.app.ui.splash.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return c.e(splashScreenViewProvider);
            }
        };
        try {
            cVar.f(splashScreenViewProvider.getView());
            cVar.g(splashScreenViewProvider.getIconView(), function0);
        } catch (Exception e10) {
            function0.invoke();
            e10.printStackTrace();
        }
    }

    public static final Unit e(SplashScreenViewProvider splashScreenViewProvider) {
        splashScreenViewProvider.remove();
        return Unit.INSTANCE;
    }

    public final void c() {
        this.f40857a.setOnExitAnimationListener(new b.e() { // from class: pro.xworld.app.ui.splash.a
            @Override // androidx.core.splashscreen.b.e
            public final void onSplashScreenExit(SplashScreenViewProvider splashScreenViewProvider) {
                c.d(this.f40855a, splashScreenViewProvider);
            }
        });
    }

    public final void customizeSplashScreen() {
        if (Build.VERSION.SDK_INT >= 31) {
            c();
        }
    }

    public final void f(View view) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(this.f40858b);
        objectAnimatorOfFloat.setInterpolator(new AnticipateInterpolator());
        objectAnimatorOfFloat.start();
    }

    public final void g(View view, Function0 function0) {
        if (view == null) {
            function0.invoke();
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
        Property property = View.SCALE_X;
        Property property2 = View.SCALE_Y;
        Path path = new Path();
        path.moveTo(1.0f, 1.0f);
        path.lineTo(0.0f, 0.0f);
        Unit unit = Unit.INSTANCE;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, (Property<View, Float>) property2, path);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(this.f40858b);
        animatorSet.setInterpolator(this.f40859c);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.addListener(new a(function0));
        animatorSet.start();
    }
}
