package androidx.camera.core;

import android.os.Handler;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.e0;
import androidx.camera.core.impl.g0;
import j$.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import o2.q;

/* JADX INFO: loaded from: classes.dex */
public final class l0 implements o2.q {
    public static final int CAMERAX_CONFIG_IMPL_TYPE_CAMERA_CAMERA2 = 0;
    public static final int CAMERAX_CONFIG_IMPL_TYPE_PIPE = 1;
    public static final int CAMERAX_CONFIG_IMPL_TYPE_UNKNOWN = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Config.a f3091b = Config.a.create("camerax.core.appConfig.cameraFactoryProvider", g0.a.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Config.a f3092c = Config.a.create("camerax.core.appConfig.deviceSurfaceManagerProvider", e0.a.class);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Config.a f3093d = Config.a.create("camerax.core.appConfig.useCaseConfigFactoryProvider", UseCaseConfigFactory.b.class);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Config.a f3094e = Config.a.create("camerax.core.appConfig.cameraExecutor", Executor.class);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Config.a f3095f = Config.a.create("camerax.core.appConfig.schedulerHandler", Handler.class);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Config.a f3096g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Config.a f3097h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Config.a f3098i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Config.a f3099j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Config.a f3100k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Config.a f3101l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Config.a f3102m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.camera.core.impl.a3 f3103a;

    public static final class a implements q.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.camera.core.impl.v2 f3104a;

        public a() {
            this(androidx.camera.core.impl.v2.create());
        }

        public static a fromConfig(l0 l0Var) {
            return new a(androidx.camera.core.impl.v2.from((Config) l0Var));
        }

        public l0 build() {
            return new l0(androidx.camera.core.impl.a3.from(this.f3104a));
        }

        public androidx.camera.core.impl.u2 getMutableConfig() {
            return this.f3104a;
        }

        public a setAvailableCamerasLimiter(d0 d0Var) {
            getMutableConfig().insertOption(l0.f3097h, d0Var);
            return this;
        }

        public a setCameraExecutor(Executor executor) {
            getMutableConfig().insertOption(l0.f3094e, executor);
            return this;
        }

        public a setCameraFactoryProvider(g0.a aVar) {
            getMutableConfig().insertOption(l0.f3091b, aVar);
            return this;
        }

        public a setCameraOpenRetryMaxTimeoutInMillisWhileResuming(long j10) {
            getMutableConfig().insertOption(l0.f3098i, Long.valueOf(j10));
            return this;
        }

        public a setCameraProviderInitRetryPolicy(t2 t2Var) {
            getMutableConfig().insertOption(l0.f3099j, t2Var);
            return this;
        }

        public a setConfigImplType(int i10) {
            getMutableConfig().insertOption(l0.f3101l, Integer.valueOf(i10));
            return this;
        }

        public a setDeviceSurfaceManagerProvider(e0.a aVar) {
            getMutableConfig().insertOption(l0.f3092c, aVar);
            return this;
        }

        public a setMinimumLoggingLevel(int i10) {
            getMutableConfig().insertOption(l0.f3096g, Integer.valueOf(i10));
            return this;
        }

        public a setQuirkSettings(androidx.camera.core.impl.d3 d3Var) {
            getMutableConfig().insertOption(l0.f3100k, d3Var);
            return this;
        }

        public a setRepeatingStreamForced(boolean z10) {
            getMutableConfig().insertOption(l0.f3102m, Boolean.valueOf(z10));
            return this;
        }

        public a setSchedulerHandler(Handler handler) {
            getMutableConfig().insertOption(l0.f3095f, handler);
            return this;
        }

        @Override // o2.q.a
        public /* bridge */ /* synthetic */ Object setTargetClass(Class cls) {
            return setTargetClass((Class<CameraX>) cls);
        }

        public a setUseCaseConfigFactoryProvider(UseCaseConfigFactory.b bVar) {
            getMutableConfig().insertOption(l0.f3093d, bVar);
            return this;
        }

        public a(androidx.camera.core.impl.v2 v2Var) {
            this.f3104a = v2Var;
            Class cls = (Class) v2Var.retrieveOption(o2.q.OPTION_TARGET_CLASS, null);
            if (cls == null || cls.equals(CameraX.class)) {
                setTargetClass(CameraX.class);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }

        @Override // o2.q.a
        public a setTargetClass(Class<CameraX> cls) {
            getMutableConfig().insertOption(o2.q.OPTION_TARGET_CLASS, cls);
            if (getMutableConfig().retrieveOption(o2.q.OPTION_TARGET_NAME, null) == null) {
                setTargetName(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        @Override // o2.q.a
        public a setTargetName(String str) {
            getMutableConfig().insertOption(o2.q.OPTION_TARGET_NAME, str);
            return this;
        }
    }

    public interface b {
        l0 getCameraXConfig();
    }

    static {
        Class cls = Integer.TYPE;
        f3096g = Config.a.create("camerax.core.appConfig.minimumLoggingLevel", cls);
        f3097h = Config.a.create("camerax.core.appConfig.availableCamerasLimiter", d0.class);
        f3098i = Config.a.create("camerax.core.appConfig.cameraOpenRetryMaxTimeoutInMillisWhileResuming", Long.TYPE);
        f3099j = Config.a.create("camerax.core.appConfig.cameraProviderInitRetryPolicy", t2.class);
        f3100k = Config.a.create("camerax.core.appConfig.quirksSettings", androidx.camera.core.impl.d3.class);
        f3101l = Config.a.create("camerax.core.appConfig.configImplType", cls);
        f3102m = Config.a.create("camerax.core.appConfig.repeatingStreamForced", Boolean.TYPE);
    }

    public l0(androidx.camera.core.impl.a3 a3Var) {
        this.f3103a = a3Var;
    }

    @Override // o2.q, androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    public /* bridge */ /* synthetic */ boolean containsOption(Config.a aVar) {
        return androidx.camera.core.impl.h3.a(this, aVar);
    }

    @Override // o2.q, androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    public /* bridge */ /* synthetic */ void findOptions(String str, Config.b bVar) {
        androidx.camera.core.impl.h3.b(this, str, bVar);
    }

    public d0 getAvailableCamerasLimiter(d0 d0Var) {
        return (d0) this.f3103a.retrieveOption(f3097h, d0Var);
    }

    public Executor getCameraExecutor(Executor executor) {
        return (Executor) this.f3103a.retrieveOption(f3094e, executor);
    }

    public g0.a getCameraFactoryProvider(g0.a aVar) {
        return (g0.a) this.f3103a.retrieveOption(f3091b, aVar);
    }

    public long getCameraOpenRetryMaxTimeoutInMillisWhileResuming() {
        return ((Long) this.f3103a.retrieveOption(f3098i, -1L)).longValue();
    }

    public t2 getCameraProviderInitRetryPolicy() {
        t2 t2Var = (t2) this.f3103a.retrieveOption(f3099j, t2.DEFAULT);
        Objects.requireNonNull(t2Var);
        return t2Var;
    }

    @Override // o2.q, androidx.camera.core.impl.i3, androidx.camera.core.impl.e2
    public Config getConfig() {
        return this.f3103a;
    }

    public int getConfigImplType() {
        return ((Integer) this.f3103a.retrieveOption(f3101l, -1)).intValue();
    }

    public e0.a getDeviceSurfaceManagerProvider(e0.a aVar) {
        return (e0.a) this.f3103a.retrieveOption(f3092c, aVar);
    }

    public int getMinimumLoggingLevel() {
        return ((Integer) this.f3103a.retrieveOption(f3096g, 3)).intValue();
    }

    @Override // o2.q, androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    public /* bridge */ /* synthetic */ Config.OptionPriority getOptionPriority(Config.a aVar) {
        return androidx.camera.core.impl.h3.c(this, aVar);
    }

    @Override // o2.q, androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    public /* bridge */ /* synthetic */ Set getPriorities(Config.a aVar) {
        return androidx.camera.core.impl.h3.d(this, aVar);
    }

    public androidx.camera.core.impl.d3 getQuirkSettings() {
        return (androidx.camera.core.impl.d3) this.f3103a.retrieveOption(f3100k, null);
    }

    public Handler getSchedulerHandler(Handler handler) {
        return (Handler) this.f3103a.retrieveOption(f3095f, handler);
    }

    @Override // o2.q
    public /* bridge */ /* synthetic */ Class getTargetClass() {
        return o2.p.e(this);
    }

    @Override // o2.q
    public /* bridge */ /* synthetic */ String getTargetName() {
        return o2.p.g(this);
    }

    public UseCaseConfigFactory.b getUseCaseConfigFactoryProvider(UseCaseConfigFactory.b bVar) {
        return (UseCaseConfigFactory.b) this.f3103a.retrieveOption(f3093d, bVar);
    }

    public boolean isRepeatingStreamForced() {
        return ((Boolean) this.f3103a.retrieveOption(f3102m, Boolean.TRUE)).booleanValue();
    }

    @Override // o2.q, androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    public /* bridge */ /* synthetic */ Set listOptions() {
        return androidx.camera.core.impl.h3.e(this);
    }

    @Override // o2.q, androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    public /* bridge */ /* synthetic */ Object retrieveOption(Config.a aVar) {
        return androidx.camera.core.impl.h3.f(this, aVar);
    }

    @Override // o2.q, androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    public /* bridge */ /* synthetic */ Object retrieveOptionWithPriority(Config.a aVar, Config.OptionPriority optionPriority) {
        return androidx.camera.core.impl.h3.h(this, aVar, optionPriority);
    }

    @Override // o2.q
    public /* bridge */ /* synthetic */ Class getTargetClass(Class cls) {
        return o2.p.f(this, cls);
    }

    @Override // o2.q
    public /* bridge */ /* synthetic */ String getTargetName(String str) {
        return o2.p.h(this, str);
    }

    @Override // o2.q, androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    public /* bridge */ /* synthetic */ Object retrieveOption(Config.a aVar, Object obj) {
        return androidx.camera.core.impl.h3.g(this, aVar, obj);
    }
}
