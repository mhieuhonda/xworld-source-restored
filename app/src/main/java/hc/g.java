package hc;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface g extends i, s, z {
    @Override // hc.i, hc.d
    /* synthetic */ a findAnnotation(@NotNull kotlin.reflect.jvm.internal.impl.name.c cVar);

    @Override // hc.i, hc.d
    @NotNull
    /* synthetic */ Collection getAnnotations();

    @NotNull
    Collection<k> getConstructors();

    @NotNull
    Collection<n> getFields();

    kotlin.reflect.jvm.internal.impl.name.c getFqName();

    @NotNull
    Collection<kotlin.reflect.jvm.internal.impl.name.f> getInnerClassNames();

    LightClassOriginKind getLightClassOriginKind();

    @NotNull
    Collection<r> getMethods();

    @Override // hc.i, hc.t
    @NotNull
    /* synthetic */ kotlin.reflect.jvm.internal.impl.name.f getName();

    g getOuterClass();

    @NotNull
    Collection<j> getPermittedTypes();

    @NotNull
    Collection<w> getRecordComponents();

    @NotNull
    Collection<j> getSupertypes();

    @Override // hc.z
    @NotNull
    /* synthetic */ List getTypeParameters();

    @Override // hc.s
    @NotNull
    /* synthetic */ f1 getVisibility();

    boolean hasDefaultConstructor();

    @Override // hc.s
    /* synthetic */ boolean isAbstract();

    boolean isAnnotationType();

    @Override // hc.i, hc.d
    /* synthetic */ boolean isDeprecatedInJavaDoc();

    boolean isEnum();

    @Override // hc.s
    /* synthetic */ boolean isFinal();

    boolean isInterface();

    boolean isRecord();

    boolean isSealed();

    @Override // hc.s
    /* synthetic */ boolean isStatic();
}
