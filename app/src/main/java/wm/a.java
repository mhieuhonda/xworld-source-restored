package wm;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f47595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Shader f47596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f47597c = new RectF();

    public a(float f10) {
        a(f10);
    }

    public final void a(float f10) {
        float fMax = Math.max(0.0f, f10);
        if (fMax != this.f47595a) {
            this.f47595a = fMax;
            this.f47596b = null;
        }
    }

    @NonNull
    public RectF getBounds() {
        return this.f47597c;
    }

    public float getCornerRadius() {
        return this.f47595a;
    }

    @Override // wm.b
    public void onBoundsChange(Rect rect) {
        this.f47597c.set(rect);
        this.f47596b = null;
    }

    @Override // wm.b
    public void onDraw(Canvas canvas, Paint paint, Bitmap bitmap) {
        if (this.f47595a == 0.0f) {
            canvas.drawBitmap(bitmap, (Rect) null, this.f47597c, paint);
            return;
        }
        if (this.f47596b == null) {
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f47596b = new BitmapShader(bitmap, tileMode, tileMode);
            Matrix matrix = new Matrix();
            RectF rectF = this.f47597c;
            matrix.setTranslate(rectF.left, rectF.top);
            matrix.preScale(this.f47597c.width() / bitmap.getWidth(), this.f47597c.height() / bitmap.getHeight());
            this.f47596b.setLocalMatrix(matrix);
        }
        paint.setShader(this.f47596b);
        RectF rectF2 = this.f47597c;
        float f10 = this.f47595a;
        canvas.drawRoundRect(rectF2, f10, f10, paint);
    }

    public void setCornerRadius(float f10) {
        a(f10);
    }
}
