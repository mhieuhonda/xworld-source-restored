package net.mikaelzero.mojito.view.sketch.core.decode;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import net.mikaelzero.mojito.view.sketch.core.request.ImageFrom;

/* JADX INFO: loaded from: classes7.dex */
public class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bitmap f33573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f33574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ImageFrom f33575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f33576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f33577e;

    public a(g gVar, Bitmap bitmap) {
        this.f33574b = gVar;
        this.f33573a = bitmap;
    }

    @NonNull
    public Bitmap getBitmap() {
        return this.f33573a;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.decode.c
    @NonNull
    public g getImageAttrs() {
        return this.f33574b;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.decode.c
    public ImageFrom getImageFrom() {
        return this.f33575c;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.decode.c
    public boolean isBanProcess() {
        return this.f33576d;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.decode.c
    public boolean isProcessed() {
        return this.f33577e;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.decode.c
    public void recycle(@NonNull od.a aVar) {
        od.b.freeBitmapToPool(this.f33573a, aVar);
    }

    public void setBitmap(@NonNull Bitmap bitmap) {
        if (bitmap != null) {
            this.f33573a = bitmap;
        }
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.decode.c
    public void setImageFrom(@NonNull ImageFrom imageFrom) {
        this.f33575c = imageFrom;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.decode.c
    @NonNull
    public a setBanProcess(boolean z10) {
        this.f33576d = z10;
        return this;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.decode.c
    @NonNull
    public a setProcessed(boolean z10) {
        this.f33577e = z10;
        return this;
    }
}
