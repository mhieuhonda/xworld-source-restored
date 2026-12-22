package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.ViewParent;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.R$styleable;

/* JADX INFO: loaded from: classes3.dex */
public class MotionTelltales extends MockView {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Paint f12025k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public MotionLayout f12026l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float[] f12027m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Matrix f12028n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f12029o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f12030p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f12031q;

    public MotionTelltales(Context context) {
        super(context);
        this.f12025k = new Paint();
        this.f12027m = new float[2];
        this.f12028n = new Matrix();
        this.f12029o = 0;
        this.f12030p = -65281;
        this.f12031q = 0.25f;
        a(context, null);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MotionTelltales);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.MotionTelltales_telltales_tailColor) {
                    this.f12030p = typedArrayObtainStyledAttributes.getColor(index, this.f12030p);
                } else if (index == R$styleable.MotionTelltales_telltales_velocityMode) {
                    this.f12029o = typedArrayObtainStyledAttributes.getInt(index, this.f12029o);
                } else if (index == R$styleable.MotionTelltales_telltales_tailScale) {
                    this.f12031q = typedArrayObtainStyledAttributes.getFloat(index, this.f12031q);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f12025k.setColor(this.f12030p);
        this.f12025k.setStrokeWidth(5.0f);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // androidx.constraintlayout.utils.widget.MockView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        getMatrix().invert(this.f12028n);
        if (this.f12026l == null) {
            ViewParent parent = getParent();
            if (parent instanceof MotionLayout) {
                this.f12026l = (MotionLayout) parent;
                return;
            }
            return;
        }
        int width = getWidth();
        int height = getHeight();
        float[] fArr = {0.1f, 0.25f, 0.5f, 0.75f, 0.9f};
        for (int i10 = 0; i10 < 5; i10++) {
            float f10 = fArr[i10];
            for (int i11 = 0; i11 < 5; i11++) {
                float f11 = fArr[i11];
                this.f12026l.getViewVelocity(this, f11, f10, this.f12027m, this.f12029o);
                this.f12028n.mapVectors(this.f12027m);
                float f12 = width * f11;
                float f13 = height * f10;
                float[] fArr2 = this.f12027m;
                float f14 = fArr2[0];
                float f15 = this.f12031q;
                float f16 = f13 - (fArr2[1] * f15);
                this.f12028n.mapVectors(fArr2);
                canvas.drawLine(f12, f13, f12 - (f14 * f15), f16, this.f12025k);
            }
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        postInvalidate();
    }

    public void setText(CharSequence charSequence) {
        this.mText = charSequence.toString();
        requestLayout();
    }

    public MotionTelltales(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12025k = new Paint();
        this.f12027m = new float[2];
        this.f12028n = new Matrix();
        this.f12029o = 0;
        this.f12030p = -65281;
        this.f12031q = 0.25f;
        a(context, attributeSet);
    }

    public MotionTelltales(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f12025k = new Paint();
        this.f12027m = new float[2];
        this.f12028n = new Matrix();
        this.f12029o = 0;
        this.f12030p = -65281;
        this.f12031q = 0.25f;
        a(context, attributeSet);
    }
}
