package cd;

import ad.f;
import ad.o;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class j1 implements ad.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ad.f f16636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ad.f f16637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f16638d;

    public /* synthetic */ j1(String str, ad.f fVar, ad.f fVar2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, fVar, fVar2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j1)) {
            return false;
        }
        j1 j1Var = (j1) obj;
        return Intrinsics.areEqual(getSerialName(), j1Var.getSerialName()) && Intrinsics.areEqual(this.f16636b, j1Var.f16636b) && Intrinsics.areEqual(this.f16637c, j1Var.f16637c);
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

    @Override // ad.f
    @NotNull
    public ad.f getElementDescriptor(int i10) {
        if (i10 >= 0) {
            int i11 = i10 % 2;
            if (i11 == 0) {
                return this.f16636b;
            }
            if (i11 == 1) {
                return this.f16637c;
            }
            throw new IllegalStateException("Unreached");
        }
        throw new IllegalArgumentException(("Illegal index " + i10 + ", " + getSerialName() + " expects only non-negative indices").toString());
    }

    @Override // ad.f
    public int getElementIndex(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Integer intOrNull = kotlin.text.y.toIntOrNull(name);
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        throw new IllegalArgumentException(name + " is not a valid map index");
    }

    @Override // ad.f
    @NotNull
    public String getElementName(int i10) {
        return String.valueOf(i10);
    }

    @Override // ad.f
    public int getElementsCount() {
        return this.f16638d;
    }

    @NotNull
    public final ad.f getKeyDescriptor() {
        return this.f16636b;
    }

    @Override // ad.f
    @NotNull
    public ad.n getKind() {
        return o.c.INSTANCE;
    }

    @Override // ad.f
    @NotNull
    public String getSerialName() {
        return this.f16635a;
    }

    @NotNull
    public final ad.f getValueDescriptor() {
        return this.f16637c;
    }

    public int hashCode() {
        return (((getSerialName().hashCode() * 31) + this.f16636b.hashCode()) * 31) + this.f16637c.hashCode();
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
        return getSerialName() + '(' + this.f16636b + ", " + this.f16637c + ')';
    }

    public j1(String str, ad.f fVar, ad.f fVar2) {
        this.f16635a = str;
        this.f16636b = fVar;
        this.f16637c = fVar2;
        this.f16638d = 2;
    }
}
