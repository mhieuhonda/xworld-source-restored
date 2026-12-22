package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.i;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.c0;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeResolver;
import kotlin.reflect.jvm.internal.impl.load.java.r;
import kotlin.reflect.jvm.internal.impl.storage.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f31170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f31171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f31172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f31173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final JavaTypeResolver f31174e;

    public d(@NotNull a components, @NotNull g typeParameterResolver, @NotNull i delegateForDefaultTypeQualifiers) {
        Intrinsics.checkNotNullParameter(components, "components");
        Intrinsics.checkNotNullParameter(typeParameterResolver, "typeParameterResolver");
        Intrinsics.checkNotNullParameter(delegateForDefaultTypeQualifiers, "delegateForDefaultTypeQualifiers");
        this.f31170a = components;
        this.f31171b = typeParameterResolver;
        this.f31172c = delegateForDefaultTypeQualifiers;
        this.f31173d = delegateForDefaultTypeQualifiers;
        this.f31174e = new JavaTypeResolver(this, typeParameterResolver);
    }

    @NotNull
    public final a getComponents() {
        return this.f31170a;
    }

    public final r getDefaultTypeQualifiers() {
        return (r) this.f31173d.getValue();
    }

    @NotNull
    public final i getDelegateForDefaultTypeQualifiers$descriptors_jvm() {
        return this.f31172c;
    }

    @NotNull
    public final c0 getModule() {
        return this.f31170a.getModule();
    }

    @NotNull
    public final m getStorageManager() {
        return this.f31170a.getStorageManager();
    }

    @NotNull
    public final g getTypeParameterResolver() {
        return this.f31171b;
    }

    @NotNull
    public final JavaTypeResolver getTypeResolver() {
        return this.f31174e;
    }
}
