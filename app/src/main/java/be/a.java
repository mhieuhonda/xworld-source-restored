package be;

import android.graphics.Bitmap;
import android.graphics.Rect;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public class a {
    public Bitmap bitmap;
    public c decoder;
    public int inSampleSize;

    @NonNull
    public Rect drawRect = new Rect();

    @NonNull
    public Rect srcRect = new Rect();
    public float scale = -1.0f;

    @NonNull
    public Rect bitmapDrawSrcRect = new Rect();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public yd.b f16176a = new yd.b();

    public void clean(@NonNull od.a aVar) {
        Bitmap bitmap = this.bitmap;
        if (bitmap != null) {
            od.b.freeBitmapToPoolForRegionDecoder(bitmap, aVar);
            this.bitmap = null;
        }
        this.bitmapDrawSrcRect.setEmpty();
        this.srcRect.setEmpty();
        this.drawRect.setEmpty();
        this.inSampleSize = 0;
        this.scale = -1.0f;
        this.decoder = null;
    }

    @NonNull
    public String getInfo() {
        return "(drawRect:" + this.drawRect.toShortString() + ",srcRect:" + this.srcRect.toShortString() + ",inSampleSize:" + this.inSampleSize + ",scale:" + this.scale + ",key:" + this.f16176a.getKey() + ",hashCode:" + Integer.toHexString(hashCode()) + ")";
    }

    public int getKey() {
        return this.f16176a.getKey();
    }

    public boolean isDecodeParamEmpty() {
        return this.drawRect.isEmpty() || this.drawRect.isEmpty() || this.srcRect.isEmpty() || this.srcRect.isEmpty() || this.inSampleSize == 0 || this.scale == -1.0f;
    }

    public boolean isEmpty() {
        Bitmap bitmap = this.bitmap;
        return bitmap == null || bitmap.isRecycled() || isDecodeParamEmpty();
    }

    public boolean isExpired(int i10) {
        return this.f16176a.getKey() != i10;
    }

    public void refreshKey() {
        this.f16176a.refresh();
    }
}
