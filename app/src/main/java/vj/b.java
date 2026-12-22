package vj;

import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {
    @NotNull
    public static final c _q(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new c(name);
    }

    @NotNull
    public static final <E extends Enum<E>> a getQualifier(@NotNull Enum<E> r22) {
        Intrinsics.checkNotNullParameter(r22, "<this>");
        String lowerCase = r22.toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return new c(lowerCase);
    }

    @NotNull
    public static final c named(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new c(name);
    }

    @NotNull
    public static final c qualifier(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new c(name);
    }

    public static final /* synthetic */ <T> d _q() {
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        return new d(Reflection.getOrCreateKotlinClass(Object.class));
    }

    @NotNull
    public static final <E extends Enum<E>> a named(@NotNull Enum<E> r12) {
        Intrinsics.checkNotNullParameter(r12, "enum");
        return getQualifier(r12);
    }

    @NotNull
    public static final <E extends Enum<E>> a qualifier(@NotNull Enum<E> r12) {
        Intrinsics.checkNotNullParameter(r12, "enum");
        return getQualifier(r12);
    }

    public static final /* synthetic */ <T> d named() {
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        return new d(Reflection.getOrCreateKotlinClass(Object.class));
    }

    public static final /* synthetic */ <T> d qualifier() {
        Intrinsics.reifiedOperationMarker(4, o5.a.GPS_DIRECTION_TRUE);
        return new d(Reflection.getOrCreateKotlinClass(Object.class));
    }
}
