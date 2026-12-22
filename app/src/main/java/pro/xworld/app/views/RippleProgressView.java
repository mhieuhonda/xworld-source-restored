package pro.xworld.app.views;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$styleable;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 T2\u00020\u0001:\u0001.B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\f2\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b \u0010\u001eJ\u0015\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010\u001eJ\u0015\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u0006¢\u0006\u0004\b$\u0010\u001eJ\u0015\u0010'\u001a\u00020\f2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\u00020\f2\u0006\u0010)\u001a\u00020\u0006¢\u0006\u0004\b*\u0010\u001eJ\u0017\u0010+\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b-\u0010,R\u0016\u0010!\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u0010\u001f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010/R\u0016\u0010#\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010/R\u0016\u0010)\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010/R\u0016\u00102\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010/R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00108\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00105R\u0016\u0010;\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010=\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010/R\u0014\u0010?\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010/R\u0016\u0010A\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010/R\u0014\u0010C\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010/R\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010K\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010M\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010:R\u0016\u0010O\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010:R\u0014\u0010S\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010R¨\u0006U"}, d2 = {"Lpro/xworld/app/views/RippleProgressView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "", "progress", "startAnimationExpansion", "(F)V", "startAnimationContraction", "", "needInvisible", "stopAnimation", "(Z)V", "duration", "setDuration", "(I)V", "progressColor", "setProgressColor", "progressWidth", "setProgressWidth", "startAngle", "setStartAngle", "Landroid/graphics/Paint$Cap;", "cap", "setCap", "(Landroid/graphics/Paint$Cap;)V", TJAdUnitConstants.String.BACKGROUND_COLOR, "setBackgroundCircleColor", "d", "(I)I", "c", "a", "I", "b", "e", "animatorDuration", "Landroid/graphics/Paint;", "f", "Landroid/graphics/Paint;", "progressPaint", "g", "backgroundPaint", "h", "F", "currentProgress", "i", "screenWidth", "j", "screenHeight", "k", "viewWidth", "l", "defaultWidth", "Landroid/graphics/RectF;", "m", "Landroid/graphics/RectF;", "rectF", "Landroid/animation/ValueAnimator;", "n", "Landroid/animation/ValueAnimator;", "progressAnimator", "o", "totalProgress", "p", "maxProgress", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "q", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "animatorUpdateListener", "Companion", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RippleProgressView extends View {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public int progressWidth;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public int progressColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public int startAngle;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public int backgroundColor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public int animatorDuration;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public Paint progressPaint;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public Paint backgroundPaint;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public float currentProgress;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final int screenWidth;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public final int screenHeight;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public int viewWidth;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public final int defaultWidth;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public RectF rectF;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    public ValueAnimator progressAnimator;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public float totalProgress;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public float maxProgress;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public final ValueAnimator.AnimatorUpdateListener animatorUpdateListener;

    /* JADX INFO: renamed from: pro.xworld.app.views.RippleProgressView$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int dp2px(@NotNull Context context, float f10) {
            Intrinsics.checkNotNullParameter(context, "context");
            return (int) TypedValue.applyDimension(1, f10, context.getResources().getDisplayMetrics());
        }

        public final int getScreenHeightInPx(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return context.getResources().getDisplayMetrics().heightPixels;
        }

        public final int getScreenWidthInPx(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return context.getResources().getDisplayMetrics().widthPixels;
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
            RippleProgressView.this.setVisibility(4);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RippleProgressView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void b(RippleProgressView rippleProgressView, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        rippleProgressView.currentProgress = ((Float) animatedValue).floatValue();
        rippleProgressView.invalidate();
    }

    public static /* synthetic */ void stopAnimation$default(RippleProgressView rippleProgressView, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        rippleProgressView.stopAnimation(z10);
    }

    public final int c(int heightMeasureSpec) {
        int mode = View.MeasureSpec.getMode(heightMeasureSpec);
        return mode != Integer.MIN_VALUE ? mode != 0 ? mode != 1073741824 ? this.screenHeight : kotlin.ranges.f.coerceAtLeast(View.MeasureSpec.getSize(heightMeasureSpec), this.progressWidth) : this.screenHeight : this.defaultWidth * 2;
    }

    public final int d(int widthMeasureSpec) {
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        return mode != Integer.MIN_VALUE ? mode != 0 ? mode != 1073741824 ? this.screenWidth : kotlin.ranges.f.coerceAtLeast(View.MeasureSpec.getSize(widthMeasureSpec), this.progressWidth) : this.screenWidth : this.defaultWidth * 2;
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.rectF == null) {
            int i10 = this.progressWidth;
            int i11 = this.viewWidth;
            this.rectF = new RectF(i10 / 2.0f, i10 / 2.0f, i11 - (i10 / 2.0f), i11 - (i10 / 2.0f));
        }
        int i12 = this.viewWidth;
        canvas.drawCircle(i12 / 2.0f, i12 / 2.0f, (i12 / 2.0f) - (this.progressWidth / 2.0f), this.backgroundPaint);
        RectF rectF = this.rectF;
        if (rectF != null) {
            canvas.drawArc(rectF, this.startAngle, (this.currentProgress * 360) / 100, false, this.progressPaint);
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int iCoerceAtMost = kotlin.ranges.f.coerceAtMost(d(widthMeasureSpec), c(heightMeasureSpec));
        this.viewWidth = iCoerceAtMost;
        setMeasuredDimension(iCoerceAtMost, iCoerceAtMost);
    }

    public final void setBackgroundCircleColor(int backgroundColor) {
        this.backgroundColor = backgroundColor;
        this.backgroundPaint.setColor(backgroundColor);
        invalidate();
    }

    public final void setCap(@NotNull Paint.Cap cap) {
        Intrinsics.checkNotNullParameter(cap, "cap");
        this.progressPaint.setStrokeCap(cap);
        this.backgroundPaint.setStrokeCap(cap);
    }

    public final void setDuration(int duration) {
        this.animatorDuration = duration;
    }

    public final void setProgressColor(int progressColor) {
        this.progressColor = progressColor;
        this.progressPaint.setColor(progressColor);
    }

    public final void setProgressWidth(int progressWidth) {
        this.progressWidth = progressWidth;
        float f10 = progressWidth;
        this.progressPaint.setStrokeWidth(f10);
        this.backgroundPaint.setStrokeWidth(f10);
        this.rectF = null;
    }

    public final void setStartAngle(int startAngle) {
        this.startAngle = startAngle;
    }

    public final void startAnimationContraction(float progress) {
        stopAnimation(false);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.maxProgress, progress);
        this.progressAnimator = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.setDuration(this.animatorDuration);
            valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimatorOfFloat.addUpdateListener(this.animatorUpdateListener);
            valueAnimatorOfFloat.addListener(new b());
            valueAnimatorOfFloat.start();
        }
    }

    public final void startAnimationExpansion(float progress) {
        setVisibility(0);
        stopAnimation(false);
        float f10 = 20.0f + progress;
        this.maxProgress = f10;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(progress, f10);
        this.progressAnimator = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.setDuration(this.animatorDuration);
            valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimatorOfFloat.addUpdateListener(this.animatorUpdateListener);
            valueAnimatorOfFloat.start();
        }
    }

    public final void stopAnimation(boolean needInvisible) {
        if (needInvisible) {
            setVisibility(4);
        }
        try {
            ValueAnimator valueAnimator = this.progressAnimator;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
                valueAnimator.removeAllListeners();
                valueAnimator.cancel();
            }
        } catch (Exception unused) {
        }
        this.progressAnimator = null;
        this.currentProgress = 0.0f;
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RippleProgressView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RippleProgressView(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        Companion companion = INSTANCE;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.screenWidth = companion.getScreenWidthInPx(context2);
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        this.screenHeight = companion.getScreenHeightInPx(context3);
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        int iDp2px = companion.dp2px(context4, 2.0f);
        this.defaultWidth = iDp2px;
        this.totalProgress = 100.0f;
        this.maxProgress = 20.0f;
        this.animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: pro.xworld.app.views.o0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                RippleProgressView.b(this.f42318a, valueAnimator);
            }
        };
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.CircleProgressView, i10, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.progressWidth = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.CircleProgressView_progressWidth, iDp2px);
        this.progressColor = typedArrayObtainStyledAttributes.getColor(R$styleable.CircleProgressView_progressColor, Color.parseColor("#0CACA4"));
        this.startAngle = typedArrayObtainStyledAttributes.getInt(R$styleable.CircleProgressView_startAngle, -90);
        this.backgroundColor = typedArrayObtainStyledAttributes.getColor(R$styleable.CircleProgressView_progressBackgroundColor, Color.parseColor("#7F000000"));
        this.animatorDuration = typedArrayObtainStyledAttributes.getInt(R$styleable.CircleProgressView_duration, kh.a.DilithiumPolyT1PackedBytes);
        int i11 = typedArrayObtainStyledAttributes.getInt(R$styleable.CircleProgressView_capType, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.progressPaint = new Paint(1);
        this.backgroundPaint = new Paint(1);
        Paint paint = this.progressPaint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(this.progressWidth);
        paint.setColor(this.progressColor);
        paint.setStrokeCap(i11 == 0 ? Paint.Cap.ROUND : Paint.Cap.BUTT);
        Paint paint2 = this.backgroundPaint;
        paint2.setStyle(style);
        paint2.setStrokeWidth(this.progressWidth);
        paint2.setColor(this.backgroundColor);
        paint2.setStrokeCap(i11 == 0 ? Paint.Cap.ROUND : Paint.Cap.BUTT);
    }

    public /* synthetic */ RippleProgressView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
