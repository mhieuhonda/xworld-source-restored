package o2;

import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.i3;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface q extends i3 {
    public static final Config.a OPTION_TARGET_NAME = Config.a.create("camerax.core.target.name", String.class);
    public static final Config.a OPTION_TARGET_CLASS = Config.a.create("camerax.core.target.class", Class.class);

    public interface a {
        Object setTargetClass(Class<Object> cls);

        Object setTargetName(String str);
    }

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ boolean containsOption(Config.a aVar);

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ void findOptions(String str, Config.b bVar);

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.e2
    /* synthetic */ Config getConfig();

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ Config.OptionPriority getOptionPriority(Config.a aVar);

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ Set getPriorities(Config.a aVar);

    Class<Object> getTargetClass();

    Class<Object> getTargetClass(Class<Object> cls);

    String getTargetName();

    String getTargetName(String str);

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ Set listOptions();

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ Object retrieveOption(Config.a aVar);

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ Object retrieveOption(Config.a aVar, Object obj);

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ Object retrieveOptionWithPriority(Config.a aVar, Config.OptionPriority optionPriority);
}
