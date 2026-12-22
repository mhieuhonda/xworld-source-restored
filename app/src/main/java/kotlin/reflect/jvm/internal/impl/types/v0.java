package kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface v0 {

    public static final class a {
        public static /* synthetic */ w0 toAttributes$default(v0 v0Var, kotlin.reflect.jvm.internal.impl.descriptors.annotations.e eVar, z0 z0Var, kotlin.reflect.jvm.internal.impl.descriptors.k kVar, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toAttributes");
            }
            if ((i10 & 2) != 0) {
                z0Var = null;
            }
            if ((i10 & 4) != 0) {
                kVar = null;
            }
            return v0Var.toAttributes(eVar, z0Var, kVar);
        }
    }

    @NotNull
    w0 toAttributes(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.annotations.e eVar, z0 z0Var, kotlin.reflect.jvm.internal.impl.descriptors.k kVar);
}
