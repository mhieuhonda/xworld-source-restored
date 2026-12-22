package androidx.camera.core.impl;

import androidx.camera.core.impl.y;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class x {
    public static y.a d(y yVar) {
        return (y.a) yVar.retrieveOption(y.OPTION_POSTVIEW_FORMAT_SELECTOR, y.DEFAULT_POSTVIEW_FORMAT_SELECTOR);
    }

    public static m3 f(y yVar) {
        androidx.appcompat.app.d0.a(yVar.retrieveOption(y.OPTION_SESSION_PROCESSOR));
        return null;
    }

    public static m3 g(y yVar, m3 m3Var) {
        androidx.appcompat.app.d0.a(yVar.retrieveOption(y.OPTION_SESSION_PROCESSOR, m3Var));
        return null;
    }

    public static int h(y yVar) {
        return ((Integer) yVar.retrieveOption(y.OPTION_USE_CASE_COMBINATION_REQUIRED_RULE, 0)).intValue();
    }

    public static UseCaseConfigFactory i(y yVar) {
        return (UseCaseConfigFactory) yVar.retrieveOption(y.OPTION_USECASE_CONFIG_FACTORY, UseCaseConfigFactory.EMPTY_INSTANCE);
    }

    public static boolean j(y yVar) {
        return ((Boolean) yVar.retrieveOption(y.OPTION_CAPTURE_PROCESS_PROGRESS_SUPPORTED, Boolean.FALSE)).booleanValue();
    }

    public static boolean k(y yVar) {
        return ((Boolean) yVar.retrieveOption(y.OPTION_POSTVIEW_SUPPORTED, Boolean.FALSE)).booleanValue();
    }

    public static /* synthetic */ int p(int i10, List list) {
        if (list.contains(35)) {
            return 35;
        }
        if (list.contains(256)) {
            return 256;
        }
        return list.contains(4101) ? 4101 : 0;
    }
}
