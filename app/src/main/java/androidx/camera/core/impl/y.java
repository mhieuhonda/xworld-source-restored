package androidx.camera.core.impl;

import androidx.camera.core.impl.Config;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface y extends i3 {
    public static final int REQUIRED_RULE_COEXISTING_PREVIEW_AND_IMAGE_CAPTURE = 1;
    public static final int REQUIRED_RULE_NONE = 0;
    public static final Config.a OPTION_USECASE_CONFIG_FACTORY = Config.a.create("camerax.core.camera.useCaseConfigFactory", UseCaseConfigFactory.class);
    public static final Config.a OPTION_COMPATIBILITY_ID = Config.a.create("camerax.core.camera.compatibilityId", a2.class);
    public static final Config.a OPTION_USE_CASE_COMBINATION_REQUIRED_RULE = Config.a.create("camerax.core.camera.useCaseCombinationRequiredRule", Integer.class);
    public static final Config.a OPTION_SESSION_PROCESSOR = Config.a.create("camerax.core.camera.SessionProcessor", m3.class);
    public static final Config.a OPTION_ZSL_DISABLED = Config.a.create("camerax.core.camera.isZslDisabled", Boolean.class);
    public static final Config.a OPTION_POSTVIEW_SUPPORTED = Config.a.create("camerax.core.camera.isPostviewSupported", Boolean.class);
    public static final Config.a OPTION_POSTVIEW_FORMAT_SELECTOR = Config.a.create("camerax.core.camera.PostviewFormatSelector", a.class);
    public static final Config.a OPTION_CAPTURE_PROCESS_PROGRESS_SUPPORTED = Config.a.create("camerax.core.camera.isCaptureProcessProgressSupported", Boolean.class);
    public static final a DEFAULT_POSTVIEW_FORMAT_SELECTOR = new a() { // from class: androidx.camera.core.impl.w
        @Override // androidx.camera.core.impl.y.a
        public final int select(int i10, List list) {
            return x.p(i10, list);
        }
    };

    public interface a {
        int select(int i10, List<Integer> list);
    }

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ boolean containsOption(Config.a aVar);

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ void findOptions(String str, Config.b bVar);

    a2 getCompatibilityId();

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.e2
    /* synthetic */ Config getConfig();

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ Config.OptionPriority getOptionPriority(Config.a aVar);

    a getPostviewFormatSelector();

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ Set getPriorities(Config.a aVar);

    m3 getSessionProcessor();

    m3 getSessionProcessor(m3 m3Var);

    int getUseCaseCombinationRequiredRule();

    UseCaseConfigFactory getUseCaseConfigFactory();

    boolean isCaptureProcessProgressSupported();

    boolean isPostviewSupported();

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ Set listOptions();

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ Object retrieveOption(Config.a aVar);

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ Object retrieveOption(Config.a aVar, Object obj);

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ Object retrieveOptionWithPriority(Config.a aVar, Config.OptionPriority optionPriority);
}
