package net.mikaelzero.mojito.impl;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.camera.video.b;

/* JADX INFO: loaded from: classes7.dex */
public class LoadingView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Paint f33553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Paint f33554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Paint f33555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f33556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f33557e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f33558f;

    public LoadingView(Context context) {
        this(context, null);
    }

    public static int dip2Px(Context context, float f10) {
        return (int) ((f10 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        if (attributeSet == null && !(getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            setLayoutParams(new FrameLayout.LayoutParams(dip2Px(getContext(), 50.0f), dip2Px(getContext(), 50.0f), 17));
        }
        Paint paint = new Paint();
        this.f33553a = paint;
        paint.setAntiAlias(true);
        this.f33553a.setColor(-1);
        Paint paint2 = new Paint();
        this.f33554b = paint2;
        paint2.setAntiAlias(true);
        this.f33554b.setStyle(Paint.Style.STROKE);
        this.f33554b.setColor(-1);
        Paint paint3 = new Paint();
        this.f33555c = paint3;
        paint3.setAntiAlias(true);
        this.f33555c.setStyle(Paint.Style.FILL);
        this.f33555c.setColor(Color.parseColor("#80000000"));
    }

    public void loadCompleted() {
        setVisibility(8);
    }

    public void loadFaild() {
        setProgress(1.0d);
        setVisibility(8);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float height = (getWidth() >= getHeight() ? getHeight() : getWidth()) * 0.8f;
        this.f33558f = height;
        float f10 = (float) (((double) height) * 0.2d);
        this.f33557e = f10;
        this.f33554b.setStrokeWidth(f10 / 6.0f);
        canvas.drawCircle(getWidth() / 2, getHeight() / 2, (this.f33558f / 2.0f) - (this.f33557e / 3.0f), this.f33555c);
        canvas.drawCircle(getWidth() / 2, getHeight() / 2, (this.f33558f / 2.0f) - (this.f33557e / 3.0f), this.f33554b);
        canvas.drawArc(new RectF(((getWidth() / 2) - (this.f33558f / 2.0f)) + this.f33557e, ((getHeight() / 2) - (this.f33558f / 2.0f)) + this.f33557e, ((getWidth() / 2) + (this.f33558f / 2.0f)) - this.f33557e, ((getHeight() / 2) + (this.f33558f / 2.0f)) - this.f33557e), -90.0f, (float) (this.f33556d * 360.0d), true, this.f33553a);
    }

    public void setInsideCircleColor(int i10) {
        this.f33553a.setColor(i10);
    }

    public void setOutsideCircleColor(int i10) {
        this.f33554b.setColor(i10);
    }

    public void setProgress(double d10) {
        double d11 = d10 / 100.0d;
        if (d11 == b.AUDIO_AMPLITUDE_NONE) {
            d11 = 0.083d;
        }
        setVisibility(0);
        this.f33556d = d11;
        invalidate();
    }

    public void setTargetView(View view) {
        if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
        if (view == null) {
            return;
        }
        if (view.getParent() instanceof FrameLayout) {
            ((FrameLayout) view.getParent()).addView(this);
            return;
        }
        if (!(view.getParent() instanceof ViewGroup)) {
            view.getParent();
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        int iIndexOfChild = viewGroup.indexOfChild(view);
        viewGroup.removeView(view);
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        frameLayout.setLayoutParams(layoutParams);
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        viewGroup.addView(frameLayout, iIndexOfChild, layoutParams);
        frameLayout.addView(view);
        frameLayout.addView(this);
    }

    public LoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LoadingView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f33556d = 0.083d;
        a(context, attributeSet);
    }
}
