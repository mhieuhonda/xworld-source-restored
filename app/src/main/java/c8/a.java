package c8;

import android.hardware.Camera;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import c8.a;
import com.journeyapps.barcodescanner.camera.CameraSettings;
import java.util.ArrayList;
import java.util.Collection;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f16491i = "a";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Collection f16492j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f16493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f16494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f16495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Camera f16496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Handler f16497e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f16498f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Handler.Callback f16499g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Camera.AutoFocusCallback f16500h;

    /* JADX INFO: renamed from: c8.a$a, reason: collision with other inner class name */
    public class C0252a implements Handler.Callback {
        public C0252a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != a.this.f16498f) {
                return false;
            }
            a.this.h();
            return true;
        }
    }

    public class b implements Camera.AutoFocusCallback {
        public b() {
        }

        public static /* synthetic */ void a(b bVar) {
            a.this.f16494b = false;
            a.this.f();
        }

        @Override // android.hardware.Camera.AutoFocusCallback
        public void onAutoFocus(boolean z10, Camera camera) {
            a.this.f16497e.post(new Runnable() { // from class: c8.b
                @Override // java.lang.Runnable
                public final void run() {
                    a.b.a(this.f16503a);
                }
            });
        }
    }

    static {
        ArrayList arrayList = new ArrayList(2);
        f16492j = arrayList;
        arrayList.add(DebugKt.DEBUG_PROPERTY_VALUE_AUTO);
        arrayList.add("macro");
    }

    public a(Camera camera, CameraSettings cameraSettings) {
        C0252a c0252a = new C0252a();
        this.f16499g = c0252a;
        this.f16500h = new b();
        this.f16497e = new Handler(c0252a);
        this.f16496d = camera;
        String focusMode = camera.getParameters().getFocusMode();
        boolean z10 = cameraSettings.isAutoFocusEnabled() && f16492j.contains(focusMode);
        this.f16495c = z10;
        Log.i(f16491i, "Current focus mode '" + focusMode + "'; use auto focus? " + z10);
        start();
    }

    public final synchronized void f() {
        if (!this.f16493a && !this.f16497e.hasMessages(this.f16498f)) {
            Handler handler = this.f16497e;
            handler.sendMessageDelayed(handler.obtainMessage(this.f16498f), 2000L);
        }
    }

    public final void g() {
        this.f16497e.removeMessages(this.f16498f);
    }

    public final void h() {
        if (!this.f16495c || this.f16493a || this.f16494b) {
            return;
        }
        try {
            this.f16496d.autoFocus(this.f16500h);
            this.f16494b = true;
        } catch (RuntimeException e10) {
            Log.w(f16491i, "Unexpected exception while focusing", e10);
            f();
        }
    }

    public void start() {
        this.f16493a = false;
        h();
    }

    public void stop() {
        this.f16493a = true;
        this.f16494b = false;
        g();
        if (this.f16495c) {
            try {
                this.f16496d.cancelAutoFocus();
            } catch (RuntimeException e10) {
                Log.w(f16491i, "Unexpected exception while cancelling focusing", e10);
            }
        }
    }
}
