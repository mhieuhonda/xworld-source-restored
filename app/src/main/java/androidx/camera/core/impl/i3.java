package androidx.camera.core.impl;

import androidx.camera.core.impl.Config;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface i3 extends Config {
    @Override // androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    boolean containsOption(Config.a aVar);

    @Override // androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    void findOptions(String str, Config.b bVar);

    Config getConfig();

    @Override // androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    Config.OptionPriority getOptionPriority(Config.a aVar);

    @Override // androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    Set<Config.OptionPriority> getPriorities(Config.a aVar);

    @Override // androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    Set<Config.a> listOptions();

    @Override // androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    <ValueT> ValueT retrieveOption(Config.a aVar);

    @Override // androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    <ValueT> ValueT retrieveOption(Config.a aVar, ValueT valuet);

    @Override // androidx.camera.core.impl.Config, androidx.camera.core.impl.e2
    <ValueT> ValueT retrieveOptionWithPriority(Config.a aVar, Config.OptionPriority optionPriority);
}
