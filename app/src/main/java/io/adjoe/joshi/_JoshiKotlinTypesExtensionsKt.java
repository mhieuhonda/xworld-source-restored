package io.adjoe.joshi;

import io.adjoe.joshi.internal.Util;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.TypesJVMKt;
import kotlin.reflect.d;
import kotlin.reflect.q;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0018\u0010\u0002\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\u0087\b¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0018\u0010\u0004\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\u0087\b¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\u0007\u001a\u00020\u0006*\u0006\u0012\u0002\b\u00030\t¢\u0006\u0004\b\u0007\u0010\n\u001a\u0011\u0010\u0007\u001a\u00020\u0006*\u00020\u000b¢\u0006\u0004\b\u0007\u0010\f\"\u0019\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\r*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {o5.a.GPS_DIRECTION_TRUE, "Ljava/lang/reflect/WildcardType;", "subtypeOf", "()Ljava/lang/reflect/WildcardType;", "supertypeOf", "Lkotlin/reflect/q;", "Ljava/lang/reflect/GenericArrayType;", "asArrayType", "(Lkotlin/reflect/q;)Ljava/lang/reflect/GenericArrayType;", "Lkotlin/reflect/d;", "(Lkotlin/reflect/d;)Ljava/lang/reflect/GenericArrayType;", "Ljava/lang/reflect/Type;", "(Ljava/lang/reflect/Type;)Ljava/lang/reflect/GenericArrayType;", "Ljava/lang/Class;", "getRawType", "(Ljava/lang/reflect/Type;)Ljava/lang/Class;", "rawType", "core"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class _JoshiKotlinTypesExtensionsKt {
    @NotNull
    public static final GenericArrayType asArrayType(@NotNull q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "<this>");
        return asArrayType(TypesJVMKt.getJavaType(qVar));
    }

    @NotNull
    public static final Class<?> getRawType(@NotNull Type type) {
        Intrinsics.checkNotNullParameter(type, "<this>");
        return Types.getRawType(type);
    }

    public static final /* synthetic */ <T> WildcardType subtypeOf() {
        Intrinsics.reifiedOperationMarker(6, o5.a.GPS_DIRECTION_TRUE);
        Type javaType = TypesJVMKt.getJavaType(null);
        if (javaType instanceof Class) {
            javaType = Util.boxIfPrimitive((Class) javaType);
        }
        return Types.subtypeOf(javaType);
    }

    public static final /* synthetic */ <T> WildcardType supertypeOf() {
        Intrinsics.reifiedOperationMarker(6, o5.a.GPS_DIRECTION_TRUE);
        Type javaType = TypesJVMKt.getJavaType(null);
        if (javaType instanceof Class) {
            javaType = Util.boxIfPrimitive((Class) javaType);
        }
        return Types.supertypeOf(javaType);
    }

    @NotNull
    public static final GenericArrayType asArrayType(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        return asArrayType(tb.a.getJavaClass(dVar));
    }

    @NotNull
    public static final GenericArrayType asArrayType(@NotNull Type type) {
        Intrinsics.checkNotNullParameter(type, "<this>");
        return Types.arrayOf(type);
    }
}
