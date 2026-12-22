package a2;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Build;
import androidx.camera.camera2.internal.j3;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class q {
    public static final int SESSION_HIGH_SPEED = 1;
    public static final int SESSION_REGULAR = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f110a;

    public static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List f113a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final CameraCaptureSession.StateCallback f114b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Executor f115c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f116d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public i f117e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public CaptureRequest f118f = null;

        public b(int i10, List list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
            this.f116d = i10;
            this.f113a = DesugarCollections.unmodifiableList(new ArrayList(list));
            this.f114b = stateCallback;
            this.f115c = executor;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (Objects.equals(this.f117e, bVar.f117e) && this.f116d == bVar.f116d && this.f113a.size() == bVar.f113a.size()) {
                    for (int i10 = 0; i10 < this.f113a.size(); i10++) {
                        if (!((j) this.f113a.get(i10)).equals(bVar.f113a.get(i10))) {
                            return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        @Override // a2.q.c
        public Executor getExecutor() {
            return this.f115c;
        }

        @Override // a2.q.c
        public i getInputConfiguration() {
            return this.f117e;
        }

        @Override // a2.q.c
        public List<j> getOutputConfigurations() {
            return this.f113a;
        }

        @Override // a2.q.c
        public Object getSessionConfiguration() {
            return null;
        }

        @Override // a2.q.c
        public CaptureRequest getSessionParameters() {
            return this.f118f;
        }

        @Override // a2.q.c
        public int getSessionType() {
            return this.f116d;
        }

        @Override // a2.q.c
        public CameraCaptureSession.StateCallback getStateCallback() {
            return this.f114b;
        }

        public int hashCode() {
            int iHashCode = this.f113a.hashCode() ^ 31;
            int i10 = (iHashCode << 5) - iHashCode;
            i iVar = this.f117e;
            int iHashCode2 = (iVar == null ? 0 : iVar.hashCode()) ^ i10;
            return this.f116d ^ ((iHashCode2 << 5) - iHashCode2);
        }

        @Override // a2.q.c
        public void setInputConfiguration(i iVar) {
            if (this.f116d == 1) {
                throw new UnsupportedOperationException("Method not supported for high speed session types");
            }
            this.f117e = iVar;
        }

        @Override // a2.q.c
        public void setSessionParameters(CaptureRequest captureRequest) {
            this.f118f = captureRequest;
        }
    }

    public interface c {
        Executor getExecutor();

        i getInputConfiguration();

        List<j> getOutputConfigurations();

        Object getSessionConfiguration();

        CaptureRequest getSessionParameters();

        int getSessionType();

        CameraCaptureSession.StateCallback getStateCallback();

        void setInputConfiguration(i iVar);

        void setSessionParameters(CaptureRequest captureRequest);
    }

    public q(int i10, List<j> list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
        if (Build.VERSION.SDK_INT < 28) {
            this.f110a = new b(i10, list, executor, stateCallback);
        } else {
            this.f110a = new a(i10, list, executor, stateCallback);
        }
    }

    public static List a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(j.wrap(j3.a(it.next())));
        }
        return arrayList;
    }

    public static List<OutputConfiguration> transformFromCompat(List<j> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<j> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(j3.a(it.next().unwrap()));
        }
        return arrayList;
    }

    public static q wrap(Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 28) {
            return new q(new a(obj));
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (obj instanceof q) {
            return this.f110a.equals(((q) obj).f110a);
        }
        return false;
    }

    public Executor getExecutor() {
        return this.f110a.getExecutor();
    }

    public i getInputConfiguration() {
        return this.f110a.getInputConfiguration();
    }

    public List<j> getOutputConfigurations() {
        return this.f110a.getOutputConfigurations();
    }

    public CaptureRequest getSessionParameters() {
        return this.f110a.getSessionParameters();
    }

    public int getSessionType() {
        return this.f110a.getSessionType();
    }

    public CameraCaptureSession.StateCallback getStateCallback() {
        return this.f110a.getStateCallback();
    }

    public int hashCode() {
        return this.f110a.hashCode();
    }

    public void setInputConfiguration(i iVar) {
        this.f110a.setInputConfiguration(iVar);
    }

    public void setSessionParameters(CaptureRequest captureRequest) {
        this.f110a.setSessionParameters(captureRequest);
    }

    public Object unwrap() {
        return this.f110a.getSessionConfiguration();
    }

    public static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SessionConfiguration f111a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List f112b;

        public a(Object obj) {
            SessionConfiguration sessionConfiguration = (SessionConfiguration) obj;
            this.f111a = sessionConfiguration;
            this.f112b = DesugarCollections.unmodifiableList(q.a(sessionConfiguration.getOutputConfigurations()));
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return Objects.equals(this.f111a, ((a) obj).f111a);
            }
            return false;
        }

        @Override // a2.q.c
        public Executor getExecutor() {
            return this.f111a.getExecutor();
        }

        @Override // a2.q.c
        public i getInputConfiguration() {
            return i.wrap(this.f111a.getInputConfiguration());
        }

        @Override // a2.q.c
        public List<j> getOutputConfigurations() {
            return this.f112b;
        }

        @Override // a2.q.c
        public Object getSessionConfiguration() {
            return this.f111a;
        }

        @Override // a2.q.c
        public CaptureRequest getSessionParameters() {
            return this.f111a.getSessionParameters();
        }

        @Override // a2.q.c
        public int getSessionType() {
            return this.f111a.getSessionType();
        }

        @Override // a2.q.c
        public CameraCaptureSession.StateCallback getStateCallback() {
            return this.f111a.getStateCallback();
        }

        public int hashCode() {
            return this.f111a.hashCode();
        }

        @Override // a2.q.c
        public void setInputConfiguration(i iVar) {
            this.f111a.setInputConfiguration((InputConfiguration) iVar.unwrap());
        }

        @Override // a2.q.c
        public void setSessionParameters(CaptureRequest captureRequest) {
            this.f111a.setSessionParameters(captureRequest);
        }

        public a(int i10, List list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
            this(new SessionConfiguration(i10, q.transformFromCompat(list), executor, stateCallback));
        }
    }

    public q(c cVar) {
        this.f110a = cVar;
    }
}
