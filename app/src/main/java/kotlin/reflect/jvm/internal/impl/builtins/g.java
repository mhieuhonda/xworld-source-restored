package kotlin.reflect.jvm.internal.impl.builtins;

import com.tapjoy.TapjoyConstants;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.f0;
import kotlin.collections.m1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassKind;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.c ANNOTATION_PACKAGE_FQ_NAME;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f BACKING_FIELD;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.c BUILT_INS_PACKAGE_FQ_NAME;

    @NotNull
    public static final Set<kotlin.reflect.jvm.internal.impl.name.c> BUILT_INS_PACKAGE_FQ_NAMES;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f BUILT_INS_PACKAGE_NAME;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f CHAR_CODE;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.c COLLECTIONS_PACKAGE_FQ_NAME;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f CONTEXT_FUNCTION_TYPE_PARAMETER_COUNT_NAME;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.c CONTINUATION_INTERFACE_FQ_NAME;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.c COROUTINES_INTRINSICS_PACKAGE_FQ_NAME;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.c COROUTINES_JVM_INTERNAL_PACKAGE_FQ_NAME;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.c COROUTINES_PACKAGE_FQ_NAME;

    @NotNull
    public static final String DATA_CLASS_COMPONENT_PREFIX;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f DATA_CLASS_COPY;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f DEFAULT_VALUE_PARAMETER;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.c DYNAMIC_FQ_NAME;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f ENUM_ENTRIES;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f ENUM_VALUES;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f ENUM_VALUE_OF;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f HASHCODE_NAME;

    @NotNull
    public static final g INSTANCE = new g();

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.c KOTLIN_INTERNAL_FQ_NAME;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.c KOTLIN_REFLECT_FQ_NAME;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f NEXT_CHAR;

    @NotNull
    public static final List<String> PREFIXES;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.c RANGES_PACKAGE_FQ_NAME;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.c RESULT_FQ_NAME;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.c TEXT_PACKAGE_FQ_NAME;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.c f30693a;

    public static final class a {

        @NotNull
        public static final a INSTANCE;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.d _boolean;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.d _byte;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.d _char;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.d _double;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.d _enum;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.d _float;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.d _int;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.d _long;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.d _short;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c accessibleLateinitPropertyLiteral;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c annotation;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c annotationRetention;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c annotationTarget;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.d any;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.d array;

        @NotNull
        public static final Map<kotlin.reflect.jvm.internal.impl.name.d, PrimitiveType> arrayClassFqNameToPrimitiveType;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.d charSequence;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.d cloneable;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c collection;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c comparable;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c contextFunctionTypeParams;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c deprecated;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c deprecatedSinceKotlin;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c deprecationLevel;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c extensionFunctionType;

        @NotNull
        public static final Map<kotlin.reflect.jvm.internal.impl.name.d, PrimitiveType> fqNameToPrimitiveType;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.d functionSupertype;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.d intRange;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c iterable;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c iterator;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.d kCallable;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.d kClass;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.d kDeclarationContainer;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.d kMutableProperty0;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.d kMutableProperty1;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.d kMutableProperty2;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.d kMutablePropertyFqName;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.b kProperty;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.d kProperty0;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.d kProperty1;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.d kProperty2;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.d kPropertyFqName;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c list;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c listIterator;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.d longRange;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c map;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c mapEntry;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c mustBeDocumented;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c mutableCollection;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c mutableIterable;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c mutableIterator;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c mutableList;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c mutableListIterator;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c mutableMap;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c mutableMapEntry;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c mutableSet;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.d nothing;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.d number;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c parameterName;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.b parameterNameClassId;

        @NotNull
        public static final Set<kotlin.reflect.jvm.internal.impl.name.f> primitiveArrayTypeShortNames;

        @NotNull
        public static final Set<kotlin.reflect.jvm.internal.impl.name.f> primitiveTypeShortNames;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c publishedApi;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c repeatable;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.b repeatableClassId;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c replaceWith;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c retention;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.b retentionClassId;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c set;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.d string;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c suppress;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c target;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.b targetClassId;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c throwable;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.b uByte;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c uByteArrayFqName;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c uByteFqName;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.b uInt;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c uIntArrayFqName;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c uIntFqName;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.b uLong;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c uLongArrayFqName;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c uLongFqName;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.b uShort;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c uShortArrayFqName;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c uShortFqName;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.d unit;

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.c unsafeVariance;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            any = aVar.d("Any");
            nothing = aVar.d("Nothing");
            cloneable = aVar.d("Cloneable");
            suppress = aVar.c("Suppress");
            unit = aVar.d("Unit");
            charSequence = aVar.d("CharSequence");
            string = aVar.d("String");
            array = aVar.d("Array");
            _boolean = aVar.d("Boolean");
            _char = aVar.d("Char");
            _byte = aVar.d("Byte");
            _short = aVar.d("Short");
            _int = aVar.d("Int");
            _long = aVar.d("Long");
            _float = aVar.d("Float");
            _double = aVar.d("Double");
            number = aVar.d("Number");
            _enum = aVar.d("Enum");
            functionSupertype = aVar.d("Function");
            throwable = aVar.c("Throwable");
            comparable = aVar.c("Comparable");
            intRange = aVar.f("IntRange");
            longRange = aVar.f("LongRange");
            deprecated = aVar.c("Deprecated");
            deprecatedSinceKotlin = aVar.c("DeprecatedSinceKotlin");
            deprecationLevel = aVar.c("DeprecationLevel");
            replaceWith = aVar.c("ReplaceWith");
            extensionFunctionType = aVar.c("ExtensionFunctionType");
            contextFunctionTypeParams = aVar.c("ContextFunctionTypeParams");
            kotlin.reflect.jvm.internal.impl.name.c cVarC = aVar.c("ParameterName");
            parameterName = cVarC;
            kotlin.reflect.jvm.internal.impl.name.b bVar = kotlin.reflect.jvm.internal.impl.name.b.topLevel(cVarC);
            Intrinsics.checkNotNullExpressionValue(bVar, "topLevel(parameterName)");
            parameterNameClassId = bVar;
            annotation = aVar.c("Annotation");
            kotlin.reflect.jvm.internal.impl.name.c cVarA = aVar.a("Target");
            target = cVarA;
            kotlin.reflect.jvm.internal.impl.name.b bVar2 = kotlin.reflect.jvm.internal.impl.name.b.topLevel(cVarA);
            Intrinsics.checkNotNullExpressionValue(bVar2, "topLevel(target)");
            targetClassId = bVar2;
            annotationTarget = aVar.a("AnnotationTarget");
            annotationRetention = aVar.a("AnnotationRetention");
            kotlin.reflect.jvm.internal.impl.name.c cVarA2 = aVar.a("Retention");
            retention = cVarA2;
            kotlin.reflect.jvm.internal.impl.name.b bVar3 = kotlin.reflect.jvm.internal.impl.name.b.topLevel(cVarA2);
            Intrinsics.checkNotNullExpressionValue(bVar3, "topLevel(retention)");
            retentionClassId = bVar3;
            kotlin.reflect.jvm.internal.impl.name.c cVarA3 = aVar.a("Repeatable");
            repeatable = cVarA3;
            kotlin.reflect.jvm.internal.impl.name.b bVar4 = kotlin.reflect.jvm.internal.impl.name.b.topLevel(cVarA3);
            Intrinsics.checkNotNullExpressionValue(bVar4, "topLevel(repeatable)");
            repeatableClassId = bVar4;
            mustBeDocumented = aVar.a("MustBeDocumented");
            unsafeVariance = aVar.c("UnsafeVariance");
            publishedApi = aVar.c("PublishedApi");
            accessibleLateinitPropertyLiteral = aVar.e("AccessibleLateinitPropertyLiteral");
            iterator = aVar.b("Iterator");
            iterable = aVar.b("Iterable");
            collection = aVar.b("Collection");
            list = aVar.b("List");
            listIterator = aVar.b("ListIterator");
            set = aVar.b("Set");
            kotlin.reflect.jvm.internal.impl.name.c cVarB = aVar.b("Map");
            map = cVarB;
            kotlin.reflect.jvm.internal.impl.name.c cVarChild = cVarB.child(kotlin.reflect.jvm.internal.impl.name.f.identifier("Entry"));
            Intrinsics.checkNotNullExpressionValue(cVarChild, "map.child(Name.identifier(\"Entry\"))");
            mapEntry = cVarChild;
            mutableIterator = aVar.b("MutableIterator");
            mutableIterable = aVar.b("MutableIterable");
            mutableCollection = aVar.b("MutableCollection");
            mutableList = aVar.b("MutableList");
            mutableListIterator = aVar.b("MutableListIterator");
            mutableSet = aVar.b("MutableSet");
            kotlin.reflect.jvm.internal.impl.name.c cVarB2 = aVar.b("MutableMap");
            mutableMap = cVarB2;
            kotlin.reflect.jvm.internal.impl.name.c cVarChild2 = cVarB2.child(kotlin.reflect.jvm.internal.impl.name.f.identifier("MutableEntry"));
            Intrinsics.checkNotNullExpressionValue(cVarChild2, "mutableMap.child(Name.identifier(\"MutableEntry\"))");
            mutableMapEntry = cVarChild2;
            kClass = reflect("KClass");
            kCallable = reflect("KCallable");
            kProperty0 = reflect("KProperty0");
            kProperty1 = reflect("KProperty1");
            kProperty2 = reflect("KProperty2");
            kMutableProperty0 = reflect("KMutableProperty0");
            kMutableProperty1 = reflect("KMutableProperty1");
            kMutableProperty2 = reflect("KMutableProperty2");
            kotlin.reflect.jvm.internal.impl.name.d dVarReflect = reflect("KProperty");
            kPropertyFqName = dVarReflect;
            kMutablePropertyFqName = reflect("KMutableProperty");
            kotlin.reflect.jvm.internal.impl.name.b bVar5 = kotlin.reflect.jvm.internal.impl.name.b.topLevel(dVarReflect.toSafe());
            Intrinsics.checkNotNullExpressionValue(bVar5, "topLevel(kPropertyFqName.toSafe())");
            kProperty = bVar5;
            kDeclarationContainer = reflect("KDeclarationContainer");
            kotlin.reflect.jvm.internal.impl.name.c cVarC2 = aVar.c("UByte");
            uByteFqName = cVarC2;
            kotlin.reflect.jvm.internal.impl.name.c cVarC3 = aVar.c("UShort");
            uShortFqName = cVarC3;
            kotlin.reflect.jvm.internal.impl.name.c cVarC4 = aVar.c("UInt");
            uIntFqName = cVarC4;
            kotlin.reflect.jvm.internal.impl.name.c cVarC5 = aVar.c("ULong");
            uLongFqName = cVarC5;
            kotlin.reflect.jvm.internal.impl.name.b bVar6 = kotlin.reflect.jvm.internal.impl.name.b.topLevel(cVarC2);
            Intrinsics.checkNotNullExpressionValue(bVar6, "topLevel(uByteFqName)");
            uByte = bVar6;
            kotlin.reflect.jvm.internal.impl.name.b bVar7 = kotlin.reflect.jvm.internal.impl.name.b.topLevel(cVarC3);
            Intrinsics.checkNotNullExpressionValue(bVar7, "topLevel(uShortFqName)");
            uShort = bVar7;
            kotlin.reflect.jvm.internal.impl.name.b bVar8 = kotlin.reflect.jvm.internal.impl.name.b.topLevel(cVarC4);
            Intrinsics.checkNotNullExpressionValue(bVar8, "topLevel(uIntFqName)");
            uInt = bVar8;
            kotlin.reflect.jvm.internal.impl.name.b bVar9 = kotlin.reflect.jvm.internal.impl.name.b.topLevel(cVarC5);
            Intrinsics.checkNotNullExpressionValue(bVar9, "topLevel(uLongFqName)");
            uLong = bVar9;
            uByteArrayFqName = aVar.c("UByteArray");
            uShortArrayFqName = aVar.c("UShortArray");
            uIntArrayFqName = aVar.c("UIntArray");
            uLongArrayFqName = aVar.c("ULongArray");
            HashSet hashSetNewHashSetWithExpectedSize = kotlin.reflect.jvm.internal.impl.utils.a.newHashSetWithExpectedSize(PrimitiveType.values().length);
            for (PrimitiveType primitiveType : PrimitiveType.values()) {
                hashSetNewHashSetWithExpectedSize.add(primitiveType.getTypeName());
            }
            primitiveTypeShortNames = hashSetNewHashSetWithExpectedSize;
            HashSet hashSetNewHashSetWithExpectedSize2 = kotlin.reflect.jvm.internal.impl.utils.a.newHashSetWithExpectedSize(PrimitiveType.values().length);
            for (PrimitiveType primitiveType2 : PrimitiveType.values()) {
                hashSetNewHashSetWithExpectedSize2.add(primitiveType2.getArrayTypeName());
            }
            primitiveArrayTypeShortNames = hashSetNewHashSetWithExpectedSize2;
            HashMap mapNewHashMapWithExpectedSize = kotlin.reflect.jvm.internal.impl.utils.a.newHashMapWithExpectedSize(PrimitiveType.values().length);
            for (PrimitiveType primitiveType3 : PrimitiveType.values()) {
                a aVar2 = INSTANCE;
                String strAsString = primitiveType3.getTypeName().asString();
                Intrinsics.checkNotNullExpressionValue(strAsString, "primitiveType.typeName.asString()");
                mapNewHashMapWithExpectedSize.put(aVar2.d(strAsString), primitiveType3);
            }
            fqNameToPrimitiveType = mapNewHashMapWithExpectedSize;
            HashMap mapNewHashMapWithExpectedSize2 = kotlin.reflect.jvm.internal.impl.utils.a.newHashMapWithExpectedSize(PrimitiveType.values().length);
            for (PrimitiveType primitiveType4 : PrimitiveType.values()) {
                a aVar3 = INSTANCE;
                String strAsString2 = primitiveType4.getArrayTypeName().asString();
                Intrinsics.checkNotNullExpressionValue(strAsString2, "primitiveType.arrayTypeName.asString()");
                mapNewHashMapWithExpectedSize2.put(aVar3.d(strAsString2), primitiveType4);
            }
            arrayClassFqNameToPrimitiveType = mapNewHashMapWithExpectedSize2;
        }

        @NotNull
        public static final kotlin.reflect.jvm.internal.impl.name.d reflect(@NotNull String simpleName) {
            Intrinsics.checkNotNullParameter(simpleName, "simpleName");
            kotlin.reflect.jvm.internal.impl.name.d unsafe = g.KOTLIN_REFLECT_FQ_NAME.child(kotlin.reflect.jvm.internal.impl.name.f.identifier(simpleName)).toUnsafe();
            Intrinsics.checkNotNullExpressionValue(unsafe, "KOTLIN_REFLECT_FQ_NAME.c…r(simpleName)).toUnsafe()");
            return unsafe;
        }

        public final kotlin.reflect.jvm.internal.impl.name.c a(String str) {
            kotlin.reflect.jvm.internal.impl.name.c cVarChild = g.ANNOTATION_PACKAGE_FQ_NAME.child(kotlin.reflect.jvm.internal.impl.name.f.identifier(str));
            Intrinsics.checkNotNullExpressionValue(cVarChild, "ANNOTATION_PACKAGE_FQ_NA…e.identifier(simpleName))");
            return cVarChild;
        }

        public final kotlin.reflect.jvm.internal.impl.name.c b(String str) {
            kotlin.reflect.jvm.internal.impl.name.c cVarChild = g.COLLECTIONS_PACKAGE_FQ_NAME.child(kotlin.reflect.jvm.internal.impl.name.f.identifier(str));
            Intrinsics.checkNotNullExpressionValue(cVarChild, "COLLECTIONS_PACKAGE_FQ_N…e.identifier(simpleName))");
            return cVarChild;
        }

        public final kotlin.reflect.jvm.internal.impl.name.c c(String str) {
            kotlin.reflect.jvm.internal.impl.name.c cVarChild = g.BUILT_INS_PACKAGE_FQ_NAME.child(kotlin.reflect.jvm.internal.impl.name.f.identifier(str));
            Intrinsics.checkNotNullExpressionValue(cVarChild, "BUILT_INS_PACKAGE_FQ_NAM…e.identifier(simpleName))");
            return cVarChild;
        }

        public final kotlin.reflect.jvm.internal.impl.name.d d(String str) {
            kotlin.reflect.jvm.internal.impl.name.d unsafe = c(str).toUnsafe();
            Intrinsics.checkNotNullExpressionValue(unsafe, "fqName(simpleName).toUnsafe()");
            return unsafe;
        }

        public final kotlin.reflect.jvm.internal.impl.name.c e(String str) {
            kotlin.reflect.jvm.internal.impl.name.c cVarChild = g.KOTLIN_INTERNAL_FQ_NAME.child(kotlin.reflect.jvm.internal.impl.name.f.identifier(str));
            Intrinsics.checkNotNullExpressionValue(cVarChild, "KOTLIN_INTERNAL_FQ_NAME.…e.identifier(simpleName))");
            return cVarChild;
        }

        public final kotlin.reflect.jvm.internal.impl.name.d f(String str) {
            kotlin.reflect.jvm.internal.impl.name.d unsafe = g.RANGES_PACKAGE_FQ_NAME.child(kotlin.reflect.jvm.internal.impl.name.f.identifier(str)).toUnsafe();
            Intrinsics.checkNotNullExpressionValue(unsafe, "RANGES_PACKAGE_FQ_NAME.c…r(simpleName)).toUnsafe()");
            return unsafe;
        }
    }

    static {
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier = kotlin.reflect.jvm.internal.impl.name.f.identifier("field");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier, "identifier(\"field\")");
        BACKING_FIELD = fVarIdentifier;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier2 = kotlin.reflect.jvm.internal.impl.name.f.identifier("value");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier2, "identifier(\"value\")");
        DEFAULT_VALUE_PARAMETER = fVarIdentifier2;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier3 = kotlin.reflect.jvm.internal.impl.name.f.identifier("values");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier3, "identifier(\"values\")");
        ENUM_VALUES = fVarIdentifier3;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier4 = kotlin.reflect.jvm.internal.impl.name.f.identifier("entries");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier4, "identifier(\"entries\")");
        ENUM_ENTRIES = fVarIdentifier4;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier5 = kotlin.reflect.jvm.internal.impl.name.f.identifier("valueOf");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier5, "identifier(\"valueOf\")");
        ENUM_VALUE_OF = fVarIdentifier5;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier6 = kotlin.reflect.jvm.internal.impl.name.f.identifier("copy");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier6, "identifier(\"copy\")");
        DATA_CLASS_COPY = fVarIdentifier6;
        DATA_CLASS_COMPONENT_PREFIX = "component";
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier7 = kotlin.reflect.jvm.internal.impl.name.f.identifier("hashCode");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier7, "identifier(\"hashCode\")");
        HASHCODE_NAME = fVarIdentifier7;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier8 = kotlin.reflect.jvm.internal.impl.name.f.identifier(ru.ok.android.sdk.d.PARAM_CODE);
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier8, "identifier(\"code\")");
        CHAR_CODE = fVarIdentifier8;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier9 = kotlin.reflect.jvm.internal.impl.name.f.identifier("nextChar");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier9, "identifier(\"nextChar\")");
        NEXT_CHAR = fVarIdentifier9;
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier10 = kotlin.reflect.jvm.internal.impl.name.f.identifier("count");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier10, "identifier(\"count\")");
        CONTEXT_FUNCTION_TYPE_PARAMETER_COUNT_NAME = fVarIdentifier10;
        DYNAMIC_FQ_NAME = new kotlin.reflect.jvm.internal.impl.name.c("<dynamic>");
        kotlin.reflect.jvm.internal.impl.name.c cVar = new kotlin.reflect.jvm.internal.impl.name.c("kotlin.coroutines");
        COROUTINES_PACKAGE_FQ_NAME = cVar;
        COROUTINES_JVM_INTERNAL_PACKAGE_FQ_NAME = new kotlin.reflect.jvm.internal.impl.name.c("kotlin.coroutines.jvm.internal");
        COROUTINES_INTRINSICS_PACKAGE_FQ_NAME = new kotlin.reflect.jvm.internal.impl.name.c("kotlin.coroutines.intrinsics");
        kotlin.reflect.jvm.internal.impl.name.c cVarChild = cVar.child(kotlin.reflect.jvm.internal.impl.name.f.identifier("Continuation"));
        Intrinsics.checkNotNullExpressionValue(cVarChild, "COROUTINES_PACKAGE_FQ_NA…entifier(\"Continuation\"))");
        CONTINUATION_INTERFACE_FQ_NAME = cVarChild;
        RESULT_FQ_NAME = new kotlin.reflect.jvm.internal.impl.name.c("kotlin.Result");
        kotlin.reflect.jvm.internal.impl.name.c cVar2 = new kotlin.reflect.jvm.internal.impl.name.c("kotlin.reflect");
        KOTLIN_REFLECT_FQ_NAME = cVar2;
        PREFIXES = f0.listOf((Object[]) new String[]{"KProperty", "KMutableProperty", "KFunction", "KSuspendFunction"});
        kotlin.reflect.jvm.internal.impl.name.f fVarIdentifier11 = kotlin.reflect.jvm.internal.impl.name.f.identifier("kotlin");
        Intrinsics.checkNotNullExpressionValue(fVarIdentifier11, "identifier(\"kotlin\")");
        BUILT_INS_PACKAGE_NAME = fVarIdentifier11;
        kotlin.reflect.jvm.internal.impl.name.c cVar3 = kotlin.reflect.jvm.internal.impl.name.c.topLevel(fVarIdentifier11);
        Intrinsics.checkNotNullExpressionValue(cVar3, "topLevel(BUILT_INS_PACKAGE_NAME)");
        BUILT_INS_PACKAGE_FQ_NAME = cVar3;
        kotlin.reflect.jvm.internal.impl.name.c cVarChild2 = cVar3.child(kotlin.reflect.jvm.internal.impl.name.f.identifier("annotation"));
        Intrinsics.checkNotNullExpressionValue(cVarChild2, "BUILT_INS_PACKAGE_FQ_NAM…identifier(\"annotation\"))");
        ANNOTATION_PACKAGE_FQ_NAME = cVarChild2;
        kotlin.reflect.jvm.internal.impl.name.c cVarChild3 = cVar3.child(kotlin.reflect.jvm.internal.impl.name.f.identifier("collections"));
        Intrinsics.checkNotNullExpressionValue(cVarChild3, "BUILT_INS_PACKAGE_FQ_NAM…dentifier(\"collections\"))");
        COLLECTIONS_PACKAGE_FQ_NAME = cVarChild3;
        kotlin.reflect.jvm.internal.impl.name.c cVarChild4 = cVar3.child(kotlin.reflect.jvm.internal.impl.name.f.identifier("ranges"));
        Intrinsics.checkNotNullExpressionValue(cVarChild4, "BUILT_INS_PACKAGE_FQ_NAM…ame.identifier(\"ranges\"))");
        RANGES_PACKAGE_FQ_NAME = cVarChild4;
        kotlin.reflect.jvm.internal.impl.name.c cVarChild5 = cVar3.child(kotlin.reflect.jvm.internal.impl.name.f.identifier("text"));
        Intrinsics.checkNotNullExpressionValue(cVarChild5, "BUILT_INS_PACKAGE_FQ_NAM…(Name.identifier(\"text\"))");
        TEXT_PACKAGE_FQ_NAME = cVarChild5;
        kotlin.reflect.jvm.internal.impl.name.c cVarChild6 = cVar3.child(kotlin.reflect.jvm.internal.impl.name.f.identifier(TapjoyConstants.LOG_LEVEL_INTERNAL));
        Intrinsics.checkNotNullExpressionValue(cVarChild6, "BUILT_INS_PACKAGE_FQ_NAM…e.identifier(\"internal\"))");
        KOTLIN_INTERNAL_FQ_NAME = cVarChild6;
        f30693a = new kotlin.reflect.jvm.internal.impl.name.c("error.NonExistentClass");
        BUILT_INS_PACKAGE_FQ_NAMES = m1.setOf((Object[]) new kotlin.reflect.jvm.internal.impl.name.c[]{cVar3, cVarChild3, cVarChild4, cVarChild2, cVar2, cVarChild6, cVar});
    }

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.b getFunctionClassId(int i10) {
        return new kotlin.reflect.jvm.internal.impl.name.b(BUILT_INS_PACKAGE_FQ_NAME, kotlin.reflect.jvm.internal.impl.name.f.identifier(getFunctionName(i10)));
    }

    @NotNull
    public static final String getFunctionName(int i10) {
        return "Function" + i10;
    }

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.c getPrimitiveFqName(@NotNull PrimitiveType primitiveType) {
        Intrinsics.checkNotNullParameter(primitiveType, "primitiveType");
        kotlin.reflect.jvm.internal.impl.name.c cVarChild = BUILT_INS_PACKAGE_FQ_NAME.child(primitiveType.getTypeName());
        Intrinsics.checkNotNullExpressionValue(cVarChild, "BUILT_INS_PACKAGE_FQ_NAM…d(primitiveType.typeName)");
        return cVarChild;
    }

    @NotNull
    public static final String getSuspendFunctionName(int i10) {
        return FunctionClassKind.SuspendFunction.getClassNamePrefix() + i10;
    }

    public static final boolean isPrimitiveArray(@NotNull kotlin.reflect.jvm.internal.impl.name.d arrayFqName) {
        Intrinsics.checkNotNullParameter(arrayFqName, "arrayFqName");
        return a.arrayClassFqNameToPrimitiveType.get(arrayFqName) != null;
    }
}
