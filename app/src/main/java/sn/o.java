package sn;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sn.o;

/* JADX INFO: loaded from: classes8.dex */
public final class o {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f45761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f45762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Random f45763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArrayList f45764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f45765e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f45766f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f45767g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f45768h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f45769i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f45770j;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final float a(double d10, double d11, double d12, double d13, double d14) {
            return (float) ((((d10 - d11) / (d12 - d11)) * (d14 - d13)) + d13);
        }

        public a() {
        }
    }

    public static final class b extends Animation {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f45771a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f45772b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f45773c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final PathMeasure f45774d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f45775e;

        public b(Path path, @NotNull View parent, @NotNull View view, float f10, float f11) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(view, "view");
            this.f45771a = view;
            this.f45772b = f10;
            this.f45773c = f11;
            PathMeasure pathMeasure = new PathMeasure(path, false);
            this.f45774d = pathMeasure;
            this.f45775e = pathMeasure.getLength();
            parent.setLayerType(2, null);
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, @NotNull Transformation transformation) {
            Intrinsics.checkNotNullParameter(transformation, "transformation");
            this.f45774d.getMatrix(this.f45775e * f10, transformation.getMatrix(), 1);
            float f11 = 1;
            float f12 = this.f45772b * (f11 - f10);
            this.f45771a.setRotation(2 * f12);
            this.f45771a.setRotationX(0.3f * f12);
            this.f45771a.setRotationY(f12 * 0.2f);
            float f13 = 3000.0f * f10;
            float fA = f13 < 200.0f ? o.Companion.a(f10, androidx.camera.video.b.AUDIO_AMPLITUDE_NONE, 0.0667d, 0.2d, 1.1d) : f13 < 300.0f ? o.Companion.a(f10, 0.0667d, 0.1d, 1.1d, 1.0d) : f11 - ((f11 - this.f45773c) * f10);
            if (fA < 0.0f) {
                return;
            }
            this.f45771a.setScaleX(fA);
            this.f45771a.setScaleY(fA);
            float f14 = 1.0f - (f10 * 0.6f);
            transformation.setAlpha(f14);
            if (f14 == 0.0f) {
                this.f45771a.setVisibility(8);
            }
        }
    }

    public static final class c implements Animation.AnimationListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f45777b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AnimationSet f45778c;

        public c(View view, AnimationSet animationSet) {
            this.f45777b = view;
            this.f45778c = animationSet;
        }

        public static final void b(o oVar, View view, AnimationSet animationSet) {
            if (oVar.f45766f) {
                oVar.f45766f = false;
                o.access$getListener$p(oVar);
            }
            oVar.f45767g++;
            if (oVar.f45767g >= oVar.f45768h) {
                oVar.e();
                o.access$getListener$p(oVar);
            }
            view.setVisibility(8);
            oVar.f45761a.removeView(view);
            oVar.f45765e.remove(view);
            oVar.a(animationSet);
            oVar.f45764d.remove(animationSet);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            Handler handler = o.this.f45762b;
            final o oVar = o.this;
            final View view = this.f45777b;
            final AnimationSet animationSet = this.f45778c;
            handler.post(new Runnable() { // from class: sn.p
                @Override // java.lang.Runnable
                public final void run() {
                    o.c.b(oVar, view, animationSet);
                }
            });
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }
    }

    public o(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.f45761a = parent;
        this.f45762b = new Handler(Looper.getMainLooper());
        this.f45763c = new Random();
        this.f45764d = new CopyOnWriteArrayList();
        this.f45765e = new ArrayList();
        this.f45766f = true;
        this.f45768h = 10;
    }

    public static final /* synthetic */ s access$getListener$p(o oVar) {
        oVar.getClass();
        return null;
    }

    public final void a(AnimationSet animationSet) {
        animationSet.setAnimationListener(null);
        animationSet.cancel();
        animationSet.getAnimations().clear();
    }

    public final Path b(View view, View view2) {
        int[] iArrC = c(view);
        int[] iArrC2 = c(view2);
        int i10 = iArrC[0] + this.f45769i;
        int i11 = iArrC[1] + this.f45770j;
        int iNextInt = (this.f45763c.nextInt(7) * 60) - 120;
        Path path = new Path();
        int i12 = iArrC2[0];
        float f10 = 3;
        float f11 = iNextInt;
        float f12 = (((i10 + i12) * 2.0f) / f10) + f11;
        int i13 = iArrC2[1];
        float f13 = (((i11 + i13) * 2.0f) / f10) + f11;
        if (i10 > i12) {
            f12 = (((i10 + i12) * 1.0f) / f10) + f11;
        }
        if (i11 > i13) {
            f13 = (((i11 + i13) * 1.0f) / f10) + f11;
        }
        float width = (view.getWidth() - view2.getWidth()) / 2.0f;
        path.moveTo(iArrC[0], iArrC[1]);
        path.cubicTo(iArrC[0], iArrC[1], f12, f13, iArrC2[0] - width, iArrC2[1] - width);
        return path;
    }

    public final int[] c(View view) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        try {
            iArr[0] = iArr[0] - this.f45761a.getTop();
            return iArr;
        } catch (Exception e10) {
            e10.printStackTrace();
            return iArr;
        }
    }

    public final void clear() {
        e();
        this.f45762b.removeCallbacksAndMessages(null);
        for (View view : this.f45765e) {
            view.clearAnimation();
            this.f45761a.removeView(view);
        }
        this.f45765e.clear();
        for (AnimationSet animationSet : this.f45764d) {
            Intrinsics.checkNotNull(animationSet);
            a(animationSet);
        }
        this.f45764d.clear();
    }

    public final float d() {
        float fNextFloat = this.f45763c.nextFloat();
        double d10 = fNextFloat;
        if (d10 < 0.35d || d10 > 0.65d) {
            return (fNextFloat * 180.6f) - 90.3f;
        }
        return 90.3f;
    }

    public final void e() {
        this.f45766f = true;
        this.f45767g = 0;
    }

    public final void setPathFactor(int i10, int i11) {
        this.f45769i = i10;
        this.f45770j = i11;
    }

    public final void setTotalCount(int i10) {
        e();
        this.f45768h = i10;
    }

    public final void start(View view, View view2, View view3) {
        if (view == null || view2 == null || view3 == null || view2.getVisibility() != 0) {
            return;
        }
        this.f45761a.addView(view, new ViewGroup.LayoutParams(view2.getWidth(), view2.getHeight()));
        this.f45765e.add(view);
        b bVar = new b(b(view2, view3), this.f45761a, view, d(), view3.getWidth() / view2.getWidth());
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.setDuration(((long) (this.f45763c.nextInt(5) * 30)) + 400);
        animationSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animationSet.setAnimationListener(new c(view, animationSet));
        animationSet.addAnimation(bVar);
        this.f45764d.add(animationSet);
        view.startAnimation(animationSet);
    }

    public final void setPathListener(s sVar) {
    }
}
