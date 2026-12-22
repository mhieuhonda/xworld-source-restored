package pro.xworld.app.views;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes8.dex */
public class e0 extends BitmapTransformation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Paint f42213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f42214b;

    public e0(Context context) {
    }

    private Bitmap a(BitmapPool bitmapPool, Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) - (this.f42214b / 2.0f));
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, (bitmap.getWidth() - iMin) / 2, (bitmap.getHeight() - iMin) / 2, iMin, iMin);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapCreateBitmap2 = bitmapPool.get(iMin, iMin, config);
        if (bitmapCreateBitmap2 == null) {
            bitmapCreateBitmap2 = Bitmap.createBitmap(iMin, iMin, config);
        }
        Canvas canvas = new Canvas(bitmapCreateBitmap2);
        Paint paint = new Paint();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmapCreateBitmap, tileMode, tileMode));
        paint.setAntiAlias(true);
        float f10 = iMin / 2.0f;
        canvas.drawCircle(f10, f10, f10, paint);
        Paint paint2 = this.f42213a;
        if (paint2 != null) {
            canvas.drawCircle(f10, f10, f10 - (this.f42214b / 2.0f), paint2);
        }
        return bitmapCreateBitmap2;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    public Bitmap transform(BitmapPool bitmapPool, Bitmap bitmap, int i10, int i11) {
        return a(bitmapPool, bitmap);
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
    }

    public e0(Context context, int i10, int i11) {
        this.f42214b = Resources.getSystem().getDisplayMetrics().density * i10;
        Paint paint = new Paint();
        this.f42213a = paint;
        paint.setDither(true);
        this.f42213a.setAntiAlias(true);
        this.f42213a.setColor(i11);
        this.f42213a.setStyle(Paint.Style.STROKE);
        this.f42213a.setStrokeWidth(this.f42214b);
    }
}
