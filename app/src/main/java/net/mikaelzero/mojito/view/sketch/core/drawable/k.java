package net.mikaelzero.mojito.view.sketch.core.drawable;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import androidx.annotation.NonNull;
import net.mikaelzero.mojito.view.sketch.core.request.ImageFrom;

/* JADX INFO: loaded from: classes7.dex */
public class k extends TransitionDrawable implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f33623a;

    public k(@NonNull Drawable drawable, @NonNull Drawable drawable2) {
        super(new Drawable[]{drawable, drawable2});
        if (drawable2 instanceof c) {
            this.f33623a = (c) drawable2;
        }
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.c
    public Bitmap.Config getBitmapConfig() {
        c cVar = this.f33623a;
        if (cVar != null) {
            return cVar.getBitmapConfig();
        }
        return null;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.c
    public int getByteCount() {
        c cVar = this.f33623a;
        if (cVar != null) {
            return cVar.getByteCount();
        }
        return 0;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.c
    public int getExifOrientation() {
        c cVar = this.f33623a;
        if (cVar != null) {
            return cVar.getExifOrientation();
        }
        return 0;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.c
    public ImageFrom getImageFrom() {
        c cVar = this.f33623a;
        if (cVar != null) {
            return cVar.getImageFrom();
        }
        return null;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.c
    public String getInfo() {
        c cVar = this.f33623a;
        if (cVar != null) {
            return cVar.getInfo();
        }
        return null;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.c
    public String getKey() {
        c cVar = this.f33623a;
        if (cVar != null) {
            return cVar.getKey();
        }
        return null;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.c
    public String getMimeType() {
        c cVar = this.f33623a;
        if (cVar != null) {
            return cVar.getMimeType();
        }
        return null;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.c
    public int getOriginHeight() {
        c cVar = this.f33623a;
        if (cVar != null) {
            return cVar.getOriginHeight();
        }
        return 0;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.c
    public int getOriginWidth() {
        c cVar = this.f33623a;
        if (cVar != null) {
            return cVar.getOriginWidth();
        }
        return 0;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.c
    public String getUri() {
        c cVar = this.f33623a;
        if (cVar != null) {
            return cVar.getUri();
        }
        return null;
    }
}
