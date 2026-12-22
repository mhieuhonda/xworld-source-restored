package pro.xworld.app.webview.webcreator.webindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import ao.a;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.f;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.webview.webcreator.webindicator.WebIndicator;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 P2\u00020\u00012\u00020\u0002:\u0001/B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0013¢\u0006\u0004\b\u0011\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u001fH\u0014¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u001fH\u0014¢\u0006\u0004\b#\u0010\"J\u000f\u0010$\u001a\u00020\rH\u0014¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\rH\u0016¢\u0006\u0004\b&\u0010%J\u000f\u0010'\u001a\u00020\rH\u0016¢\u0006\u0004\b'\u0010%J\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u0012J\u000f\u0010)\u001a\u00020\rH\u0016¢\u0006\u0004\b)\u0010%J\u0017\u0010,\u001a\u00020\r2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\rH\u0002¢\u0006\u0004\b.\u0010%R\u0016\u00101\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u00109\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u00100R\u0016\u0010;\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00100R\u0016\u0010=\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00100R\u0016\u0010?\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u00100R\u0016\u0010@\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u00100R\u0016\u0010B\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u00100R\u0016\u0010E\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010G\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u00100R\u0014\u0010K\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010O\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006Q"}, d2 = {"Lpro/xworld/app/webview/webcreator/webindicator/WebIndicator;", "Lpro/xworld/app/webview/webcreator/webindicator/BaseIndicatorView;", "Lao/a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "progress", "", "setProgress", "(F)V", "color", "setColor", "(I)V", "", "(Ljava/lang/String;)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "onDraw", "onDetachedFromWindow", "()V", TJAdUnitConstants.String.BEACON_SHOW_PATH, "hide", "newProgress", "reset", "", "isFinished", "d", "(Z)V", "b", "a", "I", "paintColor", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "indicatorPaint", "Landroid/animation/Animator;", "c", "Landroid/animation/Animator;", "indicatorAnimator", "screenWidth", "e", "targetWidth", "f", "currentMaxUniformSpeedDuration", "g", "currentMaxDecelerateSpeedDuration", "currentDoEndAnimationDuration", "i", "indicatorStatus", "j", "F", "currentProgress", "k", "webIndicatorDefaultHeight", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "l", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "mAnimatorUpdateListener", "Landroid/animation/AnimatorListenerAdapter;", "m", "Landroid/animation/AnimatorListenerAdapter;", "mAnimatorListenerAdapter", "Companion", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"LogNotTimber"})
public final class WebIndicator extends BaseIndicatorView implements a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int DO_END_ANIMATION_DURATION = 600;
    public static final int FINISH = 2;
    public static final int MAX_DECELERATE_SPEED_DURATION = 450;
    public static final int MAX_UNIFORM_SPEED_DURATION = 8000;
    public static final int STARTED = 1;
    public static final int UN_START = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public int paintColor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public Paint indicatorPaint;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public Animator indicatorAnimator;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public int screenWidth;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public int targetWidth;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public int currentMaxUniformSpeedDuration;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public int currentMaxDecelerateSpeedDuration;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public int currentDoEndAnimationDuration;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public int indicatorStatus;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public float currentProgress;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public int webIndicatorDefaultHeight;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public final ValueAnimator.AnimatorUpdateListener mAnimatorUpdateListener;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public final AnimatorListenerAdapter mAnimatorListenerAdapter;

    /* JADX INFO: renamed from: pro.xworld.app.webview.webcreator.webindicator.WebIndicator$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int dp2px(@NotNull Context context, float f10) {
            Intrinsics.checkNotNullParameter(context, "context");
            return (int) ((f10 * context.getResources().getDisplayMetrics().density) + 0.5f);
        }

        public Companion() {
        }
    }

    public static final class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            WebIndicator.this.b();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WebIndicator(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void c(WebIndicator webIndicator, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        webIndicator.currentProgress = ((Float) animatedValue).floatValue();
        webIndicator.invalidate();
    }

    public final void b() {
        if (this.indicatorStatus == 2 && this.currentProgress == 100.0f) {
            setVisibility(8);
            this.currentProgress = 0.0f;
            setAlpha(1.0f);
        }
        this.indicatorStatus = 0;
    }

    public final void d(boolean isFinished) {
        ValueAnimator valueAnimatorOfFloat;
        Animator animator;
        float f10 = isFinished ? 100.0f : 95.0f;
        Animator animator2 = this.indicatorAnimator;
        if (animator2 != null && animator2.isStarted() && (animator = this.indicatorAnimator) != null) {
            animator.cancel();
        }
        float f11 = this.currentProgress;
        if (f11 == 0.0f) {
            f11 = 1.0E-8f;
        }
        this.currentProgress = f11;
        if (isFinished) {
            if (f11 < 95.0f) {
                valueAnimatorOfFloat = ValueAnimator.ofFloat(f11, 95.0f);
                valueAnimatorOfFloat.setDuration((long) (((1.0f - (this.currentProgress / 100.0f)) - 0.05f) * this.currentMaxDecelerateSpeedDuration));
                valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                valueAnimatorOfFloat.addUpdateListener(this.mAnimatorUpdateListener);
            } else {
                valueAnimatorOfFloat = null;
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(this.currentDoEndAnimationDuration);
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(95.0f, 100.0f);
            valueAnimatorOfFloat2.setDuration(this.currentDoEndAnimationDuration);
            valueAnimatorOfFloat2.addUpdateListener(this.mAnimatorUpdateListener);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, valueAnimatorOfFloat2);
            if (valueAnimatorOfFloat != null) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.play(animatorSet).after(valueAnimatorOfFloat);
                animatorSet = animatorSet2;
            }
            animatorSet.addListener(this.mAnimatorListenerAdapter);
            animatorSet.start();
            this.indicatorAnimator = animatorSet;
        } else {
            AnimatorSet animatorSet3 = new AnimatorSet();
            float f12 = f10 * 0.6f;
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(this.currentProgress, f12);
            ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(f12, f10);
            float f13 = (long) (((1.0f - (this.currentProgress / 100)) - 0.05f) * this.currentMaxUniformSpeedDuration);
            valueAnimatorOfFloat3.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat3.setDuration((long) (f13 * 0.4f));
            valueAnimatorOfFloat3.addUpdateListener(this.mAnimatorUpdateListener);
            valueAnimatorOfFloat4.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat4.setDuration((long) (0.6f * f13));
            valueAnimatorOfFloat4.addUpdateListener(this.mAnimatorUpdateListener);
            animatorSet3.play(valueAnimatorOfFloat4).after(valueAnimatorOfFloat3);
            animatorSet3.start();
            this.indicatorAnimator = animatorSet3;
        }
        this.indicatorStatus = 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.drawRect(0.0f, 0.0f, (this.currentProgress / 100) * getWidth(), getHeight(), this.indicatorPaint);
    }

    @Override // pro.xworld.app.webview.webcreator.webindicator.BaseIndicatorView, ao.a
    public void hide() {
        this.indicatorStatus = 2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animator animator = this.indicatorAnimator;
        if (animator == null || !animator.isStarted()) {
            return;
        }
        Animator animator2 = this.indicatorAnimator;
        if (animator2 != null) {
            animator2.cancel();
            animator2.removeAllListeners();
        }
        this.indicatorAnimator = null;
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        View.MeasureSpec.getMode(heightMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        if (mode == Integer.MIN_VALUE) {
            size = f.coerceAtMost(size, this.screenWidth);
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public void onSizeChanged(int w10, int h10, int oldw, int oldh) {
        super.onSizeChanged(w10, h10, oldw, oldh);
        int measuredWidth = getMeasuredWidth();
        this.targetWidth = measuredWidth;
        int i10 = this.screenWidth;
        if (measuredWidth >= i10) {
            this.currentMaxDecelerateSpeedDuration = MAX_DECELERATE_SPEED_DURATION;
            this.currentMaxUniformSpeedDuration = MAX_UNIFORM_SPEED_DURATION;
            this.currentDoEndAnimationDuration = MAX_DECELERATE_SPEED_DURATION;
        } else {
            float f10 = measuredWidth / i10;
            this.currentMaxUniformSpeedDuration = (int) (MAX_UNIFORM_SPEED_DURATION * f10);
            this.currentMaxDecelerateSpeedDuration = (int) (MAX_DECELERATE_SPEED_DURATION * f10);
            this.currentDoEndAnimationDuration = (int) (600 * f10);
        }
    }

    @Override // pro.xworld.app.webview.webcreator.webindicator.BaseIndicatorView, ao.a
    public void reset() {
        Animator animator;
        this.currentProgress = 0.0f;
        Animator animator2 = this.indicatorAnimator;
        if (animator2 == null || !animator2.isStarted() || (animator = this.indicatorAnimator) == null) {
            return;
        }
        animator.cancel();
    }

    public final void setColor(int color) {
        this.paintColor = color;
        this.indicatorPaint.setColor(color);
    }

    @Override // pro.xworld.app.webview.webcreator.webindicator.BaseIndicatorView, ao.a
    public void setProgress(int newProgress) {
        setProgress(newProgress);
    }

    @Override // pro.xworld.app.webview.webcreator.webindicator.BaseIndicatorView, ao.a
    public void show() {
        if (getVisibility() == 8) {
            setVisibility(0);
            this.currentProgress = 0.0f;
            d(false);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WebIndicator(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void setProgress(float progress) {
        if (getVisibility() == 8) {
            setVisibility(0);
        }
        if (progress >= 95.0f && this.indicatorStatus != 2) {
            d(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebIndicator(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.currentMaxUniformSpeedDuration = MAX_UNIFORM_SPEED_DURATION;
        this.currentMaxDecelerateSpeedDuration = MAX_DECELERATE_SPEED_DURATION;
        this.currentDoEndAnimationDuration = 600;
        this.webIndicatorDefaultHeight = 2;
        this.paintColor = Color.parseColor("#121722");
        Paint paint = new Paint();
        this.indicatorPaint = paint;
        paint.setAntiAlias(true);
        this.indicatorPaint.setColor(this.paintColor);
        this.indicatorPaint.setDither(true);
        this.indicatorPaint.setStrokeCap(Paint.Cap.SQUARE);
        int i11 = context.getResources().getDisplayMetrics().widthPixels;
        this.screenWidth = i11;
        this.targetWidth = i11;
        this.webIndicatorDefaultHeight = INSTANCE.dp2px(context, 2.0f);
        this.mAnimatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: ao.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                WebIndicator.c(this.f15961a, valueAnimator);
            }
        };
        this.mAnimatorListenerAdapter = new b();
    }

    public final void setColor(@NotNull String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        setColor(Color.parseColor(color));
    }

    public /* synthetic */ WebIndicator(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
