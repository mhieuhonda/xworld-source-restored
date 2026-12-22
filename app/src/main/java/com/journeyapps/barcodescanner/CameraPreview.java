package com.journeyapps.barcodescanner;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.google.zxing.client.android.R;
import com.journeyapps.barcodescanner.camera.CameraSettings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class CameraPreview extends ViewGroup {
    public static final String A = "CameraPreview";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c8.g f19498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WindowManager f19499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Handler f19500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f19501d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SurfaceView f19502e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextureView f19503f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f19504g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public t f19505h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f19506i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public List f19507j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public c8.l f19508k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CameraSettings f19509l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public u f19510m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public u f19511n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Rect f19512o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public u f19513p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Rect f19514q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Rect f19515r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public u f19516s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public double f19517t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public c8.p f19518u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f19519v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final SurfaceHolder.Callback f19520w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Handler.Callback f19521x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public s f19522y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final f f19523z;

    public class a implements TextureView.SurfaceTextureListener {
        public a() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
            onSurfaceTextureSizeChanged(surfaceTexture, i10, i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
            CameraPreview.this.f19513p = new u(i10, i11);
            CameraPreview.this.q();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    public class b implements SurfaceHolder.Callback {
        public b() {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
            if (surfaceHolder == null) {
                Log.e(CameraPreview.A, "*** WARNING *** surfaceChanged() gave us a null surface!");
                return;
            }
            CameraPreview.this.f19513p = new u(i11, i12);
            CameraPreview.this.q();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            CameraPreview.this.f19513p = null;
        }
    }

    public class c implements Handler.Callback {
        public c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == R.id.zxing_prewiew_size_ready) {
                CameraPreview.this.m((u) message.obj);
                return true;
            }
            if (i10 != R.id.zxing_camera_error) {
                if (i10 != R.id.zxing_camera_closed) {
                    return false;
                }
                CameraPreview.this.f19523z.cameraClosed();
                return false;
            }
            Exception exc = (Exception) message.obj;
            if (!CameraPreview.this.isActive()) {
                return false;
            }
            CameraPreview.this.pause();
            CameraPreview.this.f19523z.cameraError(exc);
            return false;
        }
    }

    public class d implements s {
        public d() {
        }

        @Override // com.journeyapps.barcodescanner.s
        public void onRotationChanged(int i10) {
            CameraPreview.this.f19500c.postDelayed(new Runnable() { // from class: com.journeyapps.barcodescanner.d
                @Override // java.lang.Runnable
                public final void run() {
                    CameraPreview.this.n();
                }
            }, 250L);
        }
    }

    public class e implements f {
        public e() {
        }

        @Override // com.journeyapps.barcodescanner.CameraPreview.f
        public void cameraClosed() {
            Iterator it = CameraPreview.this.f19507j.iterator();
            while (it.hasNext()) {
                ((f) it.next()).cameraClosed();
            }
        }

        @Override // com.journeyapps.barcodescanner.CameraPreview.f
        public void cameraError(Exception exc) {
            Iterator it = CameraPreview.this.f19507j.iterator();
            while (it.hasNext()) {
                ((f) it.next()).cameraError(exc);
            }
        }

        @Override // com.journeyapps.barcodescanner.CameraPreview.f
        public void previewSized() {
            Iterator it = CameraPreview.this.f19507j.iterator();
            while (it.hasNext()) {
                ((f) it.next()).previewSized();
            }
        }

        @Override // com.journeyapps.barcodescanner.CameraPreview.f
        public void previewStarted() {
            Iterator it = CameraPreview.this.f19507j.iterator();
            while (it.hasNext()) {
                ((f) it.next()).previewStarted();
            }
        }

        @Override // com.journeyapps.barcodescanner.CameraPreview.f
        public void previewStopped() {
            Iterator it = CameraPreview.this.f19507j.iterator();
            while (it.hasNext()) {
                ((f) it.next()).previewStopped();
            }
        }
    }

    public interface f {
        void cameraClosed();

        void cameraError(Exception exc);

        void previewSized();

        void previewStarted();

        void previewStopped();
    }

    public CameraPreview(Context context) {
        super(context);
        this.f19501d = false;
        this.f19504g = false;
        this.f19506i = -1;
        this.f19507j = new ArrayList();
        this.f19509l = new CameraSettings();
        this.f19514q = null;
        this.f19515r = null;
        this.f19516s = null;
        this.f19517t = 0.1d;
        this.f19518u = null;
        this.f19519v = false;
        this.f19520w = new b();
        this.f19521x = new c();
        this.f19522y = new d();
        this.f19523z = new e();
        l(context, null, 0, 0);
    }

    private int getDisplayRotation() {
        return this.f19499b.getDefaultDisplay().getRotation();
    }

    public void addStateListener(f fVar) {
        this.f19507j.add(fVar);
    }

    public Rect calculateFramingRect(Rect rect, Rect rect2) {
        Rect rect3 = new Rect(rect);
        rect3.intersect(rect2);
        if (this.f19516s != null) {
            rect3.inset(Math.max(0, (rect3.width() - this.f19516s.width) / 2), Math.max(0, (rect3.height() - this.f19516s.height) / 2));
            return rect3;
        }
        int iMin = (int) Math.min(((double) rect3.width()) * this.f19517t, ((double) rect3.height()) * this.f19517t);
        rect3.inset(iMin, iMin);
        if (rect3.height() > rect3.width()) {
            rect3.inset(0, (rect3.height() - rect3.width()) / 2);
        }
        return rect3;
    }

    public Matrix calculateTextureTransform(u uVar, u uVar2) {
        float f10;
        float f11 = uVar.width / uVar.height;
        float f12 = uVar2.width / uVar2.height;
        float f13 = 1.0f;
        if (f11 < f12) {
            float f14 = f12 / f11;
            f10 = 1.0f;
            f13 = f14;
        } else {
            f10 = f11 / f12;
        }
        Matrix matrix = new Matrix();
        matrix.setScale(f13, f10);
        int i10 = uVar.width;
        int i11 = uVar.height;
        matrix.postTranslate((i10 - (i10 * f13)) / 2.0f, (i11 - (i11 * f10)) / 2.0f);
        return matrix;
    }

    public void changeCameraParameters(c8.h hVar) {
        c8.g gVar = this.f19498a;
        if (gVar != null) {
            gVar.changeCameraParameters(hVar);
        }
    }

    public c8.g createCameraInstance() {
        c8.g gVar = new c8.g(getContext());
        gVar.setCameraSettings(this.f19509l);
        return gVar;
    }

    public c8.g getCameraInstance() {
        return this.f19498a;
    }

    public CameraSettings getCameraSettings() {
        return this.f19509l;
    }

    public Rect getFramingRect() {
        return this.f19514q;
    }

    public u getFramingRectSize() {
        return this.f19516s;
    }

    public double getMarginFraction() {
        return this.f19517t;
    }

    public Rect getPreviewFramingRect() {
        return this.f19515r;
    }

    public c8.p getPreviewScalingStrategy() {
        c8.p pVar = this.f19518u;
        return pVar != null ? pVar : this.f19503f != null ? new c8.k() : new c8.m();
    }

    public u getPreviewSize() {
        return this.f19511n;
    }

    public final void i() {
        u uVar;
        c8.l lVar;
        u uVar2 = this.f19510m;
        if (uVar2 == null || (uVar = this.f19511n) == null || (lVar = this.f19508k) == null) {
            this.f19515r = null;
            this.f19514q = null;
            this.f19512o = null;
            throw new IllegalStateException("containerSize or previewSize is not set yet");
        }
        int i10 = uVar.width;
        int i11 = uVar.height;
        int i12 = uVar2.width;
        int i13 = uVar2.height;
        Rect rectScalePreview = lVar.scalePreview(uVar);
        if (rectScalePreview.width() <= 0 || rectScalePreview.height() <= 0) {
            return;
        }
        this.f19512o = rectScalePreview;
        this.f19514q = calculateFramingRect(new Rect(0, 0, i12, i13), this.f19512o);
        Rect rect = new Rect(this.f19514q);
        Rect rect2 = this.f19512o;
        rect.offset(-rect2.left, -rect2.top);
        Rect rect3 = new Rect((rect.left * i10) / this.f19512o.width(), (rect.top * i11) / this.f19512o.height(), (rect.right * i10) / this.f19512o.width(), (rect.bottom * i11) / this.f19512o.height());
        this.f19515r = rect3;
        if (rect3.width() > 0 && this.f19515r.height() > 0) {
            this.f19523z.previewSized();
            return;
        }
        this.f19515r = null;
        this.f19514q = null;
        Log.w(A, "Preview frame is too small");
    }

    public void initializeAttributes(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.zxing_camera_preview);
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.zxing_camera_preview_zxing_framing_rect_width, -1.0f);
        int dimension2 = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.zxing_camera_preview_zxing_framing_rect_height, -1.0f);
        if (dimension > 0 && dimension2 > 0) {
            this.f19516s = new u(dimension, dimension2);
        }
        this.f19501d = typedArrayObtainStyledAttributes.getBoolean(R.styleable.zxing_camera_preview_zxing_use_texture_view, true);
        int integer = typedArrayObtainStyledAttributes.getInteger(R.styleable.zxing_camera_preview_zxing_preview_scaling_strategy, -1);
        if (integer == 1) {
            this.f19518u = new c8.k();
        } else if (integer == 2) {
            this.f19518u = new c8.m();
        } else if (integer == 3) {
            this.f19518u = new c8.n();
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public boolean isActive() {
        return this.f19498a != null;
    }

    public boolean isCameraClosed() {
        c8.g gVar = this.f19498a;
        return gVar == null || gVar.isCameraClosed();
    }

    public boolean isPreviewActive() {
        return this.f19504g;
    }

    public boolean isUseTextureView() {
        return this.f19501d;
    }

    public final void j(u uVar) {
        this.f19510m = uVar;
        c8.g gVar = this.f19498a;
        if (gVar == null || gVar.getDisplayConfiguration() != null) {
            return;
        }
        c8.l lVar = new c8.l(getDisplayRotation(), uVar);
        this.f19508k = lVar;
        lVar.setPreviewScalingStrategy(getPreviewScalingStrategy());
        this.f19498a.setDisplayConfiguration(this.f19508k);
        this.f19498a.configureCamera();
        boolean z10 = this.f19519v;
        if (z10) {
            this.f19498a.setTorch(z10);
        }
    }

    public final void k() {
        if (this.f19498a != null) {
            Log.w(A, "initCamera called twice");
            return;
        }
        c8.g gVarCreateCameraInstance = createCameraInstance();
        this.f19498a = gVarCreateCameraInstance;
        gVarCreateCameraInstance.setReadyHandler(this.f19500c);
        this.f19498a.open();
        this.f19506i = getDisplayRotation();
    }

    public final void l(Context context, AttributeSet attributeSet, int i10, int i11) {
        if (getBackground() == null) {
            setBackgroundColor(-16777216);
        }
        initializeAttributes(attributeSet);
        this.f19499b = (WindowManager) context.getSystemService("window");
        this.f19500c = new Handler(this.f19521x);
        this.f19505h = new t();
    }

    public final void m(u uVar) {
        this.f19511n = uVar;
        if (this.f19510m != null) {
            i();
            requestLayout();
            q();
        }
    }

    public final void n() {
        if (!isActive() || getDisplayRotation() == this.f19506i) {
            return;
        }
        pause();
        resume();
    }

    public final void o() {
        if (this.f19501d) {
            TextureView textureView = new TextureView(getContext());
            this.f19503f = textureView;
            textureView.setSurfaceTextureListener(r());
            addView(this.f19503f);
            return;
        }
        SurfaceView surfaceView = new SurfaceView(getContext());
        this.f19502e = surfaceView;
        surfaceView.getHolder().addCallback(this.f19520w);
        addView(this.f19502e);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        o();
    }

    @Override // android.view.ViewGroup, android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        j(new u(i12 - i10, i13 - i11));
        SurfaceView surfaceView = this.f19502e;
        if (surfaceView == null) {
            TextureView textureView = this.f19503f;
            if (textureView != null) {
                textureView.layout(0, 0, getWidth(), getHeight());
                return;
            }
            return;
        }
        Rect rect = this.f19512o;
        if (rect == null) {
            surfaceView.layout(0, 0, getWidth(), getHeight());
        } else {
            surfaceView.layout(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        super.onRestoreInstanceState(bundle.getParcelable("super"));
        setTorch(bundle.getBoolean("torch"));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putParcelable("super", parcelableOnSaveInstanceState);
        bundle.putBoolean("torch", this.f19519v);
        return bundle;
    }

    public final void p(c8.i iVar) {
        if (this.f19504g || this.f19498a == null) {
            return;
        }
        Log.i(A, "Starting preview");
        this.f19498a.setSurface(iVar);
        this.f19498a.startPreview();
        this.f19504g = true;
        previewStarted();
        this.f19523z.previewStarted();
    }

    public void pause() {
        TextureView textureView;
        SurfaceView surfaceView;
        w.validateMainThread();
        this.f19506i = -1;
        c8.g gVar = this.f19498a;
        if (gVar != null) {
            gVar.close();
            this.f19498a = null;
            this.f19504g = false;
        } else {
            this.f19500c.sendEmptyMessage(R.id.zxing_camera_closed);
        }
        if (this.f19513p == null && (surfaceView = this.f19502e) != null) {
            surfaceView.getHolder().removeCallback(this.f19520w);
        }
        if (this.f19513p == null && (textureView = this.f19503f) != null) {
            textureView.setSurfaceTextureListener(null);
        }
        this.f19510m = null;
        this.f19511n = null;
        this.f19515r = null;
        this.f19505h.stop();
        this.f19523z.previewStopped();
    }

    public void pauseAndWait() {
        c8.g cameraInstance = getCameraInstance();
        pause();
        long jNanoTime = System.nanoTime();
        while (cameraInstance != null && !cameraInstance.isCameraClosed() && System.nanoTime() - jNanoTime <= 2000000000) {
            try {
                Thread.sleep(1L);
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    public void previewStarted() {
    }

    public final void q() {
        Rect rect;
        u uVar = this.f19513p;
        if (uVar == null || this.f19511n == null || (rect = this.f19512o) == null) {
            return;
        }
        if (this.f19502e != null && uVar.equals(new u(rect.width(), this.f19512o.height()))) {
            p(new c8.i(this.f19502e.getHolder()));
            return;
        }
        TextureView textureView = this.f19503f;
        if (textureView == null || textureView.getSurfaceTexture() == null) {
            return;
        }
        if (this.f19511n != null) {
            this.f19503f.setTransform(calculateTextureTransform(new u(this.f19503f.getWidth(), this.f19503f.getHeight()), this.f19511n));
        }
        p(new c8.i(this.f19503f.getSurfaceTexture()));
    }

    public final TextureView.SurfaceTextureListener r() {
        return new a();
    }

    public void resume() {
        w.validateMainThread();
        k();
        if (this.f19513p != null) {
            q();
        } else {
            SurfaceView surfaceView = this.f19502e;
            if (surfaceView != null) {
                surfaceView.getHolder().addCallback(this.f19520w);
            } else {
                TextureView textureView = this.f19503f;
                if (textureView != null) {
                    if (textureView.isAvailable()) {
                        r().onSurfaceTextureAvailable(this.f19503f.getSurfaceTexture(), this.f19503f.getWidth(), this.f19503f.getHeight());
                    } else {
                        this.f19503f.setSurfaceTextureListener(r());
                    }
                }
            }
        }
        requestLayout();
        this.f19505h.listen(getContext(), this.f19522y);
    }

    public void setCameraSettings(CameraSettings cameraSettings) {
        this.f19509l = cameraSettings;
    }

    public void setFramingRectSize(u uVar) {
        this.f19516s = uVar;
    }

    public void setMarginFraction(double d10) {
        if (d10 >= 0.5d) {
            throw new IllegalArgumentException("The margin fraction must be less than 0.5");
        }
        this.f19517t = d10;
    }

    public void setPreviewScalingStrategy(c8.p pVar) {
        this.f19518u = pVar;
    }

    public void setTorch(boolean z10) {
        this.f19519v = z10;
        c8.g gVar = this.f19498a;
        if (gVar != null) {
            gVar.setTorch(z10);
        }
    }

    public void setUseTextureView(boolean z10) {
        this.f19501d = z10;
    }

    public CameraPreview(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19501d = false;
        this.f19504g = false;
        this.f19506i = -1;
        this.f19507j = new ArrayList();
        this.f19509l = new CameraSettings();
        this.f19514q = null;
        this.f19515r = null;
        this.f19516s = null;
        this.f19517t = 0.1d;
        this.f19518u = null;
        this.f19519v = false;
        this.f19520w = new b();
        this.f19521x = new c();
        this.f19522y = new d();
        this.f19523z = new e();
        l(context, attributeSet, 0, 0);
    }

    public CameraPreview(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f19501d = false;
        this.f19504g = false;
        this.f19506i = -1;
        this.f19507j = new ArrayList();
        this.f19509l = new CameraSettings();
        this.f19514q = null;
        this.f19515r = null;
        this.f19516s = null;
        this.f19517t = 0.1d;
        this.f19518u = null;
        this.f19519v = false;
        this.f19520w = new b();
        this.f19521x = new c();
        this.f19522y = new d();
        this.f19523z = new e();
        l(context, attributeSet, i10, 0);
    }
}
