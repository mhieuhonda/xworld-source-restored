package bk;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map f16219a = ck.a.INSTANCE.safeHashMap();

    @NotNull
    public static final String getFullName(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        String str = (String) f16219a.get(dVar);
        return str == null ? saveCache(dVar) : str;
    }

    @NotNull
    public static final String saveCache(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        String className = ck.a.INSTANCE.getClassName(dVar);
        f16219a.put(dVar, className);
        return className;
    }
}
