package net.mikaelzero.mojito.view.sketch.core.drawable;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import net.mikaelzero.mojito.view.sketch.core.request.ImageFrom;

/* JADX INFO: loaded from: classes7.dex */
public class b extends BitmapDrawable implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f33598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ImageFrom f33599b;

    public b(@NonNull h hVar, @NonNull ImageFrom imageFrom) {
        super((Resources) null, hVar.getBitmap());
        if (hVar.isRecycled()) {
            throw new IllegalArgumentException("refBitmap recycled. " + hVar.getInfo());
        }
        this.f33598a = hVar;
        this.f33599b = imageFrom;
        setTargetDensity(hVar.getBitmap().getDensity());
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public Bitmap.Config getBitmapConfig() {
        return this.f33598a.getBitmapConfig();
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public int getByteCount() {
        return this.f33598a.getByteCount();
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public int getExifOrientation() {
        return this.f33598a.getAttrs().getExifOrientation();
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i, net.mikaelzero.mojito.view.sketch.core.drawable.c
    @NonNull
    public ImageFrom getImageFrom() {
        return this.f33599b;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public String getInfo() {
        return this.f33598a.getInfo();
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i, net.mikaelzero.mojito.view.sketch.core.drawable.c
    @NonNull
    public String getKey() {
        return this.f33598a.getKey();
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public String getMimeType() {
        return this.f33598a.getAttrs().getMimeType();
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public int getOriginHeight() {
        return this.f33598a.getAttrs().getHeight();
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public int getOriginWidth() {
        return this.f33598a.getAttrs().getWidth();
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public String getUri() {
        return this.f33598a.getUri();
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i
    public boolean isRecycled() {
        return this.f33598a.isRecycled();
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i
    public void setIsDisplayed(String str, boolean z10) {
        this.f33598a.setIsDisplayed(str, z10);
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i
    public void setIsWaitingUse(String str, boolean z10) {
        this.f33598a.setIsWaitingUse(str, z10);
    }
}
