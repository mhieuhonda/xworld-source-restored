package pro.xworld.app.views;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tapjoy.TJAdUnitConstants;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.R$styleable;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u0086\u00012\u00020\u0001:\u0002ECB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0011J\u001f\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\u000f2\b\b\u0001\u0010\u0015\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u000f¢\u0006\u0004\b#\u0010\u0011J\r\u0010$\u001a\u00020\u000f¢\u0006\u0004\b$\u0010\u0011J\u0015\u0010&\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u001f¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u001f¢\u0006\u0004\b)\u0010'J\u0015\u0010+\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\u0006¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u0014¢\u0006\u0004\b-\u0010.J\u0015\u00100\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020\u0006¢\u0006\u0004\b0\u0010,J\u0015\u00102\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\u0006¢\u0006\u0004\b2\u0010,J\u0015\u00104\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u0006¢\u0006\u0004\b4\u0010,J\u0015\u00106\u001a\u00020\u000f2\u0006\u00105\u001a\u00020\u0006¢\u0006\u0004\b6\u0010,J\u0015\u00108\u001a\u00020\u000f2\u0006\u00107\u001a\u00020\u0006¢\u0006\u0004\b8\u0010,J\u0015\u0010;\u001a\u00020\u000f2\u0006\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010<J\u0015\u0010>\u001a\u00020\u000f2\u0006\u0010=\u001a\u00020\u0006¢\u0006\u0004\b>\u0010,J#\u0010A\u001a\u00020\u000f2\u0014\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000f\u0018\u00010?¢\u0006\u0004\bA\u0010BR\u0016\u00101\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010/\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010DR\u0016\u00103\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010DR\u0016\u00107\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010DR\u0016\u0010=\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010DR$\u0010 \u001a\u00020\u001f2\u0006\u0010F\u001a\u00020\u001f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000e\u0010G\u001a\u0004\bH\u0010IR\u0016\u0010J\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010DR\u0014\u0010K\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010GR\u0016\u0010N\u001a\u00020L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010MR\u0016\u0010P\u001a\u00020L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010MR\u0016\u0010S\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u00105\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010DR\u0014\u0010V\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010DR\u0014\u0010X\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010DR\u0016\u0010Z\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010DR\u0014\u0010\\\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010DR\u0018\u0010`\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R$\u0010c\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000f\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010g\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010i\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010RR\u0016\u0010k\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010RR\u0018\u0010o\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010s\u001a\u0004\u0018\u00010p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010u\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010GR\u0016\u0010(\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010GR\u0014\u0010z\u001a\u00020w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0016\u0010~\u001a\u00020{8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u0017\u0010\u0080\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010RR\u0018\u0010\u0084\u0001\u001a\u00030\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0013\u0010\u0085\u0001\u001a\u00020\u001f8F¢\u0006\u0007\u001a\u0005\b\u0085\u0001\u0010I¨\u0006\u0087\u0001"}, d2 = {"Lpro/xworld/app/views/CircleProgressView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "widthMeasureSpec", "g", "(I)I", "heightMeasureSpec", "f", "", "h", "()V", "e", "i", "", "progress", "c", "(F)V", "d", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "", "showAnimation", "setProgress", "(FZ)V", "resumeAnimation", "pauseAnimation", "invalidate", "stopAnimation", "(Z)V", "needInvalidate", "setNeedInvalidate", "duration", "setDuration", "(I)V", "getCurrentProgress", "()F", "progressColor", "setProgressColor", "progressWidth", "setProgressWidth", "startAngle", "setStartAngle", "progressType", "setProgressType", "endAngle", "setEndAngle", "Landroid/graphics/Paint$Cap;", "cap", "setCap", "(Landroid/graphics/Paint$Cap;)V", TJAdUnitConstants.String.BACKGROUND_COLOR, "setBackgroundCircleColor", "Lkotlin/Function1;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnProgressChangedListener", "(Lkotlin/jvm/functions/Function1;)V", "a", "I", "b", "value", "Z", "getShowAnimation", "()Z", "animatorDuration", "needGradient", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "progressPaint", "j", "backgroundPaint", "k", "F", "currentProgress", "l", "m", "screenWidth", "n", "screenHeight", "o", "viewWidth", "p", "defaultWidth", "Landroid/graphics/RectF;", "q", "Landroid/graphics/RectF;", "rectF", "r", "Lkotlin/jvm/functions/Function1;", "progressListener", "Landroid/animation/ValueAnimator;", "s", "Landroid/animation/ValueAnimator;", "progressAnimator", "t", "totalProgress", "u", "maxProgress", "Landroid/graphics/SweepGradient;", "v", "Landroid/graphics/SweepGradient;", "sweepGradientPro", "Landroid/graphics/Matrix;", "w", "Landroid/graphics/Matrix;", "matrix", "x", "isSetShader", "y", "Lpro/xworld/app/views/CircleProgressView$b;", "z", "Lpro/xworld/app/views/CircleProgressView$b;", "bgHandler", "", o5.a.GPS_MEASUREMENT_IN_PROGRESS, "J", "bgStartTime", "B", "bgProgress", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "C", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "animatorUpdateListener", "isAnimationRunning", "Companion", "app_prodGpRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CircleProgressView extends View {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int TYPE_CIRCLE = 0;
    public static final int TYPE_CLIP = 1;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public long bgStartTime;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    public float bgProgress;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final ValueAnimator.AnimatorUpdateListener animatorUpdateListener;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public int progressWidth;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public int progressColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public int startAngle;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public int endAngle;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public int backgroundColor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public boolean showAnimation;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public int animatorDuration;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final boolean needGradient;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public Paint progressPaint;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public Paint backgroundPaint;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public float currentProgress;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public int progressType;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public final int screenWidth;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    public final int screenHeight;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public int viewWidth;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public final int defaultWidth;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public RectF rectF;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public Function1 progressListener;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public ValueAnimator progressAnimator;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    public float totalProgress;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    public float maxProgress;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    public SweepGradient sweepGradientPro;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public Matrix matrix;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    public boolean isSetShader;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public boolean needInvalidate;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    public final b bgHandler;

    /* JADX INFO: renamed from: pro.xworld.app.views.CircleProgressView$a, reason: from kotlin metadata */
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

    public static final class b extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference f41799a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull CircleProgressView view) {
            super(Looper.getMainLooper());
            Intrinsics.checkNotNullParameter(view, "view");
            this.f41799a = new WeakReference(view);
        }

        @Override // android.os.Handler
        public void handleMessage(@NotNull Message msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            super.handleMessage(msg);
            CircleProgressView circleProgressView = (CircleProgressView) this.f41799a.get();
            if (circleProgressView != null) {
                circleProgressView.c(100.0f);
                removeMessages(1);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CircleProgressView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void b(CircleProgressView circleProgressView, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        float f10 = circleProgressView.bgProgress;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        circleProgressView.currentProgress = f10 + ((Float) animatedValue).floatValue();
        circleProgressView.d();
    }

    public final void c(float progress) {
        if (progress >= 100.0f) {
            this.bgProgress = 0.0f;
        }
        Function1 function1 = this.progressListener;
        if (function1 != null) {
            function1.invoke(Float.valueOf(progress));
        }
    }

    public final void d() {
        ValueAnimator valueAnimator;
        if (!this.needInvalidate) {
            pauseAnimation();
            c((this.currentProgress * 100) / this.totalProgress);
            this.bgStartTime = System.currentTimeMillis();
            float f10 = this.currentProgress;
            int i10 = this.animatorDuration;
            long j10 = ((long) i10) - ((long) ((f10 * i10) / this.totalProgress));
            this.bgHandler.removeMessages(1);
            this.bgHandler.sendEmptyMessageDelayed(1, j10);
            return;
        }
        if (this.bgStartTime > 0) {
            float fCurrentTimeMillis = ((System.currentTimeMillis() - this.bgStartTime) / this.animatorDuration) * this.totalProgress;
            float f11 = (r4 % ((int) r3)) + (fCurrentTimeMillis - ((int) fCurrentTimeMillis));
            this.bgProgress += f11;
            this.currentProgress += f11;
            this.bgStartTime = 0L;
        }
        invalidate();
        c((this.currentProgress * 100) / this.totalProgress);
        if (this.currentProgress < this.totalProgress || (valueAnimator = this.progressAnimator) == null || !valueAnimator.isRunning()) {
            return;
        }
        pauseAnimation();
    }

    public final void e() {
        if (this.matrix == null) {
            Matrix matrix = new Matrix();
            this.matrix = matrix;
            int i10 = this.viewWidth;
            matrix.setRotate(-93.0f, i10 / 2.0f, i10 / 2.0f);
        }
        if (this.sweepGradientPro == null) {
            int i11 = this.viewWidth;
            SweepGradient sweepGradient = new SweepGradient(i11 / 2.0f, i11 / 2.0f, new int[]{Color.parseColor("#26D0C6"), Color.parseColor("#26D0C6"), this.progressColor}, (float[]) null);
            this.sweepGradientPro = sweepGradient;
            sweepGradient.setLocalMatrix(this.matrix);
        }
    }

    public final int f(int heightMeasureSpec) {
        int mode = View.MeasureSpec.getMode(heightMeasureSpec);
        return mode != Integer.MIN_VALUE ? mode != 0 ? mode != 1073741824 ? this.screenHeight : kotlin.ranges.f.coerceAtLeast(View.MeasureSpec.getSize(heightMeasureSpec), this.progressWidth) : this.screenHeight : this.defaultWidth * 2;
    }

    public final int g(int widthMeasureSpec) {
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        return mode != Integer.MIN_VALUE ? mode != 0 ? mode != 1073741824 ? this.screenWidth : kotlin.ranges.f.coerceAtLeast(View.MeasureSpec.getSize(widthMeasureSpec), this.progressWidth) : this.screenWidth : this.defaultWidth * 2;
    }

    public final float getCurrentProgress() {
        return this.currentProgress;
    }

    public final boolean getShowAnimation() {
        return this.showAnimation;
    }

    public final void h() {
        if (this.needGradient && !this.isSetShader) {
            this.isSetShader = true;
            e();
            this.progressPaint.setShader(this.sweepGradientPro);
        }
    }

    public final void i() {
        ValueAnimator valueAnimator = this.progressAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        this.bgStartTime = 0L;
        this.bgProgress = 0.0f;
        if (this.showAnimation) {
            if (this.totalProgress <= 0.0f) {
                this.totalProgress = 100.0f;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.maxProgress);
            this.progressAnimator = valueAnimatorOfFloat;
            if (valueAnimatorOfFloat != null) {
                valueAnimatorOfFloat.setDuration(this.animatorDuration);
                valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                valueAnimatorOfFloat.addUpdateListener(this.animatorUpdateListener);
                valueAnimatorOfFloat.start();
            }
        }
    }

    public final boolean isAnimationRunning() {
        ValueAnimator valueAnimator;
        return this.showAnimation && (valueAnimator = this.progressAnimator) != null && valueAnimator.isRunning();
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        RectF rectF;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.rectF == null) {
            int i10 = this.progressWidth;
            int i11 = this.viewWidth;
            this.rectF = new RectF(i10 / 2.0f, i10 / 2.0f, i11 - (i10 / 2.0f), i11 - (i10 / 2.0f));
        }
        h();
        int i12 = this.progressType;
        if (i12 == 0) {
            int i13 = this.viewWidth;
            canvas.drawCircle(i13 / 2.0f, i13 / 2.0f, (i13 / 2.0f) - (this.progressWidth / 2.0f), this.backgroundPaint);
            RectF rectF2 = this.rectF;
            if (rectF2 != null) {
                canvas.drawArc(rectF2, this.startAngle, (this.currentProgress * 360) / 100, false, this.progressPaint);
                return;
            }
            return;
        }
        if (i12 != 1 || (rectF = this.rectF) == null) {
            return;
        }
        canvas.drawArc(rectF, this.startAngle, this.endAngle - r0, false, this.backgroundPaint);
        canvas.drawArc(rectF, this.startAngle, (this.currentProgress * 360) / 100, false, this.progressPaint);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int iCoerceAtMost = kotlin.ranges.f.coerceAtMost(g(widthMeasureSpec), f(heightMeasureSpec));
        this.viewWidth = iCoerceAtMost;
        setMeasuredDimension(iCoerceAtMost, iCoerceAtMost);
        h();
    }

    public final void pauseAnimation() {
        ValueAnimator valueAnimator;
        this.bgHandler.removeMessages(1);
        if (!this.showAnimation || (valueAnimator = this.progressAnimator) == null || valueAnimator.isPaused()) {
            return;
        }
        valueAnimator.pause();
    }

    public final void resumeAnimation() {
        this.bgHandler.removeMessages(1);
        if (this.showAnimation) {
            ValueAnimator valueAnimator = this.progressAnimator;
            if (valueAnimator == null || valueAnimator == null || !valueAnimator.isRunning()) {
                i();
                return;
            }
            ValueAnimator valueAnimator2 = this.progressAnimator;
            if (valueAnimator2 == null || !valueAnimator2.isPaused()) {
                return;
            }
            valueAnimator2.resume();
        }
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

    public final void setEndAngle(int endAngle) {
        this.endAngle = endAngle;
    }

    public final void setNeedInvalidate(boolean needInvalidate) {
        this.needInvalidate = needInvalidate;
        if (needInvalidate && isAnimationRunning()) {
            resumeAnimation();
        }
    }

    public final void setOnProgressChangedListener(Function1<? super Float, Unit> listener) {
        this.progressListener = listener;
    }

    public final void setProgress(float progress, boolean showAnimation) {
        this.showAnimation = showAnimation;
        if (this.progressType == 1) {
            progress = ((this.endAngle - this.startAngle) * 100) / 360.0f;
            this.totalProgress = progress;
        } else {
            this.totalProgress = 100.0f;
        }
        ValueAnimator valueAnimator = this.progressAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            if (valueAnimator.isRunning()) {
                valueAnimator.cancel();
            }
        }
        if (!this.showAnimation) {
            this.currentProgress = progress;
            this.progressPaint.setShader(null);
            invalidate();
        } else {
            this.maxProgress = progress;
            if (this.needGradient) {
                e();
                this.progressPaint.setShader(this.sweepGradientPro);
            }
            this.bgHandler.removeMessages(1);
            i();
        }
    }

    public final void setProgressColor(int progressColor) {
        this.progressColor = progressColor;
        this.progressPaint.setColor(progressColor);
    }

    public final void setProgressType(int progressType) {
        this.progressType = progressType;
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

    public final void stopAnimation(boolean invalidate) {
        try {
            ValueAnimator valueAnimator = this.progressAnimator;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
                valueAnimator.cancel();
            }
        } catch (Exception unused) {
        }
        this.progressAnimator = null;
        this.progressListener = null;
        this.bgHandler.removeMessages(1);
        this.bgHandler.removeCallbacksAndMessages(null);
        this.bgStartTime = 0L;
        this.bgProgress = 0.0f;
        if (invalidate) {
            this.currentProgress = 0.0f;
            invalidate();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CircleProgressView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircleProgressView(@NotNull Context context, AttributeSet attributeSet, int i10) {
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
        this.needInvalidate = true;
        this.bgHandler = new b(this);
        this.animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: pro.xworld.app.views.s
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                CircleProgressView.b(this.f42410a, valueAnimator);
            }
        };
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.CircleProgressView, i10, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.progressWidth = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.CircleProgressView_progressWidth, iDp2px);
        this.progressColor = typedArrayObtainStyledAttributes.getColor(R$styleable.CircleProgressView_progressColor, Color.parseColor("#0CACA4"));
        this.startAngle = typedArrayObtainStyledAttributes.getInt(R$styleable.CircleProgressView_startAngle, -90);
        this.endAngle = typedArrayObtainStyledAttributes.getInt(R$styleable.CircleProgressView_startAngle, 360);
        this.backgroundColor = typedArrayObtainStyledAttributes.getColor(R$styleable.CircleProgressView_progressBackgroundColor, Color.parseColor("#7F000000"));
        this.showAnimation = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CircleProgressView_animation, false);
        this.animatorDuration = typedArrayObtainStyledAttributes.getInt(R$styleable.CircleProgressView_duration, 3000);
        this.needGradient = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CircleProgressView_needGradient, true);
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

    public /* synthetic */ CircleProgressView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
