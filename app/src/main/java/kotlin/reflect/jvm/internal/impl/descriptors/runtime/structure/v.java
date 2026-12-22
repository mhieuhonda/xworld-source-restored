package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.util.Collection;
import kotlin.collections.f0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class v extends x implements hc.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f31035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Collection f31036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f31037c;

    public v(@NotNull Class<?> reflectType) {
        Intrinsics.checkNotNullParameter(reflectType, "reflectType");
        this.f31035a = reflectType;
        this.f31036b = f0.emptyList();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x, hc.x, hc.d0, hc.d
    @NotNull
    public Collection<hc.a> getAnnotations() {
        return this.f31036b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x
    @NotNull
    public Class<?> getReflectType() {
        return this.f31035a;
    }

    @Override // hc.v
    public PrimitiveType getType() {
        if (Intrinsics.areEqual(getReflectType(), Void.TYPE)) {
            return null;
        }
        return JvmPrimitiveType.get(getReflectType().getName()).getPrimitiveType();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x, hc.x, hc.d0, hc.d
    public boolean isDeprecatedInJavaDoc() {
        return this.f31037c;
    }
}
