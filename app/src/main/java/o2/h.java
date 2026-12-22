package o2;

import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.i3;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public interface h extends i3 {
    public static final Config.a OPTION_IO_EXECUTOR = Config.a.create("camerax.core.io.ioExecutor", Executor.class);

    public interface a {
        Object setIoExecutor(Executor executor);
    }

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ boolean containsOption(Config.a aVar);

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ void findOptions(String str, Config.b bVar);

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.e2
    /* synthetic */ Config getConfig();

    Executor getIoExecutor();

    Executor getIoExecutor(Executor executor);

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ Config.OptionPriority getOptionPriority(Config.a aVar);

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ Set getPriorities(Config.a aVar);

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ Set listOptions();

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ Object retrieveOption(Config.a aVar);

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ Object retrieveOption(Config.a aVar, Object obj);

    @Override // androidx.camera.core.impl.i3, androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* bridge */ /* synthetic */ Object retrieveOptionWithPriority(Config.a aVar, Config.OptionPriority optionPriority);
}
