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
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import pro.xworld.app.R$styleable;

/* JADX INFO: loaded from: classes8.dex */
public class CircleProgressView1 extends View {
    public static final int TYPE_CIRCLE = 0;
    public static final int TYPE_CLIP = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f41802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f41803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f41804e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f41805f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f41806g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f41807h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f41808i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f41809j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f41810k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public RectF f41811l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ValueAnimator f41812m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Paint f41813n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Paint f41814o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f41815p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f41816q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f41817r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f41818s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public SweepGradient f41819t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Matrix f41820u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f41821v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ValueAnimator.AnimatorUpdateListener f41822w;

    public interface a {
    }

    public CircleProgressView1(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void a(CircleProgressView1 circleProgressView1, ValueAnimator valueAnimator) {
        circleProgressView1.getClass();
        circleProgressView1.f41804e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (circleProgressView1.f41818s) {
            circleProgressView1.invalidate();
        }
    }

    public static int dp2px(Context context, float f10) {
        return (int) TypedValue.applyDimension(1, f10, context.getResources().getDisplayMetrics());
    }

    public static int getScreenHeightInPx(@NonNull Context context) {
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    public static int getScreenWidthInPx(@NonNull Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    public final void b() {
        if (this.f41820u == null) {
            Matrix matrix = new Matrix();
            this.f41820u = matrix;
            int i10 = this.f41809j;
            matrix.setRotate(-93.0f, i10 / 2.0f, i10 / 2.0f);
        }
        if (this.f41819t == null) {
            int i11 = this.f41809j;
            SweepGradient sweepGradient = new SweepGradient(i11 / 2.0f, i11 / 2.0f, new int[]{Color.parseColor("#26D0C6"), Color.parseColor("#26D0C6"), this.f41803d}, (float[]) null);
            this.f41819t = sweepGradient;
            sweepGradient.setLocalMatrix(this.f41820u);
        }
    }

    public final void c() {
        Paint paint = new Paint(1);
        this.f41813n = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = new Paint(1);
        this.f41814o = paint2;
        paint2.setStyle(style);
    }

    public final int d(int i10) {
        int size = View.MeasureSpec.getSize(i10);
        int mode = View.MeasureSpec.getMode(i10);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? getScreenHeightInPx(getContext()) : Math.max(size, this.f41805f) : this.f41810k * 2;
    }

    public final int e(int i10) {
        int size = View.MeasureSpec.getSize(i10);
        int mode = View.MeasureSpec.getMode(i10);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? getScreenWidthInPx(getContext()) : Math.max(size, this.f41805f) : this.f41810k * 2;
    }

    public final void f() {
        if (this.f41817r && !this.f41821v) {
            this.f41821v = true;
            b();
            this.f41813n.setShader(this.f41819t);
        }
    }

    public final void g() {
        ValueAnimator valueAnimator = this.f41812m;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        if (this.f41802c) {
            if (this.f41815p <= 0.0f) {
                this.f41815p = 100.0f;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f41816q);
            this.f41812m = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(this.f41801b);
            this.f41812m.setInterpolator(new LinearInterpolator());
            this.f41812m.addUpdateListener(this.f41822w);
            this.f41812m.start();
        }
    }

    public boolean getShowAnimation() {
        return this.f41802c;
    }

    public boolean isAnimationRunning() {
        ValueAnimator valueAnimator;
        return this.f41802c && (valueAnimator = this.f41812m) != null && valueAnimator.isRunning();
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);
        if (this.f41811l == null) {
            int i10 = this.f41805f;
            int i11 = this.f41809j;
            this.f41811l = new RectF(i10 / 2.0f, i10 / 2.0f, i11 - (i10 / 2.0f), i11 - (i10 / 2.0f));
        }
        f();
        int i12 = this.f41800a;
        if (i12 == 0) {
            int i13 = this.f41809j;
            canvas.drawCircle(i13 / 2.0f, i13 / 2.0f, (i13 / 2.0f) - (this.f41805f / 2.0f), this.f41814o);
            canvas.drawArc(this.f41811l, this.f41806g, (this.f41804e * 360.0f) / 100.0f, false, this.f41813n);
        } else if (i12 == 1) {
            canvas.drawArc(this.f41811l, this.f41806g, this.f41807h - r0, false, this.f41814o);
            canvas.drawArc(this.f41811l, this.f41806g, (this.f41804e * 360.0f) / 100.0f, false, this.f41813n);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int iMin = Math.min(e(i10), d(i11));
        this.f41809j = iMin;
        setMeasuredDimension(iMin, iMin);
        f();
    }

    public void pauseAnimation() {
        ValueAnimator valueAnimator;
        if (!this.f41802c || (valueAnimator = this.f41812m) == null || valueAnimator.isPaused()) {
            return;
        }
        this.f41812m.pause();
    }

    public void resumeAnimation() {
        if (this.f41802c) {
            ValueAnimator valueAnimator = this.f41812m;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                g();
            }
            ValueAnimator valueAnimator2 = this.f41812m;
            if (valueAnimator2 == null || !valueAnimator2.isPaused()) {
                return;
            }
            this.f41812m.resume();
        }
    }

    public void setBackgroundCircleColor(int i10) {
        this.f41808i = i10;
        this.f41814o.setColor(i10);
        invalidate();
    }

    public void setCap(Paint.Cap cap) {
        this.f41813n.setStrokeCap(cap);
        this.f41814o.setStrokeCap(cap);
    }

    public void setDuration(int i10) {
        this.f41801b = i10;
    }

    public void setEndAngle(int i10) {
        this.f41807h = i10;
    }

    public void setNeedInvalidate(boolean z10) {
        this.f41818s = z10;
    }

    public void setOnProgressChangedListener(a aVar) {
    }

    public void setProgress(float f10, boolean z10) {
        this.f41802c = z10;
        if (this.f41800a == 1) {
            f10 = (int) (((this.f41807h - this.f41806g) * 100) / 360.0f);
            this.f41815p = f10;
        } else {
            this.f41815p = 100.0f;
        }
        ValueAnimator valueAnimator = this.f41812m;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            if (this.f41812m.isRunning()) {
                this.f41812m.cancel();
            }
        }
        if (!this.f41802c) {
            this.f41804e = f10;
            this.f41813n.setShader(null);
            invalidate();
        } else {
            this.f41816q = f10;
            if (this.f41817r) {
                b();
                this.f41813n.setShader(this.f41819t);
            }
            g();
        }
    }

    public void setProgressColor(int i10) {
        this.f41803d = i10;
        this.f41813n.setColor(i10);
    }

    public void setProgressType(int i10) {
        this.f41800a = i10;
    }

    public void setProgressWidth(int i10) {
        this.f41805f = i10;
        float f10 = i10;
        this.f41814o.setStrokeWidth(f10);
        this.f41813n.setStrokeWidth(f10);
        this.f41811l = null;
    }

    public void setStartAngle(int i10) {
        this.f41806g = i10;
    }

    public void stopAnimation(boolean z10) {
        ValueAnimator valueAnimator = this.f41812m;
        if (valueAnimator != null) {
            try {
                valueAnimator.removeAllUpdateListeners();
                this.f41812m.cancel();
            } catch (Exception unused) {
            }
        }
        this.f41812m = null;
        if (z10) {
            this.f41804e = 0.0f;
            invalidate();
        }
    }

    public CircleProgressView1(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleProgressView1(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        int iDp2px = dp2px(getContext(), 2.0f);
        this.f41810k = iDp2px;
        this.f41818s = true;
        this.f41822w = new ValueAnimator.AnimatorUpdateListener() { // from class: pro.xworld.app.views.t
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                CircleProgressView1.a(this.f42872a, valueAnimator);
            }
        };
        c();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.CircleProgressView, i10, 0);
        this.f41805f = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.CircleProgressView_progressWidth, iDp2px);
        this.f41803d = typedArrayObtainStyledAttributes.getColor(R$styleable.CircleProgressView_progressColor, Color.parseColor("#0CACA4"));
        this.f41806g = typedArrayObtainStyledAttributes.getInt(R$styleable.CircleProgressView_startAngle, -90);
        this.f41807h = typedArrayObtainStyledAttributes.getInt(R$styleable.CircleProgressView_startAngle, 360);
        this.f41808i = typedArrayObtainStyledAttributes.getColor(R$styleable.CircleProgressView_progressBackgroundColor, Color.parseColor("#7F000000"));
        this.f41802c = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CircleProgressView_animation, false);
        this.f41801b = typedArrayObtainStyledAttributes.getInt(R$styleable.CircleProgressView_duration, 3000);
        this.f41817r = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CircleProgressView_needGradient, true);
        int i11 = typedArrayObtainStyledAttributes.getInt(R$styleable.CircleProgressView_capType, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f41813n.setStrokeWidth(this.f41805f);
        this.f41813n.setColor(this.f41803d);
        this.f41813n.setStrokeCap(i11 == 0 ? Paint.Cap.ROUND : Paint.Cap.BUTT);
        this.f41814o.setStrokeWidth(this.f41805f);
        this.f41814o.setColor(this.f41808i);
        this.f41814o.setStrokeCap(i11 == 0 ? Paint.Cap.ROUND : Paint.Cap.BUTT);
    }
}
