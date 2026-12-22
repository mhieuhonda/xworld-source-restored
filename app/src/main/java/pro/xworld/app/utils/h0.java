package pro.xworld.app.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes8.dex */
public class h0 extends BitmapTransformation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f41449a = getClass().getName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Paint f41450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f41451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f41452d;

    public h0(float f10, int i10) {
        this.f41451c = f10;
        this.f41452d = i10;
        Paint paint = new Paint();
        this.f41450b = paint;
        paint.setColor(i10);
        this.f41450b.setStyle(Paint.Style.STROKE);
        this.f41450b.setAntiAlias(true);
        this.f41450b.setStrokeWidth(f10);
        this.f41450b.setDither(true);
    }

    public final Bitmap a(BitmapPool bitmapPool, Bitmap bitmap) {
        int iMin = Math.min(bitmap.getWidth(), bitmap.getHeight());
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
        canvas.drawCircle(f10, f10, f10 - (this.f41451c / 2.0f), this.f41450b);
        return bitmapCreateBitmap2;
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return obj instanceof h0;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.f41449a.hashCode();
    }

    @Override // com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    public Bitmap transform(@NonNull BitmapPool bitmapPool, @NonNull Bitmap bitmap, int i10, int i11) {
        return a(bitmapPool, bitmap);
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(this.f41449a.getBytes(Key.CHARSET));
    }
}
