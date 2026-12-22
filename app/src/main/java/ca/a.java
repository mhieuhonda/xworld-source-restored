package ca;

import he.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final a INSTANCE = new a();

    @NotNull
    public final String concatPackageAndClassPath(@NotNull String packageName, @NotNull String classPath) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(classPath, "classPath");
        return packageName + e.EXTENSION_SEPARATOR + classPath;
    }
}
