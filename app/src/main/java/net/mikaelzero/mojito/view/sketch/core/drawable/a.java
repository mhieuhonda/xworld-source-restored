package net.mikaelzero.mojito.view.sketch.core.drawable;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f33595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f33596b;
    protected Bitmap bitmap;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public net.mikaelzero.mojito.view.sketch.core.decode.g f33597c;

    public a(@NonNull Bitmap bitmap, @NonNull String str, @NonNull String str2, @NonNull net.mikaelzero.mojito.view.sketch.core.decode.g gVar) {
        if (bitmap == null || bitmap.isRecycled()) {
            throw new IllegalArgumentException("bitmap is null or recycled");
        }
        this.bitmap = bitmap;
        this.f33595a = str;
        this.f33596b = str2;
        this.f33597c = gVar;
    }

    @NonNull
    public net.mikaelzero.mojito.view.sketch.core.decode.g getAttrs() {
        return this.f33597c;
    }

    public Bitmap getBitmap() {
        return this.bitmap;
    }

    public Bitmap.Config getBitmapConfig() {
        Bitmap bitmap = this.bitmap;
        if (bitmap != null) {
            return bitmap.getConfig();
        }
        return null;
    }

    public int getByteCount() {
        return yd.f.getByteCount(getBitmap());
    }

    @NonNull
    public abstract String getInfo();

    @NonNull
    public String getKey() {
        return this.f33595a;
    }

    @NonNull
    public String getUri() {
        return this.f33596b;
    }
}
