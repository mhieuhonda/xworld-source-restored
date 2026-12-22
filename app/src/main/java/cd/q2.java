package cd;

import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class q2 implements ad.f, n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ad.f f16665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f16666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f16667c;

    public q2(@NotNull ad.f original) {
        Intrinsics.checkNotNullParameter(original, "original");
        this.f16665a = original;
        this.f16666b = original.getSerialName() + '?';
        this.f16667c = b2.cachedSerialNames(original);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q2) && Intrinsics.areEqual(this.f16665a, ((q2) obj).f16665a);
    }

    @Override // ad.f
    @NotNull
    public List<Annotation> getAnnotations() {
        return this.f16665a.getAnnotations();
    }

    @Override // ad.f
    @NotNull
    public List<Annotation> getElementAnnotations(int i10) {
        return this.f16665a.getElementAnnotations(i10);
    }

    @Override // ad.f
    @NotNull
    public ad.f getElementDescriptor(int i10) {
        return this.f16665a.getElementDescriptor(i10);
    }

    @Override // ad.f
    public int getElementIndex(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f16665a.getElementIndex(name);
    }

    @Override // ad.f
    @NotNull
    public String getElementName(int i10) {
        return this.f16665a.getElementName(i10);
    }

    @Override // ad.f
    public int getElementsCount() {
        return this.f16665a.getElementsCount();
    }

    @Override // ad.f
    @NotNull
    public ad.n getKind() {
        return this.f16665a.getKind();
    }

    @NotNull
    public final ad.f getOriginal$kotlinx_serialization_core() {
        return this.f16665a;
    }

    @Override // ad.f
    @NotNull
    public String getSerialName() {
        return this.f16666b;
    }

    @Override // cd.n
    @NotNull
    public Set<String> getSerialNames() {
        return this.f16667c;
    }

    public int hashCode() {
        return this.f16665a.hashCode() * 31;
    }

    @Override // ad.f
    public boolean isElementOptional(int i10) {
        return this.f16665a.isElementOptional(i10);
    }

    @Override // ad.f
    public boolean isInline() {
        return this.f16665a.isInline();
    }

    @Override // ad.f
    public boolean isNullable() {
        return true;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f16665a);
        sb2.append('?');
        return sb2.toString();
    }
}
