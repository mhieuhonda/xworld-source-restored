package w4;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap f47343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f47344b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BitmapShader f47347e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f47349g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f47353k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f47354l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f47355m;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47345c = 119;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f47346d = new Paint(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Matrix f47348f = new Matrix();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f47350h = new Rect();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f47351i = new RectF();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f47352j = true;

    public c(Resources resources, Bitmap bitmap) {
        this.f47344b = 160;
        if (resources != null) {
            this.f47344b = resources.getDisplayMetrics().densityDpi;
        }
        this.f47343a = bitmap;
        if (bitmap != null) {
            a();
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f47347e = new BitmapShader(bitmap, tileMode, tileMode);
        } else {
            this.f47355m = -1;
            this.f47354l = -1;
            this.f47347e = null;
        }
    }

    public static boolean c(float f10) {
        return f10 > 0.05f;
    }

    public final void a() {
        this.f47354l = this.f47343a.getScaledWidth(this.f47344b);
        this.f47355m = this.f47343a.getScaledHeight(this.f47344b);
    }

    public abstract void b(int i10, int i11, int i12, Rect rect, Rect rect2);

    public final void d() {
        this.f47349g = Math.min(this.f47355m, this.f47354l) / 2;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Bitmap bitmap = this.f47343a;
        if (bitmap == null) {
            return;
        }
        e();
        if (this.f47346d.getShader() == null) {
            canvas.drawBitmap(bitmap, (Rect) null, this.f47350h, this.f47346d);
            return;
        }
        RectF rectF = this.f47351i;
        float f10 = this.f47349g;
        canvas.drawRoundRect(rectF, f10, f10, this.f47346d);
    }

    public void e() {
        c cVar;
        if (this.f47352j) {
            if (this.f47353k) {
                int iMin = Math.min(this.f47354l, this.f47355m);
                cVar = this;
                cVar.b(this.f47345c, iMin, iMin, getBounds(), this.f47350h);
                int iMin2 = Math.min(cVar.f47350h.width(), cVar.f47350h.height());
                cVar.f47350h.inset(Math.max(0, (cVar.f47350h.width() - iMin2) / 2), Math.max(0, (cVar.f47350h.height() - iMin2) / 2));
                cVar.f47349g = iMin2 * 0.5f;
            } else {
                cVar = this;
                cVar.b(cVar.f47345c, cVar.f47354l, cVar.f47355m, getBounds(), cVar.f47350h);
            }
            cVar.f47351i.set(cVar.f47350h);
            if (cVar.f47347e != null) {
                Matrix matrix = cVar.f47348f;
                RectF rectF = cVar.f47351i;
                matrix.setTranslate(rectF.left, rectF.top);
                cVar.f47348f.preScale(cVar.f47351i.width() / cVar.f47343a.getWidth(), cVar.f47351i.height() / cVar.f47343a.getHeight());
                cVar.f47347e.setLocalMatrix(cVar.f47348f);
                cVar.f47346d.setShader(cVar.f47347e);
            }
            cVar.f47352j = false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f47346d.getAlpha();
    }

    public final Bitmap getBitmap() {
        return this.f47343a;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f47346d.getColorFilter();
    }

    public float getCornerRadius() {
        return this.f47349g;
    }

    public int getGravity() {
        return this.f47345c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f47355m;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f47354l;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Bitmap bitmap;
        return (this.f47345c != 119 || this.f47353k || (bitmap = this.f47343a) == null || bitmap.hasAlpha() || this.f47346d.getAlpha() < 255 || c(this.f47349g)) ? -3 : -1;
    }

    @NonNull
    public final Paint getPaint() {
        return this.f47346d;
    }

    public boolean hasAntiAlias() {
        return this.f47346d.isAntiAlias();
    }

    public boolean hasMipMap() {
        throw new UnsupportedOperationException();
    }

    public boolean isCircular() {
        return this.f47353k;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(@NonNull Rect rect) {
        super.onBoundsChange(rect);
        if (this.f47353k) {
            d();
        }
        this.f47352j = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (i10 != this.f47346d.getAlpha()) {
            this.f47346d.setAlpha(i10);
            invalidateSelf();
        }
    }

    public void setAntiAlias(boolean z10) {
        this.f47346d.setAntiAlias(z10);
        invalidateSelf();
    }

    public void setCircular(boolean z10) {
        this.f47353k = z10;
        this.f47352j = true;
        if (!z10) {
            setCornerRadius(0.0f);
            return;
        }
        d();
        this.f47346d.setShader(this.f47347e);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f47346d.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setCornerRadius(float f10) {
        if (this.f47349g == f10) {
            return;
        }
        this.f47353k = false;
        if (c(f10)) {
            this.f47346d.setShader(this.f47347e);
        } else {
            this.f47346d.setShader(null);
        }
        this.f47349g = f10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z10) {
        this.f47346d.setDither(z10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z10) {
        this.f47346d.setFilterBitmap(z10);
        invalidateSelf();
    }

    public void setGravity(int i10) {
        if (this.f47345c != i10) {
            this.f47345c = i10;
            this.f47352j = true;
            invalidateSelf();
        }
    }

    public void setMipMap(boolean z10) {
        throw new UnsupportedOperationException();
    }

    public void setTargetDensity(@NonNull Canvas canvas) {
        setTargetDensity(canvas.getDensity());
    }

    public void setTargetDensity(@NonNull DisplayMetrics displayMetrics) {
        setTargetDensity(displayMetrics.densityDpi);
    }

    public void setTargetDensity(int i10) {
        if (this.f47344b != i10) {
            if (i10 == 0) {
                i10 = 160;
            }
            this.f47344b = i10;
            if (this.f47343a != null) {
                a();
            }
            invalidateSelf();
        }
    }
}
