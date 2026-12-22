package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class z {
    public static boolean a(a0 a0Var) {
        return true;
    }

    public static boolean b(a0 a0Var) {
        return true;
    }

    public static /* synthetic */ Object e(a0 a0Var, MutatePriority mutatePriority, Function2 function2, kotlin.coroutines.e eVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scroll");
        }
        if ((i10 & 1) != 0) {
            mutatePriority = MutatePriority.Default;
        }
        return a0Var.scroll(mutatePriority, function2, eVar);
    }
}
