package pro.xworld.app.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.face.ModuleDescriptor;

/* JADX INFO: loaded from: classes8.dex */
public class b extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f43219a = new Paint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f43220b = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f43221c = -2147450625;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f43222d = 20;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f43223e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f43224f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RectF f43225g = new RectF();

    public static int getOpacityFromColor(int i10) {
        int i11 = i10 >>> 24;
        if (i11 == 255) {
            return -1;
        }
        return i11 == 0 ? -2 : -3;
    }

    public final void a(Canvas canvas, int i10, int i11) {
        Rect bounds = getBounds();
        int iCenterX = bounds.centerX() - (this.f43222d / 2);
        int iCenterY = bounds.centerY() - (this.f43222d / 2);
        this.f43219a.setColor(i11);
        int i12 = this.f43222d;
        this.f43225g.set(iCenterX, iCenterY, iCenterX + i12, iCenterY + i12);
        canvas.drawArc(this.f43225g, -90.0f, (i10 * 360) / ModuleDescriptor.MODULE_VERSION, true, this.f43219a);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f43224f && this.f43223e == 0) {
            return;
        }
        a(canvas, ModuleDescriptor.MODULE_VERSION, this.f43220b);
        a(canvas, this.f43223e, this.f43221c);
    }

    public int getBackgroundColor() {
        return this.f43220b;
    }

    public int getColor() {
        return this.f43221c;
    }

    public boolean getHideWhenZero() {
        return this.f43224f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return getOpacityFromColor(this.f43219a.getColor());
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i10) {
        this.f43223e = i10;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f43219a.setAlpha(i10);
    }

    public void setBackgroundColor(int i10) {
        if (this.f43220b != i10) {
            this.f43220b = i10;
            invalidateSelf();
        }
    }

    public void setBarWidth(int i10) {
        if (this.f43222d != i10) {
            this.f43222d = i10;
            invalidateSelf();
        }
    }

    public void setColor(int i10) {
        if (this.f43221c != i10) {
            this.f43221c = i10;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f43219a.setColorFilter(colorFilter);
    }

    public void setHideWhenZero(boolean z10) {
        this.f43224f = z10;
    }
}
