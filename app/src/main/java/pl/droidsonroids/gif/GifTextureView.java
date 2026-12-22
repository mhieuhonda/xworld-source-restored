package pl.droidsonroids.gif;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Surface;
import android.view.TextureView;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.lang.ref.WeakReference;
import me.panpf.sketch.gif.R$styleable;
import org.web3j.abi.datatypes.v;
import pl.droidsonroids.gif.e;
import pl.droidsonroids.gif.f;

/* JADX INFO: loaded from: classes7.dex */
public class GifTextureView extends TextureView {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ImageView.ScaleType[] f37632g = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ImageView.ScaleType f37633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix f37634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f37635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f37636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f37637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e.b f37638f;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37639a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f37639a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37639a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37639a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f37639a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f37639a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f37639a[ImageView.ScaleType.FIT_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f37639a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f37639a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public interface b {
    }

    public static class c extends Thread implements TextureView.SurfaceTextureListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final pl.droidsonroids.gif.b f37640a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public GifInfoHandle f37641b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public IOException f37642c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long[] f37643d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final WeakReference f37644e;

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ GifTextureView f37645a;

            public a(GifTextureView gifTextureView) {
                this.f37645a = gifTextureView;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f37645a.h(c.this.f37641b);
            }
        }

        public c(GifTextureView gifTextureView) {
            super("GifRenderThread");
            this.f37640a = new pl.droidsonroids.gif.b();
            this.f37641b = new GifInfoHandle();
            this.f37644e = new WeakReference(gifTextureView);
        }

        public void c(GifTextureView gifTextureView, b bVar) {
            this.f37640a.b();
            gifTextureView.setSuperSurfaceTextureListener(bVar != null ? new i(bVar) : null);
            this.f37641b.w();
            interrupt();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
            GifTextureView gifTextureView = (GifTextureView) this.f37644e.get();
            if (gifTextureView != null) {
                gifTextureView.h(this.f37641b);
            }
            this.f37640a.c();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            this.f37640a.b();
            this.f37641b.w();
            interrupt();
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                GifTextureView gifTextureView = (GifTextureView) this.f37644e.get();
                if (gifTextureView == null) {
                    return;
                }
                GifInfoHandle gifInfoHandleB = gifTextureView.f37635c.b();
                this.f37641b = gifInfoHandleB;
                gifInfoHandleB.G((char) 1, gifTextureView.isOpaque());
                if (gifTextureView.f37638f.f37655b >= 0) {
                    this.f37641b.F(gifTextureView.f37638f.f37655b);
                }
                GifTextureView gifTextureView2 = (GifTextureView) this.f37644e.get();
                if (gifTextureView2 == null) {
                    this.f37641b.x();
                    return;
                }
                gifTextureView2.setSuperSurfaceTextureListener(this);
                boolean zIsAvailable = gifTextureView2.isAvailable();
                this.f37640a.d(zIsAvailable);
                if (zIsAvailable) {
                    gifTextureView2.post(new a(gifTextureView2));
                }
                this.f37641b.H(gifTextureView2.f37637e);
                while (!isInterrupted()) {
                    try {
                        this.f37640a.a();
                        GifTextureView gifTextureView3 = (GifTextureView) this.f37644e.get();
                        if (gifTextureView3 == null) {
                            break;
                        }
                        SurfaceTexture surfaceTexture = gifTextureView3.getSurfaceTexture();
                        if (surfaceTexture != null) {
                            Surface surface = new Surface(surfaceTexture);
                            try {
                                this.f37641b.a(surface, this.f37643d);
                            } finally {
                                surface.release();
                            }
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
                this.f37641b.x();
                this.f37641b = new GifInfoHandle();
            } catch (IOException e10) {
                this.f37642c = e10;
            }
        }
    }

    public GifTextureView(Context context) {
        super(context);
        this.f37633a = ImageView.ScaleType.FIT_CENTER;
        this.f37634b = new Matrix();
        this.f37637e = 1.0f;
        g(null, 0, 0);
    }

    public static f f(TypedArray typedArray) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(R$styleable.GifTextureView_gifSource, typedValue)) {
            return null;
        }
        if (typedValue.resourceId != 0) {
            String resourceTypeName = typedArray.getResources().getResourceTypeName(typedValue.resourceId);
            if (e.f37651a.contains(resourceTypeName)) {
                return new f.c(typedArray.getResources(), typedValue.resourceId);
            }
            if (!v.TYPE_NAME.equals(resourceTypeName)) {
                throw new IllegalArgumentException("Expected string, drawable, mipmap or raw resource type. '" + resourceTypeName + "' is not supported");
            }
        }
        return new f.b(typedArray.getResources().getAssets(), typedValue.string.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSuperSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        super.setSurfaceTextureListener(surfaceTextureListener);
    }

    public final void g(AttributeSet attributeSet, int i10, int i11) {
        if (attributeSet != null) {
            int attributeIntValue = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "scaleType", -1);
            if (attributeIntValue >= 0) {
                ImageView.ScaleType[] scaleTypeArr = f37632g;
                if (attributeIntValue < scaleTypeArr.length) {
                    this.f37633a = scaleTypeArr[attributeIntValue];
                }
            }
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.GifTextureView, i10, i11);
            this.f37635c = f(typedArrayObtainStyledAttributes);
            super.setOpaque(typedArrayObtainStyledAttributes.getBoolean(R$styleable.GifTextureView_isOpaque, false));
            typedArrayObtainStyledAttributes.recycle();
            this.f37638f = new e.b(this, attributeSet, i10, i11);
        } else {
            super.setOpaque(false);
            this.f37638f = new e.b();
        }
        if (isInEditMode()) {
            return;
        }
        c cVar = new c(this);
        this.f37636d = cVar;
        if (this.f37635c != null) {
            cVar.start();
        }
    }

    public IOException getIOException() {
        return this.f37636d.f37642c != null ? this.f37636d.f37642c : GifIOException.fromCode(this.f37636d.f37641b.l());
    }

    public ImageView.ScaleType getScaleType() {
        return this.f37633a;
    }

    @Override // android.view.TextureView
    public TextureView.SurfaceTextureListener getSurfaceTextureListener() {
        return null;
    }

    @Override // android.view.TextureView
    public Matrix getTransform(Matrix matrix) {
        if (matrix == null) {
            matrix = new Matrix();
        }
        matrix.set(this.f37634b);
        return matrix;
    }

    public final void h(GifInfoHandle gifInfoHandle) {
        Matrix matrix = new Matrix();
        float width = getWidth();
        float height = getHeight();
        float fQ = gifInfoHandle.q() / width;
        float fI = gifInfoHandle.i() / height;
        RectF rectF = new RectF(0.0f, 0.0f, gifInfoHandle.q(), gifInfoHandle.i());
        RectF rectF2 = new RectF(0.0f, 0.0f, width, height);
        switch (a.f37639a[this.f37633a.ordinal()]) {
            case 1:
                matrix.setScale(fQ, fI, width / 2.0f, height / 2.0f);
                break;
            case 2:
                float fMin = 1.0f / Math.min(fQ, fI);
                matrix.setScale(fQ * fMin, fMin * fI, width / 2.0f, height / 2.0f);
                break;
            case 3:
                float fMin2 = (((float) gifInfoHandle.q()) > width || ((float) gifInfoHandle.i()) > height) ? Math.min(1.0f / fQ, 1.0f / fI) : 1.0f;
                matrix.setScale(fQ * fMin2, fMin2 * fI, width / 2.0f, height / 2.0f);
                break;
            case 4:
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
                matrix.preScale(fQ, fI);
                break;
            case 5:
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                matrix.preScale(fQ, fI);
                break;
            case 6:
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                matrix.preScale(fQ, fI);
                break;
            case 7:
                return;
            case 8:
                matrix.set(this.f37634b);
                matrix.preScale(fQ, fI);
                break;
        }
        super.setTransform(matrix);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        this.f37636d.c(this, null);
        super.onDetachedFromWindow();
        SurfaceTexture surfaceTexture = getSurfaceTexture();
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof GifViewSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        GifViewSavedState gifViewSavedState = (GifViewSavedState) parcelable;
        super.onRestoreInstanceState(gifViewSavedState.getSuperState());
        this.f37636d.f37643d = gifViewSavedState.mStates[0];
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        c cVar = this.f37636d;
        cVar.f37643d = cVar.f37641b.o();
        return new GifViewSavedState(super.onSaveInstanceState(), this.f37638f.f37654a ? this.f37636d.f37643d : null);
    }

    public void setFreezesAnimation(boolean z10) {
        this.f37638f.f37654a = z10;
    }

    public void setImageMatrix(Matrix matrix) {
        setTransform(matrix);
    }

    public synchronized void setInputSource(f fVar) {
        setInputSource(fVar, null);
    }

    @Override // android.view.TextureView
    public void setOpaque(boolean z10) {
        if (z10 != isOpaque()) {
            super.setOpaque(z10);
            setInputSource(this.f37635c);
        }
    }

    public void setScaleType(@NonNull ImageView.ScaleType scaleType) {
        this.f37633a = scaleType;
        h(this.f37636d.f37641b);
    }

    public void setSpeed(float f10) {
        this.f37637e = f10;
        this.f37636d.f37641b.H(f10);
    }

    @Override // android.view.TextureView
    public void setSurfaceTexture(SurfaceTexture surfaceTexture) {
        throw new UnsupportedOperationException("Changing SurfaceTexture is not supported");
    }

    @Override // android.view.TextureView
    public void setSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        throw new UnsupportedOperationException("Changing SurfaceTextureListener is not supported");
    }

    @Override // android.view.TextureView
    public void setTransform(Matrix matrix) {
        this.f37634b.set(matrix);
        h(this.f37636d.f37641b);
    }

    public synchronized void setInputSource(f fVar, b bVar) {
        this.f37636d.c(this, bVar);
        try {
            this.f37636d.join();
        } catch (InterruptedException e10) {
            e10.printStackTrace();
        }
        this.f37635c = fVar;
        c cVar = new c(this);
        this.f37636d = cVar;
        if (fVar != null) {
            cVar.start();
        }
    }

    public GifTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f37633a = ImageView.ScaleType.FIT_CENTER;
        this.f37634b = new Matrix();
        this.f37637e = 1.0f;
        g(attributeSet, 0, 0);
    }

    public GifTextureView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f37633a = ImageView.ScaleType.FIT_CENTER;
        this.f37634b = new Matrix();
        this.f37637e = 1.0f;
        g(attributeSet, i10, 0);
    }

    public GifTextureView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f37633a = ImageView.ScaleType.FIT_CENTER;
        this.f37634b = new Matrix();
        this.f37637e = 1.0f;
        g(attributeSet, i10, i11);
    }
}
