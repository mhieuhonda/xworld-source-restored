package com.journeyapps.barcodescanner;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.google.zxing.LuminanceSource;
import com.google.zxing.Result;
import com.google.zxing.client.android.R;

/* JADX INFO: loaded from: classes5.dex */
public class n {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f19593k = "n";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c8.g f19594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HandlerThread f19595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Handler f19596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f19597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Handler f19598e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Rect f19599f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f19600g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f19601h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Handler.Callback f19602i = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c8.o f19603j = new b();

    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == R.id.zxing_decode) {
                n.this.f((v) message.obj);
                return true;
            }
            if (i10 != R.id.zxing_preview_failed) {
                return true;
            }
            n.this.g();
            return true;
        }
    }

    public class b implements c8.o {
        public b() {
        }

        @Override // c8.o
        public void onPreview(v vVar) {
            synchronized (n.this.f19601h) {
                try {
                    if (n.this.f19600g) {
                        n.this.f19596c.obtainMessage(R.id.zxing_decode, vVar).sendToTarget();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // c8.o
        public void onPreviewError(Exception exc) {
            synchronized (n.this.f19601h) {
                try {
                    if (n.this.f19600g) {
                        n.this.f19596c.obtainMessage(R.id.zxing_preview_failed).sendToTarget();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public n(c8.g gVar, k kVar, Handler handler) {
        w.validateMainThread();
        this.f19594a = gVar;
        this.f19597d = kVar;
        this.f19598e = handler;
    }

    public LuminanceSource createSource(v vVar) {
        if (this.f19599f == null) {
            return null;
        }
        return vVar.createSource();
    }

    public final void f(v vVar) {
        System.currentTimeMillis();
        vVar.setCropRect(this.f19599f);
        LuminanceSource luminanceSourceCreateSource = createSource(vVar);
        Result resultDecode = luminanceSourceCreateSource != null ? this.f19597d.decode(luminanceSourceCreateSource) : null;
        if (resultDecode != null) {
            System.currentTimeMillis();
            if (this.f19598e != null) {
                Message messageObtain = Message.obtain(this.f19598e, R.id.zxing_decode_succeeded, new c(resultDecode, vVar));
                messageObtain.setData(new Bundle());
                messageObtain.sendToTarget();
            }
        } else {
            Handler handler = this.f19598e;
            if (handler != null) {
                Message.obtain(handler, R.id.zxing_decode_failed).sendToTarget();
            }
        }
        if (this.f19598e != null) {
            Message.obtain(this.f19598e, R.id.zxing_possible_result_points, c.transformResultPoints(this.f19597d.getPossibleResultPoints(), vVar)).sendToTarget();
        }
        g();
    }

    public final void g() {
        this.f19594a.requestPreview(this.f19603j);
    }

    public Rect getCropRect() {
        return this.f19599f;
    }

    public k getDecoder() {
        return this.f19597d;
    }

    public void setCropRect(Rect rect) {
        this.f19599f = rect;
    }

    public void setDecoder(k kVar) {
        this.f19597d = kVar;
    }

    public void start() {
        w.validateMainThread();
        HandlerThread handlerThread = new HandlerThread(f19593k);
        this.f19595b = handlerThread;
        handlerThread.start();
        this.f19596c = new Handler(this.f19595b.getLooper(), this.f19602i);
        this.f19600g = true;
        g();
    }

    public void stop() {
        w.validateMainThread();
        synchronized (this.f19601h) {
            this.f19600g = false;
            this.f19596c.removeCallbacksAndMessages(null);
            this.f19595b.quit();
        }
    }
}
