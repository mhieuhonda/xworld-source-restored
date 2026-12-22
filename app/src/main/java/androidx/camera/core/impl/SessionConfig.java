package androidx.camera.core.impl;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.g1;
import androidx.camera.core.impl.n;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class SessionConfig {
    public static final int DEFAULT_SESSION_TYPE = 0;
    public static final int SESSION_TYPE_HIGH_SPEED = 1;
    public static final int SESSION_TYPE_REGULAR = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final List f2623j = Arrays.asList(1, 5, 3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f2624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f2625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f2626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f2627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f2628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f2629f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g1 f2630g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2631h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public InputConfiguration f2632i;

    public enum SessionError {
        SESSION_ERROR_SURFACE_NEEDS_RESET,
        SESSION_ERROR_UNKNOWN
    }

    public static class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public d f2638f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public InputConfiguration f2639g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public f f2641i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Set f2633a = new LinkedHashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final g1.a f2634b = new g1.a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List f2635c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List f2636d = new ArrayList();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final List f2637e = new ArrayList();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f2640h = 0;
    }

    public static class b extends a {
        public static b createFrom(b4 b4Var, Size size) {
            e sessionOptionUnpacker = b4Var.getSessionOptionUnpacker(null);
            if (sessionOptionUnpacker != null) {
                b bVar = new b();
                sessionOptionUnpacker.unpack(size, b4Var, bVar);
                return bVar;
            }
            throw new IllegalStateException("Implementation is missing option unpacker for " + b4Var.getTargetName(b4Var.toString()));
        }

        public b addAllCameraCaptureCallbacks(Collection<r> collection) {
            for (r rVar : collection) {
                this.f2634b.addCameraCaptureCallback(rVar);
                if (!this.f2637e.contains(rVar)) {
                    this.f2637e.add(rVar);
                }
            }
            return this;
        }

        public b addAllDeviceStateCallbacks(Collection<CameraDevice.StateCallback> collection) {
            Iterator<CameraDevice.StateCallback> it = collection.iterator();
            while (it.hasNext()) {
                addDeviceStateCallback(it.next());
            }
            return this;
        }

        public b addAllRepeatingCameraCaptureCallbacks(Collection<r> collection) {
            this.f2634b.addAllCameraCaptureCallbacks(collection);
            return this;
        }

        public b addAllSessionStateCallbacks(List<CameraCaptureSession.StateCallback> list) {
            Iterator<CameraCaptureSession.StateCallback> it = list.iterator();
            while (it.hasNext()) {
                addSessionStateCallback(it.next());
            }
            return this;
        }

        public b addCameraCaptureCallback(r rVar) {
            this.f2634b.addCameraCaptureCallback(rVar);
            if (!this.f2637e.contains(rVar)) {
                this.f2637e.add(rVar);
            }
            return this;
        }

        public b addDeviceStateCallback(CameraDevice.StateCallback stateCallback) {
            if (this.f2635c.contains(stateCallback)) {
                return this;
            }
            this.f2635c.add(stateCallback);
            return this;
        }

        public b addImplementationOptions(Config config) {
            this.f2634b.addImplementationOptions(config);
            return this;
        }

        public b addNonRepeatingSurface(DeferrableSurface deferrableSurface) {
            return addNonRepeatingSurface(deferrableSurface, androidx.camera.core.p0.SDR);
        }

        public b addOutputConfig(f fVar) {
            this.f2633a.add(fVar);
            this.f2634b.addSurface(fVar.getSurface());
            Iterator<DeferrableSurface> it = fVar.getSharedSurfaces().iterator();
            while (it.hasNext()) {
                this.f2634b.addSurface(it.next());
            }
            return this;
        }

        public b addRepeatingCameraCaptureCallback(r rVar) {
            this.f2634b.addCameraCaptureCallback(rVar);
            return this;
        }

        public b addSessionStateCallback(CameraCaptureSession.StateCallback stateCallback) {
            if (this.f2636d.contains(stateCallback)) {
                return this;
            }
            this.f2636d.add(stateCallback);
            return this;
        }

        public b addSurface(DeferrableSurface deferrableSurface) {
            return addSurface(deferrableSurface, androidx.camera.core.p0.SDR);
        }

        public b addTag(String str, Object obj) {
            this.f2634b.addTag(str, obj);
            return this;
        }

        public SessionConfig build() {
            return new SessionConfig(new ArrayList(this.f2633a), new ArrayList(this.f2635c), new ArrayList(this.f2636d), new ArrayList(this.f2637e), this.f2634b.build(), this.f2638f, this.f2639g, this.f2640h, this.f2641i);
        }

        public b clearSurfaces() {
            this.f2633a.clear();
            this.f2634b.clearSurfaces();
            return this;
        }

        public List<r> getSingleCameraCaptureCallbacks() {
            return DesugarCollections.unmodifiableList(this.f2637e);
        }

        public boolean removeCameraCaptureCallback(r rVar) {
            return this.f2634b.removeCameraCaptureCallback(rVar) || this.f2637e.remove(rVar);
        }

        public b removeSurface(DeferrableSurface deferrableSurface) {
            f fVar;
            Iterator it = this.f2633a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    fVar = null;
                    break;
                }
                fVar = (f) it.next();
                if (fVar.getSurface().equals(deferrableSurface)) {
                    break;
                }
            }
            if (fVar != null) {
                this.f2633a.remove(fVar);
            }
            this.f2634b.removeSurface(deferrableSurface);
            return this;
        }

        public b setErrorListener(d dVar) {
            this.f2638f = dVar;
            return this;
        }

        public b setExpectedFrameRateRange(Range<Integer> range) {
            this.f2634b.setExpectedFrameRateRange(range);
            return this;
        }

        public b setImplementationOptions(Config config) {
            this.f2634b.setImplementationOptions(config);
            return this;
        }

        public b setInputConfiguration(InputConfiguration inputConfiguration) {
            this.f2639g = inputConfiguration;
            return this;
        }

        public b setPostviewSurface(DeferrableSurface deferrableSurface) {
            this.f2641i = f.builder(deferrableSurface).build();
            return this;
        }

        public b setPreviewStabilization(int i10) {
            if (i10 != 0) {
                this.f2634b.setPreviewStabilization(i10);
            }
            return this;
        }

        public b setSessionType(int i10) {
            this.f2640h = i10;
            return this;
        }

        public b setTemplateType(int i10) {
            this.f2634b.setTemplateType(i10);
            return this;
        }

        public b setVideoStabilization(int i10) {
            if (i10 != 0) {
                this.f2634b.setVideoStabilization(i10);
            }
            return this;
        }

        public b addNonRepeatingSurface(DeferrableSurface deferrableSurface, androidx.camera.core.p0 p0Var) {
            this.f2633a.add(f.builder(deferrableSurface).setDynamicRange(p0Var).build());
            return this;
        }

        public b addSurface(DeferrableSurface deferrableSurface, androidx.camera.core.p0 p0Var) {
            return addSurface(deferrableSurface, p0Var, null, -1);
        }

        public b addSurface(DeferrableSurface deferrableSurface, androidx.camera.core.p0 p0Var, String str, int i10) {
            this.f2633a.add(f.builder(deferrableSurface).setPhysicalCameraId(str).setDynamicRange(p0Var).setMirrorMode(i10).build());
            this.f2634b.addSurface(deferrableSurface);
            return this;
        }
    }

    public static final class c implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicBoolean f2642a = new AtomicBoolean(false);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d f2643b;

        public c(d dVar) {
            this.f2643b = dVar;
        }

        public void close() {
            this.f2642a.set(true);
        }

        @Override // androidx.camera.core.impl.SessionConfig.d
        public void onError(SessionConfig sessionConfig, SessionError sessionError) {
            if (this.f2642a.get()) {
                return;
            }
            this.f2643b.onError(sessionConfig, sessionError);
        }
    }

    public interface d {
        void onError(SessionConfig sessionConfig, SessionError sessionError);
    }

    public interface e {
        void unpack(Size size, b4 b4Var, b bVar);
    }

    public static abstract class f {
        public static final int SURFACE_GROUP_ID_NONE = -1;

        public static abstract class a {
            public abstract f build();

            public abstract a setDynamicRange(androidx.camera.core.p0 p0Var);

            public abstract a setMirrorMode(int i10);

            public abstract a setPhysicalCameraId(String str);

            public abstract a setSharedSurfaces(List<DeferrableSurface> list);

            public abstract a setSurface(DeferrableSurface deferrableSurface);

            public abstract a setSurfaceGroupId(int i10);
        }

        public static a builder(DeferrableSurface deferrableSurface) {
            return new n.b().setSurface(deferrableSurface).setSharedSurfaces(Collections.EMPTY_LIST).setPhysicalCameraId(null).setMirrorMode(-1).setSurfaceGroupId(-1).setDynamicRange(androidx.camera.core.p0.SDR);
        }

        public abstract androidx.camera.core.p0 getDynamicRange();

        public abstract int getMirrorMode();

        public abstract String getPhysicalCameraId();

        public abstract List<DeferrableSurface> getSharedSurfaces();

        public abstract DeferrableSurface getSurface();

        public abstract int getSurfaceGroupId();
    }

    public static final class g extends a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final r2.g f2644j = new r2.g();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f2645k = true;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public StringBuilder f2646l = new StringBuilder();

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f2647m = false;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public List f2648n = new ArrayList();

        public static /* synthetic */ void a(g gVar, SessionConfig sessionConfig, SessionError sessionError) {
            Iterator it = gVar.f2648n.iterator();
            while (it.hasNext()) {
                ((d) it.next()).onError(sessionConfig, sessionError);
            }
        }

        public void add(SessionConfig sessionConfig) {
            g1 repeatingCaptureConfig = sessionConfig.getRepeatingCaptureConfig();
            if (repeatingCaptureConfig.getTemplateType() != -1) {
                this.f2647m = true;
                this.f2634b.setTemplateType(SessionConfig.getHigherPriorityTemplateType(repeatingCaptureConfig.getTemplateType(), this.f2634b.getTemplateType()));
            }
            c(repeatingCaptureConfig.getExpectedFrameRateRange());
            d(repeatingCaptureConfig.getPreviewStabilizationMode());
            e(repeatingCaptureConfig.getVideoStabilizationMode());
            this.f2634b.addAllTags(sessionConfig.getRepeatingCaptureConfig().getTagBundle());
            this.f2635c.addAll(sessionConfig.getDeviceStateCallbacks());
            this.f2636d.addAll(sessionConfig.getSessionStateCallbacks());
            this.f2634b.addAllCameraCaptureCallbacks(sessionConfig.getRepeatingCameraCaptureCallbacks());
            this.f2637e.addAll(sessionConfig.getSingleCameraCaptureCallbacks());
            if (sessionConfig.getErrorListener() != null) {
                this.f2648n.add(sessionConfig.getErrorListener());
            }
            if (sessionConfig.getInputConfiguration() != null) {
                this.f2639g = sessionConfig.getInputConfiguration();
            }
            this.f2633a.addAll(sessionConfig.getOutputConfigs());
            this.f2634b.getSurfaces().addAll(repeatingCaptureConfig.getSurfaces());
            if (!b().containsAll(this.f2634b.getSurfaces())) {
                androidx.camera.core.e2.d("ValidatingBuilder", "Invalid configuration due to capture request surfaces are not a subset of surfaces");
                this.f2645k = false;
                this.f2646l.append("Invalid configuration due to capture request surfaces are not a subset of surfaces");
            }
            if (sessionConfig.getSessionType() != this.f2640h && sessionConfig.getSessionType() != 0 && this.f2640h != 0) {
                androidx.camera.core.e2.d("ValidatingBuilder", "Invalid configuration due to that two non-default session types are set");
                this.f2645k = false;
                this.f2646l.append("Invalid configuration due to that two non-default session types are set");
            } else if (sessionConfig.getSessionType() != 0) {
                this.f2640h = sessionConfig.getSessionType();
            }
            if (sessionConfig.f2625b != null) {
                if (this.f2641i == sessionConfig.f2625b || this.f2641i == null) {
                    this.f2641i = sessionConfig.f2625b;
                } else {
                    androidx.camera.core.e2.d("ValidatingBuilder", "Invalid configuration due to that two different postview output configs are set");
                    this.f2645k = false;
                    this.f2646l.append("Invalid configuration due to that two different postview output configs are set");
                }
            }
            this.f2634b.addImplementationOptions(repeatingCaptureConfig.getImplementationOptions());
        }

        public <T> void addImplementationOption(Config.a aVar, T t10) {
            this.f2634b.addImplementationOption(aVar, t10);
        }

        public final List b() {
            ArrayList arrayList = new ArrayList();
            for (f fVar : this.f2633a) {
                arrayList.add(fVar.getSurface());
                Iterator<DeferrableSurface> it = fVar.getSharedSurfaces().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
            }
            return arrayList;
        }

        public SessionConfig build() {
            if (!this.f2645k) {
                throw new IllegalArgumentException("Unsupported session configuration combination");
            }
            ArrayList arrayList = new ArrayList(this.f2633a);
            this.f2644j.sort(arrayList);
            if (this.f2640h == 1) {
                new o2.e().modifyFpsForPreviewOnlyRepeating(arrayList, this.f2634b);
            }
            return new SessionConfig(arrayList, new ArrayList(this.f2635c), new ArrayList(this.f2636d), new ArrayList(this.f2637e), this.f2634b.build(), !this.f2648n.isEmpty() ? new d() { // from class: androidx.camera.core.impl.l3
                @Override // androidx.camera.core.impl.SessionConfig.d
                public final void onError(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
                    SessionConfig.g.a(this.f2774a, sessionConfig, sessionError);
                }
            } : null, this.f2639g, this.f2640h, this.f2641i);
        }

        public final void c(Range range) {
            Range<Integer> range2 = o3.FRAME_RATE_RANGE_UNSPECIFIED;
            if (range.equals(range2)) {
                return;
            }
            if (this.f2634b.getExpectedFrameRateRange().equals(range2)) {
                this.f2634b.setExpectedFrameRateRange(range);
                return;
            }
            if (this.f2634b.getExpectedFrameRateRange().equals(range)) {
                return;
            }
            this.f2645k = false;
            String str = "Different ExpectedFrameRateRange values; current = " + this.f2634b.getExpectedFrameRateRange() + ", new = " + range;
            androidx.camera.core.e2.e("ValidatingBuilder", str);
            this.f2646l.append(str);
        }

        public void clearSurfaces() {
            this.f2633a.clear();
            this.f2634b.clearSurfaces();
        }

        public final void d(int i10) {
            if (i10 != 0) {
                this.f2634b.setPreviewStabilization(i10);
            }
        }

        public final void e(int i10) {
            if (i10 != 0) {
                this.f2634b.setVideoStabilization(i10);
            }
        }

        public String getInvalidReason() {
            return !this.f2647m ? "Template is not set" : this.f2646l.toString();
        }

        public boolean isValid() {
            return this.f2647m && this.f2645k;
        }
    }

    public SessionConfig(List list, List list2, List list3, List list4, g1 g1Var, d dVar, InputConfiguration inputConfiguration, int i10, f fVar) {
        this.f2624a = list;
        this.f2626c = DesugarCollections.unmodifiableList(list2);
        this.f2627d = DesugarCollections.unmodifiableList(list3);
        this.f2628e = DesugarCollections.unmodifiableList(list4);
        this.f2629f = dVar;
        this.f2630g = g1Var;
        this.f2632i = inputConfiguration;
        this.f2631h = i10;
        this.f2625b = fVar;
    }

    public static SessionConfig defaultEmptySessionConfig() {
        return new SessionConfig(new ArrayList(), new ArrayList(0), new ArrayList(0), new ArrayList(0), new g1.a().build(), null, null, 0, null);
    }

    public static int getHigherPriorityTemplateType(int i10, int i11) {
        List list = f2623j;
        return list.indexOf(Integer.valueOf(i10)) >= list.indexOf(Integer.valueOf(i11)) ? i10 : i11;
    }

    public List<CameraDevice.StateCallback> getDeviceStateCallbacks() {
        return this.f2626c;
    }

    public d getErrorListener() {
        return this.f2629f;
    }

    public Range<Integer> getExpectedFrameRateRange() {
        return this.f2630g.getExpectedFrameRateRange();
    }

    public Config getImplementationOptions() {
        return this.f2630g.getImplementationOptions();
    }

    public InputConfiguration getInputConfiguration() {
        return this.f2632i;
    }

    public List<f> getOutputConfigs() {
        return this.f2624a;
    }

    public f getPostviewOutputConfig() {
        return this.f2625b;
    }

    public List<r> getRepeatingCameraCaptureCallbacks() {
        return this.f2630g.getCameraCaptureCallbacks();
    }

    public g1 getRepeatingCaptureConfig() {
        return this.f2630g;
    }

    public List<CameraCaptureSession.StateCallback> getSessionStateCallbacks() {
        return this.f2627d;
    }

    public int getSessionType() {
        return this.f2631h;
    }

    public List<r> getSingleCameraCaptureCallbacks() {
        return this.f2628e;
    }

    public List<DeferrableSurface> getSurfaces() {
        ArrayList arrayList = new ArrayList();
        for (f fVar : this.f2624a) {
            arrayList.add(fVar.getSurface());
            Iterator<DeferrableSurface> it = fVar.getSharedSurfaces().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public int getTemplateType() {
        return this.f2630g.getTemplateType();
    }
}
