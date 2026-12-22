package ad;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f215b;

    @NotNull
    public final kotlin.reflect.d kClass;

    public c(@NotNull f original, @NotNull kotlin.reflect.d kClass) {
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        this.f214a = original;
        this.kClass = kClass;
        this.f215b = original.getSerialName() + '<' + kClass.getSimpleName() + '>';
    }

    public boolean equals(Object obj) {
        c cVar = obj instanceof c ? (c) obj : null;
        return cVar != null && Intrinsics.areEqual(this.f214a, cVar.f214a) && Intrinsics.areEqual(cVar.kClass, this.kClass);
    }

    @Override // ad.f
    @NotNull
    public List<Annotation> getAnnotations() {
        return this.f214a.getAnnotations();
    }

    @Override // ad.f
    @NotNull
    public List<Annotation> getElementAnnotations(int i10) {
        return this.f214a.getElementAnnotations(i10);
    }

    @Override // ad.f
    @NotNull
    public f getElementDescriptor(int i10) {
        return this.f214a.getElementDescriptor(i10);
    }

    @Override // ad.f
    public int getElementIndex(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f214a.getElementIndex(name);
    }

    @Override // ad.f
    @NotNull
    public String getElementName(int i10) {
        return this.f214a.getElementName(i10);
    }

    @Override // ad.f
    public int getElementsCount() {
        return this.f214a.getElementsCount();
    }

    @Override // ad.f
    @NotNull
    public n getKind() {
        return this.f214a.getKind();
    }

    @Override // ad.f
    @NotNull
    public String getSerialName() {
        return this.f215b;
    }

    public int hashCode() {
        return (this.kClass.hashCode() * 31) + getSerialName().hashCode();
    }

    @Override // ad.f
    public boolean isElementOptional(int i10) {
        return this.f214a.isElementOptional(i10);
    }

    @Override // ad.f
    public boolean isInline() {
        return this.f214a.isInline();
    }

    @Override // ad.f
    public boolean isNullable() {
        return this.f214a.isNullable();
    }

    @NotNull
    public String toString() {
        return "ContextDescriptor(kClass: " + this.kClass + ", original: " + this.f214a + ')';
    }
}
