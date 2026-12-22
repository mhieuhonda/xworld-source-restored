package androidx.datastore.preferences.core;

import androidx.datastore.preferences.core.c;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f {
    @NotNull
    public static final c.a booleanKey(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new c.a(name);
    }

    @NotNull
    public static final c.a byteArrayKey(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new c.a(name);
    }

    @NotNull
    public static final c.a doubleKey(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new c.a(name);
    }

    @NotNull
    public static final c.a floatKey(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new c.a(name);
    }

    @NotNull
    public static final c.a intKey(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new c.a(name);
    }

    @NotNull
    public static final c.a longKey(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new c.a(name);
    }

    @NotNull
    public static final c.a stringKey(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new c.a(name);
    }

    @NotNull
    public static final c.a stringSetKey(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new c.a(name);
    }
}
