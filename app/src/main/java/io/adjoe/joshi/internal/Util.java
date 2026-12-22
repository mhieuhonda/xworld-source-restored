package io.adjoe.joshi.internal;

import io.adjoe.joshi.Joshi;
import io.adjoe.joshi.Json;
import io.adjoe.joshi.JsonAdapter;
import io.adjoe.joshi.JsonClass;
import io.adjoe.joshi.JsonDataException;
import io.adjoe.joshi.JsonReader;
import io.adjoe.joshi.Types;
import io.adjoe.joshi._JoshiKotlinTypesExtensionsKt;
import io.adjoe.joshi.internal.GenericArrayTypeImpl;
import io.adjoe.joshi.internal.ParameterizedTypeImpl;
import io.adjoe.joshi.internal.WildcardTypeImpl;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.b1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.z;
import o5.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\u001a9\u0010\u001c\u001a\u00020\u001d\"\b\b\u0000\u0010\u001e*\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u0001H\u001e2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u0002H\u001e\u0012\u0004\u0012\u00020\u00160!H\u0080\bø\u0001\u0000¢\u0006\u0002\u0010\"\u001a\u001a\u0010#\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00012\n\u0010$\u001a\u0006\u0012\u0002\b\u00030%H\u0000\u001a(\u0010&\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u00042\n\u0010(\u001a\u0006\u0012\u0002\b\u00030\u00012\n\u0010)\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0000\u001a\u001e\u0010*\u001a\u0002H\u001e\"\u0004\b\u0000\u0010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u0001H\u001eH\u0080\b¢\u0006\u0002\u0010+\u001a+\u0010,\u001a\u00020\u001d\"\u0004\b\u0000\u0010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u0001H\u001eH\u0080\b\u0082\u0002\n\n\b\b\u0000\u001a\u0004\b\u0003\u0010\u0001¢\u0006\u0002\u0010-\u001a\"\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\r2\b\u00101\u001a\u0004\u0018\u00010\r2\u0006\u00102\u001a\u000203\u001a(\u00104\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u00042\n\u00105\u001a\u0006\u0012\u0002\b\u00030\u00012\n\u00106\u001a\u0006\u0012\u0002\b\u00030%H\u0000\u001a\u0018\u00107\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u0004H\u0000\u001a\u001e\u0010:\u001a\u00020/2\u0006\u00100\u001a\u00020\r2\u0006\u00101\u001a\u00020\r2\u0006\u00102\u001a\u000203\u001a\u001e\u0010;\u001a\b\u0012\u0004\u0012\u0002H\u001e0\u0001\"\u0004\b\u0000\u0010\u001e*\b\u0012\u0004\u0012\u0002H\u001e0\u0001H\u0001\u001a\f\u0010<\u001a\u00020\u0004*\u00020\u0004H\u0000\u001a\f\u0010=\u001a\u00020\u001d*\u00020\u0004H\u0000\u001a\u001e\u0010>\u001a\b\u0012\u0004\u0012\u0002H\u001e0?\"\u0004\b\u0000\u0010\u001e*\b\u0012\u0004\u0012\u0002H\u001e0\u0001H\u0002\u001a$\u0010@\u001a\b\u0012\u0002\b\u0003\u0018\u00010A*\u00020B2\u0006\u0010C\u001a\u00020\u00042\n\u0010D\u001a\u0006\u0012\u0002\b\u00030\u0001\u001a\u0016\u00101\u001a\u00020\r*\u0004\u0018\u00010E2\u0006\u0010F\u001a\u00020\rH\u0000\u001a\u0012\u00101\u001a\u00020\r*\u00020G2\u0006\u0010F\u001a\u00020\r\u001a\u001e\u0010H\u001a\b\u0012\u0004\u0012\u0002H\u001e0?\"\u0004\b\u0000\u0010\u001e*\b\u0012\u0004\u0012\u0002H\u001e0\u0001H\u0000\u001a\f\u0010I\u001a\u00020\u0004*\u00020\u0004H\u0000\u001a\u001e\u0010J\u001a\u00020\u0004*\u00020\u00042\u0006\u0010'\u001a\u00020\u00042\n\u00105\u001a\u0006\u0012\u0002\b\u00030\u0001\u001a2\u0010J\u001a\u00020\u0004*\u00020\u00042\u0006\u0010'\u001a\u00020\u00042\n\u00105\u001a\u0006\u0012\u0002\b\u00030\u00012\u0010\u0010K\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030%0LH\u0002\u001a\u0010\u0010M\u001a\u00060Nj\u0002`O*\u00020PH\u0000\u001a\u001a\u0010Q\u001a\u00020\r*\u00020\u00042\f\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00070SH\u0000\u001a\f\u0010T\u001a\u00020\r*\u00020\u0004H\u0000\"\u0016\u0010\u0000\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0000X\u0081\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u001e\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u0001X\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\b\b\u0010\t\"\"\u0010\n\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\f\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\"\u001e\u0010\u0010\u001a\u00020\u0011*\b\u0012\u0004\u0012\u00020\u00070\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\"\u001a\u0010\u0014\u001a\u00020\u0015*\u0004\u0018\u00010\u00168@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018\"\u001c\u0010\u0019\u001a\u00020\u0011*\u0006\u0012\u0002\b\u00030\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\"\u0019\u0010\u001b\u001a\u00020\u0011*\u0006\u0012\u0002\b\u00030\u00018F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001a\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006U"}, d2 = {"DEFAULT_CONSTRUCTOR_MARKER", "Ljava/lang/Class;", "EMPTY_TYPE_ARRAY", "", "Ljava/lang/reflect/Type;", "[Ljava/lang/reflect/Type;", "METADATA", "", "getMETADATA$annotations", "()V", "PRIMITIVE_TO_WRAPPER_TYPE", "", "kotlinMetadataClassName", "", "getKotlinMetadataClassName", "()Ljava/lang/String;", "hasNullable", "", "getHasNullable", "([Ljava/lang/annotation/Annotation;)Z", "hashCodeOrZero", "", "", "getHashCodeOrZero", "(Ljava/lang/Object;)I", "isKotlin", "(Ljava/lang/Class;)Z", "isPlatformType", "checkNull", "", a.GPS_DIRECTION_TRUE, "value", "lazyMessage", "Lkotlin/Function1;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "declaringClassOf", "typeVariable", "Ljava/lang/reflect/TypeVariable;", "getGenericSupertype", "context", "rawTypeInitial", "toResolve", "knownNotNull", "(Ljava/lang/Object;)Ljava/lang/Object;", "markNotNull", "(Ljava/lang/Object;)V", "missingProperty", "Lio/adjoe/joshi/JsonDataException;", "propertyName", "jsonName", "reader", "Lio/adjoe/joshi/JsonReader;", "resolveTypeVariable", "contextRawType", "unknown", "typesMatch", "pattern", "candidate", "unexpectedNull", "boxIfPrimitive", "canonicalize", "checkNotPrimitive", "findConstructor", "Ljava/lang/reflect/Constructor;", "generatedAdapter", "Lio/adjoe/joshi/JsonAdapter;", "Lio/adjoe/joshi/Joshi;", "type", "rawType", "Lio/adjoe/joshi/Json;", "declaredName", "Ljava/lang/reflect/AnnotatedElement;", "lookupDefaultsConstructor", "removeSubtypeWildcard", "resolve", "visitedTypeVariables", "", "rethrowCause", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Ljava/lang/reflect/InvocationTargetException;", "toStringWithAnnotations", "annotations", "", "typeToString", "core"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Util.kt\nio/adjoe/joshi/internal/Util\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,647:1\n477#1,4:650\n484#1:654\n477#1,9:655\n484#1:664\n477#1,9:665\n484#1:674\n477#1,9:675\n484#1:684\n477#1,9:685\n484#1:694\n477#1,9:695\n484#1:704\n477#1,9:705\n484#1:714\n477#1,9:715\n484#1:724\n477#1,9:725\n1#2:648\n26#3:649\n*S KotlinDebug\n*F\n+ 1 Util.kt\nio/adjoe/joshi/internal/Util\n*L\n484#1:650,4\n64#1:654\n64#1:655,9\n65#1:664\n65#1:665,9\n66#1:674\n66#1:675,9\n67#1:684\n67#1:685,9\n68#1:694\n68#1:695,9\n69#1:704\n69#1:705,9\n70#1:714\n70#1:715,9\n71#1:724\n71#1:725,9\n386#1:649\n*E\n"})
public final class Util {
    public static final Class<?> DEFAULT_CONSTRUCTOR_MARKER;

    @NotNull
    public static final Type[] EMPTY_TYPE_ARRAY = new Type[0];
    private static final Class<? extends Annotation> METADATA;

    @NotNull
    private static final Map<Class<?>, Class<?>> PRIMITIVE_TO_WRAPPER_TYPE;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Class<? extends Annotation> cls;
        try {
            Class<?> cls2 = Class.forName(getKotlinMetadataClassName());
            Intrinsics.checkNotNull(cls2, "null cannot be cast to non-null type java.lang.Class<out kotlin.Annotation>");
            cls = cls2;
        } catch (ClassNotFoundException unused) {
            cls = 0;
        }
        METADATA = cls;
        DEFAULT_CONSTRUCTOR_MARKER = DefaultConstructorMarker.class;
        Map mapCreateMapBuilder = b1.createMapBuilder(16);
        Class cls3 = Boolean.TYPE;
        mapCreateMapBuilder.put(cls3, cls3);
        Class cls4 = Byte.TYPE;
        mapCreateMapBuilder.put(cls4, cls4);
        Class cls5 = Character.TYPE;
        mapCreateMapBuilder.put(cls5, cls5);
        Class cls6 = Double.TYPE;
        mapCreateMapBuilder.put(cls6, cls6);
        Class cls7 = Float.TYPE;
        mapCreateMapBuilder.put(cls7, cls7);
        Class cls8 = Integer.TYPE;
        mapCreateMapBuilder.put(cls8, cls8);
        Class cls9 = Long.TYPE;
        mapCreateMapBuilder.put(cls9, cls9);
        Class cls10 = Short.TYPE;
        mapCreateMapBuilder.put(cls10, cls10);
        Class TYPE = Void.TYPE;
        Intrinsics.checkNotNullExpressionValue(TYPE, "TYPE");
        mapCreateMapBuilder.put(TYPE, Void.class);
        PRIMITIVE_TO_WRAPPER_TYPE = b1.build(mapCreateMapBuilder);
    }

    @NotNull
    public static final <T> Class<T> boxIfPrimitive(@NotNull Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Class<T> cls2 = (Class) PRIMITIVE_TO_WRAPPER_TYPE.get(cls);
        return cls2 == null ? cls : cls2;
    }

    @NotNull
    public static final Type canonicalize(@NotNull Type type) {
        Intrinsics.checkNotNullParameter(type, "<this>");
        if (type instanceof Class) {
            Class cls = (Class) type;
            if (!cls.isArray()) {
                return type;
            }
            GenericArrayTypeImpl.Companion companion = GenericArrayTypeImpl.INSTANCE;
            Class<?> componentType = cls.getComponentType();
            Intrinsics.checkNotNullExpressionValue(componentType, "getComponentType(...)");
            return companion.create(canonicalize(componentType));
        }
        if (type instanceof ParameterizedType) {
            if (type instanceof ParameterizedTypeImpl) {
                return type;
            }
            ParameterizedTypeImpl.Companion companion2 = ParameterizedTypeImpl.INSTANCE;
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type ownerType = parameterizedType.getOwnerType();
            Type rawType = parameterizedType.getRawType();
            Intrinsics.checkNotNullExpressionValue(rawType, "getRawType(...)");
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "getActualTypeArguments(...)");
            return companion2.create(ownerType, rawType, (Type[]) Arrays.copyOf(actualTypeArguments, actualTypeArguments.length));
        }
        if (type instanceof GenericArrayType) {
            if (type instanceof GenericArrayTypeImpl) {
                return type;
            }
            GenericArrayTypeImpl.Companion companion3 = GenericArrayTypeImpl.INSTANCE;
            Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
            Intrinsics.checkNotNullExpressionValue(genericComponentType, "getGenericComponentType(...)");
            return companion3.create(genericComponentType);
        }
        if (!(type instanceof WildcardType) || (type instanceof WildcardTypeImpl)) {
            return type;
        }
        WildcardTypeImpl.Companion companion4 = WildcardTypeImpl.INSTANCE;
        WildcardType wildcardType = (WildcardType) type;
        Type[] upperBounds = wildcardType.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
        Type[] lowerBounds = wildcardType.getLowerBounds();
        Intrinsics.checkNotNullExpressionValue(lowerBounds, "getLowerBounds(...)");
        return companion4.create(upperBounds, lowerBounds);
    }

    public static final void checkNotPrimitive(@NotNull Type type) {
        Intrinsics.checkNotNullParameter(type, "<this>");
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            throw new IllegalArgumentException(("Unexpected primitive " + type + ". Use the boxed type.").toString());
        }
    }

    public static final <T> void checkNull(T t10, @NotNull Function1<? super T, ? extends Object> lazyMessage) {
        Intrinsics.checkNotNullParameter(lazyMessage, "lazyMessage");
        if (t10 != null) {
            throw new IllegalStateException(lazyMessage.invoke(t10).toString());
        }
    }

    public static final Class<?> declaringClassOf(@NotNull TypeVariable<?> typeVariable) {
        Intrinsics.checkNotNullParameter(typeVariable, "typeVariable");
        GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (Class) genericDeclaration;
        }
        return null;
    }

    private static final <T> Constructor<T> findConstructor(Class<T> cls) {
        Object[] declaredConstructors = cls.getDeclaredConstructors();
        Intrinsics.checkNotNullExpressionValue(declaredConstructors, "getDeclaredConstructors(...)");
        for (Object obj : declaredConstructors) {
            Constructor<T> constructor = (Constructor<T>) obj;
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            Intrinsics.checkNotNull(parameterTypes);
            if (!(parameterTypes.length == 0) && Intrinsics.areEqual(parameterTypes[parameterTypes.length - 1], DEFAULT_CONSTRUCTOR_MARKER)) {
                Intrinsics.checkNotNull(constructor, "null cannot be cast to non-null type java.lang.reflect.Constructor<T of io.adjoe.joshi.internal.Util.findConstructor>");
                return constructor;
            }
        }
        throw new IllegalStateException("No defaults constructor found for " + cls);
    }

    public static final JsonAdapter<?> generatedAdapter(@NotNull Joshi joshi, @NotNull Type type, @NotNull Class<?> rawType) {
        Constructor<?> declaredConstructor;
        Object[] objArr;
        Intrinsics.checkNotNullParameter(joshi, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(rawType, "rawType");
        JsonClass jsonClass = (JsonClass) rawType.getAnnotation(JsonClass.class);
        Class<?> cls = null;
        if (jsonClass == null || !jsonClass.generateAdapter()) {
            return null;
        }
        String name = rawType.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        try {
            try {
                Class<?> cls2 = Class.forName(Types.generatedJsonAdapterName(name), true, rawType.getClassLoader());
                Intrinsics.checkNotNull(cls2, "null cannot be cast to non-null type java.lang.Class<out io.adjoe.joshi.JsonAdapter<*>>");
                try {
                    if (type instanceof ParameterizedType) {
                        Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
                        try {
                            declaredConstructor = cls2.getDeclaredConstructor(Joshi.class, Type[].class);
                            Intrinsics.checkNotNullExpressionValue(declaredConstructor, "getDeclaredConstructor(...)");
                            Intrinsics.checkNotNull(actualTypeArguments);
                            objArr = new Object[]{joshi, actualTypeArguments};
                        } catch (NoSuchMethodException unused) {
                            declaredConstructor = cls2.getDeclaredConstructor(Type[].class);
                            Intrinsics.checkNotNullExpressionValue(declaredConstructor, "getDeclaredConstructor(...)");
                            Intrinsics.checkNotNull(actualTypeArguments);
                            objArr = new Object[]{actualTypeArguments};
                        }
                    } else {
                        try {
                            declaredConstructor = cls2.getDeclaredConstructor(Joshi.class);
                            Intrinsics.checkNotNullExpressionValue(declaredConstructor, "getDeclaredConstructor(...)");
                            objArr = new Object[]{joshi};
                        } catch (NoSuchMethodException unused2) {
                            declaredConstructor = cls2.getDeclaredConstructor(null);
                            Intrinsics.checkNotNullExpressionValue(declaredConstructor, "getDeclaredConstructor(...)");
                            objArr = new Object[0];
                        }
                    }
                    declaredConstructor.setAccessible(true);
                    return ((JsonAdapter) declaredConstructor.newInstance(Arrays.copyOf(objArr, objArr.length))).nullSafe();
                } catch (NoSuchMethodException e10) {
                    e = e10;
                    cls = cls2;
                    if (cls != null && !(type instanceof ParameterizedType)) {
                        TypeVariable<Class<?>>[] typeParameters = cls.getTypeParameters();
                        Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
                        if (!(typeParameters.length == 0)) {
                            throw new RuntimeException("Failed to find the generated JsonAdapter constructor for '" + type + "'. Suspiciously, the type was not parameterized but the target class '" + cls.getCanonicalName() + "' is generic. Consider using Types#newParameterizedType() to define these missing type variables.", e);
                        }
                    }
                    throw new RuntimeException("Failed to find the generated JsonAdapter constructor for " + type, e);
                }
            } catch (NoSuchMethodException e11) {
                e = e11;
            }
        } catch (ClassNotFoundException e12) {
            throw new RuntimeException("Failed to find the generated JsonAdapter class for " + type, e12);
        } catch (IllegalAccessException e13) {
            throw new RuntimeException("Failed to access the generated JsonAdapter for " + type, e13);
        } catch (InstantiationException e14) {
            throw new RuntimeException("Failed to instantiate the generated JsonAdapter for " + type, e14);
        } catch (InvocationTargetException e15) {
            throw rethrowCause(e15);
        }
    }

    @NotNull
    public static final Type getGenericSupertype(@NotNull Type context, @NotNull Class<?> rawTypeInitial, @NotNull Class<?> toResolve) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rawTypeInitial, "rawTypeInitial");
        Intrinsics.checkNotNullParameter(toResolve, "toResolve");
        if (Intrinsics.areEqual(toResolve, rawTypeInitial)) {
            return context;
        }
        if (toResolve.isInterface()) {
            Class<?>[] interfaces = rawTypeInitial.getInterfaces();
            int length = interfaces.length;
            for (int i10 = 0; i10 < length; i10++) {
                if (Intrinsics.areEqual(interfaces[i10], toResolve)) {
                    Type type = rawTypeInitial.getGenericInterfaces()[i10];
                    Intrinsics.checkNotNullExpressionValue(type, "get(...)");
                    return type;
                }
                if (toResolve.isAssignableFrom(interfaces[i10])) {
                    Type type2 = rawTypeInitial.getGenericInterfaces()[i10];
                    Intrinsics.checkNotNullExpressionValue(type2, "get(...)");
                    Class<?> cls = interfaces[i10];
                    Intrinsics.checkNotNullExpressionValue(cls, "get(...)");
                    return getGenericSupertype(type2, cls, toResolve);
                }
            }
        }
        if (!rawTypeInitial.isInterface()) {
            while (!Intrinsics.areEqual(rawTypeInitial, Object.class)) {
                Class<? super Object> superclass = rawTypeInitial.getSuperclass();
                if (Intrinsics.areEqual(superclass, toResolve)) {
                    Type genericSuperclass = rawTypeInitial.getGenericSuperclass();
                    Intrinsics.checkNotNullExpressionValue(genericSuperclass, "getGenericSuperclass(...)");
                    return genericSuperclass;
                }
                if (toResolve.isAssignableFrom(superclass)) {
                    Type genericSuperclass2 = rawTypeInitial.getGenericSuperclass();
                    Intrinsics.checkNotNullExpressionValue(genericSuperclass2, "getGenericSuperclass(...)");
                    Intrinsics.checkNotNull(superclass);
                    return getGenericSupertype(genericSuperclass2, superclass, toResolve);
                }
                Intrinsics.checkNotNull(superclass);
                rawTypeInitial = superclass;
            }
        }
        return toResolve;
    }

    public static final boolean getHasNullable(@NotNull Annotation[] annotationArr) {
        Intrinsics.checkNotNullParameter(annotationArr, "<this>");
        for (Annotation annotation : annotationArr) {
            Intrinsics.checkNotNull(annotation, "null cannot be cast to non-null type java.lang.annotation.Annotation");
            if (Intrinsics.areEqual(annotation.annotationType().getSimpleName(), "Nullable")) {
                return true;
            }
        }
        return false;
    }

    public static final int getHashCodeOrZero(Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    private static final String getKotlinMetadataClassName() {
        return "kotlin.Metadata";
    }

    private static /* synthetic */ void getMETADATA$annotations() {
    }

    public static final boolean isKotlin(@NotNull Class<?> cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Class<? extends Annotation> cls2 = METADATA;
        return cls2 != null && cls.isAnnotationPresent(cls2);
    }

    public static final boolean isPlatformType(@NotNull Class<?> cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        String name = cls.getName();
        Intrinsics.checkNotNull(name);
        return z.startsWith$default(name, "android.", false, 2, null) || z.startsWith$default(name, "androidx.", false, 2, null) || z.startsWith$default(name, "java.", false, 2, null) || z.startsWith$default(name, "javax.", false, 2, null) || z.startsWith$default(name, "kotlin.", false, 2, null) || z.startsWith$default(name, "kotlinx.", false, 2, null) || z.startsWith$default(name, "scala.", false, 2, null);
    }

    @NotNull
    public static final String jsonName(@NotNull AnnotatedElement annotatedElement, @NotNull String declaredName) {
        Intrinsics.checkNotNullParameter(annotatedElement, "<this>");
        Intrinsics.checkNotNullParameter(declaredName, "declaredName");
        return jsonName((Json) annotatedElement.getAnnotation(Json.class), declaredName);
    }

    public static final <T> T knownNotNull(T t10) {
        return t10;
    }

    @NotNull
    public static final <T> Constructor<T> lookupDefaultsConstructor(@NotNull Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        if (DEFAULT_CONSTRUCTOR_MARKER == null) {
            throw new IllegalStateException("DefaultConstructorMarker not on classpath. Make sure the Kotlin stdlib is on the classpath.");
        }
        Constructor<T> constructorFindConstructor = findConstructor(cls);
        constructorFindConstructor.setAccessible(true);
        return constructorFindConstructor;
    }

    public static final <T> void markNotNull(T t10) {
    }

    @NotNull
    public static final JsonDataException missingProperty(String str, String str2, @NotNull JsonReader reader) {
        String str3;
        Intrinsics.checkNotNullParameter(reader, "reader");
        String path = reader.getPath();
        if (Intrinsics.areEqual(str2, str)) {
            str3 = "Required value '" + str + "' missing at " + path;
        } else {
            str3 = "Required value '" + str + "' (JSON name '" + str2 + "') missing at " + path;
        }
        return new JsonDataException(str3);
    }

    @NotNull
    public static final Type removeSubtypeWildcard(@NotNull Type type) {
        Intrinsics.checkNotNullParameter(type, "<this>");
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        Type[] lowerBounds = wildcardType.getLowerBounds();
        Intrinsics.checkNotNull(lowerBounds);
        if (!(lowerBounds.length == 0)) {
            return type;
        }
        Type[] upperBounds = wildcardType.getUpperBounds();
        if (upperBounds.length != 1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        Type type2 = upperBounds[0];
        Intrinsics.checkNotNullExpressionValue(type2, "get(...)");
        return type2;
    }

    @NotNull
    public static final Type resolve(@NotNull Type type, @NotNull Type context, @NotNull Class<?> contextRawType) {
        Intrinsics.checkNotNullParameter(type, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contextRawType, "contextRawType");
        return resolve(type, context, contextRawType, new LinkedHashSet());
    }

    @NotNull
    public static final Type resolveTypeVariable(@NotNull Type context, @NotNull Class<?> contextRawType, @NotNull TypeVariable<?> unknown) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contextRawType, "contextRawType");
        Intrinsics.checkNotNullParameter(unknown, "unknown");
        Class<?> clsDeclaringClassOf = declaringClassOf(unknown);
        if (clsDeclaringClassOf != null) {
            Type genericSupertype = getGenericSupertype(context, contextRawType, clsDeclaringClassOf);
            if (genericSupertype instanceof ParameterizedType) {
                TypeVariable<Class<?>>[] typeParameters = clsDeclaringClassOf.getTypeParameters();
                Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
                Type type = ((ParameterizedType) genericSupertype).getActualTypeArguments()[kotlin.collections.z.indexOf(typeParameters, unknown)];
                Intrinsics.checkNotNullExpressionValue(type, "get(...)");
                return type;
            }
        }
        return unknown;
    }

    @NotNull
    public static final RuntimeException rethrowCause(@NotNull InvocationTargetException invocationTargetException) throws Throwable {
        Intrinsics.checkNotNullParameter(invocationTargetException, "<this>");
        Throwable targetException = invocationTargetException.getTargetException();
        if ((targetException instanceof RuntimeException) || (targetException instanceof Error)) {
            throw targetException;
        }
        throw new RuntimeException(targetException);
    }

    @NotNull
    public static final String toStringWithAnnotations(@NotNull Type type, @NotNull Set<? extends Annotation> annotations) {
        String str;
        Intrinsics.checkNotNullParameter(type, "<this>");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(type);
        if (annotations.isEmpty()) {
            str = " (with no annotations)";
        } else {
            str = " annotated " + annotations;
        }
        sb2.append(str);
        return sb2.toString();
    }

    @NotNull
    public static final String typeToString(@NotNull Type type) {
        Intrinsics.checkNotNullParameter(type, "<this>");
        if (!(type instanceof Class)) {
            return type.toString();
        }
        String name = ((Class) type).getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    public static final boolean typesMatch(@NotNull Type pattern, @NotNull Type candidate) {
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        Intrinsics.checkNotNullParameter(candidate, "candidate");
        return Types.equals(pattern, candidate);
    }

    @NotNull
    public static final JsonDataException unexpectedNull(@NotNull String propertyName, @NotNull String jsonName, @NotNull JsonReader reader) {
        String str;
        Intrinsics.checkNotNullParameter(propertyName, "propertyName");
        Intrinsics.checkNotNullParameter(jsonName, "jsonName");
        Intrinsics.checkNotNullParameter(reader, "reader");
        String path = reader.getPath();
        if (Intrinsics.areEqual(jsonName, propertyName)) {
            str = "Non-null value '" + propertyName + "' was null at " + path;
        } else {
            str = "Non-null value '" + propertyName + "' (JSON name '" + jsonName + "') was null at " + path;
        }
        return new JsonDataException(str);
    }

    @NotNull
    public static final String jsonName(Json json, @NotNull String declaredName) {
        Intrinsics.checkNotNullParameter(declaredName, "declaredName");
        if (json != null) {
            String strName = json.name();
            if (!Intrinsics.areEqual("\u0000", strName)) {
                return strName;
            }
        }
        return declaredName;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final Type resolve(Type type, Type type2, Class<?> cls, Collection<TypeVariable<?>> collection) {
        while (type instanceof TypeVariable) {
            if (collection.contains(type)) {
                return type;
            }
            collection.add(type);
            Type typeResolveTypeVariable = resolveTypeVariable(type2, cls, (TypeVariable) type);
            if (typeResolveTypeVariable == type) {
                return typeResolveTypeVariable;
            }
            type = typeResolveTypeVariable;
        }
        if (type instanceof Class) {
            Class cls2 = (Class) type;
            if (cls2.isArray()) {
                Class<?> componentType = cls2.getComponentType();
                Intrinsics.checkNotNullExpressionValue(componentType, "getComponentType(...)");
                Type typeResolve = resolve(componentType, type2, cls, collection);
                return componentType == typeResolve ? type : _JoshiKotlinTypesExtensionsKt.asArrayType(typeResolve);
            }
        }
        if (type instanceof GenericArrayType) {
            Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
            Intrinsics.checkNotNull(genericComponentType);
            Type typeResolve2 = resolve(genericComponentType, type2, cls, collection);
            return genericComponentType == typeResolve2 ? type : _JoshiKotlinTypesExtensionsKt.asArrayType(typeResolve2);
        }
        if (!(type instanceof ParameterizedType)) {
            if (type instanceof WildcardType) {
                WildcardType wildcardType = (WildcardType) type;
                Type[] lowerBounds = wildcardType.getLowerBounds();
                Type[] upperBounds = wildcardType.getUpperBounds();
                if (lowerBounds.length == 1) {
                    Type type3 = lowerBounds[0];
                    Intrinsics.checkNotNullExpressionValue(type3, "get(...)");
                    Type typeResolve3 = resolve(type3, type2, cls, collection);
                    if (typeResolve3 != lowerBounds[0]) {
                        return Types.supertypeOf(typeResolve3);
                    }
                } else if (upperBounds.length == 1) {
                    Type type4 = upperBounds[0];
                    Intrinsics.checkNotNullExpressionValue(type4, "get(...)");
                    Type typeResolve4 = resolve(type4, type2, cls, collection);
                    if (typeResolve4 != upperBounds[0]) {
                        return Types.subtypeOf(typeResolve4);
                    }
                }
            }
            return type;
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        Type ownerType = parameterizedType.getOwnerType();
        Type typeResolve5 = ownerType != null ? resolve(ownerType, type2, cls, collection) : null;
        boolean z10 = typeResolve5 != ownerType;
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        int length = actualTypeArguments.length;
        for (int i10 = 0; i10 < length; i10++) {
            Type type5 = actualTypeArguments[i10];
            Intrinsics.checkNotNullExpressionValue(type5, "get(...)");
            Type typeResolve6 = resolve(type5, type2, cls, collection);
            if (typeResolve6 != actualTypeArguments[i10]) {
                if (!z10) {
                    actualTypeArguments = (Type[]) actualTypeArguments.clone();
                    z10 = true;
                }
                actualTypeArguments[i10] = typeResolve6;
            }
        }
        if (!z10) {
            return type;
        }
        ParameterizedTypeImpl.Companion companion = ParameterizedTypeImpl.INSTANCE;
        Type rawType = parameterizedType.getRawType();
        Intrinsics.checkNotNullExpressionValue(rawType, "getRawType(...)");
        Intrinsics.checkNotNull(actualTypeArguments);
        return companion.create(typeResolve5, rawType, (Type[]) Arrays.copyOf(actualTypeArguments, actualTypeArguments.length));
    }
}
