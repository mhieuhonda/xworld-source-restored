package sn;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sn.g;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f45718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f45719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f45720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f45721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f45722e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Random f45723f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CopyOnWriteArrayList f45724g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f45725h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f45726i;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ int getDimen$default(a aVar, Context context, float f10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                f10 = 44.0f;
            }
            return aVar.getDimen(context, f10);
        }

        public final int getDimen(@NotNull Context context, float f10) {
            Intrinsics.checkNotNullParameter(context, "context");
            return (int) TypedValue.applyDimension(1, f10, context.getResources().getDisplayMetrics());
        }

        public a() {
        }
    }

    public static final class b implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f45728b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AnimatorSet f45729c;

        public b(View view, AnimatorSet animatorSet) {
            this.f45728b = view;
            this.f45729c = animatorSet;
        }

        public static final void b(View view, g gVar, AnimatorSet animatorSet) {
            view.setVisibility(8);
            gVar.f45718a.removeView(view);
            gVar.f45725h.remove(view);
            gVar.d(animatorSet);
            gVar.f45724g.remove(animatorSet);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            Handler handler = g.this.f45722e;
            final View view = this.f45728b;
            final g gVar = g.this;
            final AnimatorSet animatorSet = this.f45729c;
            handler.post(new Runnable() { // from class: sn.h
                @Override // java.lang.Runnable
                public final void run() {
                    g.b.b(view, gVar, animatorSet);
                }
            });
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

    public g(@NotNull ConstraintLayout parent, @NotNull View end, float f10, float f11) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(end, "end");
        this.f45718a = parent;
        this.f45719b = end;
        this.f45720c = f10;
        this.f45721d = f11;
        this.f45722e = new Handler(Looper.getMainLooper());
        this.f45723f = new Random();
        this.f45724g = new CopyOnWriteArrayList();
        this.f45725h = new ArrayList();
        this.f45726i = -1;
    }

    public static final void f(g gVar) {
        ImageView imageViewE = gVar.e();
        a aVar = Companion;
        Context context = gVar.f45718a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        gVar.i(imageViewE, a.getDimen$default(aVar, context, 0.0f, 2, null), (gVar.f45723f.nextInt(3) * 20) - 60.0f, (-100.0f) - (gVar.f45723f.nextInt(3) * 20));
    }

    public static final void g(g gVar) {
        ImageView imageViewE = gVar.e();
        a aVar = Companion;
        Context context = gVar.f45718a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        gVar.i(imageViewE, aVar.getDimen(context, 38.0f), (gVar.f45723f.nextInt(3) * 20) - 10.0f, (-150.0f) - (gVar.f45723f.nextInt(3) * 15));
    }

    public static final void h(g gVar) {
        ImageView imageViewE = gVar.e();
        a aVar = Companion;
        Context context = gVar.f45718a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        gVar.i(imageViewE, aVar.getDimen(context, 30.0f), (gVar.f45723f.nextInt(3) * 20) + 60.0f, (-190.0f) - (gVar.f45723f.nextInt(3) * 20));
    }

    public final void clear() {
        this.f45722e.removeCallbacksAndMessages(null);
        for (View view : this.f45725h) {
            view.clearAnimation();
            this.f45718a.removeView(view);
        }
        this.f45725h.clear();
        for (AnimatorSet animatorSet : this.f45724g) {
            Intrinsics.checkNotNull(animatorSet);
            d(animatorSet);
        }
        this.f45724g.clear();
    }

    public final void d(AnimatorSet animatorSet) {
        animatorSet.removeAllListeners();
        animatorSet.cancel();
    }

    public final ImageView e() {
        ImageView imageView = new ImageView(this.f45718a.getContext());
        imageView.setTag(c.BOOM_TAG);
        imageView.setImageResource(this.f45726i);
        if (imageView.getParent() != null) {
            ViewParent parent = imageView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(imageView);
            }
        }
        return imageView;
    }

    public final void i(View view, int i10, float f10, float f11) {
        ConstraintLayout.b bVar = new ConstraintLayout.b(i10, i10);
        bVar.startToStart = 0;
        bVar.topToTop = 0;
        float f12 = i10 / 2;
        ((ViewGroup.MarginLayoutParams) bVar).leftMargin = (int) (this.f45720c - f12);
        ((ViewGroup.MarginLayoutParams) bVar).topMargin = (int) (this.f45721d - f12);
        this.f45718a.addView(view, bVar);
        this.f45725h.add(view);
        view.getTranslationX();
        float f13 = i10 * 0.3f;
        float left = ((this.f45719b.getLeft() + (this.f45719b.getWidth() / 2.0f)) - this.f45720c) - f13;
        float top = ((this.f45719b.getTop() + (this.f45719b.getHeight() / 2.0f)) - this.f45721d) - f13;
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat("translationX", 0.0f, f10), PropertyValuesHolder.ofFloat("translationY", 0.0f, f11));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
        objectAnimatorOfPropertyValuesHolder.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfPropertyValuesHolder.setDuration(400L);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 1.0f);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.setDuration(200L);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat("alpha", 1.0f, 0.0f), PropertyValuesHolder.ofFloat("scaleX", 1.0f, 0.4f), PropertyValuesHolder.ofFloat("scaleY", 1.0f, 0.4f), PropertyValuesHolder.ofFloat("translationX", f10, left), PropertyValuesHolder.ofFloat("translationY", f11, top));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder2, "ofPropertyValuesHolder(...)");
        objectAnimatorOfPropertyValuesHolder2.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfPropertyValuesHolder2.setDuration(480L);
        animatorSet.addListener(new b(view, animatorSet));
        animatorSet.playSequentially(objectAnimatorOfPropertyValuesHolder, objectAnimatorOfFloat, objectAnimatorOfPropertyValuesHolder2);
        animatorSet.start();
    }

    public final void startBoom(int i10) {
        this.f45726i = i10;
        this.f45722e.postDelayed(new Runnable() { // from class: sn.d
            @Override // java.lang.Runnable
            public final void run() {
                g.f(this.f45715a);
            }
        }, 200L);
        this.f45722e.postDelayed(new Runnable() { // from class: sn.e
            @Override // java.lang.Runnable
            public final void run() {
                g.g(this.f45716a);
            }
        }, 400L);
        this.f45722e.postDelayed(new Runnable() { // from class: sn.f
            @Override // java.lang.Runnable
            public final void run() {
                g.h(this.f45717a);
            }
        }, 600L);
    }
}
