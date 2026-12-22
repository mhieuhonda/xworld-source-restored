package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.util.Collection;
import java.util.List;
import kotlin.collections.f0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class u extends n implements hc.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.name.c f31034a;

    public u(@NotNull kotlin.reflect.jvm.internal.impl.name.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        this.f31034a = fqName;
    }

    public boolean equals(Object obj) {
        return (obj instanceof u) && Intrinsics.areEqual(getFqName(), ((u) obj).getFqName());
    }

    @Override // hc.u, hc.d
    public hc.a findAnnotation(@NotNull kotlin.reflect.jvm.internal.impl.name.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return null;
    }

    @Override // hc.u
    @NotNull
    public Collection<hc.g> getClasses(@NotNull Function1<? super kotlin.reflect.jvm.internal.impl.name.f, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return f0.emptyList();
    }

    @Override // hc.u
    @NotNull
    public kotlin.reflect.jvm.internal.impl.name.c getFqName() {
        return this.f31034a;
    }

    @Override // hc.u
    @NotNull
    public Collection<hc.u> getSubPackages() {
        return f0.emptyList();
    }

    public int hashCode() {
        return getFqName().hashCode();
    }

    @Override // hc.u, hc.d
    public boolean isDeprecatedInJavaDoc() {
        return false;
    }

    @NotNull
    public String toString() {
        return u.class.getName() + ": " + getFqName();
    }

    @Override // hc.u, hc.d
    @NotNull
    public List<hc.a> getAnnotations() {
        return f0.emptyList();
    }
}
