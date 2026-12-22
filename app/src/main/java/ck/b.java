package ck;

import kotlin.jvm.internal.Intrinsics;
import kotlin.uuid.Uuid;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {
    @NotNull
    public static final String generateId(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return Uuid.INSTANCE.random().toString();
    }
}
