package net.mikaelzero.mojito.view.sketch.core.drawable;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import net.mikaelzero.mojito.view.sketch.core.Sketch;
import net.mikaelzero.mojito.view.sketch.core.decode.q;
import net.mikaelzero.mojito.view.sketch.core.request.ImageFrom;
import net.mikaelzero.mojito.view.sketch.core.request.c0;

/* JADX INFO: loaded from: classes7.dex */
public class j extends Drawable implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BitmapDrawable f33615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c0 f33616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Paint f33617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Rect f33618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public BitmapShader f33619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public i f33620f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f33621g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public q f33622h;

    /* JADX WARN: Multi-variable type inference failed */
    public j(@NonNull Context context, @NonNull BitmapDrawable bitmapDrawable, c0 c0Var, vd.a aVar) {
        Bitmap bitmap = bitmapDrawable.getBitmap();
        if (bitmap == null || bitmap.isRecycled()) {
            throw new IllegalArgumentException(bitmap == null ? "bitmap is null" : "bitmap recycled");
        }
        if (c0Var == null && aVar == null) {
            throw new IllegalArgumentException("shapeSize is null and shapeImage is null");
        }
        this.f33615a = bitmapDrawable;
        this.f33617c = new Paint(6);
        this.f33618d = new Rect();
        this.f33622h = Sketch.with(context).getConfiguration().getResizeCalculator();
        setShapeSize(c0Var);
        setShaper(aVar);
        if (bitmapDrawable instanceof i) {
            this.f33620f = (i) bitmapDrawable;
        }
        if (bitmapDrawable instanceof c) {
            this.f33621g = (c) bitmapDrawable;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        Bitmap bitmap = this.f33615a.getBitmap();
        if (bounds.isEmpty() || bitmap == null || bitmap.isRecycled()) {
            return;
        }
        canvas.drawBitmap(bitmap, !this.f33618d.isEmpty() ? this.f33618d : null, bounds, this.f33617c);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f33617c.getAlpha();
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public Bitmap.Config getBitmapConfig() {
        c cVar = this.f33621g;
        if (cVar != null) {
            return cVar.getBitmapConfig();
        }
        return null;
    }

    @NonNull
    public BitmapDrawable getBitmapDrawable() {
        return this.f33615a;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public int getByteCount() {
        c cVar = this.f33621g;
        if (cVar != null) {
            return cVar.getByteCount();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f33617c.getColorFilter();
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public int getExifOrientation() {
        c cVar = this.f33621g;
        if (cVar != null) {
            return cVar.getExifOrientation();
        }
        return 0;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public ImageFrom getImageFrom() {
        c cVar = this.f33621g;
        if (cVar != null) {
            return cVar.getImageFrom();
        }
        return null;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public String getInfo() {
        c cVar = this.f33621g;
        if (cVar != null) {
            return cVar.getInfo();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        c0 c0Var = this.f33616b;
        return c0Var != null ? c0Var.getHeight() : this.f33615a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        c0 c0Var = this.f33616b;
        return c0Var != null ? c0Var.getWidth() : this.f33615a.getIntrinsicWidth();
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public String getKey() {
        c cVar = this.f33621g;
        if (cVar != null) {
            return cVar.getKey();
        }
        return null;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public String getMimeType() {
        c cVar = this.f33621g;
        if (cVar != null) {
            return cVar.getMimeType();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return (this.f33615a.getBitmap().hasAlpha() || this.f33617c.getAlpha() < 255) ? -3 : -1;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public int getOriginHeight() {
        c cVar = this.f33621g;
        if (cVar != null) {
            return cVar.getOriginHeight();
        }
        return 0;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public int getOriginWidth() {
        c cVar = this.f33621g;
        if (cVar != null) {
            return cVar.getOriginWidth();
        }
        return 0;
    }

    public c0 getShapeSize() {
        return this.f33616b;
    }

    public vd.a getShaper() {
        return null;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i, net.mikaelzero.mojito.view.sketch.core.drawable.c
    public String getUri() {
        c cVar = this.f33621g;
        if (cVar != null) {
            return cVar.getUri();
        }
        return null;
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i
    public boolean isRecycled() {
        i iVar = this.f33620f;
        return iVar == null || iVar.isRecycled();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        int iWidth = rect.width();
        int iHeight = rect.height();
        int width = this.f33615a.getBitmap().getWidth();
        int height = this.f33615a.getBitmap().getHeight();
        if (iWidth == 0 || iHeight == 0 || width == 0 || height == 0) {
            this.f33618d.setEmpty();
        } else if (width / height == iWidth / iHeight) {
            this.f33618d.set(0, 0, width, height);
        } else {
            c0 c0Var = this.f33616b;
            this.f33618d.set(this.f33622h.calculator(width, height, iWidth, iHeight, c0Var != null ? c0Var.getScaleType() : ImageView.ScaleType.FIT_CENTER, true).srcRect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (i10 != this.f33617c.getAlpha()) {
            this.f33617c.setAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f33617c.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z10) {
        this.f33617c.setDither(z10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z10) {
        this.f33617c.setFilterBitmap(z10);
        invalidateSelf();
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i
    public void setIsDisplayed(@NonNull String str, boolean z10) {
        i iVar = this.f33620f;
        if (iVar != null) {
            iVar.setIsDisplayed(str, z10);
        }
    }

    @Override // net.mikaelzero.mojito.view.sketch.core.drawable.i
    public void setIsWaitingUse(@NonNull String str, boolean z10) {
        i iVar = this.f33620f;
        if (iVar != null) {
            iVar.setIsWaitingUse(str, z10);
        }
    }

    public void setShapeSize(c0 c0Var) {
        this.f33616b = c0Var;
        invalidateSelf();
    }

    public void setShaper(vd.a aVar) {
        if (this.f33619e != null) {
            this.f33619e = null;
            this.f33617c.setShader(null);
        }
        invalidateSelf();
    }

    public j(Context context, BitmapDrawable bitmapDrawable, c0 c0Var) {
        this(context, bitmapDrawable, c0Var, null);
    }

    public j(Context context, BitmapDrawable bitmapDrawable, vd.a aVar) {
        this(context, bitmapDrawable, null, aVar);
    }
}
