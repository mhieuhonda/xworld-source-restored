package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import androidx.camera.camera2.internal.s3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class s3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f2231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2232b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f2233c = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f2234d = new LinkedHashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Set f2235e = new LinkedHashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CameraDevice.StateCallback f2236f = new a();

    public class a extends CameraDevice.StateCallback {
        public a() {
        }

        public static /* synthetic */ void a(LinkedHashSet linkedHashSet, int i10) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                ((p5) it.next()).onCameraDeviceError(i10);
            }
        }

        public final void c() {
            List listF;
            synchronized (s3.this.f2232b) {
                listF = s3.this.f();
                s3.this.f2235e.clear();
                s3.this.f2233c.clear();
                s3.this.f2234d.clear();
            }
            Iterator it = listF.iterator();
            while (it.hasNext()) {
                ((p5) it.next()).finishClose();
            }
        }

        public final void d(final int i10) {
            final LinkedHashSet linkedHashSet = new LinkedHashSet();
            synchronized (s3.this.f2232b) {
                linkedHashSet.addAll(s3.this.f2235e);
                linkedHashSet.addAll(s3.this.f2233c);
            }
            s3.this.f2231a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.r3
                @Override // java.lang.Runnable
                public final void run() {
                    s3.a.a(linkedHashSet, i10);
                }
            });
        }

        public final void e() {
            final LinkedHashSet linkedHashSet = new LinkedHashSet();
            synchronized (s3.this.f2232b) {
                linkedHashSet.addAll(s3.this.f2235e);
                linkedHashSet.addAll(s3.this.f2233c);
            }
            s3.this.f2231a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.q3
                @Override // java.lang.Runnable
                public final void run() {
                    s3.b(linkedHashSet);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            e();
            c();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            e();
            c();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i10) {
            e();
            d(i10);
            c();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
        }
    }

    public s3(Executor executor) {
        this.f2231a = executor;
    }

    public static void b(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            p5 p5Var = (p5) it.next();
            p5Var.getStateCallback().onClosed(p5Var);
        }
    }

    public final void a(p5 p5Var) {
        p5 p5Var2;
        Iterator it = f().iterator();
        while (it.hasNext() && (p5Var2 = (p5) it.next()) != p5Var) {
            p5Var2.finishClose();
        }
    }

    public CameraDevice.StateCallback c() {
        return this.f2236f;
    }

    public List d() {
        ArrayList arrayList;
        synchronized (this.f2232b) {
            arrayList = new ArrayList(this.f2233c);
        }
        return arrayList;
    }

    public List e() {
        ArrayList arrayList;
        synchronized (this.f2232b) {
            arrayList = new ArrayList(this.f2235e);
        }
        return arrayList;
    }

    public List f() {
        ArrayList arrayList;
        synchronized (this.f2232b) {
            arrayList = new ArrayList();
            arrayList.addAll(d());
            arrayList.addAll(e());
        }
        return arrayList;
    }

    public void g(p5 p5Var) {
        synchronized (this.f2232b) {
            this.f2233c.remove(p5Var);
            this.f2234d.remove(p5Var);
        }
    }

    public void h(p5 p5Var) {
        synchronized (this.f2232b) {
            this.f2234d.add(p5Var);
        }
    }

    public void i(p5 p5Var) {
        a(p5Var);
        synchronized (this.f2232b) {
            this.f2235e.remove(p5Var);
        }
    }

    public void j(p5 p5Var) {
        synchronized (this.f2232b) {
            this.f2233c.add(p5Var);
            this.f2235e.remove(p5Var);
        }
        a(p5Var);
    }

    public void k(p5 p5Var) {
        synchronized (this.f2232b) {
            this.f2235e.add(p5Var);
        }
    }
}
