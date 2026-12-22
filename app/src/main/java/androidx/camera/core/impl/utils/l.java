package androidx.camera.core.impl.utils;

import androidx.lifecycle.g0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    @NotNull
    public static final l INSTANCE = new l();

    @NotNull
    public static final <I, O> g0 map(@NotNull g0 source, @NotNull v1.a mapFunction) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(mapFunction, "mapFunction");
        r rVar = new r(mapFunction.apply(source.getValue()), mapFunction);
        rVar.redirectTo(source);
        return rVar;
    }
}
