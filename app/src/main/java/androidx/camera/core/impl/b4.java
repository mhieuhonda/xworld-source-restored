package androidx.camera.core.impl;

import android.util.Range;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.g1;
import java.util.Set;
import k2.a1;
import o2.q;

/* JADX INFO: loaded from: classes.dex */
public interface b4 extends o2.q, e2 {
    public static final Config.a OPTION_CAPTURE_TYPE;
    public static final Config.a OPTION_HIGH_RESOLUTION_DISABLED;
    public static final Config.a OPTION_IS_STRICT_FRAME_RATE_REQUIRED;
    public static final Config.a OPTION_PREVIEW_STABILIZATION_MODE;
    public static final Config.a OPTION_SESSION_TYPE;
    public static final Config.a OPTION_STREAM_USE_CASE;
    public static final Config.a OPTION_SURFACE_OCCUPANCY_PRIORITY;
    public static final Config.a OPTION_TAKE_PICTURE_MANAGER_PROVIDER;
    public static final Config.a OPTION_TARGET_FRAME_RATE;
    public static final Config.a OPTION_VIDEO_STABILIZATION_MODE;
    public static final Config.a OPTION_ZSL_DISABLED;
    public static final Config.a OPTION_DEFAULT_SESSION_CONFIG = Config.a.create("camerax.core.useCase.defaultSessionConfig", SessionConfig.class);
    public static final Config.a OPTION_DEFAULT_CAPTURE_CONFIG = Config.a.create("camerax.core.useCase.defaultCaptureConfig", g1.class);
    public static final Config.a OPTION_SESSION_CONFIG_UNPACKER = Config.a.create("camerax.core.useCase.sessionConfigUnpacker", SessionConfig.e.class);
    public static final Config.a OPTION_CAPTURE_CONFIG_UNPACKER = Config.a.create("camerax.core.useCase.captureConfigUnpacker", g1.b.class);

    public interface a extends q.a, androidx.camera.core.r0 {
        /* synthetic */ Object build();

        /* synthetic */ u2 getMutableConfig();

        b4 getUseCaseConfig();

        Object setCaptureOptionUnpacker(g1.b bVar);

        Object setCaptureType(UseCaseConfigFactory.CaptureType captureType);

        Object setDefaultCaptureConfig(g1 g1Var);

        Object setDefaultSessionConfig(SessionConfig sessionConfig);

        Object setHighResolutionDisabled(boolean z10);

        Object setSessionOptionUnpacker(SessionConfig.e eVar);

        Object setStreamUseCase(StreamUseCase streamUseCase);

        Object setSurfaceOccupancyPriority(int i10);

        @Override // o2.q.a
        /* synthetic */ Object setTargetClass(Class cls);

        @Override // o2.q.a
        /* synthetic */ Object setTargetName(String str);

        Object setZslDisabled(boolean z10);
    }

    static {
        Class cls = Integer.TYPE;
        OPTION_SURFACE_OCCUPANCY_PRIORITY = Config.a.create("camerax.core.useCase.surfaceOccupancyPriority", cls);
        OPTION_SESSION_TYPE = Config.a.create("camerax.core.useCase.sessionType", cls);
        OPTION_TARGET_FRAME_RATE = Config.a.create("camerax.core.useCase.targetFrameRate", Range.class);
        OPTION_IS_STRICT_FRAME_RATE_REQUIRED = Config.a.create("camerax.core.useCase.isStrictFrameRateRequired", Boolean.class);
        Class cls2 = Boolean.TYPE;
        OPTION_ZSL_DISABLED = Config.a.create("camerax.core.useCase.zslDisabled", cls2);
        OPTION_HIGH_RESOLUTION_DISABLED = Config.a.create("camerax.core.useCase.highResolutionDisabled", cls2);
        OPTION_CAPTURE_TYPE = Config.a.create("camerax.core.useCase.captureType", UseCaseConfigFactory.CaptureType.class);
        OPTION_PREVIEW_STABILIZATION_MODE = Config.a.create("camerax.core.useCase.previewStabilizationMode", cls);
        OPTION_VIDEO_STABILIZATION_MODE = Config.a.create("camerax.core.useCase.videoStabilizationMode", cls);
        OPTION_TAKE_PICTURE_MANAGER_PROVIDER = Config.a.create("camerax.core.useCase.takePictureManagerProvider", a1.b.class);
        OPTION_STREAM_USE_CASE = Config.a.create("camerax.core.useCase.streamUseCase", StreamUseCase.class);
    }

    @Override // o2.q, androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ boolean containsOption(Config.a aVar);

    @Override // o2.q, androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ void findOptions(String str, Config.b bVar);

    g1.b getCaptureOptionUnpacker();

    g1.b getCaptureOptionUnpacker(g1.b bVar);

    UseCaseConfigFactory.CaptureType getCaptureType();

    @Override // o2.q, androidx.camera.core.impl.i3, androidx.camera.core.impl.e2
    /* synthetic */ Config getConfig();

    g1 getDefaultCaptureConfig();

    g1 getDefaultCaptureConfig(g1 g1Var);

    SessionConfig getDefaultSessionConfig();

    SessionConfig getDefaultSessionConfig(SessionConfig sessionConfig);

    /* bridge */ /* synthetic */ androidx.camera.core.p0 getDynamicRange();

    /* bridge */ /* synthetic */ int getInputFormat();

    @Override // o2.q, androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ Config.OptionPriority getOptionPriority(Config.a aVar);

    int getPreviewStabilizationMode();

    @Override // o2.q, androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ Set getPriorities(Config.a aVar);

    /* bridge */ /* synthetic */ int getSecondaryInputFormat();

    SessionConfig.e getSessionOptionUnpacker();

    SessionConfig.e getSessionOptionUnpacker(SessionConfig.e eVar);

    int getSessionType();

    int getSessionType(int i10);

    StreamUseCase getStreamUseCase();

    int getSurfaceOccupancyPriority();

    int getSurfaceOccupancyPriority(int i10);

    a1.b getTakePictureManagerProvider();

    @Override // o2.q
    /* bridge */ /* synthetic */ Class getTargetClass();

    @Override // o2.q
    /* bridge */ /* synthetic */ Class getTargetClass(Class cls);

    Range<Integer> getTargetFrameRate();

    Range<Integer> getTargetFrameRate(Range<Integer> range);

    @Override // o2.q
    /* bridge */ /* synthetic */ String getTargetName();

    @Override // o2.q
    /* bridge */ /* synthetic */ String getTargetName(String str);

    int getVideoStabilizationMode();

    /* bridge */ /* synthetic */ boolean hasDynamicRange();

    boolean hasTargetFrameRate();

    boolean isHighResolutionDisabled(boolean z10);

    boolean isStrictFrameRateRequired();

    boolean isZslDisabled(boolean z10);

    @Override // o2.q, androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ Set listOptions();

    @Override // o2.q, androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ Object retrieveOption(Config.a aVar);

    @Override // o2.q, androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ Object retrieveOption(Config.a aVar, Object obj);

    @Override // o2.q, androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ Object retrieveOptionWithPriority(Config.a aVar, Config.OptionPriority optionPriority);
}
