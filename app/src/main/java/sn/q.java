package sn;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import java.util.Random;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sn.q;

/* JADX INFO: loaded from: classes8.dex */
public final class q {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f45785d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l f45787f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f45788g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f45789h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f45782a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Random f45783b = new Random();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f45784c = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f45786e = 10;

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
        public final PathMeasure f45790a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final View f45791b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f45792c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f45793d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f45794e;

        public b(Path path, float f10, @NotNull View parent, @NotNull View child, float f11) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(child, "child");
            PathMeasure pathMeasure = new PathMeasure(path, false);
            this.f45790a = pathMeasure;
            this.f45792c = pathMeasure.getLength();
            this.f45791b = child;
            this.f45793d = f10;
            this.f45794e = f11;
            parent.setLayerType(2, null);
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, @NotNull Transformation transformation) {
            Intrinsics.checkNotNullParameter(transformation, "transformation");
            this.f45790a.getMatrix(this.f45792c * f10, transformation.getMatrix(), 1);
            float f11 = 1;
            float f12 = f11 - f10;
            this.f45791b.setRotation(this.f45793d * f12 * 2);
            this.f45791b.setRotationX(this.f45793d * f12 * 0.3f);
            this.f45791b.setRotationY(this.f45793d * f12 * 0.2f);
            float f13 = 3000.0f * f10;
            float fA = f13 < 200.0f ? q.Companion.a(f10, androidx.camera.video.b.AUDIO_AMPLITUDE_NONE, 0.0667d, 0.2d, 1.1d) : f13 < 300.0f ? q.Companion.a(f10, 0.0667d, 0.1d, 1.1d, 1.0d) : f11 - ((f11 - this.f45794e) * f10);
            if (fA < 0.0f) {
                return;
            }
            this.f45791b.setScaleX(fA);
            this.f45791b.setScaleY(fA);
            float f14 = 1.0f - (f10 * 0.6f);
            transformation.setAlpha(f14);
            if (f14 == 0.0f) {
                this.f45791b.setVisibility(8);
            }
        }
    }

    public static final class c implements Animation.AnimationListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f45796b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ViewGroup f45797c;

        public c(View view, ViewGroup viewGroup) {
            this.f45796b = view;
            this.f45797c = viewGroup;
        }

        public static final void b(q qVar, View view, ViewGroup viewGroup) {
            if (qVar.f45784c) {
                qVar.f45784c = false;
                l lVar = qVar.f45787f;
                if (lVar != null) {
                    lVar.onFirstEnd();
                }
            }
            qVar.f45785d++;
            if (qVar.f45785d >= qVar.f45786e) {
                qVar.f45784c = true;
                qVar.f45785d = 0;
                l lVar2 = qVar.f45787f;
                if (lVar2 != null) {
                    lVar2.onLastEnd();
                }
            }
            view.setVisibility(8);
            viewGroup.removeView(view);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            Handler handler = q.this.f45782a;
            final q qVar = q.this;
            final View view = this.f45796b;
            final ViewGroup viewGroup = this.f45797c;
            handler.post(new Runnable() { // from class: sn.r
                @Override // java.lang.Runnable
                public final void run() {
                    q.c.b(qVar, view, viewGroup);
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

    public final Path a(ViewGroup viewGroup, View view, View view2) {
        if (viewGroup == null || view == null || view2 == null) {
            return new Path();
        }
        int[] iArrB = b(viewGroup, view);
        int[] iArrB2 = b(viewGroup, view2);
        int i10 = iArrB[0] + this.f45788g;
        int i11 = iArrB[1] + this.f45789h;
        int iNextInt = (this.f45783b.nextInt(7) * 60) - 120;
        Path path = new Path();
        int i12 = iArrB2[0];
        float f10 = 3;
        float f11 = iNextInt;
        float f12 = (((i10 + i12) * 2.0f) / f10) + f11;
        int i13 = iArrB2[1];
        float f13 = (((i11 + i13) * 2.0f) / f10) + f11;
        if (i10 > i12) {
            f12 = (((i10 + i12) * 1.0f) / f10) + f11;
        }
        if (i11 > i13) {
            f13 = (((i11 + i13) * 1.0f) / f10) + f11;
        }
        float width = (view.getWidth() - view2.getWidth()) / 2.0f;
        path.moveTo(iArrB[0], iArrB[1]);
        path.cubicTo(iArrB[0], iArrB[1], f12, f13, iArrB2[0] - width, iArrB2[1] - width);
        return path;
    }

    public final int[] b(ViewGroup viewGroup, View view) {
        if (view == null) {
            return new int[2];
        }
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        try {
            iArr[0] = iArr[0] - viewGroup.getTop();
            return iArr;
        } catch (Exception e10) {
            e10.printStackTrace();
            return iArr;
        }
    }

    public final float c() {
        float fNextFloat = this.f45783b.nextFloat();
        double d10 = fNextFloat;
        if (d10 < 0.35d || d10 > 0.65d) {
            return (fNextFloat * 180.6f) - 90.3f;
        }
        return 90.3f;
    }

    public final void setGoldListener(l lVar) {
        this.f45787f = lVar;
    }

    public final void setGoldPathFactor(int i10, int i11) {
        this.f45788g = i10;
        this.f45789h = i11;
    }

    public final void setGoldTotalCount(int i10) {
        this.f45785d = 0;
        this.f45786e = i10;
    }

    public final void start(@NotNull ViewGroup parent, View view, View view2, View view3) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (view == null || view2 == null || view3 == null || view2.getVisibility() != 0) {
            return;
        }
        parent.addView(view, new ViewGroup.LayoutParams(view2.getWidth(), view2.getHeight()));
        b bVar = new b(a(parent, view2, view3), c(), parent, view, view3.getWidth() / view2.getWidth());
        bVar.setDuration((this.f45783b.nextInt(5) * 30) + 400);
        bVar.setInterpolator(new AccelerateDecelerateInterpolator());
        bVar.setAnimationListener(new c(view, parent));
        view.startAnimation(bVar);
    }
}
