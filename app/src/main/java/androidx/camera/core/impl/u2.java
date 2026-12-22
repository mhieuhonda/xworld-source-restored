package androidx.camera.core.impl;

import androidx.camera.core.impl.Config;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface u2 extends Config {
    @Override // androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* synthetic */ boolean containsOption(Config.a aVar);

    @Override // androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* synthetic */ void findOptions(String str, Config.b bVar);

    @Override // androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* synthetic */ Config.OptionPriority getOptionPriority(Config.a aVar);

    @Override // androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* synthetic */ Set getPriorities(Config.a aVar);

    <ValueT> void insertOption(Config.a aVar, Config.OptionPriority optionPriority, ValueT valuet);

    <ValueT> void insertOption(Config.a aVar, ValueT valuet);

    @Override // androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* synthetic */ Set listOptions();

    <ValueT> ValueT removeOption(Config.a aVar);

    @Override // androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* synthetic */ Object retrieveOption(Config.a aVar);

    @Override // androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* synthetic */ Object retrieveOption(Config.a aVar, Object obj);

    @Override // androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    /* synthetic */ Object retrieveOptionWithPriority(Config.a aVar, Config.OptionPriority optionPriority);
}
