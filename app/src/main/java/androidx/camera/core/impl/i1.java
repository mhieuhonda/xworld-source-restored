package androidx.camera.core.impl;

import androidx.camera.core.impl.Config;
import j$.util.Objects;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class i1 {
    public static boolean a(Config.OptionPriority optionPriority, Config.OptionPriority optionPriority2) {
        Config.OptionPriority optionPriority3 = Config.OptionPriority.REQUIRED;
        return optionPriority == optionPriority3 && optionPriority2 == optionPriority3;
    }

    public static Config b(Config config, Config config2) {
        if (config == null && config2 == null) {
            return a3.emptyBundle();
        }
        v2 v2VarFrom = config2 != null ? v2.from(config2) : v2.create();
        if (config != null) {
            Iterator<Config.a> it = config.listOptions().iterator();
            while (it.hasNext()) {
                c(v2VarFrom, config2, config, it.next());
            }
        }
        return a3.from(v2VarFrom);
    }

    public static void c(v2 v2Var, Config config, Config config2, Config.a aVar) {
        if (!Objects.equals(aVar, g2.OPTION_RESOLUTION_SELECTOR)) {
            v2Var.insertOption(aVar, config2.getOptionPriority(aVar), config2.retrieveOption(aVar));
            return;
        }
        u2.c cVar = (u2.c) config2.retrieveOption(aVar, null);
        v2Var.insertOption(aVar, config2.getOptionPriority(aVar), androidx.camera.core.impl.utils.w.overrideResolutionSelectors((u2.c) config.retrieveOption(aVar, null), cVar));
    }
}
