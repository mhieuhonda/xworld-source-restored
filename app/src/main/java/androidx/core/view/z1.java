package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f12761a;

    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a2 f12762a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f12763b;

        public a(a2 a2Var, View view) {
            this.f12762a = a2Var;
            this.f12763b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f12762a.onAnimationCancel(this.f12763b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f12762a.onAnimationEnd(this.f12763b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f12762a.onAnimationStart(this.f12763b);
        }
    }

    public static class b {
        public static ViewPropertyAnimator a(ViewPropertyAnimator viewPropertyAnimator, float f10) {
            return viewPropertyAnimator.translationZ(f10);
        }

        public static ViewPropertyAnimator b(ViewPropertyAnimator viewPropertyAnimator, float f10) {
            return viewPropertyAnimator.translationZBy(f10);
        }

        public static ViewPropertyAnimator c(ViewPropertyAnimator viewPropertyAnimator, float f10) {
            return viewPropertyAnimator.z(f10);
        }

        public static ViewPropertyAnimator d(ViewPropertyAnimator viewPropertyAnimator, float f10) {
            return viewPropertyAnimator.zBy(f10);
        }
    }

    public z1(View view) {
        this.f12761a = new WeakReference(view);
    }

    @NonNull
    public z1 alpha(float f10) {
        View view = (View) this.f12761a.get();
        if (view != null) {
            view.animate().alpha(f10);
        }
        return this;
    }

    @NonNull
    public z1 alphaBy(float f10) {
        View view = (View) this.f12761a.get();
        if (view != null) {
            view.animate().alphaBy(f10);
        }
        return this;
    }

    public final void b(View view, a2 a2Var) {
        if (a2Var != null) {
            view.animate().setListener(new a(a2Var, view));
        } else {
            view.animate().setListener(null);
        }
    }

    public void cancel() {
        View view = (View) this.f12761a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public long getDuration() {
        View view = (View) this.f12761a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    public Interpolator getInterpolator() {
        View view = (View) this.f12761a.get();
        if (view != null) {
            return (Interpolator) view.animate().getInterpolator();
        }
        return null;
    }

    public long getStartDelay() {
        View view = (View) this.f12761a.get();
        if (view != null) {
            return view.animate().getStartDelay();
        }
        return 0L;
    }

    @NonNull
    public z1 rotation(float f10) {
        View view = (View) this.f12761a.get();
        if (view != null) {
            view.animate().rotation(f10);
        }
        return this;
    }

    @NonNull
    public z1 rotationBy(float f10) {
        View view = (View) this.f12761a.get();
        if (view != null) {
            view.animate().rotationBy(f10);
        }
        return this;
    }

    @NonNull
    public z1 rotationX(float f10) {
        View view = (View) this.f12761a.get();
        if (view != null) {
            view.animate().rotationX(f10);
        }
        return this;
    }

    @NonNull
    public z1 rotationXBy(float f10) {
        View view = (View) this.f12761a.get();
        if (view != null) {
            view.animate().rotationXBy(f10);
        }
        return this;
    }

    @NonNull
    public z1 rotationY(float f10) {
        View view = (View) this.f12761a.get();
        if (view != null) {
            view.animate().rotationY(f10);
        }
        return this;
    }

    @NonNull
    public z1 rotationYBy(float f10) {
        View view = (View) this.f12761a.get();
        if (view != null) {
            view.animate().rotationYBy(f10);
        }
        return this;
    }

    @NonNull
    public z1 scaleX(float f10) {
        View view = (View) this.f12761a.get();
        if (view != null) {
            view.animate().scaleX(f10);
        }
        return this;
    }

    @NonNull
    public z1 scaleXBy(float f10) {
        View view = (View) this.f12761a.get();
        if (view != null) {
            view.animate().scaleXBy(f10);
        }
        return this;
    }

    @NonNull
    public z1 scaleY(float f10) {
        View view = (View) this.f12761a.get();
        if (view != null) {
            view.animate().scaleY(f10);
        }
        return this;
    }

    @NonNull
    public z1 scaleYBy(float f10) {
        View view = (View) this.f12761a.get();
        if (view != null) {
            view.animate().scaleYBy(f10);
        }
        return this;
    }

    @NonNull
    public z1 setDuration(long j10) {
        View view = (View) this.f12761a.get();
        if (view != null) {
            view.animate().setDuration(j10);
        }
        return this;
    }

    @NonNull
    public z1 setInterpolator(Interpolator interpolator) {
        View view = (View) this.f12761a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    @NonNull
    public z1 setListener(a2 a2Var) {
        View view = (View) this.f12761a.get();
        if (view != null) {
            b(view, a2Var);
        }
        return this;
    }

    @NonNull
    public z1 setStartDelay(long j10) {
        View view = (View) this.f12761a.get();
        if (view != null) {
            view.animate().setStartDelay(j10);
        }
        return this;
    }

    @NonNull
    public z1 setUpdateListener(final c2 c2Var) {
        final View view = (View) this.f12761a.get();
        if (view != null) {
            view.animate().setUpdateListener(c2Var != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.core.view.y1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    c2Var.onAnimationUpdate(view);
                }
            } : null);
        }
        return this;
    }

    public void start() {
        View view = (View) this.f12761a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    @NonNull
    public z1 translationX(float f10) {
        View view = (View) this.f12761a.get();
        if (view != null) {
            view.animate().translationX(f10);
        }
        return this;
    }

    @NonNull
    public z1 translationXBy(float f10) {
        View view = (View) this.f12761a.get();
        if (view != null) {
            view.animate().translationXBy(f10);
        }
        return this;
    }

    @NonNull
    public z1 translationY(float f10) {
        View view = (View) this.f12761a.get();
        if (view != null) {
            view.animate().translationY(f10);
        }
        return this;
    }

    @NonNull
    public z1 translationYBy(float f10) {
        View view = (View) this.f12761a.get();
        if (view != null) {
            view.animate().translationYBy(f10);
        }
        return this;
    }

    @NonNull
    public z1 translationZ(float f10) {
        View view = (View) this.f12761a.get();
        if (view != null) {
            b.a(view.animate(), f10);
        }
        return this;
    }

    @NonNull
    public z1 translationZBy(float f10) {
        View view = (View) this.f12761a.get();
        if (view != null) {
            b.b(view.animate(), f10);
        }
        return this;
    }

    @NonNull
    public z1 withEndAction(@NonNull Runnable runnable) {
        View view = (View) this.f12761a.get();
        if (view != null) {
            view.animate().withEndAction(runnable);
        }
        return this;
    }

    @NonNull
    @SuppressLint({"WrongConstant"})
    public z1 withLayer() {
        View view = (View) this.f12761a.get();
        if (view != null) {
            view.animate().withLayer();
        }
        return this;
    }

    @NonNull
    public z1 withStartAction(@NonNull Runnable runnable) {
        View view = (View) this.f12761a.get();
        if (view != null) {
            view.animate().withStartAction(runnable);
        }
        return this;
    }

    @NonNull
    public z1 x(float f10) {
        View view = (View) this.f12761a.get();
        if (view != null) {
            view.animate().x(f10);
        }
        return this;
    }

    @NonNull
    public z1 xBy(float f10) {
        View view = (View) this.f12761a.get();
        if (view != null) {
            view.animate().xBy(f10);
        }
        return this;
    }

    @NonNull
    public z1 y(float f10) {
        View view = (View) this.f12761a.get();
        if (view != null) {
            view.animate().y(f10);
        }
        return this;
    }

    @NonNull
    public z1 yBy(float f10) {
        View view = (View) this.f12761a.get();
        if (view != null) {
            view.animate().yBy(f10);
        }
        return this;
    }

    @NonNull
    public z1 z(float f10) {
        View view = (View) this.f12761a.get();
        if (view != null) {
            b.c(view.animate(), f10);
        }
        return this;
    }

    @NonNull
    public z1 zBy(float f10) {
        View view = (View) this.f12761a.get();
        if (view != null) {
            b.d(view.animate(), f10);
        }
        return this;
    }
}
