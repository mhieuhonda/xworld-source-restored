package androidx.camera.view;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import android.view.Display;
import android.view.TextureView;
import android.view.View;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.e2;
import androidx.camera.core.impl.utils.a0;
import androidx.camera.view.PreviewView;
import androidx.core.util.i;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final PreviewView.ScaleType f4090i = PreviewView.ScaleType.FILL_CENTER;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Size f4091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Rect f4092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Matrix f4094d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4095e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4096f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4097g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PreviewView.ScaleType f4098h = f4090i;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4099a;

        static {
            int[] iArr = new int[PreviewView.ScaleType.values().length];
            f4099a = iArr;
            try {
                iArr[PreviewView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4099a[PreviewView.ScaleType.FILL_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4099a[PreviewView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4099a[PreviewView.ScaleType.FILL_END.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4099a[PreviewView.ScaleType.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4099a[PreviewView.ScaleType.FILL_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static RectF b(RectF rectF, float f10) {
        float f11 = f10 + f10;
        return new RectF(f11 - rectF.right, rectF.top, f11 - rectF.left, rectF.bottom);
    }

    public static void p(Matrix matrix, RectF rectF, RectF rectF2, PreviewView.ScaleType scaleType) {
        Matrix.ScaleToFit scaleToFit;
        switch (a.f4099a[scaleType.ordinal()]) {
            case 1:
            case 2:
                scaleToFit = Matrix.ScaleToFit.CENTER;
                break;
            case 3:
            case 4:
                scaleToFit = Matrix.ScaleToFit.END;
                break;
            case 5:
            case 6:
                scaleToFit = Matrix.ScaleToFit.START;
                break;
            default:
                e2.e("PreviewTransform", "Unexpected crop rect: " + scaleType);
                scaleToFit = Matrix.ScaleToFit.FILL;
                break;
        }
        if (scaleType == PreviewView.ScaleType.FIT_CENTER || scaleType == PreviewView.ScaleType.FIT_START || scaleType == PreviewView.ScaleType.FIT_END) {
            matrix.setRectToRect(rectF, rectF2, scaleToFit);
        } else {
            matrix.setRectToRect(rectF2, rectF, scaleToFit);
            matrix.invert(matrix);
        }
    }

    public Bitmap a(Bitmap bitmap, Size size, int i10) {
        if (!m()) {
            return bitmap;
        }
        Matrix matrixK = k();
        RectF rectFL = l(size, i10);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), bitmap.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Matrix matrix = new Matrix();
        matrix.postConcat(matrixK);
        matrix.postScale(rectFL.width() / this.f4091a.getWidth(), rectFL.height() / this.f4091a.getHeight());
        matrix.postTranslate(rectFL.left, rectFL.top);
        canvas.drawBitmap(bitmap, matrix, new Paint(7));
        return bitmapCreateBitmap;
    }

    public Matrix c(Size size, int i10, Rect rect) {
        if (!m()) {
            return null;
        }
        Matrix matrix = new Matrix();
        h(size, i10).invert(matrix);
        Matrix matrix2 = new Matrix();
        matrix2.setRectToRect(new RectF(0.0f, 0.0f, rect.width(), rect.height()), new RectF(0.0f, 0.0f, 1.0f, 1.0f), Matrix.ScaleToFit.FILL);
        matrix.postConcat(matrix2);
        return matrix;
    }

    public RectF d(Size size, int i10) {
        RectF rectF = new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight());
        Size sizeF = f();
        RectF rectF2 = new RectF(0.0f, 0.0f, sizeF.getWidth(), sizeF.getHeight());
        Matrix matrix = new Matrix();
        p(matrix, rectF2, rectF, this.f4098h);
        matrix.mapRect(rectF2);
        return i10 == 1 ? b(rectF2, size.getWidth() / 2.0f) : rectF2;
    }

    public final int e() {
        return !this.f4097g ? this.f4093c : -androidx.camera.core.impl.utils.d.surfaceRotationToDegrees(this.f4095e);
    }

    public final Size f() {
        return a0.is90or270(this.f4093c) ? new Size(this.f4092b.height(), this.f4092b.width()) : new Size(this.f4092b.width(), this.f4092b.height());
    }

    public PreviewView.ScaleType g() {
        return this.f4098h;
    }

    public Matrix h(Size size, int i10) {
        if (!m()) {
            return null;
        }
        Matrix matrix = new Matrix(this.f4094d);
        matrix.postConcat(j(size, i10));
        return matrix;
    }

    public Rect i() {
        return this.f4092b;
    }

    public Matrix j(Size size, int i10) {
        i.checkState(m());
        Matrix rectToRect = a0.getRectToRect(new RectF(this.f4092b), n(size) ? new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()) : d(size, i10), this.f4093c);
        if (this.f4096f && this.f4097g) {
            if (a0.is90or270(this.f4093c)) {
                rectToRect.preScale(1.0f, -1.0f, this.f4092b.centerX(), this.f4092b.centerY());
                return rectToRect;
            }
            rectToRect.preScale(-1.0f, 1.0f, this.f4092b.centerX(), this.f4092b.centerY());
        }
        return rectToRect;
    }

    public Matrix k() {
        i.checkState(m());
        RectF rectF = new RectF(0.0f, 0.0f, this.f4091a.getWidth(), this.f4091a.getHeight());
        return a0.getRectToRect(rectF, rectF, e());
    }

    public final RectF l(Size size, int i10) {
        i.checkState(m());
        Matrix matrixJ = j(size, i10);
        RectF rectF = new RectF(0.0f, 0.0f, this.f4091a.getWidth(), this.f4091a.getHeight());
        matrixJ.mapRect(rectF);
        return rectF;
    }

    public final boolean m() {
        return (this.f4092b == null || this.f4091a == null || !(!this.f4097g || this.f4095e != -1)) ? false : true;
    }

    public boolean n(Size size) {
        return a0.isAspectRatioMatchingWithRoundingError(size, true, f(), false);
    }

    public void o(int i10, int i11) {
        if (this.f4097g) {
            this.f4093c = i10;
            this.f4095e = i11;
        }
    }

    public void q(PreviewView.ScaleType scaleType) {
        this.f4098h = scaleType;
    }

    public void r(SurfaceRequest.g gVar, Size size, boolean z10) {
        e2.d("PreviewTransform", "Transformation info set: " + gVar + " " + size + " " + z10);
        this.f4092b = gVar.getCropRect();
        this.f4093c = gVar.getRotationDegrees();
        this.f4095e = gVar.getTargetRotation();
        this.f4091a = size;
        this.f4096f = z10;
        this.f4097g = gVar.hasCameraTransform();
        this.f4094d = gVar.getSensorToBufferTransform();
    }

    public void s(Size size, int i10, View view) {
        if (size.getHeight() == 0 || size.getWidth() == 0) {
            e2.w("PreviewTransform", "Transform not applied due to PreviewView size: " + size);
            return;
        }
        if (m()) {
            if (view instanceof TextureView) {
                ((TextureView) view).setTransform(k());
            } else {
                Display display = view.getDisplay();
                boolean z10 = false;
                boolean z11 = (!this.f4097g || display == null || display.getRotation() == this.f4095e) ? false : true;
                if (!this.f4097g && e() != 0) {
                    z10 = true;
                }
                if (z11 || z10) {
                    e2.e("PreviewTransform", "Custom rotation not supported with SurfaceView/PERFORMANCE mode.");
                }
            }
            RectF rectFL = l(size, i10);
            view.setPivotX(0.0f);
            view.setPivotY(0.0f);
            view.setScaleX(rectFL.width() / this.f4091a.getWidth());
            view.setScaleY(rectFL.height() / this.f4091a.getHeight());
            view.setTranslationX(rectFL.left - view.getLeft());
            view.setTranslationY(rectFL.top - view.getTop());
        }
    }
}
