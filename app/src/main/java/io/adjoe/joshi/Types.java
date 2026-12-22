package io.adjoe.joshi;

import com.alphawallet.app.C;
import io.adjoe.joshi.internal.GenericArrayTypeImpl;
import io.adjoe.joshi.internal.ParameterizedTypeImpl;
import io.adjoe.joshi.internal.Util;
import io.adjoe.joshi.internal.WildcardTypeImpl;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import kotlin.Metadata;
import kotlin.collections.k0;
import kotlin.collections.o;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0004H\u0007J\u001c\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\fH\u0007J\u001c\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004H\u0007J\u0014\u0010\u0011\u001a\u00020\u00122\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\fH\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0007J\u0010\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0016\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J(\u0010\u0017\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\f2\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\fH\u0007J'\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a2\u0006\u0010\n\u001a\u00020\u00042\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\fH\u0007¢\u0006\u0002\u0010\u001bJ)\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00042\u0012\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u001a\"\u00020\u0004H\u0007¢\u0006\u0002\u0010 J3\u0010!\u001a\u00020\u001d2\b\u0010\"\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001e\u001a\u00020\u00042\u0012\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u001a\"\u00020\u0004H\u0007¢\u0006\u0002\u0010#J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0004H\u0007J\u0010\u0010'\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0004H\u0007¨\u0006("}, d2 = {"Lio/adjoe/joshi/Types;", "", "()V", "arrayComponentType", "Ljava/lang/reflect/Type;", "type", "arrayOf", "Ljava/lang/reflect/GenericArrayType;", "componentType", "collectionElementType", "context", "contextRawType", "Ljava/lang/Class;", "equals", "", "a", "b", "generatedJsonAdapterName", "", "clazz", "className", "getGenericSuperclass", "getRawType", "getSupertype", "supertype", "mapKeyAndValueTypes", "", "(Ljava/lang/reflect/Type;Ljava/lang/Class;)[Ljava/lang/reflect/Type;", "newParameterizedType", "Ljava/lang/reflect/ParameterizedType;", "rawType", "typeArguments", "(Ljava/lang/reflect/Type;[Ljava/lang/reflect/Type;)Ljava/lang/reflect/ParameterizedType;", "newParameterizedTypeWithOwner", "ownerType", "(Ljava/lang/reflect/Type;Ljava/lang/reflect/Type;[Ljava/lang/reflect/Type;)Ljava/lang/reflect/ParameterizedType;", "subtypeOf", "Ljava/lang/reflect/WildcardType;", "bound", "supertypeOf", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTypes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Types.kt\nio/adjoe/joshi/Types\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,296:1\n9972#2:297\n10394#2,5:298\n11065#2:303\n11400#2,3:304\n37#3,2:307\n*S KotlinDebug\n*F\n+ 1 Types.kt\nio/adjoe/joshi/Types\n*L\n197#1:297\n197#1:298,5\n206#1:303\n206#1:304,3\n206#1:307,2\n*E\n"})
public final class Types {

    @NotNull
    public static final Types INSTANCE = new Types();

    private Types() {
    }

    public static final Type arrayComponentType(@NotNull Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (type instanceof GenericArrayType) {
            return ((GenericArrayType) type).getGenericComponentType();
        }
        if (type instanceof Class) {
            return ((Class) type).getComponentType();
        }
        return null;
    }

    @NotNull
    public static final GenericArrayType arrayOf(@NotNull Type componentType) {
        Intrinsics.checkNotNullParameter(componentType, "componentType");
        return GenericArrayTypeImpl.INSTANCE.create(componentType);
    }

    @NotNull
    public static final Type collectionElementType(@NotNull Type context, @NotNull Class<?> contextRawType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contextRawType, "contextRawType");
        Type supertype = getSupertype(context, contextRawType, Collection.class);
        if (supertype instanceof WildcardType) {
            supertype = ((WildcardType) supertype).getUpperBounds()[0];
        }
        if (!(supertype instanceof ParameterizedType)) {
            return Object.class;
        }
        Type type = ((ParameterizedType) supertype).getActualTypeArguments()[0];
        Intrinsics.checkNotNull(type);
        return type;
    }

    public static final boolean equals(Type a10, Type b10) {
        if (a10 == b10) {
            return true;
        }
        if (a10 instanceof Class) {
            if (b10 instanceof GenericArrayType) {
                return equals(((Class) a10).getComponentType(), ((GenericArrayType) b10).getGenericComponentType());
            }
            if (b10 instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) b10;
                if (Intrinsics.areEqual(_JoshiKotlinTypesExtensionsKt.getRawType(a10), parameterizedType.getRawType())) {
                    TypeVariable[] typeParameters = ((Class) a10).getTypeParameters();
                    Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
                    ArrayList arrayList = new ArrayList();
                    for (TypeVariable typeVariable : typeParameters) {
                        Type[] bounds = typeVariable.getBounds();
                        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
                        k0.addAll(arrayList, z.toList(bounds));
                    }
                    Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                    Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "getActualTypeArguments(...)");
                    return Intrinsics.areEqual(arrayList, z.toList(actualTypeArguments));
                }
            }
            return Intrinsics.areEqual(a10, b10);
        }
        if (!(a10 instanceof ParameterizedType)) {
            if (a10 instanceof GenericArrayType) {
                if (b10 instanceof Class) {
                    return equals(((Class) b10).getComponentType(), ((GenericArrayType) a10).getGenericComponentType());
                }
                if (b10 instanceof GenericArrayType) {
                    return equals(((GenericArrayType) a10).getGenericComponentType(), ((GenericArrayType) b10).getGenericComponentType());
                }
                return false;
            }
            if (a10 instanceof WildcardType) {
                if (!(b10 instanceof WildcardType)) {
                    return false;
                }
                WildcardType wildcardType = (WildcardType) a10;
                WildcardType wildcardType2 = (WildcardType) b10;
                return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
            }
            if (!(a10 instanceof TypeVariable) || !(b10 instanceof TypeVariable)) {
                return false;
            }
            TypeVariable typeVariable2 = (TypeVariable) a10;
            TypeVariable typeVariable3 = (TypeVariable) b10;
            return typeVariable2.getGenericDeclaration() == typeVariable3.getGenericDeclaration() && Intrinsics.areEqual(typeVariable2.getName(), typeVariable3.getName());
        }
        if (b10 instanceof Class) {
            ParameterizedType parameterizedType2 = (ParameterizedType) a10;
            if (Intrinsics.areEqual(parameterizedType2.getRawType(), _JoshiKotlinTypesExtensionsKt.getRawType(b10))) {
                TypeVariable[] typeParameters2 = ((Class) b10).getTypeParameters();
                Intrinsics.checkNotNullExpressionValue(typeParameters2, "getTypeParameters(...)");
                ArrayList arrayList2 = new ArrayList(typeParameters2.length);
                for (TypeVariable typeVariable4 : typeParameters2) {
                    arrayList2.add(typeVariable4.getBounds());
                }
                List listFlatten = o.flatten((Object[][]) arrayList2.toArray(new Type[0][]));
                Type[] actualTypeArguments2 = parameterizedType2.getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments2, "getActualTypeArguments(...)");
                return Intrinsics.areEqual(listFlatten, z.toList(actualTypeArguments2));
            }
        }
        if (!(b10 instanceof ParameterizedType)) {
            return false;
        }
        Type[] actualTypeArguments3 = a10 instanceof ParameterizedTypeImpl ? ((ParameterizedTypeImpl) a10).typeArguments : ((ParameterizedType) a10).getActualTypeArguments();
        Type[] actualTypeArguments4 = b10 instanceof ParameterizedTypeImpl ? ((ParameterizedTypeImpl) b10).typeArguments : ((ParameterizedType) b10).getActualTypeArguments();
        ParameterizedType parameterizedType3 = (ParameterizedType) a10;
        ParameterizedType parameterizedType4 = (ParameterizedType) b10;
        return equals(parameterizedType3.getOwnerType(), parameterizedType4.getOwnerType()) && Intrinsics.areEqual(parameterizedType3.getRawType(), parameterizedType4.getRawType()) && Arrays.equals(actualTypeArguments3, actualTypeArguments4);
    }

    @NotNull
    public static final String generatedJsonAdapterName(@NotNull Class<?> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (clazz.getAnnotation(JsonClass.class) != null) {
            String name = clazz.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            return generatedJsonAdapterName(name);
        }
        throw new IllegalArgumentException("Class does not have a JsonClass annotation: " + clazz);
    }

    @NotNull
    public static final Type getGenericSuperclass(@NotNull Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Class<?> rawType = getRawType(type);
        Type genericSuperclass = rawType.getGenericSuperclass();
        Intrinsics.checkNotNullExpressionValue(genericSuperclass, "getGenericSuperclass(...)");
        return Util.resolve(genericSuperclass, type, rawType);
    }

    @NotNull
    public static final Class<?> getRawType(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            Intrinsics.checkNotNull(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
            return (Class) rawType;
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance(getRawType(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return getRawType(((WildcardType) type).getUpperBounds()[0]);
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type != null ? type.getClass().getName().toString() : null));
    }

    @NotNull
    public static final Type getSupertype(@NotNull Type context, @NotNull Class<?> contextRawType, @NotNull Class<?> supertype) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contextRawType, "contextRawType");
        Intrinsics.checkNotNullParameter(supertype, "supertype");
        if (supertype.isAssignableFrom(contextRawType)) {
            return Util.resolve(Util.getGenericSupertype(context, contextRawType, supertype), context, contextRawType);
        }
        throw new IllegalArgumentException();
    }

    @NotNull
    public static final Type[] mapKeyAndValueTypes(@NotNull Type context, @NotNull Class<?> contextRawType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contextRawType, "contextRawType");
        if (context == Properties.class) {
            return new Type[]{String.class, String.class};
        }
        Type supertype = getSupertype(context, contextRawType, Map.class);
        if (!(supertype instanceof ParameterizedType)) {
            return new Type[]{Object.class, Object.class};
        }
        Type[] actualTypeArguments = ((ParameterizedType) supertype).getActualTypeArguments();
        Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "getActualTypeArguments(...)");
        return actualTypeArguments;
    }

    @NotNull
    public static final ParameterizedType newParameterizedType(@NotNull Type rawType, @NotNull Type... typeArguments) {
        Intrinsics.checkNotNullParameter(rawType, "rawType");
        Intrinsics.checkNotNullParameter(typeArguments, "typeArguments");
        if (!(typeArguments.length == 0)) {
            return ParameterizedTypeImpl.INSTANCE.create(null, rawType, (Type[]) Arrays.copyOf(typeArguments, typeArguments.length));
        }
        throw new IllegalArgumentException(("Missing type arguments for " + rawType).toString());
    }

    @NotNull
    public static final ParameterizedType newParameterizedTypeWithOwner(Type ownerType, @NotNull Type rawType, @NotNull Type... typeArguments) {
        Intrinsics.checkNotNullParameter(rawType, "rawType");
        Intrinsics.checkNotNullParameter(typeArguments, "typeArguments");
        if (!(typeArguments.length == 0)) {
            return ParameterizedTypeImpl.INSTANCE.create(ownerType, rawType, (Type[]) Arrays.copyOf(typeArguments, typeArguments.length));
        }
        throw new IllegalArgumentException(("Missing type arguments for " + rawType).toString());
    }

    @NotNull
    public static final WildcardType subtypeOf(@NotNull Type bound) {
        Intrinsics.checkNotNullParameter(bound, "bound");
        Type[] upperBounds = bound instanceof WildcardType ? ((WildcardType) bound).getUpperBounds() : new Type[]{bound};
        WildcardTypeImpl.Companion companion = WildcardTypeImpl.INSTANCE;
        Intrinsics.checkNotNull(upperBounds);
        return companion.create(upperBounds, Util.EMPTY_TYPE_ARRAY);
    }

    @NotNull
    public static final WildcardType supertypeOf(@NotNull Type bound) {
        Intrinsics.checkNotNullParameter(bound, "bound");
        Type[] lowerBounds = bound instanceof WildcardType ? ((WildcardType) bound).getLowerBounds() : new Type[]{bound};
        WildcardTypeImpl.Companion companion = WildcardTypeImpl.INSTANCE;
        Type[] typeArr = {Object.class};
        Intrinsics.checkNotNull(lowerBounds);
        return companion.create(typeArr, lowerBounds);
    }

    @NotNull
    public static final String generatedJsonAdapterName(@NotNull String className) {
        Intrinsics.checkNotNullParameter(className, "className");
        return kotlin.text.z.replace$default(className, C.USD_SYMBOL, "_", false, 4, (Object) null) + "JsonAdapter";
    }
}
