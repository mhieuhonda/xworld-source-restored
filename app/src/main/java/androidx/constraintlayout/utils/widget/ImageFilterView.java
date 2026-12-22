package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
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
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.R$styleable;

/* JADX INFO: loaded from: classes3.dex */
public class ImageFilterView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f11951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f11952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Drawable f11953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f11954d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f11955e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f11956f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f11957g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Path f11958h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ViewOutlineProvider f11959i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public RectF f11960j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Drawable[] f11961k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public LayerDrawable f11962l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f11963m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f11964n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f11965o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f11966p;

    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterView.this.getWidth(), ImageFilterView.this.getHeight(), (Math.min(r3, r4) * ImageFilterView.this.f11956f) / 2.0f);
        }
    }

    public class b extends ViewOutlineProvider {
        public b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterView.this.getWidth(), ImageFilterView.this.getHeight(), ImageFilterView.this.f11957g);
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float[] f11969a = new float[20];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ColorMatrix f11970b = new ColorMatrix();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ColorMatrix f11971c = new ColorMatrix();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f11972d = 1.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f11973e = 1.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f11974f = 1.0f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f11975g = 1.0f;

        public final void a(float f10) {
            float[] fArr = this.f11969a;
            fArr[0] = f10;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = f10;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[12] = f10;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        public final void b(float f10) {
            float f11 = 1.0f - f10;
            float f12 = 0.2999f * f11;
            float f13 = 0.587f * f11;
            float f14 = f11 * 0.114f;
            float[] fArr = this.f11969a;
            fArr[0] = f12 + f10;
            fArr[1] = f13;
            fArr[2] = f14;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = f12;
            fArr[6] = f13 + f10;
            fArr[7] = f14;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = f12;
            fArr[11] = f13;
            fArr[12] = f14 + f10;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        public void c(ImageView imageView) {
            boolean z10;
            this.f11970b.reset();
            float f10 = this.f11973e;
            boolean z11 = true;
            if (f10 != 1.0f) {
                b(f10);
                this.f11970b.set(this.f11969a);
                z10 = true;
            } else {
                z10 = false;
            }
            float f11 = this.f11974f;
            if (f11 != 1.0f) {
                this.f11971c.setScale(f11, f11, f11, 1.0f);
                this.f11970b.postConcat(this.f11971c);
                z10 = true;
            }
            float f12 = this.f11975g;
            if (f12 != 1.0f) {
                d(f12);
                this.f11971c.set(this.f11969a);
                this.f11970b.postConcat(this.f11971c);
                z10 = true;
            }
            float f13 = this.f11972d;
            if (f13 != 1.0f) {
                a(f13);
                this.f11971c.set(this.f11969a);
                this.f11970b.postConcat(this.f11971c);
            } else {
                z11 = z10;
            }
            if (z11) {
                imageView.setColorFilter(new ColorMatrixColorFilter(this.f11970b));
            } else {
                imageView.clearColorFilter();
            }
        }

        public final void d(float f10) {
            float fLog;
            float fPow;
            if (f10 <= 0.0f) {
                f10 = 0.01f;
            }
            float f11 = (5000.0f / f10) / 100.0f;
            if (f11 > 66.0f) {
                double d10 = f11 - 60.0f;
                fPow = ((float) Math.pow(d10, -0.13320475816726685d)) * 329.69873f;
                fLog = ((float) Math.pow(d10, 0.07551484555006027d)) * 288.12216f;
            } else {
                fLog = (((float) Math.log(f11)) * 99.4708f) - 161.11957f;
                fPow = 255.0f;
            }
            float fLog2 = f11 < 66.0f ? f11 > 19.0f ? (((float) Math.log(f11 - 10.0f)) * 138.51773f) - 305.0448f : 0.0f : 255.0f;
            float fMin = Math.min(255.0f, Math.max(fPow, 0.0f));
            float fMin2 = Math.min(255.0f, Math.max(fLog, 0.0f));
            float fMin3 = Math.min(255.0f, Math.max(fLog2, 0.0f));
            float fLog3 = (((float) Math.log(50.0f)) * 99.4708f) - 161.11957f;
            float fLog4 = (((float) Math.log(40.0f)) * 138.51773f) - 305.0448f;
            float fMin4 = Math.min(255.0f, Math.max(255.0f, 0.0f));
            float fMin5 = Math.min(255.0f, Math.max(fLog3, 0.0f));
            float fMin6 = fMin3 / Math.min(255.0f, Math.max(fLog4, 0.0f));
            float[] fArr = this.f11969a;
            fArr[0] = fMin / fMin4;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = fMin2 / fMin5;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[12] = fMin6;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }
    }

    public ImageFilterView(Context context) {
        super(context);
        this.f11951a = new c();
        this.f11952b = true;
        this.f11953c = null;
        this.f11954d = null;
        this.f11955e = 0.0f;
        this.f11956f = 0.0f;
        this.f11957g = Float.NaN;
        this.f11961k = new Drawable[2];
        this.f11963m = Float.NaN;
        this.f11964n = Float.NaN;
        this.f11965o = Float.NaN;
        this.f11966p = Float.NaN;
        c(context, null);
    }

    private void c(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ImageFilterView);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            this.f11953c = typedArrayObtainStyledAttributes.getDrawable(R$styleable.ImageFilterView_altSrc);
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.ImageFilterView_crossfade) {
                    this.f11955e = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == R$styleable.ImageFilterView_warmth) {
                    setWarmth(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == R$styleable.ImageFilterView_saturation) {
                    setSaturation(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == R$styleable.ImageFilterView_contrast) {
                    setContrast(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == R$styleable.ImageFilterView_brightness) {
                    setBrightness(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == R$styleable.ImageFilterView_round) {
                    setRound(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == R$styleable.ImageFilterView_roundPercent) {
                    setRoundPercent(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == R$styleable.ImageFilterView_overlay) {
                    setOverlay(typedArrayObtainStyledAttributes.getBoolean(index, this.f11952b));
                } else if (index == R$styleable.ImageFilterView_imagePanX) {
                    setImagePanX(typedArrayObtainStyledAttributes.getFloat(index, this.f11963m));
                } else if (index == R$styleable.ImageFilterView_imagePanY) {
                    setImagePanY(typedArrayObtainStyledAttributes.getFloat(index, this.f11964n));
                } else if (index == R$styleable.ImageFilterView_imageRotate) {
                    setImageRotate(typedArrayObtainStyledAttributes.getFloat(index, this.f11966p));
                } else if (index == R$styleable.ImageFilterView_imageZoom) {
                    setImageZoom(typedArrayObtainStyledAttributes.getFloat(index, this.f11965o));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            Drawable drawable = getDrawable();
            this.f11954d = drawable;
            if (this.f11953c == null || drawable == null) {
                Drawable drawable2 = getDrawable();
                this.f11954d = drawable2;
                if (drawable2 != null) {
                    Drawable[] drawableArr = this.f11961k;
                    Drawable drawableMutate = drawable2.mutate();
                    this.f11954d = drawableMutate;
                    drawableArr[0] = drawableMutate;
                    return;
                }
                return;
            }
            Drawable[] drawableArr2 = this.f11961k;
            Drawable drawableMutate2 = getDrawable().mutate();
            this.f11954d = drawableMutate2;
            drawableArr2[0] = drawableMutate2;
            this.f11961k[1] = this.f11953c.mutate();
            LayerDrawable layerDrawable = new LayerDrawable(this.f11961k);
            this.f11962l = layerDrawable;
            layerDrawable.getDrawable(1).setAlpha((int) (this.f11955e * 255.0f));
            if (!this.f11952b) {
                this.f11962l.getDrawable(0).setAlpha((int) ((1.0f - this.f11955e) * 255.0f));
            }
            super.setImageDrawable(this.f11962l);
        }
    }

    private void d() {
        if (Float.isNaN(this.f11963m) && Float.isNaN(this.f11964n) && Float.isNaN(this.f11965o) && Float.isNaN(this.f11966p)) {
            return;
        }
        float f10 = Float.isNaN(this.f11963m) ? 0.0f : this.f11963m;
        float f11 = Float.isNaN(this.f11964n) ? 0.0f : this.f11964n;
        float f12 = Float.isNaN(this.f11965o) ? 1.0f : this.f11965o;
        float f13 = Float.isNaN(this.f11966p) ? 0.0f : this.f11966p;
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

    private void e() {
        if (Float.isNaN(this.f11963m) && Float.isNaN(this.f11964n) && Float.isNaN(this.f11965o) && Float.isNaN(this.f11966p)) {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            d();
        }
    }

    private void setOverlay(boolean z10) {
        this.f11952b = z10;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public float getBrightness() {
        return this.f11951a.f11972d;
    }

    public float getContrast() {
        return this.f11951a.f11974f;
    }

    public float getCrossfade() {
        return this.f11955e;
    }

    public float getImagePanX() {
        return this.f11963m;
    }

    public float getImagePanY() {
        return this.f11964n;
    }

    public float getImageRotate() {
        return this.f11966p;
    }

    public float getImageZoom() {
        return this.f11965o;
    }

    public float getRound() {
        return this.f11957g;
    }

    public float getRoundPercent() {
        return this.f11956f;
    }

    public float getSaturation() {
        return this.f11951a.f11973e;
    }

    public float getWarmth() {
        return this.f11951a.f11975g;
    }

    @Override // android.view.View
    public void layout(int i10, int i11, int i12, int i13) {
        super.layout(i10, i11, i12, i13);
        d();
    }

    public void setAltImageResource(int i10) {
        Drawable drawableMutate = o1.a.getDrawable(getContext(), i10).mutate();
        this.f11953c = drawableMutate;
        Drawable[] drawableArr = this.f11961k;
        drawableArr[0] = this.f11954d;
        drawableArr[1] = drawableMutate;
        LayerDrawable layerDrawable = new LayerDrawable(this.f11961k);
        this.f11962l = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f11955e);
    }

    public void setBrightness(float f10) {
        c cVar = this.f11951a;
        cVar.f11972d = f10;
        cVar.c(this);
    }

    public void setContrast(float f10) {
        c cVar = this.f11951a;
        cVar.f11974f = f10;
        cVar.c(this);
    }

    public void setCrossfade(float f10) {
        this.f11955e = f10;
        if (this.f11961k != null) {
            if (!this.f11952b) {
                this.f11962l.getDrawable(0).setAlpha((int) ((1.0f - this.f11955e) * 255.0f));
            }
            this.f11962l.getDrawable(1).setAlpha((int) (this.f11955e * 255.0f));
            super.setImageDrawable(this.f11962l);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.f11953c == null || drawable == null) {
            super.setImageDrawable(drawable);
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.f11954d = drawableMutate;
        Drawable[] drawableArr = this.f11961k;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.f11953c;
        LayerDrawable layerDrawable = new LayerDrawable(this.f11961k);
        this.f11962l = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f11955e);
    }

    public void setImagePanX(float f10) {
        this.f11963m = f10;
        e();
    }

    public void setImagePanY(float f10) {
        this.f11964n = f10;
        e();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i10) {
        if (this.f11953c == null) {
            super.setImageResource(i10);
            return;
        }
        Drawable drawableMutate = o1.a.getDrawable(getContext(), i10).mutate();
        this.f11954d = drawableMutate;
        Drawable[] drawableArr = this.f11961k;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.f11953c;
        LayerDrawable layerDrawable = new LayerDrawable(this.f11961k);
        this.f11962l = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f11955e);
    }

    public void setImageRotate(float f10) {
        this.f11966p = f10;
        e();
    }

    public void setImageZoom(float f10) {
        this.f11965o = f10;
        e();
    }

    public void setRound(float f10) {
        if (Float.isNaN(f10)) {
            this.f11957g = f10;
            float f11 = this.f11956f;
            this.f11956f = -1.0f;
            setRoundPercent(f11);
            return;
        }
        boolean z10 = this.f11957g != f10;
        this.f11957g = f10;
        if (f10 != 0.0f) {
            if (this.f11958h == null) {
                this.f11958h = new Path();
            }
            if (this.f11960j == null) {
                this.f11960j = new RectF();
            }
            if (this.f11959i == null) {
                b bVar = new b();
                this.f11959i = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            this.f11960j.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f11958h.reset();
            Path path = this.f11958h;
            RectF rectF = this.f11960j;
            float f12 = this.f11957g;
            path.addRoundRect(rectF, f12, f12, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f10) {
        boolean z10 = this.f11956f != f10;
        this.f11956f = f10;
        if (f10 != 0.0f) {
            if (this.f11958h == null) {
                this.f11958h = new Path();
            }
            if (this.f11960j == null) {
                this.f11960j = new RectF();
            }
            if (this.f11959i == null) {
                a aVar = new a();
                this.f11959i = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f11956f) / 2.0f;
            this.f11960j.set(0.0f, 0.0f, width, height);
            this.f11958h.reset();
            this.f11958h.addRoundRect(this.f11960j, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f10) {
        c cVar = this.f11951a;
        cVar.f11973e = f10;
        cVar.c(this);
    }

    public void setWarmth(float f10) {
        c cVar = this.f11951a;
        cVar.f11975g = f10;
        cVar.c(this);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11951a = new c();
        this.f11952b = true;
        this.f11953c = null;
        this.f11954d = null;
        this.f11955e = 0.0f;
        this.f11956f = 0.0f;
        this.f11957g = Float.NaN;
        this.f11961k = new Drawable[2];
        this.f11963m = Float.NaN;
        this.f11964n = Float.NaN;
        this.f11965o = Float.NaN;
        this.f11966p = Float.NaN;
        c(context, attributeSet);
    }

    public ImageFilterView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f11951a = new c();
        this.f11952b = true;
        this.f11953c = null;
        this.f11954d = null;
        this.f11955e = 0.0f;
        this.f11956f = 0.0f;
        this.f11957g = Float.NaN;
        this.f11961k = new Drawable[2];
        this.f11963m = Float.NaN;
        this.f11964n = Float.NaN;
        this.f11965o = Float.NaN;
        this.f11966p = Float.NaN;
        c(context, attributeSet);
    }
}
