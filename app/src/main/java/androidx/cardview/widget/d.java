package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public class d extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f4130a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f4132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f4133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f4134e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorStateList f4137h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuffColorFilter f4138i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f4139j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4135f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4136g = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PorterDuff.Mode f4140k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f4131b = new Paint(5);

    public d(ColorStateList colorStateList, float f10) {
        this.f4130a = f10;
        c(colorStateList);
        this.f4132c = new RectF();
        this.f4133d = new Rect();
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    public float b() {
        return this.f4134e;
    }

    public final void c(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f4137h = colorStateList;
        this.f4131b.setColor(colorStateList.getColorForState(getState(), this.f4137h.getDefaultColor()));
    }

    public void d(float f10, boolean z10, boolean z11) {
        if (f10 == this.f4134e && this.f4135f == z10 && this.f4136g == z11) {
            return;
        }
        this.f4134e = f10;
        this.f4135f = z10;
        this.f4136g = z11;
        f(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z10;
        Paint paint = this.f4131b;
        if (this.f4138i == null || paint.getColorFilter() != null) {
            z10 = false;
        } else {
            paint.setColorFilter(this.f4138i);
            z10 = true;
        }
        RectF rectF = this.f4132c;
        float f10 = this.f4130a;
        canvas.drawRoundRect(rectF, f10, f10, paint);
        if (z10) {
            paint.setColorFilter(null);
        }
    }

    public void e(float f10) {
        if (f10 == this.f4130a) {
            return;
        }
        this.f4130a = f10;
        f(null);
        invalidateSelf();
    }

    public final void f(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f4132c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f4133d.set(rect);
        if (this.f4135f) {
            this.f4133d.inset((int) Math.ceil(e.a(this.f4134e, this.f4130a, this.f4136g)), (int) Math.ceil(e.b(this.f4134e, this.f4130a, this.f4136g)));
            this.f4132c.set(this.f4133d);
        }
    }

    public ColorStateList getColor() {
        return this.f4137h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f4133d, this.f4130a);
    }

    public float getRadius() {
        return this.f4130a;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f4139j;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f4137h;
        return (colorStateList2 != null && colorStateList2.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        f(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f4137h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z10 = colorForState != this.f4131b.getColor();
        if (z10) {
            this.f4131b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f4139j;
        if (colorStateList2 == null || (mode = this.f4140k) == null) {
            return z10;
        }
        this.f4138i = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f4131b.setAlpha(i10);
    }

    public void setColor(ColorStateList colorStateList) {
        c(colorStateList);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f4131b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f4139j = colorStateList;
        this.f4138i = a(colorStateList, this.f4140k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f4140k = mode;
        this.f4138i = a(this.f4139j, mode);
        invalidateSelf();
    }
}
