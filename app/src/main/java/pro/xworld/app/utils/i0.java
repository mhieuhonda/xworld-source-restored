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
public class i0 extends BitmapTransformation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f41466a = getClass().getName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Paint f41467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f41468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f41469d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f41470e;

    public i0(float f10, float f11, int i10) {
        this.f41468c = f10;
        this.f41469d = f11;
        this.f41470e = i10;
        Paint paint = new Paint();
        this.f41467b = paint;
        paint.setColor(i10);
        this.f41467b.setStyle(Paint.Style.STROKE);
        this.f41467b.setAntiAlias(true);
        this.f41467b.setStrokeWidth(f11);
        this.f41467b.setDither(true);
    }

    private Bitmap a(BitmapPool bitmapPool, Bitmap bitmap) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight());
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapCreateBitmap2 = bitmapPool.get(width, height, config);
        if (bitmapCreateBitmap2 == null) {
            bitmapCreateBitmap2 = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), config);
        }
        Canvas canvas = new Canvas(bitmapCreateBitmap2);
        Paint paint = new Paint();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmapCreateBitmap, tileMode, tileMode));
        paint.setAntiAlias(true);
        float width2 = bitmap.getWidth();
        float height2 = bitmap.getHeight();
        float f10 = this.f41468c;
        canvas.drawRoundRect(0.0f, 0.0f, width2, height2, f10, f10, paint);
        float width3 = bitmap.getWidth();
        float height3 = bitmap.getHeight();
        float f11 = this.f41468c;
        canvas.drawRoundRect(0.0f, 0.0f, width3, height3, f11, f11, this.f41467b);
        return bitmapCreateBitmap2;
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return obj instanceof i0;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.f41466a.hashCode();
    }

    @Override // com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    public Bitmap transform(@NonNull BitmapPool bitmapPool, @NonNull Bitmap bitmap, int i10, int i11) {
        return a(bitmapPool, bitmap);
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(this.f41466a.getBytes(Key.CHARSET));
    }
}
