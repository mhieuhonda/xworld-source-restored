package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import kotlin.collections.l1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.x0;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {
    @NotNull
    public static final a toAttributes(@NotNull TypeUsage typeUsage, boolean z10, boolean z11, x0 x0Var) {
        Intrinsics.checkNotNullParameter(typeUsage, "<this>");
        return new a(typeUsage, null, z11, z10, x0Var != null ? l1.setOf(x0Var) : null, null, 34, null);
    }

    public static /* synthetic */ a toAttributes$default(TypeUsage typeUsage, boolean z10, boolean z11, x0 x0Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        if ((i10 & 4) != 0) {
            x0Var = null;
        }
        return toAttributes(typeUsage, z10, z11, x0Var);
    }
}
