package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Collection;
import kotlin.collections.f0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends x implements hc.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type f31022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f31023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Collection f31024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f31025d;

    public j(@NotNull Type reflectType) {
        x xVarCreate;
        Intrinsics.checkNotNullParameter(reflectType, "reflectType");
        this.f31022a = reflectType;
        Type reflectType2 = getReflectType();
        if (!(reflectType2 instanceof GenericArrayType)) {
            if (reflectType2 instanceof Class) {
                Class cls = (Class) reflectType2;
                if (cls.isArray()) {
                    x.a aVar = x.Factory;
                    Class<?> componentType = cls.getComponentType();
                    Intrinsics.checkNotNullExpressionValue(componentType, "getComponentType()");
                    xVarCreate = aVar.create(componentType);
                }
            }
            throw new IllegalArgumentException("Not an array type (" + getReflectType().getClass() + "): " + getReflectType());
        }
        x.a aVar2 = x.Factory;
        Type genericComponentType = ((GenericArrayType) reflectType2).getGenericComponentType();
        Intrinsics.checkNotNullExpressionValue(genericComponentType, "genericComponentType");
        xVarCreate = aVar2.create(genericComponentType);
        this.f31023b = xVarCreate;
        this.f31024c = f0.emptyList();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x, hc.x, hc.d0, hc.d
    @NotNull
    public Collection<hc.a> getAnnotations() {
        return this.f31024c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x
    @NotNull
    public Type getReflectType() {
        return this.f31022a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x, hc.x, hc.d0, hc.d
    public boolean isDeprecatedInJavaDoc() {
        return this.f31025d;
    }

    @Override // hc.f
    @NotNull
    public x getComponentType() {
        return this.f31023b;
    }
}
