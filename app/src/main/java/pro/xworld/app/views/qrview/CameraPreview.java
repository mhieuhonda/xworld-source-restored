package pro.xworld.app.views.qrview;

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
import c8.h;
import c8.i;
import c8.k;
import c8.l;
import c8.m;
import c8.n;
import c8.p;
import com.google.zxing.client.android.R;
import com.journeyapps.barcodescanner.camera.CameraSettings;
import com.journeyapps.barcodescanner.s;
import com.journeyapps.barcodescanner.t;
import com.journeyapps.barcodescanner.u;
import com.journeyapps.barcodescanner.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class CameraPreview extends ViewGroup {
    public static final String A = "CameraPreview";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c8.g f42328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WindowManager f42329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Handler f42330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f42331d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SurfaceView f42332e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextureView f42333f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f42334g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public t f42335h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f42336i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public List f42337j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public l f42338k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CameraSettings f42339l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public u f42340m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public u f42341n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Rect f42342o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public u f42343p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Rect f42344q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Rect f42345r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public u f42346s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public double f42347t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public p f42348u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f42349v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final SurfaceHolder.Callback f42350w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Handler.Callback f42351x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public s f42352y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final f f42353z;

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
            CameraPreview.this.f42343p = new u(i10, i11);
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
            CameraPreview.this.f42343p = new u(i11, i12);
            CameraPreview.this.q();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            CameraPreview.this.f42343p = null;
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
                CameraPreview.this.f42353z.cameraClosed();
                return false;
            }
            Exception exc = (Exception) message.obj;
            if (!CameraPreview.this.isActive()) {
                return false;
            }
            CameraPreview.this.pause();
            CameraPreview.this.f42353z.cameraError(exc);
            return false;
        }
    }

    public class d implements s {
        public d() {
        }

        @Override // com.journeyapps.barcodescanner.s
        public void onRotationChanged(int i10) {
            CameraPreview.this.f42330c.postDelayed(new Runnable() { // from class: pro.xworld.app.views.qrview.a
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

        @Override // pro.xworld.app.views.qrview.CameraPreview.f
        public void cameraClosed() {
            Iterator it = CameraPreview.this.f42337j.iterator();
            while (it.hasNext()) {
                ((f) it.next()).cameraClosed();
            }
        }

        @Override // pro.xworld.app.views.qrview.CameraPreview.f
        public void cameraError(Exception exc) {
            Iterator it = CameraPreview.this.f42337j.iterator();
            while (it.hasNext()) {
                ((f) it.next()).cameraError(exc);
            }
        }

        @Override // pro.xworld.app.views.qrview.CameraPreview.f
        public void previewSized() {
            Iterator it = CameraPreview.this.f42337j.iterator();
            while (it.hasNext()) {
                ((f) it.next()).previewSized();
            }
        }

        @Override // pro.xworld.app.views.qrview.CameraPreview.f
        public void previewStarted() {
            Iterator it = CameraPreview.this.f42337j.iterator();
            while (it.hasNext()) {
                ((f) it.next()).previewStarted();
            }
        }

        @Override // pro.xworld.app.views.qrview.CameraPreview.f
        public void previewStopped() {
            Iterator it = CameraPreview.this.f42337j.iterator();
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
        this.f42331d = false;
        this.f42334g = false;
        this.f42336i = -1;
        this.f42337j = new ArrayList();
        this.f42339l = new CameraSettings();
        this.f42344q = null;
        this.f42345r = null;
        this.f42346s = null;
        this.f42347t = 0.1d;
        this.f42348u = null;
        this.f42349v = false;
        this.f42350w = new b();
        this.f42351x = new c();
        this.f42352y = new d();
        this.f42353z = new e();
        l(context, null, 0, 0);
    }

    private int getDisplayRotation() {
        return this.f42329b.getDefaultDisplay().getRotation();
    }

    public void addStateListener(f fVar) {
        this.f42337j.add(fVar);
    }

    public Rect calculateFramingRect(Rect rect, Rect rect2) {
        Rect rect3 = new Rect(rect);
        rect3.intersect(rect2);
        if (this.f42346s != null) {
            rect3.inset(Math.max(0, (rect3.width() - this.f42346s.width) / 2), Math.max(0, (rect3.height() - this.f42346s.height) / 2));
            return rect3;
        }
        int iMin = (int) Math.min(((double) rect3.width()) * this.f42347t, ((double) rect3.height()) * this.f42347t);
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

    public void changeCameraParameters(h hVar) {
        c8.g gVar = this.f42328a;
        if (gVar != null) {
            gVar.changeCameraParameters(hVar);
        }
    }

    public c8.g createCameraInstance() {
        c8.g gVar = new c8.g(getContext());
        gVar.setCameraSettings(this.f42339l);
        return gVar;
    }

    public c8.g getCameraInstance() {
        return this.f42328a;
    }

    public CameraSettings getCameraSettings() {
        return this.f42339l;
    }

    public Rect getFramingRect() {
        return this.f42344q;
    }

    public u getFramingRectSize() {
        return this.f42346s;
    }

    public double getMarginFraction() {
        return this.f42347t;
    }

    public Rect getPreviewFramingRect() {
        return this.f42345r;
    }

    public p getPreviewScalingStrategy() {
        p pVar = this.f42348u;
        return pVar != null ? pVar : this.f42333f != null ? new k() : new m();
    }

    public u getPreviewSize() {
        return this.f42341n;
    }

    public final void i() {
        u uVar;
        l lVar;
        u uVar2 = this.f42340m;
        if (uVar2 == null || (uVar = this.f42341n) == null || (lVar = this.f42338k) == null) {
            this.f42345r = null;
            this.f42344q = null;
            this.f42342o = null;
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
        this.f42342o = rectScalePreview;
        this.f42344q = calculateFramingRect(new Rect(0, 0, i12, i13), this.f42342o);
        Rect rect = new Rect(this.f42344q);
        Rect rect2 = this.f42342o;
        rect.offset(-rect2.left, -rect2.top);
        Rect rect3 = new Rect((rect.left * i10) / this.f42342o.width(), (rect.top * i11) / this.f42342o.height(), (rect.right * i10) / this.f42342o.width(), (rect.bottom * i11) / this.f42342o.height());
        this.f42345r = rect3;
        if (rect3.width() > 0 && this.f42345r.height() > 0) {
            this.f42353z.previewSized();
            return;
        }
        this.f42345r = null;
        this.f42344q = null;
        Log.w(A, "Preview frame is too small");
    }

    public void initializeAttributes(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.zxing_camera_preview);
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.zxing_camera_preview_zxing_framing_rect_width, -1.0f);
        int dimension2 = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.zxing_camera_preview_zxing_framing_rect_height, -1.0f);
        if (dimension > 0 && dimension2 > 0) {
            this.f42346s = new u(dimension, dimension2);
        }
        this.f42331d = typedArrayObtainStyledAttributes.getBoolean(R.styleable.zxing_camera_preview_zxing_use_texture_view, true);
        int integer = typedArrayObtainStyledAttributes.getInteger(R.styleable.zxing_camera_preview_zxing_preview_scaling_strategy, -1);
        if (integer == 1) {
            this.f42348u = new k();
        } else if (integer == 2) {
            this.f42348u = new m();
        } else if (integer == 3) {
            this.f42348u = new n();
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public boolean isActive() {
        return this.f42328a != null;
    }

    public boolean isCameraClosed() {
        c8.g gVar = this.f42328a;
        return gVar == null || gVar.isCameraClosed();
    }

    public boolean isPreviewActive() {
        return this.f42334g;
    }

    public boolean isUseTextureView() {
        return this.f42331d;
    }

    public final void j(u uVar) {
        this.f42340m = uVar;
        c8.g gVar = this.f42328a;
        if (gVar == null || gVar.getDisplayConfiguration() != null) {
            return;
        }
        l lVar = new l(getDisplayRotation(), uVar);
        this.f42338k = lVar;
        lVar.setPreviewScalingStrategy(getPreviewScalingStrategy());
        this.f42328a.setDisplayConfiguration(this.f42338k);
        this.f42328a.configureCamera();
        boolean z10 = this.f42349v;
        if (z10) {
            this.f42328a.setTorch(z10);
        }
    }

    public final void k() {
        if (this.f42328a != null) {
            Log.w(A, "initCamera called twice");
            return;
        }
        c8.g gVarCreateCameraInstance = createCameraInstance();
        this.f42328a = gVarCreateCameraInstance;
        gVarCreateCameraInstance.setReadyHandler(this.f42330c);
        this.f42328a.open();
        this.f42336i = getDisplayRotation();
    }

    public final void l(Context context, AttributeSet attributeSet, int i10, int i11) {
        if (getBackground() == null) {
            setBackgroundColor(-16777216);
        }
        initializeAttributes(attributeSet);
        this.f42329b = (WindowManager) context.getSystemService("window");
        this.f42330c = new Handler(this.f42351x);
        this.f42335h = new t();
    }

    public final void m(u uVar) {
        this.f42341n = uVar;
        if (this.f42340m != null) {
            i();
            requestLayout();
            q();
        }
    }

    public final void n() {
        if (!isActive() || getDisplayRotation() == this.f42336i) {
            return;
        }
        pause();
        resume();
    }

    public final void o() {
        if (this.f42331d) {
            TextureView textureView = new TextureView(getContext());
            this.f42333f = textureView;
            textureView.setSurfaceTextureListener(r());
            addView(this.f42333f);
            return;
        }
        SurfaceView surfaceView = new SurfaceView(getContext());
        this.f42332e = surfaceView;
        surfaceView.getHolder().addCallback(this.f42350w);
        addView(this.f42332e);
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
        SurfaceView surfaceView = this.f42332e;
        if (surfaceView == null) {
            TextureView textureView = this.f42333f;
            if (textureView != null) {
                textureView.layout(0, 0, getWidth(), getHeight());
                return;
            }
            return;
        }
        Rect rect = this.f42342o;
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
        bundle.putBoolean("torch", this.f42349v);
        return bundle;
    }

    public final void p(i iVar) {
        if (this.f42334g || this.f42328a == null) {
            return;
        }
        Log.i(A, "Starting preview");
        this.f42328a.setSurface(iVar);
        this.f42328a.startPreview();
        this.f42334g = true;
        previewStarted();
        this.f42353z.previewStarted();
    }

    public void pause() {
        TextureView textureView;
        SurfaceView surfaceView;
        w.validateMainThread();
        this.f42336i = -1;
        c8.g gVar = this.f42328a;
        if (gVar != null) {
            gVar.close();
            this.f42328a = null;
            this.f42334g = false;
        } else {
            this.f42330c.sendEmptyMessage(R.id.zxing_camera_closed);
        }
        if (this.f42343p == null && (surfaceView = this.f42332e) != null) {
            surfaceView.getHolder().removeCallback(this.f42350w);
        }
        if (this.f42343p == null && (textureView = this.f42333f) != null) {
            textureView.setSurfaceTextureListener(null);
        }
        this.f42340m = null;
        this.f42341n = null;
        this.f42345r = null;
        this.f42335h.stop();
        this.f42353z.previewStopped();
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
        u uVar = this.f42343p;
        if (uVar == null || this.f42341n == null || (rect = this.f42342o) == null) {
            return;
        }
        if (this.f42332e != null && uVar.equals(new u(rect.width(), this.f42342o.height()))) {
            p(new i(this.f42332e.getHolder()));
            return;
        }
        TextureView textureView = this.f42333f;
        if (textureView == null || textureView.getSurfaceTexture() == null) {
            return;
        }
        if (this.f42341n != null) {
            this.f42333f.setTransform(calculateTextureTransform(new u(this.f42333f.getWidth(), this.f42333f.getHeight()), this.f42341n));
        }
        p(new i(this.f42333f.getSurfaceTexture()));
    }

    public final TextureView.SurfaceTextureListener r() {
        return new a();
    }

    public void resume() {
        w.validateMainThread();
        k();
        if (this.f42343p != null) {
            q();
        } else {
            SurfaceView surfaceView = this.f42332e;
            if (surfaceView != null) {
                surfaceView.getHolder().addCallback(this.f42350w);
            } else {
                TextureView textureView = this.f42333f;
                if (textureView != null) {
                    if (textureView.isAvailable()) {
                        r().onSurfaceTextureAvailable(this.f42333f.getSurfaceTexture(), this.f42333f.getWidth(), this.f42333f.getHeight());
                    } else {
                        this.f42333f.setSurfaceTextureListener(r());
                    }
                }
            }
        }
        requestLayout();
        this.f42335h.listen(getContext(), this.f42352y);
    }

    public void setCameraSettings(CameraSettings cameraSettings) {
        this.f42339l = cameraSettings;
    }

    public void setFramingRectSize(u uVar) {
        this.f42346s = uVar;
    }

    public void setMarginFraction(double d10) {
        if (d10 >= 0.5d) {
            throw new IllegalArgumentException("The margin fraction must be less than 0.5");
        }
        this.f42347t = d10;
    }

    public void setPreviewScalingStrategy(p pVar) {
        this.f42348u = pVar;
    }

    public void setTorch(boolean z10) {
        this.f42349v = z10;
        c8.g gVar = this.f42328a;
        if (gVar != null) {
            gVar.setTorch(z10);
        }
    }

    public void setUseTextureView(boolean z10) {
        this.f42331d = z10;
    }

    public CameraPreview(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f42331d = false;
        this.f42334g = false;
        this.f42336i = -1;
        this.f42337j = new ArrayList();
        this.f42339l = new CameraSettings();
        this.f42344q = null;
        this.f42345r = null;
        this.f42346s = null;
        this.f42347t = 0.1d;
        this.f42348u = null;
        this.f42349v = false;
        this.f42350w = new b();
        this.f42351x = new c();
        this.f42352y = new d();
        this.f42353z = new e();
        l(context, attributeSet, 0, 0);
    }

    public CameraPreview(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f42331d = false;
        this.f42334g = false;
        this.f42336i = -1;
        this.f42337j = new ArrayList();
        this.f42339l = new CameraSettings();
        this.f42344q = null;
        this.f42345r = null;
        this.f42346s = null;
        this.f42347t = 0.1d;
        this.f42348u = null;
        this.f42349v = false;
        this.f42350w = new b();
        this.f42351x = new c();
        this.f42352y = new d();
        this.f42353z = new e();
        l(context, attributeSet, i10, 0);
    }
}
