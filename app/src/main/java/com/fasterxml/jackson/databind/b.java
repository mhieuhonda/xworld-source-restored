package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.introspect.AnnotatedConstructor;
import com.fasterxml.jackson.databind.introspect.AnnotatedField;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.introspect.p;
import com.fasterxml.jackson.databind.type.TypeBindings;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import java.util.Set;
import r7.e;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b {
    protected final JavaType _type;

    public b(JavaType javaType) {
        this._type = javaType;
    }

    @Deprecated
    public abstract TypeBindings bindingsForBeanType();

    public abstract AnnotatedMember findAnyGetter();

    @Deprecated
    public AnnotatedMethod findAnySetter() {
        AnnotatedMember annotatedMemberFindAnySetterAccessor = findAnySetterAccessor();
        if (annotatedMemberFindAnySetterAccessor instanceof AnnotatedMethod) {
            return (AnnotatedMethod) annotatedMemberFindAnySetterAccessor;
        }
        return null;
    }

    public abstract AnnotatedMember findAnySetterAccessor();

    @Deprecated
    public AnnotatedMember findAnySetterField() {
        AnnotatedMember annotatedMemberFindAnySetterAccessor = findAnySetterAccessor();
        if (annotatedMemberFindAnySetterAccessor instanceof AnnotatedField) {
            return annotatedMemberFindAnySetterAccessor;
        }
        return null;
    }

    @Deprecated
    public abstract Map<String, AnnotatedMember> findBackReferenceProperties();

    public abstract List<com.fasterxml.jackson.databind.introspect.k> findBackReferences();

    public String findClassDescription() {
        return null;
    }

    public abstract AnnotatedConstructor findDefaultConstructor();

    public abstract Class<?>[] findDefaultViews();

    public abstract com.fasterxml.jackson.databind.util.i findDeserializationConverter();

    public abstract JsonFormat.Value findExpectedFormat(JsonFormat.Value value);

    @Deprecated
    public abstract Method findFactoryMethod(Class<?>... clsArr);

    public abstract Map<Object, AnnotatedMember> findInjectables();

    public AnnotatedMember findJsonKeyAccessor() {
        return null;
    }

    public abstract AnnotatedMember findJsonValueAccessor();

    @Deprecated
    public abstract AnnotatedMethod findJsonValueMethod();

    public abstract AnnotatedMethod findMethod(String str, Class<?>[] clsArr);

    public abstract Class<?> findPOJOBuilder();

    public abstract e.a findPOJOBuilderConfig();

    public abstract List<com.fasterxml.jackson.databind.introspect.k> findProperties();

    public abstract JsonInclude.Value findPropertyInclusion(JsonInclude.Value value);

    public abstract com.fasterxml.jackson.databind.util.i findSerializationConverter();

    @Deprecated
    public abstract Constructor<?> findSingleArgConstructor(Class<?>... clsArr);

    public Class<?> getBeanClass() {
        return this._type.getRawClass();
    }

    public abstract com.fasterxml.jackson.databind.util.a getClassAnnotations();

    public abstract com.fasterxml.jackson.databind.introspect.c getClassInfo();

    public abstract List<AnnotatedConstructor> getConstructors();

    public abstract List<com.fasterxml.jackson.databind.introspect.b> getConstructorsWithMode();

    public abstract List<AnnotatedMethod> getFactoryMethods();

    public abstract List<com.fasterxml.jackson.databind.introspect.b> getFactoryMethodsWithMode();

    public abstract Set<String> getIgnoredPropertyNames();

    public abstract p getObjectIdInfo();

    public JavaType getType() {
        return this._type;
    }

    public abstract boolean hasKnownClassAnnotations();

    public abstract Object instantiateBean(boolean z10);

    public boolean isNonStaticInnerClass() {
        return getClassInfo().isNonStaticInnerClass();
    }

    @Deprecated
    public abstract JavaType resolveType(Type type);
}
