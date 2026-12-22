package net.mikaelzero.mojito.view.sketch.core.drawable;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import net.mikaelzero.mojito.view.sketch.core.request.ImageFrom;

/* JADX INFO: loaded from: classes7.dex */
public class g extends yd.a implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WeakReference f33608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i f33609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f33610d;

    /* JADX WARN: Multi-variable type inference failed */
    public g(Drawable drawable, @NonNull net.mikaelzero.mojito.view.sketch.core.request.f fVar) {
        super(drawable);
        this.f33608b = new WeakReference(fVar);
        if (drawable instanceof i) {
            this.f33609c = (i) drawable;
        }
        if (drawable instanceof c) {
            this.f33610d = (c) drawable;
        }
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public Bitmap.Config getBitmapConfig() {
        c cVar = this.f33610d;
        if (cVar != null) {
            return cVar.getBitmapConfig();
        }
        return null;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public int getByteCount() {
        c cVar = this.f33610d;
        if (cVar != null) {
            return cVar.getByteCount();
        }
        return 0;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public int getExifOrientation() {
        c cVar = this.f33610d;
        if (cVar != null) {
            return cVar.getExifOrientation();
        }
        return 0;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public ImageFrom getImageFrom() {
        c cVar = this.f33610d;
        if (cVar != null) {
            return cVar.getImageFrom();
        }
        return null;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public String getInfo() {
        c cVar = this.f33610d;
        if (cVar != null) {
            return cVar.getInfo();
        }
        return null;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public String getKey() {
        c cVar = this.f33610d;
        if (cVar != null) {
            return cVar.getKey();
        }
        return null;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public String getMimeType() {
        c cVar = this.f33610d;
        if (cVar != null) {
            return cVar.getMimeType();
        }
        return null;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public int getOriginHeight() {
        c cVar = this.f33610d;
        if (cVar != null) {
            return cVar.getOriginHeight();
        }
        return 0;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public int getOriginWidth() {
        c cVar = this.f33610d;
        if (cVar != null) {
            return cVar.getOriginWidth();
        }
        return 0;
    }

    public net.mikaelzero.mojito.view.sketch.core.request.f getRequest() {
        return (net.mikaelzero.mojito.view.sketch.core.request.f) this.f33608b.get();
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public String getUri() {
        c cVar = this.f33610d;
        if (cVar != null) {
            return cVar.getUri();
        }
        return null;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i
    public boolean isRecycled() {
        i iVar = this.f33609c;
        return iVar != null && iVar.isRecycled();
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i
    public void setIsDisplayed(@NonNull String str, boolean z10) {
        i iVar = this.f33609c;
        if (iVar != null) {
            iVar.setIsDisplayed(str, z10);
        }
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i
    public void setIsWaitingUse(@NonNull String str, boolean z10) {
        i iVar = this.f33609c;
        if (iVar != null) {
            iVar.setIsWaitingUse(str, z10);
        }
    }
}
