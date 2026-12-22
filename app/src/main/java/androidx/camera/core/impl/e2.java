package androidx.camera.core.impl;

import androidx.camera.core.impl.Config;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface e2 extends i3 {
    public static final Config.a OPTION_INPUT_DYNAMIC_RANGE;
    public static final Config.a OPTION_INPUT_FORMAT;
    public static final Config.a OPTION_SECONDARY_INPUT_FORMAT;

    public interface a {
        Object setDynamicRange(androidx.camera.core.p0 p0Var);
    }

    static {
        Class cls = Integer.TYPE;
        OPTION_INPUT_FORMAT = Config.a.create("camerax.core.imageInput.inputFormat", cls);
        OPTION_SECONDARY_INPUT_FORMAT = Config.a.create("camerax.core.imageInput.secondaryInputFormat", cls);
        OPTION_INPUT_DYNAMIC_RANGE = Config.a.create("camerax.core.imageInput.inputDynamicRange", androidx.camera.core.p0.class);
    }

    /* bridge */ /* synthetic */ boolean containsOption(Config.a aVar);

    /* bridge */ /* synthetic */ void findOptions(String str, Config.b bVar);

    /* synthetic */ Config getConfig();

    androidx.camera.core.p0 getDynamicRange();

    int getInputFormat();

    /* bridge */ /* synthetic */ Config.OptionPriority getOptionPriority(Config.a aVar);

    /* bridge */ /* synthetic */ Set getPriorities(Config.a aVar);

    int getSecondaryInputFormat();

    boolean hasDynamicRange();

    /* bridge */ /* synthetic */ Set listOptions();

    /* bridge */ /* synthetic */ Object retrieveOption(Config.a aVar);

    /* bridge */ /* synthetic */ Object retrieveOption(Config.a aVar, Object obj);

    /* bridge */ /* synthetic */ Object retrieveOptionWithPriority(Config.a aVar, Config.OptionPriority optionPriority);
}
