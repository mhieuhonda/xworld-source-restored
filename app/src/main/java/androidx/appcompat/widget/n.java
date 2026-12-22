package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.appcompat.R$styleable;
import androidx.core.view.q1;

/* JADX INFO: loaded from: classes.dex */
public class n extends l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SeekBar f1466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f1467e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ColorStateList f1468f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PorterDuff.Mode f1469g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1470h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1471i;

    public n(SeekBar seekBar) {
        super(seekBar);
        this.f1468f = null;
        this.f1469g = null;
        this.f1470h = false;
        this.f1471i = false;
        this.f1466d = seekBar;
    }

    @Override // androidx.appcompat.widget.l
    public void c(AttributeSet attributeSet, int i10) {
        super.c(attributeSet, i10);
        m0 m0VarObtainStyledAttributes = m0.obtainStyledAttributes(this.f1466d.getContext(), attributeSet, R$styleable.AppCompatSeekBar, i10, 0);
        SeekBar seekBar = this.f1466d;
        q1.saveAttributeDataForStyleable(seekBar, seekBar.getContext(), R$styleable.AppCompatSeekBar, attributeSet, m0VarObtainStyledAttributes.getWrappedTypeArray(), i10, 0);
        Drawable drawableIfKnown = m0VarObtainStyledAttributes.getDrawableIfKnown(R$styleable.AppCompatSeekBar_android_thumb);
        if (drawableIfKnown != null) {
            this.f1466d.setThumb(drawableIfKnown);
        }
        j(m0VarObtainStyledAttributes.getDrawable(R$styleable.AppCompatSeekBar_tickMark));
        if (m0VarObtainStyledAttributes.hasValue(R$styleable.AppCompatSeekBar_tickMarkTintMode)) {
            this.f1469g = z.parseTintMode(m0VarObtainStyledAttributes.getInt(R$styleable.AppCompatSeekBar_tickMarkTintMode, -1), this.f1469g);
            this.f1471i = true;
        }
        if (m0VarObtainStyledAttributes.hasValue(R$styleable.AppCompatSeekBar_tickMarkTint)) {
            this.f1468f = m0VarObtainStyledAttributes.getColorStateList(R$styleable.AppCompatSeekBar_tickMarkTint);
            this.f1470h = true;
        }
        m0VarObtainStyledAttributes.recycle();
        f();
    }

    public final void f() {
        Drawable drawable = this.f1467e;
        if (drawable != null) {
            if (this.f1470h || this.f1471i) {
                Drawable drawableWrap = w4.a.wrap(drawable.mutate());
                this.f1467e = drawableWrap;
                if (this.f1470h) {
                    w4.a.setTintList(drawableWrap, this.f1468f);
                }
                if (this.f1471i) {
                    w4.a.setTintMode(this.f1467e, this.f1469g);
                }
                if (this.f1467e.isStateful()) {
                    this.f1467e.setState(this.f1466d.getDrawableState());
                }
            }
        }
    }

    public void g(Canvas canvas) {
        if (this.f1467e != null) {
            int max = this.f1466d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f1467e.getIntrinsicWidth();
                int intrinsicHeight = this.f1467e.getIntrinsicHeight();
                int i10 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i11 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f1467e.setBounds(-i10, -i11, i10, i11);
                float width = ((this.f1466d.getWidth() - this.f1466d.getPaddingLeft()) - this.f1466d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f1466d.getPaddingLeft(), this.f1466d.getHeight() / 2);
                for (int i12 = 0; i12 <= max; i12++) {
                    this.f1467e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    public void h() {
        Drawable drawable = this.f1467e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f1466d.getDrawableState())) {
            this.f1466d.invalidateDrawable(drawable);
        }
    }

    public void i() {
        Drawable drawable = this.f1467e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    public void j(Drawable drawable) {
        Drawable drawable2 = this.f1467e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1467e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f1466d);
            w4.a.setLayoutDirection(drawable, this.f1466d.getLayoutDirection());
            if (drawable.isStateful()) {
                drawable.setState(this.f1466d.getDrawableState());
            }
            f();
        }
        this.f1466d.invalidate();
    }
}
