package pro.xworld.app.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import pro.xworld.app.R$dimen;
import pro.xworld.app.R$styleable;

/* JADX INFO: loaded from: classes8.dex */
public class NoviceGuideLayout extends FrameLayout {
    public static final int BG_COLOR = Color.parseColor("#b2000000");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Paint f41958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Paint f41959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f41961d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RectF f41962e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f41963f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f41964g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f41965h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f41966i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f41967j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f41968k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f41969l;

    public NoviceGuideLayout(Context context) {
        super(context);
        a();
    }

    private void setMaskParamsAndRect(int[] iArr) {
        int i10 = getResources().getDisplayMetrics().widthPixels;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) findViewById(this.f41960c).getLayoutParams();
        int i11 = iArr[0];
        layoutParams.leftMargin = i11;
        int i12 = iArr[2];
        layoutParams.rightMargin = i10 - i12;
        int i13 = iArr[1];
        layoutParams.topMargin = i13;
        layoutParams.width = i12 - i11;
        int i14 = iArr[3];
        layoutParams.height = i14 - i13;
        this.f41962e.set(i11, i13, i12, i14);
        this.f41969l = true;
        requestLayout();
    }

    public final void a() {
        setWillNotDraw(false);
        Paint paint = new Paint(1);
        this.f41958a = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f41958a.setColor(BG_COLOR);
        this.f41959b = new Paint(1);
        this.f41958a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT));
    }

    public final void b(View view) {
        float fApplyDimension = TypedValue.applyDimension(1, 3.0f, getResources().getDisplayMetrics());
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, fApplyDimension, -fApplyDimension);
        translateAnimation.setDuration(600L);
        translateAnimation.setRepeatCount(-1);
        translateAnimation.setRepeatMode(2);
        view.startAnimation(translateAnimation);
    }

    public View getCropView() {
        return findViewById(this.f41960c);
    }

    public View getImageView() {
        return findViewById(this.f41968k);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        View viewFindViewById;
        super.onAttachedToWindow();
        int i10 = this.f41967j;
        if (i10 <= 0 || (viewFindViewById = findViewById(i10)) == null) {
            return;
        }
        b(viewFindViewById);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        View viewFindViewById;
        super.onDetachedFromWindow();
        int i10 = this.f41967j;
        if (i10 <= 0 || (viewFindViewById = findViewById(i10)) == null) {
            return;
        }
        viewFindViewById.clearAnimation();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i10 = this.f41961d;
        if (i10 == 0) {
            RectF rectF = this.f41962e;
            canvas.drawRoundRect(rectF, rectF.width() / 2.0f, this.f41962e.height() / 2.0f, this.f41959b);
        } else if (i10 == 1) {
            RectF rectF2 = this.f41962e;
            int i11 = this.f41963f;
            canvas.drawRoundRect(rectF2, i11, i11, this.f41959b);
        }
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.f41958a);
        super.onDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.f41969l) {
            return;
        }
        int i14 = this.f41960c;
        if (i14 > 0) {
            View viewFindViewById = findViewById(i14);
            this.f41962e.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        }
        if (this.f41964g <= 0 || this.f41965h <= 0) {
            return;
        }
        int width = getWidth() / this.f41964g;
        int i15 = this.f41965h * width;
        int i16 = i15 - width;
        this.f41962e.set(i16, i13 - getContext().getResources().getDimensionPixelSize(R$dimen.tabbar_height), i15, i13);
        int childCount = getChildCount();
        for (int i17 = 0; i17 < childCount; i17++) {
            getChildAt(i17).setLeft(i16);
        }
    }

    public void setMaskRect(int[] iArr) {
        try {
            setMaskParamsAndRect(iArr);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public NoviceGuideLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NoviceGuideLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.NoviceGuideLayout, i10, 0);
        this.f41960c = typedArrayObtainStyledAttributes.getResourceId(R$styleable.NoviceGuideLayout_novice_shape_id, -1);
        this.f41961d = typedArrayObtainStyledAttributes.getInt(R$styleable.NoviceGuideLayout_novice_shape, -1);
        this.f41963f = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.NoviceGuideLayout_fillet, 0);
        this.f41964g = typedArrayObtainStyledAttributes.getInt(R$styleable.NoviceGuideLayout_width_weight, 0);
        this.f41965h = typedArrayObtainStyledAttributes.getInt(R$styleable.NoviceGuideLayout_width_order, 0);
        this.f41966i = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.NoviceGuideLayout_novice_radius, 0);
        this.f41967j = typedArrayObtainStyledAttributes.getResourceId(R$styleable.NoviceGuideLayout_novice_next_id, -1);
        this.f41968k = typedArrayObtainStyledAttributes.getResourceId(R$styleable.NoviceGuideLayout_novice_img_id, -1);
        typedArrayObtainStyledAttributes.recycle();
        this.f41962e = new RectF();
        a();
    }
}
