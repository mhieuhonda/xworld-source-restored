package androidx.swiperefreshlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.animation.Animation;
import android.widget.ImageView;
import androidx.core.view.q1;
import androidx.swiperefreshlayout.R$styleable;

/* JADX INFO: loaded from: classes3.dex */
class CircleImageView extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Animation.AnimationListener f15178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15180c;

    public static class a extends OvalShape {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Paint f15181a = new Paint();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15182b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CircleImageView f15183c;

        public a(CircleImageView circleImageView, int i10) {
            this.f15183c = circleImageView;
            this.f15182b = i10;
            a((int) rect().width());
        }

        public final void a(int i10) {
            float f10 = i10 / 2;
            this.f15181a.setShader(new RadialGradient(f10, f10, this.f15182b, new int[]{1023410176, 0}, (float[]) null, Shader.TileMode.CLAMP));
        }

        @Override // android.graphics.drawable.shapes.OvalShape, android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        public void draw(Canvas canvas, Paint paint) {
            float width = this.f15183c.getWidth() / 2;
            float height = this.f15183c.getHeight() / 2;
            canvas.drawCircle(width, height, width, this.f15181a);
            canvas.drawCircle(width, height, r0 - this.f15182b, paint);
        }

        @Override // android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        public void onResize(float f10, float f11) {
            super.onResize(f10, f11);
            a((int) f10);
        }
    }

    public CircleImageView(Context context) {
        ShapeDrawable shapeDrawable;
        super(context);
        float f10 = getContext().getResources().getDisplayMetrics().density;
        int i10 = (int) (1.75f * f10);
        int i11 = (int) (0.0f * f10);
        this.f15179b = (int) (3.5f * f10);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(R$styleable.SwipeRefreshLayout);
        this.f15180c = typedArrayObtainStyledAttributes.getColor(R$styleable.SwipeRefreshLayout_swipeRefreshLayoutProgressSpinnerBackgroundColor, -328966);
        typedArrayObtainStyledAttributes.recycle();
        if (a()) {
            shapeDrawable = new ShapeDrawable(new OvalShape());
            q1.setElevation(this, f10 * 4.0f);
        } else {
            ShapeDrawable shapeDrawable2 = new ShapeDrawable(new a(this, this.f15179b));
            setLayerType(1, shapeDrawable2.getPaint());
            shapeDrawable2.getPaint().setShadowLayer(this.f15179b, i11, i10, 503316480);
            int i12 = this.f15179b;
            setPadding(i12, i12, i12, i12);
            shapeDrawable = shapeDrawable2;
        }
        shapeDrawable.getPaint().setColor(this.f15180c);
        q1.setBackground(this, shapeDrawable);
    }

    public final boolean a() {
        return true;
    }

    public int getBackgroundColor() {
        return this.f15180c;
    }

    @Override // android.view.View
    public void onAnimationEnd() {
        super.onAnimationEnd();
        Animation.AnimationListener animationListener = this.f15178a;
        if (animationListener != null) {
            animationListener.onAnimationEnd(getAnimation());
        }
    }

    @Override // android.view.View
    public void onAnimationStart() {
        super.onAnimationStart();
        Animation.AnimationListener animationListener = this.f15178a;
        if (animationListener != null) {
            animationListener.onAnimationStart(getAnimation());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (a()) {
            return;
        }
        setMeasuredDimension(getMeasuredWidth() + (this.f15179b * 2), getMeasuredHeight() + (this.f15179b * 2));
    }

    public void setAnimationListener(Animation.AnimationListener animationListener) {
        this.f15178a = animationListener;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        if (getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) getBackground()).getPaint().setColor(i10);
            this.f15180c = i10;
        }
    }
}
