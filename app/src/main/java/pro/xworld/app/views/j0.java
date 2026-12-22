package pro.xworld.app.views;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class j0 extends Drawable implements Animatable, ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f42286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ValueAnimator f42287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Path f42288e = new Path();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Paint f42289f = new Paint();

    public j0() {
        a();
        b(Color.parseColor("#FFDDE5F3"));
    }

    public final void a() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(30, 3600);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt, "ofInt(...)");
        this.f42287d = valueAnimatorOfInt;
        if (valueAnimatorOfInt == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mValueAnimator");
            valueAnimatorOfInt = null;
        }
        valueAnimatorOfInt.setDuration(10000L);
        valueAnimatorOfInt.setInterpolator(null);
        valueAnimatorOfInt.setRepeatCount(-1);
        valueAnimatorOfInt.setRepeatMode(1);
    }

    public final void b(int i10) {
        this.f42289f.setStyle(Paint.Style.FILL);
        this.f42289f.setAntiAlias(true);
        this.f42289f.setColor(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Rect bounds = getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        float f10 = iWidth;
        float fCoerceAtLeast = kotlin.ranges.f.coerceAtLeast(1.0f, f10 / 22.0f);
        if (this.f42284a != iWidth || this.f42285b != iHeight) {
            this.f42288e.reset();
            Path path = this.f42288e;
            float f11 = f10 - fCoerceAtLeast;
            float f12 = iHeight / 2.0f;
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(f11, f12, fCoerceAtLeast, direction);
            float f13 = f10 - (5 * fCoerceAtLeast);
            this.f42288e.addRect(f13, f12 - fCoerceAtLeast, f11, f12 + fCoerceAtLeast, direction);
            this.f42288e.addCircle(f13, f12, fCoerceAtLeast, direction);
            this.f42284a = iWidth;
            this.f42285b = iHeight;
        }
        canvas.save();
        float f14 = f10 / 2.0f;
        float f15 = iHeight / 2.0f;
        canvas.rotate(this.f42286c, f14, f15);
        for (int i10 = 0; i10 < 12; i10++) {
            this.f42289f.setAlpha((i10 + 5) * 17);
            canvas.rotate(30.0f, f14, f15);
            canvas.drawPath(this.f42288e, this.f42289f);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        ValueAnimator valueAnimator = this.f42287d;
        if (valueAnimator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mValueAnimator");
            valueAnimator = null;
        }
        return valueAnimator.isRunning();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(@NotNull ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        this.f42286c = (((Integer) animatedValue).intValue() / 30) * 30;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f42289f.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f42289f.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        ValueAnimator valueAnimator = this.f42287d;
        ValueAnimator valueAnimator2 = null;
        if (valueAnimator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mValueAnimator");
            valueAnimator = null;
        }
        if (valueAnimator.isRunning()) {
            return;
        }
        ValueAnimator valueAnimator3 = this.f42287d;
        if (valueAnimator3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mValueAnimator");
            valueAnimator3 = null;
        }
        valueAnimator3.addUpdateListener(this);
        ValueAnimator valueAnimator4 = this.f42287d;
        if (valueAnimator4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mValueAnimator");
        } else {
            valueAnimator2 = valueAnimator4;
        }
        valueAnimator2.start();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        ValueAnimator valueAnimator = this.f42287d;
        ValueAnimator valueAnimator2 = null;
        if (valueAnimator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mValueAnimator");
            valueAnimator = null;
        }
        if (valueAnimator.isRunning()) {
            ValueAnimator valueAnimator3 = this.f42287d;
            if (valueAnimator3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mValueAnimator");
                valueAnimator3 = null;
            }
            valueAnimator3.removeAllListeners();
            ValueAnimator valueAnimator4 = this.f42287d;
            if (valueAnimator4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mValueAnimator");
                valueAnimator4 = null;
            }
            valueAnimator4.removeAllUpdateListeners();
            ValueAnimator valueAnimator5 = this.f42287d;
            if (valueAnimator5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mValueAnimator");
            } else {
                valueAnimator2 = valueAnimator5;
            }
            valueAnimator2.cancel();
        }
    }

    public j0(int i10) {
        a();
        b(i10);
    }
}
