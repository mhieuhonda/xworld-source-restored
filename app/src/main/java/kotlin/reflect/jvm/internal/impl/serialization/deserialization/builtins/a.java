package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import he.e;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.f;
import kotlin.text.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends rc.a {

    @NotNull
    public static final a INSTANCE = new a();

    /* JADX WARN: Illegal instructions before constructor call */
    public a() {
        f fVarNewInstance = f.newInstance();
        jc.b.registerAllExtensions(fVarNewInstance);
        Intrinsics.checkNotNullExpressionValue(fVarNewInstance, "newInstance().apply(Buil…f::registerAllExtensions)");
        GeneratedMessageLite.f packageFqName = jc.b.packageFqName;
        Intrinsics.checkNotNullExpressionValue(packageFqName, "packageFqName");
        GeneratedMessageLite.f constructorAnnotation = jc.b.constructorAnnotation;
        Intrinsics.checkNotNullExpressionValue(constructorAnnotation, "constructorAnnotation");
        GeneratedMessageLite.f classAnnotation = jc.b.classAnnotation;
        Intrinsics.checkNotNullExpressionValue(classAnnotation, "classAnnotation");
        GeneratedMessageLite.f functionAnnotation = jc.b.functionAnnotation;
        Intrinsics.checkNotNullExpressionValue(functionAnnotation, "functionAnnotation");
        GeneratedMessageLite.f propertyAnnotation = jc.b.propertyAnnotation;
        Intrinsics.checkNotNullExpressionValue(propertyAnnotation, "propertyAnnotation");
        GeneratedMessageLite.f propertyGetterAnnotation = jc.b.propertyGetterAnnotation;
        Intrinsics.checkNotNullExpressionValue(propertyGetterAnnotation, "propertyGetterAnnotation");
        GeneratedMessageLite.f propertySetterAnnotation = jc.b.propertySetterAnnotation;
        Intrinsics.checkNotNullExpressionValue(propertySetterAnnotation, "propertySetterAnnotation");
        GeneratedMessageLite.f enumEntryAnnotation = jc.b.enumEntryAnnotation;
        Intrinsics.checkNotNullExpressionValue(enumEntryAnnotation, "enumEntryAnnotation");
        GeneratedMessageLite.f compileTimeValue = jc.b.compileTimeValue;
        Intrinsics.checkNotNullExpressionValue(compileTimeValue, "compileTimeValue");
        GeneratedMessageLite.f parameterAnnotation = jc.b.parameterAnnotation;
        Intrinsics.checkNotNullExpressionValue(parameterAnnotation, "parameterAnnotation");
        GeneratedMessageLite.f typeAnnotation = jc.b.typeAnnotation;
        Intrinsics.checkNotNullExpressionValue(typeAnnotation, "typeAnnotation");
        GeneratedMessageLite.f typeParameterAnnotation = jc.b.typeParameterAnnotation;
        Intrinsics.checkNotNullExpressionValue(typeParameterAnnotation, "typeParameterAnnotation");
        super(fVarNewInstance, packageFqName, constructorAnnotation, classAnnotation, functionAnnotation, null, propertyAnnotation, propertyGetterAnnotation, propertySetterAnnotation, null, null, null, enumEntryAnnotation, compileTimeValue, parameterAnnotation, typeAnnotation, typeParameterAnnotation);
    }

    public final String a(kotlin.reflect.jvm.internal.impl.name.c cVar) {
        if (cVar.isRoot()) {
            return "default-package";
        }
        String strAsString = cVar.shortName().asString();
        Intrinsics.checkNotNullExpressionValue(strAsString, "fqName.shortName().asString()");
        return strAsString;
    }

    @NotNull
    public final String getBuiltInsFileName(@NotNull kotlin.reflect.jvm.internal.impl.name.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return a(fqName) + ".kotlin_builtins";
    }

    @NotNull
    public final String getBuiltInsFilePath(@NotNull kotlin.reflect.jvm.internal.impl.name.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        StringBuilder sb2 = new StringBuilder();
        String strAsString = fqName.asString();
        Intrinsics.checkNotNullExpressionValue(strAsString, "fqName.asString()");
        sb2.append(z.replace$default(strAsString, e.EXTENSION_SEPARATOR, '/', false, 4, (Object) null));
        sb2.append('/');
        sb2.append(getBuiltInsFileName(fqName));
        return sb2.toString();
    }
}
