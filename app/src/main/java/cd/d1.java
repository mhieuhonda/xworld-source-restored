package cd;

import ad.f;
import ad.o;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d1 implements ad.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ad.f f16579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16580b;

    public /* synthetic */ d1(ad.f fVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d1)) {
            return false;
        }
        d1 d1Var = (d1) obj;
        return Intrinsics.areEqual(this.f16579a, d1Var.f16579a) && Intrinsics.areEqual(getSerialName(), d1Var.getSerialName());
    }

    @Override // ad.f
    @NotNull
    public List<Annotation> getAnnotations() {
        return f.a.getAnnotations(this);
    }

    @Override // ad.f
    @NotNull
    public List<Annotation> getElementAnnotations(int i10) {
        if (i10 >= 0) {
            return kotlin.collections.f0.emptyList();
        }
        throw new IllegalArgumentException(("Illegal index " + i10 + ", " + getSerialName() + " expects only non-negative indices").toString());
    }

    @NotNull
    public final ad.f getElementDescriptor() {
        return this.f16579a;
    }

    @Override // ad.f
    public int getElementIndex(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Integer intOrNull = kotlin.text.y.toIntOrNull(name);
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        throw new IllegalArgumentException(name + " is not a valid list index");
    }

    @Override // ad.f
    @NotNull
    public String getElementName(int i10) {
        return String.valueOf(i10);
    }

    @Override // ad.f
    public int getElementsCount() {
        return this.f16580b;
    }

    @Override // ad.f
    @NotNull
    public ad.n getKind() {
        return o.b.INSTANCE;
    }

    @Override // ad.f
    @NotNull
    public abstract /* synthetic */ String getSerialName();

    public int hashCode() {
        return (this.f16579a.hashCode() * 31) + getSerialName().hashCode();
    }

    @Override // ad.f
    public boolean isElementOptional(int i10) {
        if (i10 >= 0) {
            return false;
        }
        throw new IllegalArgumentException(("Illegal index " + i10 + ", " + getSerialName() + " expects only non-negative indices").toString());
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
        return getSerialName() + '(' + this.f16579a + ')';
    }

    public d1(ad.f fVar) {
        this.f16579a = fVar;
        this.f16580b = 1;
    }

    @Override // ad.f
    @NotNull
    public ad.f getElementDescriptor(int i10) {
        if (i10 >= 0) {
            return this.f16579a;
        }
        throw new IllegalArgumentException(("Illegal index " + i10 + ", " + getSerialName() + " expects only non-negative indices").toString());
    }
}
