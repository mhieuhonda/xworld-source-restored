package bc;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.j0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface e {

    public static final class a implements e {

        @NotNull
        public static final a INSTANCE = new a();

        @Override // bc.e
        @NotNull
        public j0 transformPlatformType(@NotNull kotlin.reflect.jvm.internal.impl.name.b classId, @NotNull j0 computedType) {
            Intrinsics.checkNotNullParameter(classId, "classId");
            Intrinsics.checkNotNullParameter(computedType, "computedType");
            return computedType;
        }
    }

    @NotNull
    j0 transformPlatformType(@NotNull kotlin.reflect.jvm.internal.impl.name.b bVar, @NotNull j0 j0Var);
}
