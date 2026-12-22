package ae;

import ae.f;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import net.mikaelzero.mojito.view.sketch.core.Sketch;

/* JADX INFO: loaded from: classes7.dex */
public class g implements f.c, f.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f301a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f305e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f306f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f f307g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f311k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f312l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f313m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f314n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Matrix f302b = new Matrix();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Matrix f303c = new Matrix();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Matrix f304d = new Matrix();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public RectF f308h = new RectF();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f309i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f310j = -1;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f315a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f315a = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f315a[ImageView.ScaleType.FIT_END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public g(Context context, d dVar) {
        this.f301a = dVar;
        f fVar = new f(context.getApplicationContext());
        this.f307g = fVar;
        fVar.setOnGestureListener(this);
        this.f307g.setActionListener(this);
    }

    public static String i(int i10) {
        return i10 == -1 ? nd.e.LEVEL_NAME_NONE : i10 == 0 ? "START" : i10 == 1 ? "END" : i10 == 2 ? "BOTH" : "UNKNOWN";
    }

    public static void q(ImageView imageView, boolean z10) {
        ViewParent parent = imageView.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z10);
        }
    }

    public boolean a() {
        return this.f309i != 2;
    }

    public boolean b() {
        return this.f310j != 2;
    }

    public void c() {
        c cVar = this.f305e;
        if (cVar != null) {
            cVar.cancelFling();
            this.f305e = null;
        }
    }

    public final void d() {
        if (e()) {
            if (!ImageView.ScaleType.MATRIX.equals(this.f301a.getImageView().getScaleType())) {
                throw new IllegalStateException("ImageView scaleType must be is MATRIX");
            }
            this.f301a.e();
        }
    }

    public final boolean e() {
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        RectF rectF = this.f308h;
        h(rectF);
        if (rectF.isEmpty()) {
            this.f309i = -1;
            this.f310j = -1;
            return false;
        }
        float fHeight = rectF.height();
        float fWidth = rectF.width();
        int height = this.f301a.getViewSize().getHeight();
        int i10 = (int) fHeight;
        float f17 = 0.0f;
        if (i10 <= height) {
            int i11 = a.f315a[this.f301a.getScaleType().ordinal()];
            if (i11 != 1) {
                if (i11 != 2) {
                    f13 = (height - fHeight) / 2.0f;
                    f11 = rectF.top;
                } else {
                    f13 = height - fHeight;
                    f11 = rectF.top;
                }
                f12 = f13 - f11;
            } else {
                f10 = rectF.top;
                f12 = -f10;
            }
        } else {
            f10 = rectF.top;
            if (((int) f10) > 0) {
                f12 = -f10;
            } else {
                f11 = rectF.bottom;
                if (((int) f11) < height) {
                    f13 = height;
                    f12 = f13 - f11;
                } else {
                    f12 = 0.0f;
                }
            }
        }
        int width = this.f301a.getViewSize().getWidth();
        int i12 = (int) fWidth;
        if (i12 <= width) {
            int i13 = a.f315a[this.f301a.getScaleType().ordinal()];
            if (i13 == 1) {
                f14 = rectF.left;
                f17 = -f14;
            } else if (i13 != 2) {
                f17 = ((width - fWidth) / 2.0f) - rectF.left;
            } else {
                f16 = width - fWidth;
                f15 = rectF.left;
                f17 = f16 - f15;
            }
        } else {
            f14 = rectF.left;
            if (((int) f14) > 0) {
                f17 = -f14;
            } else {
                f15 = rectF.right;
                if (((int) f15) < width) {
                    f16 = width;
                    f17 = f16 - f15;
                }
            }
        }
        this.f303c.postTranslate(f17, f12);
        if (i10 <= height) {
            this.f310j = 2;
        } else if (((int) rectF.top) >= 0) {
            this.f310j = 0;
        } else if (((int) rectF.bottom) <= height) {
            this.f310j = 1;
        } else {
            this.f310j = -1;
        }
        if (i12 <= width) {
            this.f309i = 2;
        } else if (((int) rectF.left) >= 0) {
            this.f309i = 0;
        } else if (((int) rectF.right) <= width) {
            this.f309i = 1;
        } else {
            this.f309i = -1;
        }
        return true;
    }

    public float f() {
        return yd.f.getMatrixScale(this.f302b);
    }

    public Matrix g() {
        this.f304d.set(this.f302b);
        this.f304d.postConcat(this.f303c);
        return this.f304d;
    }

    public int getHorScrollEdge() {
        return this.f309i;
    }

    public int getVerScrollEdge() {
        return this.f310j;
    }

    public void h(RectF rectF) {
        if (this.f301a.isWorking()) {
            h drawableSize = this.f301a.getDrawableSize();
            rectF.set(0.0f, 0.0f, drawableSize.getWidth(), drawableSize.getHeight());
            g().mapRect(rectF);
        } else {
            if (nd.e.isLoggable(524289)) {
                nd.e.v(d.NAME, "not working. getDrawRect");
            }
            rectF.setEmpty();
        }
    }

    public float j() {
        return yd.f.getMatrixScale(this.f303c);
    }

    public void k(Rect rect) {
        if (!this.f301a.isWorking()) {
            if (nd.e.isLoggable(524289)) {
                nd.e.v(d.NAME, "not working. getVisibleRect");
            }
            rect.setEmpty();
            return;
        }
        RectF rectF = new RectF();
        h(rectF);
        if (rectF.isEmpty()) {
            rect.setEmpty();
            return;
        }
        h viewSize = this.f301a.getViewSize();
        h drawableSize = this.f301a.getDrawableSize();
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float width = fWidth / (this.f301a.getRotateDegrees() % 180 == 0 ? drawableSize.getWidth() : drawableSize.getHeight());
        float height = fHeight / (this.f301a.getRotateDegrees() % 180 == 0 ? drawableSize.getHeight() : drawableSize.getWidth());
        float f10 = rectF.left;
        float fAbs = f10 >= 0.0f ? 0.0f : Math.abs(f10);
        float width2 = fWidth >= ((float) viewSize.getWidth()) ? viewSize.getWidth() + fAbs : rectF.right - rectF.left;
        float f11 = rectF.top;
        float fAbs2 = f11 < 0.0f ? Math.abs(f11) : 0.0f;
        rect.set(Math.round(fAbs / width), Math.round(fAbs2 / height), Math.round(width2 / width), Math.round((fHeight >= ((float) viewSize.getHeight()) ? viewSize.getHeight() + fAbs2 : rectF.bottom - rectF.top) / height));
        yd.f.reverseRotateRect(rect, this.f301a.getRotateDegrees(), drawableSize);
    }

    public float l() {
        return yd.f.getMatrixScale(g());
    }

    public boolean m() {
        return this.f314n;
    }

    public void n(float f10, float f11, boolean z10) {
        h viewSize = this.f301a.getViewSize();
        h drawableSize = this.f301a.getDrawableSize();
        PointF pointF = new PointF(f10, f11);
        yd.f.rotatePoint(pointF, this.f301a.getRotateDegrees(), drawableSize);
        float f12 = pointF.x;
        float f13 = pointF.y;
        c();
        e eVar = this.f306f;
        if (eVar != null) {
            eVar.a();
        }
        int width = viewSize.getWidth();
        int height = viewSize.getHeight();
        if (yd.f.formatFloat(l(), 2) == yd.f.formatFloat(this.f301a.getFullZoomScale(), 2)) {
            x(this.f301a.getMaxZoomScale(), f12, f13, false);
        }
        RectF rectF = new RectF();
        h(rectF);
        float fL = l();
        int iMin = Math.min(Math.max((int) (f12 * fL), 0), (int) rectF.width());
        int iMin2 = Math.min(Math.max((int) (f13 * fL), 0), (int) rectF.height()) - (height / 2);
        int iMax = Math.max(iMin - (width / 2), 0);
        int iMax2 = Math.max(iMin2, 0);
        int iAbs = Math.abs((int) rectF.left);
        int iAbs2 = Math.abs((int) rectF.top);
        if (nd.e.isLoggable(524290)) {
            nd.e.d(d.NAME, "location. start=%dx%d, end=%dx%d", Integer.valueOf(iAbs), Integer.valueOf(iAbs2), Integer.valueOf(iMax), Integer.valueOf(iMax2));
        }
        if (!z10) {
            w(-(iMax - iAbs), -(iMax2 - iAbs2));
            return;
        }
        e eVar2 = new e(this.f301a, this);
        this.f306f = eVar2;
        eVar2.c(iAbs, iAbs2, iMax, iMax2);
    }

    public boolean o(MotionEvent motionEvent) {
        e eVar = this.f306f;
        if (eVar != null) {
            if (eVar.b()) {
                nd.e.isLoggable(524290);
                q(this.f301a.getImageView(), true);
                return true;
            }
            this.f306f = null;
        }
        boolean zIsScaling = this.f307g.isScaling();
        boolean zIsDragging = this.f307g.isDragging();
        boolean zOnTouchEvent = this.f307g.onTouchEvent(motionEvent);
        this.f311k = !zIsScaling && !this.f307g.isScaling() && zIsDragging && this.f307g.isDragging();
        return zOnTouchEvent;
    }

    @Override // ae.f.b
    public void onActionCancel(@NonNull MotionEvent motionEvent) {
        onActionUp(motionEvent);
    }

    @Override // ae.f.b
    public void onActionDown(@NonNull MotionEvent motionEvent) {
        this.f312l = 0.0f;
        this.f313m = 0.0f;
        if (nd.e.isLoggable(524290)) {
            nd.e.d(d.NAME, "disallow parent intercept touch event. action down");
        }
        q(this.f301a.getImageView(), true);
        c();
    }

    @Override // ae.f.b
    public void onActionUp(@NonNull MotionEvent motionEvent) {
        float f10 = yd.f.formatFloat(l(), 2);
        if (f10 < yd.f.formatFloat(this.f301a.getMinZoomScale(), 2)) {
            RectF rectF = new RectF();
            h(rectF);
            if (rectF.isEmpty()) {
                return;
            }
            x(this.f301a.getMinZoomScale(), rectF.centerX(), rectF.centerY(), true);
            return;
        }
        if (f10 <= yd.f.formatFloat(this.f301a.getMaxZoomScale(), 2) || this.f312l == 0.0f || this.f313m == 0.0f) {
            return;
        }
        x(this.f301a.getMaxZoomScale(), this.f312l, this.f313m, true);
    }

    @Override // ae.f.c
    public void onDrag(float f10, float f11) {
        if (this.f301a.getImageView() == null || this.f307g.isScaling()) {
            return;
        }
        if (nd.e.isLoggable(524290)) {
            nd.e.d(d.NAME, "drag. dx: %s, dy: %s", Float.valueOf(f10), Float.valueOf(f11));
        }
        this.f303c.postTranslate(f10, f11);
        d();
        if (!this.f301a.isAllowParentInterceptOnEdge() || this.f307g.isScaling() || this.f311k) {
            if (nd.e.isLoggable(524290)) {
                nd.e.d(d.NAME, "disallow parent intercept touch event. onDrag. allowParentInterceptOnEdge=%s, scaling=%s, tempDisallowParentInterceptTouchEvent=%s", Boolean.valueOf(this.f301a.isAllowParentInterceptOnEdge()), Boolean.valueOf(this.f307g.isScaling()), Boolean.valueOf(this.f311k));
            }
            q(this.f301a.getImageView(), true);
            return;
        }
        int i10 = this.f309i;
        if (i10 == 2 || ((i10 == 0 && f10 >= 1.0f) || (i10 == 1 && f10 <= -1.0f))) {
            if (nd.e.isLoggable(524290)) {
                nd.e.d(d.NAME, "allow parent intercept touch event. onDrag. scrollEdge=%s-%s", i(this.f309i), i(this.f310j));
            }
            q(this.f301a.getImageView(), false);
        } else {
            if (nd.e.isLoggable(524290)) {
                nd.e.d(d.NAME, "disallow parent intercept touch event. onDrag. scrollEdge=%s-%s", i(this.f309i), i(this.f310j));
            }
            q(this.f301a.getImageView(), true);
        }
    }

    @Override // ae.f.c
    public void onFling(float f10, float f11, float f12, float f13) {
        c cVar = new c(this.f301a, this);
        this.f305e = cVar;
        cVar.a((int) f12, (int) f13);
        this.f301a.a();
    }

    @Override // ae.f.c
    public void onScale(float f10, float f11, float f12) {
        if (nd.e.isLoggable(524290)) {
            nd.e.d(d.NAME, "scale. scaleFactor: %s, dx: %s, dy: %s", Float.valueOf(f10), Float.valueOf(f11), Float.valueOf(f12));
        }
        this.f312l = f11;
        this.f313m = f12;
        float fJ = j();
        float f13 = fJ * f10;
        if (f10 <= 1.0f ? !(f10 >= 1.0f || fJ > this.f301a.getMinZoomScale() / yd.f.getMatrixScale(this.f302b)) : fJ >= this.f301a.getMaxZoomScale() / yd.f.getMatrixScale(this.f302b)) {
            f10 = (((float) (((double) (f13 - fJ)) * 0.4d)) + fJ) / fJ;
        }
        this.f303c.postScale(f10, f10, f11, f12);
        d();
        this.f301a.b();
    }

    @Override // ae.f.c
    public boolean onScaleBegin() {
        if (nd.e.isLoggable(524290)) {
            nd.e.d(d.NAME, "scale begin");
        }
        this.f314n = true;
        return true;
    }

    @Override // ae.f.c
    public void onScaleEnd() {
        if (nd.e.isLoggable(524290)) {
            nd.e.d(d.NAME, "scale end");
        }
        float f10 = yd.f.formatFloat(l(), 2);
        boolean z10 = f10 < yd.f.formatFloat(this.f301a.getMinZoomScale(), 2);
        boolean z11 = f10 > yd.f.formatFloat(this.f301a.getMaxZoomScale(), 2);
        if (z10 || z11) {
            return;
        }
        this.f314n = false;
        this.f301a.e();
    }

    public void p() {
        c();
    }

    public void r() {
        s();
        t();
        d();
    }

    public final void s() {
        this.f302b.reset();
        h viewSize = this.f301a.getViewSize();
        h imageSize = this.f301a.getImageSize();
        h drawableSize = this.f301a.getDrawableSize();
        boolean zIsReadMode = this.f301a.isReadMode();
        ImageView.ScaleType scaleType = this.f301a.getScaleType();
        int width = this.f301a.getRotateDegrees() % 180 == 0 ? drawableSize.getWidth() : drawableSize.getHeight();
        int height = this.f301a.getRotateDegrees() % 180 == 0 ? drawableSize.getHeight() : drawableSize.getWidth();
        int width2 = this.f301a.getRotateDegrees() % 180 == 0 ? imageSize.getWidth() : imageSize.getHeight();
        int height2 = this.f301a.getRotateDegrees() % 180 == 0 ? imageSize.getHeight() : imageSize.getWidth();
        boolean z10 = width > viewSize.getWidth() || height > viewSize.getHeight();
        if (scaleType == ImageView.ScaleType.MATRIX) {
            scaleType = ImageView.ScaleType.FIT_CENTER;
        } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
            scaleType = z10 ? ImageView.ScaleType.FIT_CENTER : ImageView.ScaleType.CENTER;
        }
        float initZoomScale = this.f301a.getZoomScales().getInitZoomScale();
        net.mikaelzero.mojito.view.sketch.core.decode.k sizeCalculator = Sketch.with(this.f301a.getImageView().getContext()).getConfiguration().getSizeCalculator();
        if (zIsReadMode && sizeCalculator.canUseReadModeByHeight(width2, height2)) {
            this.f302b.postScale(initZoomScale, initZoomScale);
            return;
        }
        if (zIsReadMode && sizeCalculator.canUseReadModeByWidth(width2, height2)) {
            this.f302b.postScale(initZoomScale, initZoomScale);
            return;
        }
        if (scaleType == ImageView.ScaleType.CENTER) {
            this.f302b.postScale(initZoomScale, initZoomScale);
            this.f302b.postTranslate((viewSize.getWidth() - width) / 2.0f, (viewSize.getHeight() - height) / 2.0f);
            return;
        }
        if (scaleType == ImageView.ScaleType.CENTER_CROP) {
            this.f302b.postScale(initZoomScale, initZoomScale);
            this.f302b.postTranslate((viewSize.getWidth() - (width * initZoomScale)) / 2.0f, (viewSize.getHeight() - (height * initZoomScale)) / 2.0f);
            return;
        }
        if (scaleType == ImageView.ScaleType.FIT_START) {
            this.f302b.postScale(initZoomScale, initZoomScale);
            this.f302b.postTranslate(0.0f, 0.0f);
            return;
        }
        if (scaleType == ImageView.ScaleType.FIT_END) {
            this.f302b.postScale(initZoomScale, initZoomScale);
            this.f302b.postTranslate(0.0f, viewSize.getHeight() - (height * initZoomScale));
        } else if (scaleType == ImageView.ScaleType.FIT_CENTER) {
            this.f302b.postScale(initZoomScale, initZoomScale);
            this.f302b.postTranslate(0.0f, (viewSize.getHeight() - (height * initZoomScale)) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.FIT_XY) {
            this.f302b.setRectToRect(new RectF(0.0f, 0.0f, width, height), new RectF(0.0f, 0.0f, viewSize.getWidth(), viewSize.getHeight()), Matrix.ScaleToFit.FILL);
        }
    }

    public final void t() {
        this.f303c.reset();
        this.f303c.postRotate(this.f301a.getRotateDegrees());
    }

    public void u(float f10, float f11, float f12) {
        this.f303c.postScale(f10, f10, f11, f12);
        d();
    }

    public void v(boolean z10) {
        this.f314n = z10;
    }

    public void w(float f10, float f11) {
        this.f303c.postTranslate(f10, f11);
        d();
    }

    public void x(float f10, float f11, float f12, boolean z10) {
        if (z10) {
            new k(this.f301a, this, l(), f10, f11, f12).zoom();
            return;
        }
        u((f10 / f()) / j(), f11, f12);
    }
}
