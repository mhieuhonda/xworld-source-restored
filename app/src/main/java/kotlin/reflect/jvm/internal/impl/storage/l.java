package kotlin.reflect.jvm.internal.impl.storage;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class l {
    @NotNull
    public static final <T> T getValue(@NotNull h hVar, Object obj, @NotNull kotlin.reflect.m p10) {
        Intrinsics.checkNotNullParameter(hVar, "<this>");
        Intrinsics.checkNotNullParameter(p10, "p");
        return (T) hVar.invoke();
    }

    public static final <T> T getValue(@NotNull i iVar, Object obj, @NotNull kotlin.reflect.m p10) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(p10, "p");
        return (T) iVar.invoke();
    }
}
