package cd;

import ad.f;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class n2 implements ad.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ad.e f16650b;

    public n2(@NotNull String serialName, @NotNull ad.e kind) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.f16649a = serialName;
        this.f16650b = kind;
    }

    private final Void a() {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n2)) {
            return false;
        }
        n2 n2Var = (n2) obj;
        return Intrinsics.areEqual(getSerialName(), n2Var.getSerialName()) && Intrinsics.areEqual(getKind(), n2Var.getKind());
    }

    @Override // ad.f
    @NotNull
    public List<Annotation> getAnnotations() {
        return f.a.getAnnotations(this);
    }

    @Override // ad.f
    @NotNull
    public List<Annotation> getElementAnnotations(int i10) {
        a();
        throw new KotlinNothingValueException();
    }

    @Override // ad.f
    @NotNull
    public ad.f getElementDescriptor(int i10) {
        a();
        throw new KotlinNothingValueException();
    }

    @Override // ad.f
    public int getElementIndex(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        a();
        throw new KotlinNothingValueException();
    }

    @Override // ad.f
    @NotNull
    public String getElementName(int i10) {
        a();
        throw new KotlinNothingValueException();
    }

    @Override // ad.f
    public int getElementsCount() {
        return 0;
    }

    @Override // ad.f
    @NotNull
    public String getSerialName() {
        return this.f16649a;
    }

    public int hashCode() {
        return getSerialName().hashCode() + (getKind().hashCode() * 31);
    }

    @Override // ad.f
    public boolean isElementOptional(int i10) {
        a();
        throw new KotlinNothingValueException();
    }

    @Override // ad.f
    public boolean isInline() {
        return f.a.isInline(this);
    }

    @Override // ad.f
    public boolean isNullable() {
        return f.a.isNullable(this);
    }

    @NotNull
    public String toString() {
        return "PrimitiveDescriptor(" + getSerialName() + ')';
    }

    @Override // ad.f
    @NotNull
    public ad.e getKind() {
        return this.f16650b;
    }
}
