package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class y0 {
    public static final l getCustomTypeParameter(@NotNull d0 d0Var) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        uc.g gVarUnwrap = d0Var.unwrap();
        l lVar = gVarUnwrap instanceof l ? (l) gVarUnwrap : null;
        if (lVar == null || !lVar.isTypeParameter()) {
            return null;
        }
        return lVar;
    }

    public static final boolean isCustomTypeParameter(@NotNull d0 d0Var) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        uc.g gVarUnwrap = d0Var.unwrap();
        l lVar = gVarUnwrap instanceof l ? (l) gVarUnwrap : null;
        if (lVar != null) {
            return lVar.isTypeParameter();
        }
        return false;
    }
}
