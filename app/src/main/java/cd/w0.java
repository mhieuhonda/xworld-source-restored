package cd;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class w0 {
    @NotNull
    public static final Set<String> jsonCachedSerialNames(@NotNull ad.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        return b2.cachedSerialNames(fVar);
    }
}
