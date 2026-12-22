package c8;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import android.view.SurfaceHolder;
import com.google.zxing.client.android.R;
import com.journeyapps.barcodescanner.camera.CameraSettings;
import com.journeyapps.barcodescanner.u;
import com.journeyapps.barcodescanner.w;

/* JADX INFO: loaded from: classes5.dex */
public class g {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f16511n = "g";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f16512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i f16513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.journeyapps.barcodescanner.camera.b f16514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Handler f16515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l f16516e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Handler f16519h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f16517f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f16518g = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CameraSettings f16520i = new CameraSettings();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f16521j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f16522k = new b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f16523l = new c();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f16524m = new d();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                String unused = g.f16511n;
                g.this.f16514c.open();
            } catch (Exception e10) {
                g.this.n(e10);
                Log.e(g.f16511n, "Failed to open camera", e10);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                String unused = g.f16511n;
                g.this.f16514c.configure();
                if (g.this.f16515d != null) {
                    g.this.f16515d.obtainMessage(R.id.zxing_prewiew_size_ready, g.this.m()).sendToTarget();
                }
            } catch (Exception e10) {
                g.this.n(e10);
                Log.e(g.f16511n, "Failed to configure camera", e10);
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                String unused = g.f16511n;
                g.this.f16514c.setPreviewDisplay(g.this.f16513b);
                g.this.f16514c.startPreview();
            } catch (Exception e10) {
                g.this.n(e10);
                Log.e(g.f16511n, "Failed to start preview", e10);
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                String unused = g.f16511n;
                g.this.f16514c.stopPreview();
                g.this.f16514c.close();
            } catch (Exception e10) {
                Log.e(g.f16511n, "Failed to close camera", e10);
            }
            g.this.f16518g = true;
            g.this.f16515d.sendEmptyMessage(R.id.zxing_camera_closed);
            g.this.f16512a.decrementInstances();
        }
    }

    public g(Context context) {
        w.validateMainThread();
        this.f16512a = j.getInstance();
        com.journeyapps.barcodescanner.camera.b bVar = new com.journeyapps.barcodescanner.camera.b(context);
        this.f16514c = bVar;
        bVar.setCameraSettings(this.f16520i);
        this.f16519h = new Handler();
    }

    public static /* synthetic */ void c(final g gVar, final o oVar) {
        if (gVar.f16517f) {
            gVar.f16512a.enqueue(new Runnable() { // from class: c8.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f16509a.f16514c.requestPreviewFrame(oVar);
                }
            });
        }
    }

    public void changeCameraParameters(final h hVar) {
        w.validateMainThread();
        if (this.f16517f) {
            this.f16512a.enqueue(new Runnable(hVar) { // from class: c8.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f16508a.f16514c.changeCameraParameters(null);
                }
            });
        }
    }

    public void close() {
        w.validateMainThread();
        if (this.f16517f) {
            this.f16512a.enqueue(this.f16524m);
        } else {
            this.f16518g = true;
        }
        this.f16517f = false;
    }

    public void configureCamera() {
        w.validateMainThread();
        o();
        this.f16512a.enqueue(this.f16522k);
    }

    public com.journeyapps.barcodescanner.camera.b getCameraManager() {
        return this.f16514c;
    }

    public int getCameraRotation() {
        return this.f16514c.getCameraRotation();
    }

    public CameraSettings getCameraSettings() {
        return this.f16520i;
    }

    public j getCameraThread() {
        return this.f16512a;
    }

    public l getDisplayConfiguration() {
        return this.f16516e;
    }

    public i getSurface() {
        return this.f16513b;
    }

    public boolean isCameraClosed() {
        return this.f16518g;
    }

    public boolean isOpen() {
        return this.f16517f;
    }

    public final u m() {
        return this.f16514c.getPreviewSize();
    }

    public final void n(Exception exc) {
        Handler handler = this.f16515d;
        if (handler != null) {
            handler.obtainMessage(R.id.zxing_camera_error, exc).sendToTarget();
        }
    }

    public final void o() {
        if (!this.f16517f) {
            throw new IllegalStateException("CameraInstance is not open");
        }
    }

    public void open() {
        w.validateMainThread();
        this.f16517f = true;
        this.f16518g = false;
        this.f16512a.incrementAndEnqueue(this.f16521j);
    }

    public void requestPreview(final o oVar) {
        this.f16519h.post(new Runnable() { // from class: c8.c
            @Override // java.lang.Runnable
            public final void run() {
                g.c(this.f16504a, oVar);
            }
        });
    }

    public void setCameraSettings(CameraSettings cameraSettings) {
        if (this.f16517f) {
            return;
        }
        this.f16520i = cameraSettings;
        this.f16514c.setCameraSettings(cameraSettings);
    }

    public void setDisplayConfiguration(l lVar) {
        this.f16516e = lVar;
        this.f16514c.setDisplayConfiguration(lVar);
    }

    public void setReadyHandler(Handler handler) {
        this.f16515d = handler;
    }

    public void setSurface(i iVar) {
        this.f16513b = iVar;
    }

    public void setSurfaceHolder(SurfaceHolder surfaceHolder) {
        setSurface(new i(surfaceHolder));
    }

    public void setTorch(final boolean z10) {
        w.validateMainThread();
        if (this.f16517f) {
            this.f16512a.enqueue(new Runnable() { // from class: c8.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f16506a.f16514c.setTorch(z10);
                }
            });
        }
    }

    public void startPreview() {
        w.validateMainThread();
        o();
        this.f16512a.enqueue(this.f16523l);
    }

    public g(com.journeyapps.barcodescanner.camera.b bVar) {
        w.validateMainThread();
        this.f16514c = bVar;
    }
}
