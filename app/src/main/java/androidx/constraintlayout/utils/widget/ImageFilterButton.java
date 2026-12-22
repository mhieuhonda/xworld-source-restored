package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.constraintlayout.widget.R$styleable;

/* JADX INFO: loaded from: classes3.dex */
public class ImageFilterButton extends AppCompatImageButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ImageFilterView.c f11933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f11934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f11935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f11936d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Path f11937e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ViewOutlineProvider f11938f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RectF f11939g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable[] f11940h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LayerDrawable f11941i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f11942j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Drawable f11943k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f11944l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f11945m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f11946n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f11947o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f11948p;

    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterButton.this.getWidth(), ImageFilterButton.this.getHeight(), (Math.min(r3, r4) * ImageFilterButton.this.f11935c) / 2.0f);
        }
    }

    public class b extends ViewOutlineProvider {
        public b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterButton.this.getWidth(), ImageFilterButton.this.getHeight(), ImageFilterButton.this.f11936d);
        }
    }

    public ImageFilterButton(Context context) {
        super(context);
        this.f11933a = new ImageFilterView.c();
        this.f11934b = 0.0f;
        this.f11935c = 0.0f;
        this.f11936d = Float.NaN;
        this.f11940h = new Drawable[2];
        this.f11942j = true;
        this.f11943k = null;
        this.f11944l = null;
        this.f11945m = Float.NaN;
        this.f11946n = Float.NaN;
        this.f11947o = Float.NaN;
        this.f11948p = Float.NaN;
        c(context, null);
    }

    private void setOverlay(boolean z10) {
        this.f11942j = z10;
    }

    public final void c(Context context, AttributeSet attributeSet) {
        setPadding(0, 0, 0, 0);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ImageFilterView);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            this.f11943k = typedArrayObtainStyledAttributes.getDrawable(R$styleable.ImageFilterView_altSrc);
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.ImageFilterView_crossfade) {
                    this.f11934b = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == R$styleable.ImageFilterView_warmth) {
                    setWarmth(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == R$styleable.ImageFilterView_saturation) {
                    setSaturation(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == R$styleable.ImageFilterView_contrast) {
                    setContrast(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == R$styleable.ImageFilterView_round) {
                    setRound(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == R$styleable.ImageFilterView_roundPercent) {
                    setRoundPercent(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == R$styleable.ImageFilterView_overlay) {
                    setOverlay(typedArrayObtainStyledAttributes.getBoolean(index, this.f11942j));
                } else if (index == R$styleable.ImageFilterView_imagePanX) {
                    setImagePanX(typedArrayObtainStyledAttributes.getFloat(index, this.f11945m));
                } else if (index == R$styleable.ImageFilterView_imagePanY) {
                    setImagePanY(typedArrayObtainStyledAttributes.getFloat(index, this.f11946n));
                } else if (index == R$styleable.ImageFilterView_imageRotate) {
                    setImageRotate(typedArrayObtainStyledAttributes.getFloat(index, this.f11948p));
                } else if (index == R$styleable.ImageFilterView_imageZoom) {
                    setImageZoom(typedArrayObtainStyledAttributes.getFloat(index, this.f11947o));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            Drawable drawable = getDrawable();
            this.f11944l = drawable;
            if (this.f11943k == null || drawable == null) {
                Drawable drawable2 = getDrawable();
                this.f11944l = drawable2;
                if (drawable2 != null) {
                    Drawable[] drawableArr = this.f11940h;
                    Drawable drawableMutate = drawable2.mutate();
                    this.f11944l = drawableMutate;
                    drawableArr[0] = drawableMutate;
                    return;
                }
                return;
            }
            Drawable[] drawableArr2 = this.f11940h;
            Drawable drawableMutate2 = getDrawable().mutate();
            this.f11944l = drawableMutate2;
            drawableArr2[0] = drawableMutate2;
            this.f11940h[1] = this.f11943k.mutate();
            LayerDrawable layerDrawable = new LayerDrawable(this.f11940h);
            this.f11941i = layerDrawable;
            layerDrawable.getDrawable(1).setAlpha((int) (this.f11934b * 255.0f));
            if (!this.f11942j) {
                this.f11941i.getDrawable(0).setAlpha((int) ((1.0f - this.f11934b) * 255.0f));
            }
            super.setImageDrawable(this.f11941i);
        }
    }

    public final void d() {
        if (Float.isNaN(this.f11945m) && Float.isNaN(this.f11946n) && Float.isNaN(this.f11947o) && Float.isNaN(this.f11948p)) {
            return;
        }
        float f10 = Float.isNaN(this.f11945m) ? 0.0f : this.f11945m;
        float f11 = Float.isNaN(this.f11946n) ? 0.0f : this.f11946n;
        float f12 = Float.isNaN(this.f11947o) ? 1.0f : this.f11947o;
        float f13 = Float.isNaN(this.f11948p) ? 0.0f : this.f11948p;
        Matrix matrix = new Matrix();
        matrix.reset();
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        float width = getWidth();
        float height = getHeight();
        float f14 = f12 * (intrinsicWidth * height < intrinsicHeight * width ? width / intrinsicWidth : height / intrinsicHeight);
        matrix.postScale(f14, f14);
        float f15 = intrinsicWidth * f14;
        float f16 = f14 * intrinsicHeight;
        matrix.postTranslate((((f10 * (width - f15)) + width) - f15) * 0.5f, (((f11 * (height - f16)) + height) - f16) * 0.5f);
        matrix.postRotate(f13, width / 2.0f, height / 2.0f);
        setImageMatrix(matrix);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public final void e() {
        if (Float.isNaN(this.f11945m) && Float.isNaN(this.f11946n) && Float.isNaN(this.f11947o) && Float.isNaN(this.f11948p)) {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            d();
        }
    }

    public float getContrast() {
        return this.f11933a.f11974f;
    }

    public float getCrossfade() {
        return this.f11934b;
    }

    public float getImagePanX() {
        return this.f11945m;
    }

    public float getImagePanY() {
        return this.f11946n;
    }

    public float getImageRotate() {
        return this.f11948p;
    }

    public float getImageZoom() {
        return this.f11947o;
    }

    public float getRound() {
        return this.f11936d;
    }

    public float getRoundPercent() {
        return this.f11935c;
    }

    public float getSaturation() {
        return this.f11933a.f11973e;
    }

    public float getWarmth() {
        return this.f11933a.f11975g;
    }

    @Override // android.view.View
    public void layout(int i10, int i11, int i12, int i13) {
        super.layout(i10, i11, i12, i13);
        d();
    }

    public void setAltImageResource(int i10) {
        Drawable drawableMutate = o1.a.getDrawable(getContext(), i10).mutate();
        this.f11943k = drawableMutate;
        Drawable[] drawableArr = this.f11940h;
        drawableArr[0] = this.f11944l;
        drawableArr[1] = drawableMutate;
        LayerDrawable layerDrawable = new LayerDrawable(this.f11940h);
        this.f11941i = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f11934b);
    }

    public void setBrightness(float f10) {
        ImageFilterView.c cVar = this.f11933a;
        cVar.f11972d = f10;
        cVar.c(this);
    }

    public void setContrast(float f10) {
        ImageFilterView.c cVar = this.f11933a;
        cVar.f11974f = f10;
        cVar.c(this);
    }

    public void setCrossfade(float f10) {
        this.f11934b = f10;
        if (this.f11940h != null) {
            if (!this.f11942j) {
                this.f11941i.getDrawable(0).setAlpha((int) ((1.0f - this.f11934b) * 255.0f));
            }
            this.f11941i.getDrawable(1).setAlpha((int) (this.f11934b * 255.0f));
            super.setImageDrawable(this.f11941i);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageButton, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.f11943k == null || drawable == null) {
            super.setImageDrawable(drawable);
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.f11944l = drawableMutate;
        Drawable[] drawableArr = this.f11940h;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.f11943k;
        LayerDrawable layerDrawable = new LayerDrawable(this.f11940h);
        this.f11941i = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f11934b);
    }

    public void setImagePanX(float f10) {
        this.f11945m = f10;
        e();
    }

    public void setImagePanY(float f10) {
        this.f11946n = f10;
        e();
    }

    @Override // androidx.appcompat.widget.AppCompatImageButton, android.widget.ImageView
    public void setImageResource(int i10) {
        if (this.f11943k == null) {
            super.setImageResource(i10);
            return;
        }
        Drawable drawableMutate = o1.a.getDrawable(getContext(), i10).mutate();
        this.f11944l = drawableMutate;
        Drawable[] drawableArr = this.f11940h;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.f11943k;
        LayerDrawable layerDrawable = new LayerDrawable(this.f11940h);
        this.f11941i = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f11934b);
    }

    public void setImageRotate(float f10) {
        this.f11948p = f10;
        e();
    }

    public void setImageZoom(float f10) {
        this.f11947o = f10;
        e();
    }

    public void setRound(float f10) {
        if (Float.isNaN(f10)) {
            this.f11936d = f10;
            float f11 = this.f11935c;
            this.f11935c = -1.0f;
            setRoundPercent(f11);
            return;
        }
        boolean z10 = this.f11936d != f10;
        this.f11936d = f10;
        if (f10 != 0.0f) {
            if (this.f11937e == null) {
                this.f11937e = new Path();
            }
            if (this.f11939g == null) {
                this.f11939g = new RectF();
            }
            if (this.f11938f == null) {
                b bVar = new b();
                this.f11938f = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            this.f11939g.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f11937e.reset();
            Path path = this.f11937e;
            RectF rectF = this.f11939g;
            float f12 = this.f11936d;
            path.addRoundRect(rectF, f12, f12, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f10) {
        boolean z10 = this.f11935c != f10;
        this.f11935c = f10;
        if (f10 != 0.0f) {
            if (this.f11937e == null) {
                this.f11937e = new Path();
            }
            if (this.f11939g == null) {
                this.f11939g = new RectF();
            }
            if (this.f11938f == null) {
                a aVar = new a();
                this.f11938f = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f11935c) / 2.0f;
            this.f11939g.set(0.0f, 0.0f, width, height);
            this.f11937e.reset();
            this.f11937e.addRoundRect(this.f11939g, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f10) {
        ImageFilterView.c cVar = this.f11933a;
        cVar.f11973e = f10;
        cVar.c(this);
    }

    public void setWarmth(float f10) {
        ImageFilterView.c cVar = this.f11933a;
        cVar.f11975g = f10;
        cVar.c(this);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11933a = new ImageFilterView.c();
        this.f11934b = 0.0f;
        this.f11935c = 0.0f;
        this.f11936d = Float.NaN;
        this.f11940h = new Drawable[2];
        this.f11942j = true;
        this.f11943k = null;
        this.f11944l = null;
        this.f11945m = Float.NaN;
        this.f11946n = Float.NaN;
        this.f11947o = Float.NaN;
        this.f11948p = Float.NaN;
        c(context, attributeSet);
    }

    public ImageFilterButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f11933a = new ImageFilterView.c();
        this.f11934b = 0.0f;
        this.f11935c = 0.0f;
        this.f11936d = Float.NaN;
        this.f11940h = new Drawable[2];
        this.f11942j = true;
        this.f11943k = null;
        this.f11944l = null;
        this.f11945m = Float.NaN;
        this.f11946n = Float.NaN;
        this.f11947o = Float.NaN;
        this.f11948p = Float.NaN;
        c(context, attributeSet);
    }
}
