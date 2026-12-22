package net.mikaelzero.mojito.view.sketch.core.request;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bitmap f33716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public net.mikaelzero.mojito.view.sketch.core.drawable.d f33717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ImageFrom f33718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public net.mikaelzero.mojito.view.sketch.core.decode.g f33719d;

    public w(@NonNull Bitmap bitmap, @NonNull net.mikaelzero.mojito.view.sketch.core.decode.c cVar) {
        this.f33716a = bitmap;
        this.f33719d = cVar.getImageAttrs();
        this.f33718c = cVar.getImageFrom();
    }

    public Bitmap getBitmap() {
        return this.f33716a;
    }

    public net.mikaelzero.mojito.view.sketch.core.drawable.d getGifDrawable() {
        return this.f33717b;
    }

    @NonNull
    public net.mikaelzero.mojito.view.sketch.core.decode.g getImageAttrs() {
        return this.f33719d;
    }

    @NonNull
    public ImageFrom getImageFrom() {
        return this.f33718c;
    }

    public w(@NonNull net.mikaelzero.mojito.view.sketch.core.drawable.d dVar, @NonNull net.mikaelzero.mojito.view.sketch.core.decode.c cVar) {
        this.f33717b = dVar;
        this.f33719d = cVar.getImageAttrs();
        this.f33718c = cVar.getImageFrom();
    }
}
