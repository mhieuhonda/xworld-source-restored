package kotlin.reflect.jvm.internal.impl.load.java;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
public abstract class t {
    public static final kotlin.reflect.jvm.internal.impl.name.f DEFAULT_ANNOTATION_MEMBER_NAME;
    public static final kotlin.reflect.jvm.internal.impl.name.c DEPRECATED_ANNOTATION;
    public static final kotlin.reflect.jvm.internal.impl.name.c DOCUMENTED_ANNOTATION;
    public static final kotlin.reflect.jvm.internal.impl.name.c ELEMENT_TYPE_ENUM;
    public static final kotlin.reflect.jvm.internal.impl.name.c ENHANCED_MUTABILITY_ANNOTATION;
    public static final kotlin.reflect.jvm.internal.impl.name.c ENHANCED_NULLABILITY_ANNOTATION;
    public static final kotlin.reflect.jvm.internal.impl.name.c JETBRAINS_MUTABLE_ANNOTATION;
    public static final kotlin.reflect.jvm.internal.impl.name.c JETBRAINS_NOT_NULL_ANNOTATION;
    public static final kotlin.reflect.jvm.internal.impl.name.c JETBRAINS_NULLABLE_ANNOTATION;
    public static final kotlin.reflect.jvm.internal.impl.name.c JETBRAINS_READONLY_ANNOTATION;
    public static final kotlin.reflect.jvm.internal.impl.name.c KOTLIN_JVM_INTERNAL;
    public static final String METADATA_DESC;
    public static final kotlin.reflect.jvm.internal.impl.name.c METADATA_FQ_NAME;
    public static final kotlin.reflect.jvm.internal.impl.name.c MUTABLE_ANNOTATION;
    public static final kotlin.reflect.jvm.internal.impl.name.c PURELY_IMPLEMENTS_ANNOTATION;
    public static final kotlin.reflect.jvm.internal.impl.name.c READONLY_ANNOTATION;
    public static final kotlin.reflect.jvm.internal.impl.name.c REPEATABLE_ANNOTATION;
    public static final kotlin.reflect.jvm.internal.impl.name.c RETENTION_ANNOTATION;
    public static final kotlin.reflect.jvm.internal.impl.name.c RETENTION_POLICY_ENUM;
    public static final String SERIALIZED_IR_DESC;
    public static final kotlin.reflect.jvm.internal.impl.name.c SERIALIZED_IR_FQ_NAME;
    public static final kotlin.reflect.jvm.internal.impl.name.c TARGET_ANNOTATION;

    static {
        kotlin.reflect.jvm.internal.impl.name.c cVar = new kotlin.reflect.jvm.internal.impl.name.c("kotlin.Metadata");
        METADATA_FQ_NAME = cVar;
        METADATA_DESC = "L" + pc.d.byFqNameWithoutInnerClasses(cVar).getInternalName() + ";";
        DEFAULT_ANNOTATION_MEMBER_NAME = kotlin.reflect.jvm.internal.impl.name.f.identifier("value");
        TARGET_ANNOTATION = new kotlin.reflect.jvm.internal.impl.name.c(Target.class.getName());
        ELEMENT_TYPE_ENUM = new kotlin.reflect.jvm.internal.impl.name.c(ElementType.class.getName());
        RETENTION_ANNOTATION = new kotlin.reflect.jvm.internal.impl.name.c(Retention.class.getName());
        RETENTION_POLICY_ENUM = new kotlin.reflect.jvm.internal.impl.name.c(RetentionPolicy.class.getName());
        DEPRECATED_ANNOTATION = new kotlin.reflect.jvm.internal.impl.name.c(Deprecated.class.getName());
        DOCUMENTED_ANNOTATION = new kotlin.reflect.jvm.internal.impl.name.c(Documented.class.getName());
        REPEATABLE_ANNOTATION = new kotlin.reflect.jvm.internal.impl.name.c("java.lang.annotation.Repeatable");
        JETBRAINS_NOT_NULL_ANNOTATION = new kotlin.reflect.jvm.internal.impl.name.c("org.jetbrains.annotations.NotNull");
        JETBRAINS_NULLABLE_ANNOTATION = new kotlin.reflect.jvm.internal.impl.name.c("org.jetbrains.annotations.Nullable");
        JETBRAINS_MUTABLE_ANNOTATION = new kotlin.reflect.jvm.internal.impl.name.c("org.jetbrains.annotations.Mutable");
        JETBRAINS_READONLY_ANNOTATION = new kotlin.reflect.jvm.internal.impl.name.c("org.jetbrains.annotations.ReadOnly");
        READONLY_ANNOTATION = new kotlin.reflect.jvm.internal.impl.name.c("kotlin.annotations.jvm.ReadOnly");
        MUTABLE_ANNOTATION = new kotlin.reflect.jvm.internal.impl.name.c("kotlin.annotations.jvm.Mutable");
        PURELY_IMPLEMENTS_ANNOTATION = new kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.PurelyImplements");
        KOTLIN_JVM_INTERNAL = new kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.internal");
        kotlin.reflect.jvm.internal.impl.name.c cVar2 = new kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.internal.SerializedIr");
        SERIALIZED_IR_FQ_NAME = cVar2;
        SERIALIZED_IR_DESC = "L" + pc.d.byFqNameWithoutInnerClasses(cVar2).getInternalName() + ";";
        ENHANCED_NULLABILITY_ANNOTATION = new kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.internal.EnhancedNullability");
        ENHANCED_MUTABILITY_ANNOTATION = new kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.internal.EnhancedMutability");
    }
}
