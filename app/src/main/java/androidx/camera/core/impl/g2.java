package androidx.camera.core.impl;

import android.util.Pair;
import android.util.Size;
import androidx.camera.core.impl.Config;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface g2 extends i3 {
    public static final int INVALID_ROTATION = -1;
    public static final Config.a OPTION_APP_TARGET_ROTATION;
    public static final Config.a OPTION_CUSTOM_ORDERED_RESOLUTIONS;
    public static final Config.a OPTION_DEFAULT_RESOLUTION;
    public static final Config.a OPTION_MAX_RESOLUTION;
    public static final Config.a OPTION_MIRROR_MODE;
    public static final Config.a OPTION_RESOLUTION_SELECTOR;
    public static final Config.a OPTION_SUPPORTED_RESOLUTIONS;
    public static final Config.a OPTION_TARGET_ASPECT_RATIO = Config.a.create("camerax.core.imageOutput.targetAspectRatio", androidx.camera.core.e.class);
    public static final Config.a OPTION_TARGET_RESOLUTION;
    public static final Config.a OPTION_TARGET_ROTATION;
    public static final int ROTATION_NOT_SPECIFIED = -1;

    public interface a {
        Object setCustomOrderedResolutions(List<Size> list);

        Object setDefaultResolution(Size size);

        Object setMaxResolution(Size size);

        Object setMirrorMode(int i10);

        Object setResolutionSelector(u2.c cVar);

        Object setSupportedResolutions(List<Pair<Integer, Size[]>> list);

        Object setTargetAspectRatio(int i10);

        Object setTargetResolution(Size size);

        Object setTargetRotation(int i10);
    }

    static {
        Class cls = Integer.TYPE;
        OPTION_TARGET_ROTATION = Config.a.create("camerax.core.imageOutput.targetRotation", cls);
        OPTION_APP_TARGET_ROTATION = Config.a.create("camerax.core.imageOutput.appTargetRotation", cls);
        OPTION_MIRROR_MODE = Config.a.create("camerax.core.imageOutput.mirrorMode", cls);
        OPTION_TARGET_RESOLUTION = Config.a.create("camerax.core.imageOutput.targetResolution", Size.class);
        OPTION_DEFAULT_RESOLUTION = Config.a.create("camerax.core.imageOutput.defaultResolution", Size.class);
        OPTION_MAX_RESOLUTION = Config.a.create("camerax.core.imageOutput.maxResolution", Size.class);
        OPTION_SUPPORTED_RESOLUTIONS = Config.a.create("camerax.core.imageOutput.supportedResolutions", List.class);
        OPTION_RESOLUTION_SELECTOR = Config.a.create("camerax.core.imageOutput.resolutionSelector", u2.c.class);
        OPTION_CUSTOM_ORDERED_RESOLUTIONS = Config.a.create("camerax.core.imageOutput.customOrderedResolutions", List.class);
    }

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ boolean containsOption(Config.a aVar);

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ void findOptions(String str, Config.b bVar);

    int getAppTargetRotation(int i10);

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.e2
    /* synthetic */ Config getConfig();

    List<Size> getCustomOrderedResolutions();

    List<Size> getCustomOrderedResolutions(List<Size> list);

    Size getDefaultResolution();

    Size getDefaultResolution(Size size);

    Size getMaxResolution();

    Size getMaxResolution(Size size);

    int getMirrorMode(int i10);

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ Config.OptionPriority getOptionPriority(Config.a aVar);

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ Set getPriorities(Config.a aVar);

    u2.c getResolutionSelector();

    u2.c getResolutionSelector(u2.c cVar);

    List<Pair<Integer, Size[]>> getSupportedResolutions();

    List<Pair<Integer, Size[]>> getSupportedResolutions(List<Pair<Integer, Size[]>> list);

    int getTargetAspectRatio();

    Size getTargetResolution();

    Size getTargetResolution(Size size);

    int getTargetRotation();

    int getTargetRotation(int i10);

    boolean hasTargetAspectRatio();

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ Set listOptions();

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ Object retrieveOption(Config.a aVar);

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ Object retrieveOption(Config.a aVar, Object obj);

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ Object retrieveOptionWithPriority(Config.a aVar, Config.OptionPriority optionPriority);
}
