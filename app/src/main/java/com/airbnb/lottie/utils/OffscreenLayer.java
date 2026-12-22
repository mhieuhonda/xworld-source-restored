package com.airbnb.lottie.utils;

import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
import androidx.compose.ui.platform.m4;
import androidx.core.graphics.BlendModeCompat;

/* JADX INFO: loaded from: classes3.dex */
public class OffscreenLayer {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final Matrix f17478B = new Matrix();
    public d A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Canvas f17479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f17480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RenderStrategy f17481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RectF f17482d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RectF f17483e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Rect f17484f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RectF f17485g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public RectF f17486h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Rect f17487i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public RectF f17488j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Paint f17489k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Bitmap f17490l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Canvas f17491m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Rect f17492n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public z6.a f17493o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Matrix f17494p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float[] f17495q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Bitmap f17496r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Bitmap f17497s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Canvas f17498t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Canvas f17499u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public z6.a f17500v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public BlurMaskFilter f17501w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f17502x = 0.0f;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public RenderNode f17503y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public RenderNode f17504z;

    public enum RenderStrategy {
        DIRECT,
        SAVE_LAYER,
        BITMAP,
        RENDER_NODE
    }

    public static class a {
        public int alpha;
        public BlendModeCompat blendMode;
        public ColorFilter colorFilter;
        public d shadow;

        public a() {
            reset();
        }

        public boolean hasBlendMode() {
            BlendModeCompat blendModeCompat = this.blendMode;
            return (blendModeCompat == null || blendModeCompat == BlendModeCompat.SRC_OVER) ? false : true;
        }

        public boolean hasColorFilter() {
            return this.colorFilter != null;
        }

        public boolean hasShadow() {
            return this.shadow != null;
        }

        public boolean isNoop() {
            return (isTranslucent() || hasBlendMode() || hasShadow() || hasColorFilter()) ? false : true;
        }

        public boolean isTranslucent() {
            return this.alpha < 255;
        }

        public void reset() {
            this.alpha = 255;
            this.blendMode = null;
            this.colorFilter = null;
            this.shadow = null;
        }
    }

    public final Bitmap a(RectF rectF, Bitmap.Config config) {
        return Bitmap.createBitmap((int) Math.ceil(((double) rectF.width()) * 1.05d), (int) Math.ceil(((double) rectF.height()) * 1.05d), config);
    }

    public final RectF b(RectF rectF, d dVar) {
        if (this.f17483e == null) {
            this.f17483e = new RectF();
        }
        if (this.f17485g == null) {
            this.f17485g = new RectF();
        }
        this.f17483e.set(rectF);
        this.f17483e.offsetTo(rectF.left + dVar.getDx(), rectF.top + dVar.getDy());
        this.f17483e.inset(-dVar.getRadius(), -dVar.getRadius());
        this.f17485g.set(rectF);
        this.f17483e.union(this.f17485g);
        return this.f17483e;
    }

    public final RenderStrategy c(Canvas canvas, a aVar) {
        if (aVar.isNoop()) {
            return RenderStrategy.DIRECT;
        }
        if (!aVar.hasShadow()) {
            return RenderStrategy.SAVE_LAYER;
        }
        int i10 = Build.VERSION.SDK_INT;
        return (i10 < 29 || !canvas.isHardwareAccelerated()) ? RenderStrategy.BITMAP : i10 <= 31 ? RenderStrategy.BITMAP : RenderStrategy.RENDER_NODE;
    }

    public final void d(Bitmap bitmap) {
        bitmap.recycle();
    }

    public final boolean e(Bitmap bitmap, RectF rectF) {
        return bitmap == null || rectF.width() >= ((float) bitmap.getWidth()) || rectF.height() >= ((float) bitmap.getHeight()) || rectF.width() < ((float) bitmap.getWidth()) * 0.75f || rectF.height() < ((float) bitmap.getHeight()) * 0.75f;
    }

    public final void f(Canvas canvas, d dVar) {
        z6.a aVar;
        RectF rectF = this.f17482d;
        if (rectF == null || this.f17490l == null) {
            throw new IllegalStateException("Cannot render to bitmap outside a start()/finish() block");
        }
        RectF rectFB = b(rectF, dVar);
        if (this.f17484f == null) {
            this.f17484f = new Rect();
        }
        this.f17484f.set((int) Math.floor(rectFB.left), (int) Math.floor(rectFB.top), (int) Math.ceil(rectFB.right), (int) Math.ceil(rectFB.bottom));
        float[] fArr = this.f17495q;
        float f10 = fArr != null ? fArr[0] : 1.0f;
        float f11 = fArr != null ? fArr[4] : 1.0f;
        if (this.f17486h == null) {
            this.f17486h = new RectF();
        }
        this.f17486h.set(rectFB.left * f10, rectFB.top * f11, rectFB.right * f10, rectFB.bottom * f11);
        if (this.f17487i == null) {
            this.f17487i = new Rect();
        }
        this.f17487i.set(0, 0, Math.round(this.f17486h.width()), Math.round(this.f17486h.height()));
        if (e(this.f17496r, this.f17486h)) {
            Bitmap bitmap = this.f17496r;
            if (bitmap != null) {
                d(bitmap);
            }
            Bitmap bitmap2 = this.f17497s;
            if (bitmap2 != null) {
                d(bitmap2);
            }
            this.f17496r = a(this.f17486h, Bitmap.Config.ARGB_8888);
            this.f17497s = a(this.f17486h, Bitmap.Config.ALPHA_8);
            this.f17498t = new Canvas(this.f17496r);
            this.f17499u = new Canvas(this.f17497s);
        } else {
            Canvas canvas2 = this.f17498t;
            if (canvas2 == null || this.f17499u == null || (aVar = this.f17493o) == null) {
                throw new IllegalStateException("If needNewBitmap() returns true, we should have a canvas and bitmap ready");
            }
            canvas2.drawRect(this.f17487i, aVar);
            this.f17499u.drawRect(this.f17487i, this.f17493o);
        }
        if (this.f17497s == null) {
            throw new IllegalStateException("Expected to have allocated a shadow mask bitmap");
        }
        if (this.f17500v == null) {
            this.f17500v = new z6.a(1);
        }
        RectF rectF2 = this.f17482d;
        this.f17499u.drawBitmap(this.f17490l, Math.round((rectF2.left - rectFB.left) * f10), Math.round((rectF2.top - rectFB.top) * f11), (Paint) null);
        if (this.f17501w == null || this.f17502x != dVar.getRadius()) {
            float radius = (dVar.getRadius() * (f10 + f11)) / 2.0f;
            if (radius > 0.0f) {
                this.f17501w = new BlurMaskFilter(radius, BlurMaskFilter.Blur.NORMAL);
            } else {
                this.f17501w = null;
            }
            this.f17502x = dVar.getRadius();
        }
        this.f17500v.setColor(dVar.getColor());
        if (dVar.getRadius() > 0.0f) {
            this.f17500v.setMaskFilter(this.f17501w);
        } else {
            this.f17500v.setMaskFilter(null);
        }
        this.f17500v.setFilterBitmap(true);
        this.f17498t.drawBitmap(this.f17497s, Math.round(dVar.getDx() * f10), Math.round(dVar.getDy() * f11), this.f17500v);
        canvas.drawBitmap(this.f17496r, this.f17487i, this.f17484f, this.f17489k);
    }

    public void finish() {
        if (this.f17479a == null || this.f17480b == null || this.f17495q == null || this.f17482d == null) {
            throw new IllegalStateException("OffscreenBitmap: finish() call without matching start()");
        }
        int iOrdinal = this.f17481c.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            this.f17479a.restore();
        } else if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                if (this.f17503y == null) {
                    throw new IllegalStateException("RenderNode is not ready; should've been initialized at start() time");
                }
                if (Build.VERSION.SDK_INT < 29) {
                    throw new IllegalStateException("RenderNode not supported but we chose it as render strategy");
                }
                this.f17479a.save();
                Canvas canvas = this.f17479a;
                float[] fArr = this.f17495q;
                canvas.scale(1.0f / fArr[0], 1.0f / fArr[4]);
                this.f17503y.endRecording();
                if (this.f17480b.hasShadow()) {
                    g(this.f17479a, this.f17480b.shadow);
                }
                this.f17479a.drawRenderNode(this.f17503y);
                this.f17479a.restore();
            }
        } else {
            if (this.f17490l == null) {
                throw new IllegalStateException("Bitmap is not ready; should've been initialized at start() time");
            }
            if (this.f17480b.hasShadow()) {
                f(this.f17479a, this.f17480b.shadow);
            }
            if (this.f17492n == null) {
                this.f17492n = new Rect();
            }
            this.f17492n.set(0, 0, (int) (this.f17482d.width() * this.f17495q[0]), (int) (this.f17482d.height() * this.f17495q[4]));
            this.f17479a.drawBitmap(this.f17490l, this.f17492n, this.f17482d, this.f17489k);
        }
        this.f17479a = null;
    }

    public final void g(Canvas canvas, d dVar) {
        if (this.f17503y == null || this.f17504z == null) {
            throw new IllegalStateException("Cannot render to render node outside a start()/finish() block");
        }
        if (Build.VERSION.SDK_INT < 31) {
            throw new RuntimeException("RenderEffect is not supported on API level <31");
        }
        float[] fArr = this.f17495q;
        float f10 = fArr != null ? fArr[0] : 1.0f;
        float f11 = fArr != null ? fArr[4] : 1.0f;
        d dVar2 = this.A;
        if (dVar2 == null || !dVar.sameAs(dVar2)) {
            RenderEffect renderEffectCreateColorFilterEffect = RenderEffect.createColorFilterEffect(new PorterDuffColorFilter(dVar.getColor(), PorterDuff.Mode.SRC_IN));
            if (dVar.getRadius() > 0.0f) {
                float radius = (dVar.getRadius() * (f10 + f11)) / 2.0f;
                renderEffectCreateColorFilterEffect = RenderEffect.createBlurEffect(radius, radius, renderEffectCreateColorFilterEffect, Shader.TileMode.CLAMP);
            }
            this.f17504z.setRenderEffect(renderEffectCreateColorFilterEffect);
            this.A = dVar;
        }
        RectF rectFB = b(this.f17482d, dVar);
        RectF rectF = new RectF(rectFB.left * f10, rectFB.top * f11, rectFB.right * f10, rectFB.bottom * f11);
        this.f17504z.setPosition(0, 0, (int) rectF.width(), (int) rectF.height());
        RecordingCanvas recordingCanvasBeginRecording = this.f17504z.beginRecording((int) rectF.width(), (int) rectF.height());
        recordingCanvasBeginRecording.translate((-rectF.left) + (dVar.getDx() * f10), (-rectF.top) + (dVar.getDy() * f11));
        recordingCanvasBeginRecording.drawRenderNode(this.f17503y);
        this.f17504z.endRecording();
        canvas.save();
        canvas.translate(rectF.left, rectF.top);
        canvas.drawRenderNode(this.f17504z);
        canvas.restore();
    }

    public Canvas start(Canvas canvas, RectF rectF, a aVar) {
        if (this.f17479a != null) {
            throw new IllegalStateException("Cannot nest start() calls on a single OffscreenBitmap - call finish() first");
        }
        if (this.f17495q == null) {
            this.f17495q = new float[9];
        }
        if (this.f17494p == null) {
            this.f17494p = new Matrix();
        }
        canvas.getMatrix(this.f17494p);
        this.f17494p.getValues(this.f17495q);
        float[] fArr = this.f17495q;
        float f10 = fArr[0];
        float f11 = fArr[4];
        if (this.f17488j == null) {
            this.f17488j = new RectF();
        }
        this.f17488j.set(rectF.left * f10, rectF.top * f11, rectF.right * f10, rectF.bottom * f11);
        this.f17479a = canvas;
        this.f17480b = aVar;
        this.f17481c = c(canvas, aVar);
        if (this.f17482d == null) {
            this.f17482d = new RectF();
        }
        this.f17482d.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        if (this.f17489k == null) {
            this.f17489k = new z6.a();
        }
        this.f17489k.reset();
        int iOrdinal = this.f17481c.ordinal();
        if (iOrdinal == 0) {
            canvas.save();
            return canvas;
        }
        if (iOrdinal == 1) {
            this.f17489k.setAlpha(aVar.alpha);
            this.f17489k.setColorFilter(aVar.colorFilter);
            if (aVar.hasBlendMode()) {
                androidx.core.graphics.e.setBlendMode(this.f17489k, aVar.blendMode);
            }
            o.saveLayerCompat(canvas, rectF, this.f17489k);
            return canvas;
        }
        if (iOrdinal == 2) {
            if (this.f17493o == null) {
                z6.a aVar2 = new z6.a();
                this.f17493o = aVar2;
                aVar2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            if (e(this.f17490l, this.f17488j)) {
                Bitmap bitmap = this.f17490l;
                if (bitmap != null) {
                    d(bitmap);
                }
                this.f17490l = a(this.f17488j, Bitmap.Config.ARGB_8888);
                this.f17491m = new Canvas(this.f17490l);
            } else {
                Canvas canvas2 = this.f17491m;
                if (canvas2 == null) {
                    throw new IllegalStateException("If needNewBitmap() returns true, we should have a canvas ready");
                }
                canvas2.setMatrix(f17478B);
                this.f17491m.drawRect(-1.0f, -1.0f, this.f17488j.width() + 1.0f, this.f17488j.height() + 1.0f, this.f17493o);
            }
            androidx.core.graphics.e.setBlendMode(this.f17489k, aVar.blendMode);
            this.f17489k.setColorFilter(aVar.colorFilter);
            this.f17489k.setAlpha(aVar.alpha);
            Canvas canvas3 = this.f17491m;
            canvas3.scale(f10, f11);
            canvas3.translate(-rectF.left, -rectF.top);
            return canvas3;
        }
        if (iOrdinal != 3) {
            throw new RuntimeException("Invalid render strategy for OffscreenLayer");
        }
        if (Build.VERSION.SDK_INT < 29) {
            throw new IllegalStateException("RenderNode not supported but we chose it as render strategy");
        }
        if (this.f17503y == null) {
            this.f17503y = m4.a("OffscreenLayer.main");
        }
        if (aVar.hasShadow() && this.f17504z == null) {
            this.f17504z = m4.a("OffscreenLayer.shadow");
            this.A = null;
        }
        if (aVar.hasBlendMode() || aVar.hasColorFilter()) {
            if (this.f17489k == null) {
                this.f17489k = new z6.a();
            }
            this.f17489k.reset();
            androidx.core.graphics.e.setBlendMode(this.f17489k, aVar.blendMode);
            this.f17489k.setColorFilter(aVar.colorFilter);
            this.f17503y.setUseCompositingLayer(true, this.f17489k);
            if (aVar.hasShadow()) {
                RenderNode renderNode = this.f17504z;
                if (renderNode == null) {
                    throw new IllegalStateException("Must initialize shadowRenderNode when we have shadow");
                }
                renderNode.setUseCompositingLayer(true, this.f17489k);
            }
        }
        this.f17503y.setAlpha(aVar.alpha / 255.0f);
        if (aVar.hasShadow()) {
            RenderNode renderNode2 = this.f17504z;
            if (renderNode2 == null) {
                throw new IllegalStateException("Must initialize shadowRenderNode when we have shadow");
            }
            renderNode2.setAlpha(aVar.alpha / 255.0f);
        }
        this.f17503y.setHasOverlappingRendering(true);
        RenderNode renderNode3 = this.f17503y;
        RectF rectF2 = this.f17488j;
        renderNode3.setPosition((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
        RecordingCanvas recordingCanvasBeginRecording = this.f17503y.beginRecording((int) this.f17488j.width(), (int) this.f17488j.height());
        recordingCanvasBeginRecording.setMatrix(f17478B);
        recordingCanvasBeginRecording.scale(f10, f11);
        recordingCanvasBeginRecording.translate(-rectF.left, -rectF.top);
        return recordingCanvasBeginRecording;
    }
}
