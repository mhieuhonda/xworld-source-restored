package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    @NotNull
    public static final h INSTANCE = new h();

    public static final boolean canBeUsedForConstVal(@NotNull kotlin.reflect.jvm.internal.impl.types.d0 type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return i.canBeUsedForConstVal(type);
    }
}
