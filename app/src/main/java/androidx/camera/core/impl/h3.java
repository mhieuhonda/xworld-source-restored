package androidx.camera.core.impl;

import androidx.camera.core.impl.Config;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class h3 {
    public static boolean a(i3 i3Var, Config.a aVar) {
        return i3Var.getConfig().containsOption(aVar);
    }

    public static void b(i3 i3Var, String str, Config.b bVar) {
        i3Var.getConfig().findOptions(str, bVar);
    }

    public static Config.OptionPriority c(i3 i3Var, Config.a aVar) {
        return i3Var.getConfig().getOptionPriority(aVar);
    }

    public static Set d(i3 i3Var, Config.a aVar) {
        return i3Var.getConfig().getPriorities(aVar);
    }

    public static Set e(i3 i3Var) {
        return i3Var.getConfig().listOptions();
    }

    public static Object f(i3 i3Var, Config.a aVar) {
        return i3Var.getConfig().retrieveOption(aVar);
    }

    public static Object g(i3 i3Var, Config.a aVar, Object obj) {
        return i3Var.getConfig().retrieveOption(aVar, obj);
    }

    public static Object h(i3 i3Var, Config.a aVar, Config.OptionPriority optionPriority) {
        return i3Var.getConfig().retrieveOptionWithPriority(aVar, optionPriority);
    }
}
