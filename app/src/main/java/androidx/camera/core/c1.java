package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Pair;
import android.util.Size;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.StreamUseCase;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.b4;
import androidx.camera.core.impl.e2;
import androidx.camera.core.impl.g1;
import androidx.camera.core.impl.g2;
import androidx.camera.core.internal.compat.quirk.OnePixelShiftQuirk;
import j$.util.Objects;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;
import o2.s;
import u2.c;

/* JADX INFO: loaded from: classes.dex */
public final class c1 extends UseCase {
    public static final int COORDINATE_SYSTEM_ORIGINAL = 0;
    public static final int COORDINATE_SYSTEM_SENSOR = 2;
    public static final int COORDINATE_SYSTEM_VIEW_REFERENCED = 1;
    public static final int OUTPUT_IMAGE_FORMAT_NV21 = 3;
    public static final int OUTPUT_IMAGE_FORMAT_RGBA_8888 = 2;
    public static final int OUTPUT_IMAGE_FORMAT_YUV_420_888 = 1;
    public static final int STRATEGY_BLOCK_PRODUCER = 1;
    public static final int STRATEGY_KEEP_ONLY_LATEST = 0;
    public SessionConfig.c A;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Object f2484s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public f1 f2485t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Executor f2486u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public a f2487v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Rect f2488w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Matrix f2489x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public SessionConfig.b f2490y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public DeferrableSurface f2491z;
    public static final d DEFAULT_CONFIG = new d();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final Boolean f2483B = null;

    public interface a {
        void analyze(z1 z1Var);

        Size getDefaultTargetResolution();

        int getTargetCoordinateSystem();

        void updateTransform(Matrix matrix);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public static final class c implements g2.a, s.a, b4.a, e2.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.camera.core.impl.v2 f2492a;

        public c() {
            this(androidx.camera.core.impl.v2.create());
        }

        public static c a(Config config) {
            return new c(androidx.camera.core.impl.v2.from(config));
        }

        public static c fromConfig(androidx.camera.core.impl.b2 b2Var) {
            return new c(androidx.camera.core.impl.v2.from((Config) b2Var));
        }

        @Override // androidx.camera.core.impl.b4.a, androidx.camera.core.r0
        public androidx.camera.core.impl.u2 getMutableConfig() {
            return this.f2492a;
        }

        public c setBackpressureStrategy(int i10) {
            getMutableConfig().insertOption(androidx.camera.core.impl.b2.OPTION_BACKPRESSURE_STRATEGY, Integer.valueOf(i10));
            return this;
        }

        @Override // androidx.camera.core.impl.g2.a
        public /* bridge */ /* synthetic */ Object setCustomOrderedResolutions(List list) {
            return setCustomOrderedResolutions((List<Size>) list);
        }

        public c setImageQueueDepth(int i10) {
            getMutableConfig().insertOption(androidx.camera.core.impl.b2.OPTION_IMAGE_QUEUE_DEPTH, Integer.valueOf(i10));
            return this;
        }

        public c setImageReaderProxyProvider(a2 a2Var) {
            getMutableConfig().insertOption(androidx.camera.core.impl.b2.OPTION_IMAGE_READER_PROXY_PROVIDER, a2Var);
            return this;
        }

        public c setOnePixelShiftEnabled(boolean z10) {
            getMutableConfig().insertOption(androidx.camera.core.impl.b2.OPTION_ONE_PIXEL_SHIFT_ENABLED, Boolean.valueOf(z10));
            return this;
        }

        public c setOutputImageFormat(int i10) {
            getMutableConfig().insertOption(androidx.camera.core.impl.b2.OPTION_OUTPUT_IMAGE_FORMAT, Integer.valueOf(i10));
            return this;
        }

        public c setOutputImageRotationEnabled(boolean z10) {
            getMutableConfig().insertOption(androidx.camera.core.impl.b2.OPTION_OUTPUT_IMAGE_ROTATION_ENABLED, Boolean.valueOf(z10));
            return this;
        }

        @Override // androidx.camera.core.impl.g2.a
        public /* bridge */ /* synthetic */ Object setSupportedResolutions(List list) {
            return setSupportedResolutions((List<Pair<Integer, Size[]>>) list);
        }

        @Override // androidx.camera.core.impl.b4.a, o2.q.a
        public /* bridge */ /* synthetic */ Object setTargetClass(Class cls) {
            return setTargetClass((Class<c1>) cls);
        }

        public c(androidx.camera.core.impl.v2 v2Var) {
            this.f2492a = v2Var;
            Class cls = (Class) v2Var.retrieveOption(o2.q.OPTION_TARGET_CLASS, null);
            if (cls == null || cls.equals(c1.class)) {
                setCaptureType(UseCaseConfigFactory.CaptureType.IMAGE_ANALYSIS);
                setTargetClass(c1.class);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }

        @Override // androidx.camera.core.impl.b4.a, androidx.camera.core.r0
        public c1 build() {
            androidx.camera.core.impl.b2 useCaseConfig = getUseCaseConfig();
            androidx.camera.core.impl.f2.A(useCaseConfig);
            return new c1(useCaseConfig);
        }

        @Override // androidx.camera.core.impl.b4.a
        public androidx.camera.core.impl.b2 getUseCaseConfig() {
            return new androidx.camera.core.impl.b2(androidx.camera.core.impl.a3.from(this.f2492a));
        }

        @Override // o2.s.a
        public c setBackgroundExecutor(Executor executor) {
            getMutableConfig().insertOption(o2.s.OPTION_BACKGROUND_EXECUTOR, executor);
            return this;
        }

        @Override // androidx.camera.core.impl.b4.a
        public c setCaptureOptionUnpacker(g1.b bVar) {
            getMutableConfig().insertOption(b4.OPTION_CAPTURE_CONFIG_UNPACKER, bVar);
            return this;
        }

        @Override // androidx.camera.core.impl.b4.a
        public c setCaptureType(UseCaseConfigFactory.CaptureType captureType) {
            getMutableConfig().insertOption(b4.OPTION_CAPTURE_TYPE, captureType);
            return this;
        }

        @Override // androidx.camera.core.impl.g2.a
        public c setCustomOrderedResolutions(List<Size> list) {
            getMutableConfig().insertOption(androidx.camera.core.impl.g2.OPTION_CUSTOM_ORDERED_RESOLUTIONS, list);
            return this;
        }

        @Override // androidx.camera.core.impl.b4.a
        public c setDefaultCaptureConfig(androidx.camera.core.impl.g1 g1Var) {
            getMutableConfig().insertOption(b4.OPTION_DEFAULT_CAPTURE_CONFIG, g1Var);
            return this;
        }

        @Override // androidx.camera.core.impl.g2.a
        public c setDefaultResolution(Size size) {
            getMutableConfig().insertOption(androidx.camera.core.impl.g2.OPTION_DEFAULT_RESOLUTION, size);
            return this;
        }

        @Override // androidx.camera.core.impl.b4.a
        public c setDefaultSessionConfig(SessionConfig sessionConfig) {
            getMutableConfig().insertOption(b4.OPTION_DEFAULT_SESSION_CONFIG, sessionConfig);
            return this;
        }

        @Override // androidx.camera.core.impl.e2.a
        public c setDynamicRange(p0 p0Var) {
            if (!Objects.equals(p0.SDR, p0Var)) {
                throw new UnsupportedOperationException("ImageAnalysis currently only supports SDR");
            }
            getMutableConfig().insertOption(androidx.camera.core.impl.e2.OPTION_INPUT_DYNAMIC_RANGE, p0Var);
            return this;
        }

        @Override // androidx.camera.core.impl.b4.a
        public c setHighResolutionDisabled(boolean z10) {
            getMutableConfig().insertOption(b4.OPTION_HIGH_RESOLUTION_DISABLED, Boolean.valueOf(z10));
            return this;
        }

        @Override // androidx.camera.core.impl.g2.a
        public c setMaxResolution(Size size) {
            getMutableConfig().insertOption(androidx.camera.core.impl.g2.OPTION_MAX_RESOLUTION, size);
            return this;
        }

        @Override // androidx.camera.core.impl.g2.a
        public c setMirrorMode(int i10) {
            throw new UnsupportedOperationException("setMirrorMode is not supported.");
        }

        @Override // androidx.camera.core.impl.g2.a
        public c setResolutionSelector(u2.c cVar) {
            getMutableConfig().insertOption(androidx.camera.core.impl.g2.OPTION_RESOLUTION_SELECTOR, cVar);
            return this;
        }

        @Override // androidx.camera.core.impl.b4.a
        public c setSessionOptionUnpacker(SessionConfig.e eVar) {
            getMutableConfig().insertOption(b4.OPTION_SESSION_CONFIG_UNPACKER, eVar);
            return this;
        }

        @Override // androidx.camera.core.impl.b4.a
        public c setStreamUseCase(StreamUseCase streamUseCase) {
            getMutableConfig().insertOption(b4.OPTION_STREAM_USE_CASE, streamUseCase);
            return this;
        }

        @Override // androidx.camera.core.impl.g2.a
        public c setSupportedResolutions(List<Pair<Integer, Size[]>> list) {
            getMutableConfig().insertOption(androidx.camera.core.impl.g2.OPTION_SUPPORTED_RESOLUTIONS, list);
            return this;
        }

        @Override // androidx.camera.core.impl.b4.a
        public c setSurfaceOccupancyPriority(int i10) {
            getMutableConfig().insertOption(b4.OPTION_SURFACE_OCCUPANCY_PRIORITY, Integer.valueOf(i10));
            return this;
        }

        @Override // androidx.camera.core.impl.g2.a
        @Deprecated
        public c setTargetAspectRatio(int i10) {
            if (i10 == -1) {
                i10 = 0;
            }
            getMutableConfig().insertOption(androidx.camera.core.impl.g2.OPTION_TARGET_ASPECT_RATIO, Integer.valueOf(i10));
            return this;
        }

        @Override // androidx.camera.core.impl.b4.a, o2.q.a
        public c setTargetClass(Class<c1> cls) {
            getMutableConfig().insertOption(o2.q.OPTION_TARGET_CLASS, cls);
            if (getMutableConfig().retrieveOption(o2.q.OPTION_TARGET_NAME, null) == null) {
                setTargetName(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        @Override // androidx.camera.core.impl.b4.a, o2.q.a
        public c setTargetName(String str) {
            getMutableConfig().insertOption(o2.q.OPTION_TARGET_NAME, str);
            return this;
        }

        @Override // androidx.camera.core.impl.g2.a
        @Deprecated
        public c setTargetResolution(Size size) {
            getMutableConfig().insertOption(androidx.camera.core.impl.g2.OPTION_TARGET_RESOLUTION, size);
            return this;
        }

        @Override // androidx.camera.core.impl.g2.a
        public c setTargetRotation(int i10) {
            getMutableConfig().insertOption(androidx.camera.core.impl.g2.OPTION_TARGET_ROTATION, Integer.valueOf(i10));
            return this;
        }

        @Override // androidx.camera.core.impl.b4.a
        public c setZslDisabled(boolean z10) {
            getMutableConfig().insertOption(b4.OPTION_ZSL_DISABLED, Boolean.valueOf(z10));
            return this;
        }
    }

    public static final class d implements androidx.camera.core.impl.j1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Size f2493a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final p0 f2494b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final u2.c f2495c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final androidx.camera.core.impl.b2 f2496d;

        static {
            Size size = new Size(640, 480);
            f2493a = size;
            p0 p0Var = p0.SDR;
            f2494b = p0Var;
            u2.c cVarBuild = new c.a().setAspectRatioStrategy(u2.a.RATIO_4_3_FALLBACK_AUTO_STRATEGY).setResolutionStrategy(new u2.d(s2.c.RESOLUTION_VGA, 1)).build();
            f2495c = cVarBuild;
            f2496d = new c().setDefaultResolution(size).setSurfaceOccupancyPriority(1).setTargetAspectRatio(0).setResolutionSelector(cVarBuild).setDynamicRange(p0Var).getUseCaseConfig();
        }

        @Override // androidx.camera.core.impl.j1
        public androidx.camera.core.impl.b2 getConfig() {
            return f2496d;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    public c1(androidx.camera.core.impl.b2 b2Var) {
        super(b2Var);
        this.f2484s = new Object();
    }

    public static /* synthetic */ void d(w2 w2Var, w2 w2Var2) {
        w2Var.safeClose();
        if (w2Var2 != null) {
            w2Var2.safeClose();
        }
    }

    public static /* synthetic */ void e(c1 c1Var, f1 f1Var, SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
        if (c1Var.getCamera() == null) {
            return;
        }
        c1Var.h();
        f1Var.e();
        SessionConfig.b bVarI = c1Var.i(c1Var.getCameraId(), (androidx.camera.core.impl.b2) c1Var.getCurrentConfig(), (androidx.camera.core.impl.o3) androidx.core.util.i.checkNotNull(c1Var.getAttachedStreamSpec()));
        c1Var.f2490y = bVarI;
        c1Var.updateSessionConfig(w0.a(new Object[]{bVarI.build()}));
        c1Var.notifyReset();
    }

    public static /* synthetic */ List g(Size size, List list, int i10) {
        ArrayList arrayList = new ArrayList(list);
        if (arrayList.contains(size)) {
            arrayList.remove(size);
            arrayList.add(0, size);
        }
        return arrayList;
    }

    public void clearAnalyzer() {
        synchronized (this.f2484s) {
            try {
                f1 f1Var = this.f2485t;
                if (f1Var != null) {
                    f1Var.n(null, null);
                }
                if (this.f2487v != null) {
                    notifyInactive();
                }
                this.f2486u = null;
                this.f2487v = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public Executor getBackgroundExecutor() {
        return ((androidx.camera.core.impl.b2) getCurrentConfig()).getBackgroundExecutor(null);
    }

    public int getBackpressureStrategy() {
        return ((androidx.camera.core.impl.b2) getCurrentConfig()).getBackpressureStrategy(0);
    }

    @Override // androidx.camera.core.UseCase
    public b4 getDefaultConfig(boolean z10, UseCaseConfigFactory useCaseConfigFactory) {
        d dVar = DEFAULT_CONFIG;
        Config config = useCaseConfigFactory.getConfig(dVar.getConfig().getCaptureType(), 1);
        if (z10) {
            config = androidx.camera.core.impl.i1.b(config, dVar.getConfig());
        }
        if (config == null) {
            return null;
        }
        return getUseCaseConfigBuilder(config).getUseCaseConfig();
    }

    public int getImageQueueDepth() {
        return ((androidx.camera.core.impl.b2) getCurrentConfig()).getImageQueueDepth(6);
    }

    public Boolean getOnePixelShiftEnabled() {
        return ((androidx.camera.core.impl.b2) getCurrentConfig()).getOnePixelShiftEnabled(f2483B);
    }

    public int getOutputImageFormat() {
        return ((androidx.camera.core.impl.b2) getCurrentConfig()).getOutputImageFormat(1);
    }

    public q2 getResolutionInfo() {
        return getResolutionInfoInternal();
    }

    public u2.c getResolutionSelector() {
        return ((androidx.camera.core.impl.g2) getCurrentConfig()).getResolutionSelector(null);
    }

    public int getTargetRotation() {
        return getTargetRotationInternal();
    }

    @Override // androidx.camera.core.UseCase
    public b4.a getUseCaseConfigBuilder(Config config) {
        return c.a(config);
    }

    public void h() {
        androidx.camera.core.impl.utils.z.checkMainThread();
        SessionConfig.c cVar = this.A;
        if (cVar != null) {
            cVar.close();
            this.A = null;
        }
        DeferrableSurface deferrableSurface = this.f2491z;
        if (deferrableSurface != null) {
            deferrableSurface.close();
            this.f2491z = null;
        }
    }

    public SessionConfig.b i(String str, androidx.camera.core.impl.b2 b2Var, androidx.camera.core.impl.o3 o3Var) {
        final f1 f1Var;
        androidx.camera.core.impl.utils.z.checkMainThread();
        Size resolution = o3Var.getResolution();
        Executor executor = (Executor) androidx.core.util.i.checkNotNull(b2Var.getBackgroundExecutor(androidx.camera.core.impl.utils.executor.c.highPriorityExecutor()));
        boolean z10 = true;
        int imageQueueDepth = getBackpressureStrategy() == 1 ? getImageQueueDepth() : 4;
        b2Var.getImageReaderProxyProvider();
        final w2 w2Var = new w2(b2.createIsolatedReader(resolution.getWidth(), resolution.getHeight(), getImageFormat(), imageQueueDepth));
        synchronized (this.f2484s) {
            k();
            f1Var = this.f2485t;
        }
        boolean zJ = getCamera() != null ? j(getCamera()) : false;
        int height = zJ ? resolution.getHeight() : resolution.getWidth();
        int width = zJ ? resolution.getWidth() : resolution.getHeight();
        int i10 = getOutputImageFormat() == 2 ? 1 : 35;
        boolean z11 = getImageFormat() == 35 && getOutputImageFormat() == 2;
        boolean z12 = getImageFormat() == 35 && getOutputImageFormat() == 3;
        if (getImageFormat() != 35 || ((getCamera() == null || getRelativeRotation(getCamera()) == 0) && !Boolean.TRUE.equals(getOnePixelShiftEnabled()))) {
            z10 = false;
        }
        final w2 w2Var2 = (z11 || (z10 && !z12)) ? new w2(b2.createIsolatedReader(height, width, i10, w2Var.getMaxImages())) : null;
        if (w2Var2 != null) {
            f1Var.r(w2Var2);
        }
        l();
        w2Var.setOnImageAvailableListener(f1Var, executor);
        SessionConfig.b bVarCreateFrom = SessionConfig.b.createFrom(b2Var, o3Var.getResolution());
        if (o3Var.getImplementationOptions() != null) {
            bVarCreateFrom.addImplementationOptions(o3Var.getImplementationOptions());
        }
        DeferrableSurface deferrableSurface = this.f2491z;
        if (deferrableSurface != null) {
            deferrableSurface.close();
        }
        androidx.camera.core.impl.i2 i2Var = new androidx.camera.core.impl.i2(w2Var.getSurface(), resolution, getImageFormat());
        this.f2491z = i2Var;
        i2Var.getTerminationFuture().addListener(new Runnable() { // from class: androidx.camera.core.z0
            @Override // java.lang.Runnable
            public final void run() {
                c1.d(w2Var, w2Var2);
            }
        }, androidx.camera.core.impl.utils.executor.c.mainThreadExecutor());
        bVarCreateFrom.setSessionType(o3Var.getSessionType());
        applyExpectedFrameRateRange(bVarCreateFrom, o3Var);
        bVarCreateFrom.addSurface(this.f2491z, o3Var.getDynamicRange(), null, -1);
        SessionConfig.c cVar = this.A;
        if (cVar != null) {
            cVar.close();
        }
        SessionConfig.c cVar2 = new SessionConfig.c(new SessionConfig.d() { // from class: androidx.camera.core.a1
            @Override // androidx.camera.core.impl.SessionConfig.d
            public final void onError(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
                c1.e(this.f2474a, f1Var, sessionConfig, sessionError);
            }
        });
        this.A = cVar2;
        bVarCreateFrom.setErrorListener(cVar2);
        return bVarCreateFrom;
    }

    public boolean isOutputImageRotationEnabled() {
        return ((androidx.camera.core.impl.b2) getCurrentConfig()).isOutputImageRotationEnabled(Boolean.FALSE).booleanValue();
    }

    public final boolean j(CameraInternal cameraInternal) {
        return isOutputImageRotationEnabled() && getRelativeRotation(cameraInternal) % 180 != 0;
    }

    public final void k() {
        a aVar;
        synchronized (this.f2484s) {
            try {
                androidx.camera.core.impl.b2 b2Var = (androidx.camera.core.impl.b2) getCurrentConfig();
                if (b2Var.getBackpressureStrategy(0) == 1) {
                    this.f2485t = new g1();
                } else {
                    this.f2485t = new h1(b2Var.getBackgroundExecutor(androidx.camera.core.impl.utils.executor.c.highPriorityExecutor()));
                }
                this.f2485t.p(getOutputImageFormat());
                this.f2485t.q(isOutputImageRotationEnabled());
                CameraInternal camera = getCamera();
                Boolean onePixelShiftEnabled = getOnePixelShiftEnabled();
                boolean zContains = camera != null ? camera.getCameraInfoInternal().getCameraQuirks().contains(OnePixelShiftQuirk.class) : false;
                f1 f1Var = this.f2485t;
                if (onePixelShiftEnabled != null) {
                    zContains = onePixelShiftEnabled.booleanValue();
                }
                f1Var.o(zContains);
                if (camera != null) {
                    this.f2485t.s(getRelativeRotation(camera));
                }
                Rect rect = this.f2488w;
                if (rect != null) {
                    this.f2485t.u(rect);
                }
                Matrix matrix = this.f2489x;
                if (matrix != null) {
                    this.f2485t.t(matrix);
                }
                Executor executor = this.f2486u;
                if (executor != null && (aVar = this.f2487v) != null) {
                    this.f2485t.n(executor, aVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void l() {
        synchronized (this.f2484s) {
            try {
                CameraInternal camera = getCamera();
                if (camera != null) {
                    this.f2485t.s(getRelativeRotation(camera));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.UseCase
    public b4 onMergeConfig(androidx.camera.core.impl.j0 j0Var, b4.a aVar) {
        final Size defaultTargetResolution;
        synchronized (this.f2484s) {
            try {
                a aVar2 = this.f2487v;
                defaultTargetResolution = aVar2 != null ? aVar2.getDefaultTargetResolution() : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (defaultTargetResolution == null) {
            return aVar.getUseCaseConfig();
        }
        if (j0Var.getSensorRotationDegrees(((Integer) aVar.getMutableConfig().retrieveOption(androidx.camera.core.impl.g2.OPTION_TARGET_ROTATION, 0)).intValue()) % 180 == 90) {
            defaultTargetResolution = new Size(defaultTargetResolution.getHeight(), defaultTargetResolution.getWidth());
        }
        b4 useCaseConfig = aVar.getUseCaseConfig();
        Config.a aVar3 = androidx.camera.core.impl.g2.OPTION_TARGET_RESOLUTION;
        if (!useCaseConfig.containsOption(aVar3)) {
            aVar.getMutableConfig().insertOption(aVar3, defaultTargetResolution);
        }
        b4 useCaseConfig2 = aVar.getUseCaseConfig();
        Config.a aVar4 = androidx.camera.core.impl.g2.OPTION_RESOLUTION_SELECTOR;
        if (useCaseConfig2.containsOption(aVar4)) {
            u2.c cVar = (u2.c) getAppConfig().retrieveOption(aVar4, null);
            c.a aVar5 = cVar == null ? new c.a() : c.a.fromResolutionSelector(cVar);
            if (cVar == null || cVar.getResolutionStrategy() == null) {
                aVar5.setResolutionStrategy(new u2.d(defaultTargetResolution, 1));
            }
            if (cVar == null) {
                aVar5.setResolutionFilter(new u2.b() { // from class: androidx.camera.core.y0
                    @Override // u2.b
                    public final List filter(List list, int i10) {
                        return c1.g(defaultTargetResolution, list, i10);
                    }
                });
            }
            aVar.getMutableConfig().insertOption(aVar4, aVar5.build());
        }
        return aVar.getUseCaseConfig();
    }

    @Override // androidx.camera.core.UseCase
    public androidx.camera.core.impl.o3 onSuggestedStreamSpecImplementationOptionsUpdated(Config config) {
        this.f2490y.addImplementationOptions(config);
        updateSessionConfig(w0.a(new Object[]{this.f2490y.build()}));
        return getAttachedStreamSpec().toBuilder().setImplementationOptions(config).build();
    }

    @Override // androidx.camera.core.UseCase
    public androidx.camera.core.impl.o3 onSuggestedStreamSpecUpdated(androidx.camera.core.impl.o3 o3Var, androidx.camera.core.impl.o3 o3Var2) {
        e2.d("ImageAnalysis", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + o3Var + ", secondaryStreamSpec " + o3Var2);
        SessionConfig.b bVarI = i(getCameraId(), (androidx.camera.core.impl.b2) getCurrentConfig(), o3Var);
        this.f2490y = bVarI;
        updateSessionConfig(w0.a(new Object[]{bVarI.build()}));
        return o3Var;
    }

    @Override // androidx.camera.core.UseCase
    public void onUnbind() {
        h();
        synchronized (this.f2484s) {
            this.f2485t.h();
            this.f2485t = null;
        }
    }

    public void setAnalyzer(Executor executor, final a aVar) {
        synchronized (this.f2484s) {
            try {
                f1 f1Var = this.f2485t;
                if (f1Var != null) {
                    f1Var.n(executor, new a() { // from class: androidx.camera.core.x0
                        @Override // androidx.camera.core.c1.a
                        public final void analyze(z1 z1Var) {
                            aVar.analyze(z1Var);
                        }

                        @Override // androidx.camera.core.c1.a
                        public /* synthetic */ Size getDefaultTargetResolution() {
                            return b1.a(this);
                        }

                        @Override // androidx.camera.core.c1.a
                        public /* synthetic */ int getTargetCoordinateSystem() {
                            return b1.b(this);
                        }

                        @Override // androidx.camera.core.c1.a
                        public /* synthetic */ void updateTransform(Matrix matrix) {
                            b1.c(this, matrix);
                        }
                    });
                }
                if (this.f2487v == null) {
                    notifyActive();
                }
                this.f2486u = executor;
                this.f2487v = aVar;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.UseCase
    public void setSensorToBufferTransformMatrix(Matrix matrix) {
        super.setSensorToBufferTransformMatrix(matrix);
        synchronized (this.f2484s) {
            try {
                f1 f1Var = this.f2485t;
                if (f1Var != null) {
                    f1Var.t(matrix);
                }
                this.f2489x = matrix;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void setTargetRotation(int i10) {
        if (setTargetRotationInternal(i10)) {
            l();
        }
    }

    @Override // androidx.camera.core.UseCase
    public void setViewPortCropRect(Rect rect) {
        super.setViewPortCropRect(rect);
        synchronized (this.f2484s) {
            try {
                f1 f1Var = this.f2485t;
                if (f1Var != null) {
                    f1Var.u(rect);
                }
                this.f2488w = rect;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public String toString() {
        return "ImageAnalysis:" + getName();
    }
}
