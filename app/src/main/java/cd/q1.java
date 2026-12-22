package cd;

import ad.f;
import ad.o;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class q1 implements ad.f {

    @NotNull
    public static final q1 INSTANCE = new q1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ad.n f16663a = o.d.INSTANCE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f16664b = "kotlin.Nothing";

    public final Void a() {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    public boolean equals(Object obj) {
        return this == obj;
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
    public ad.n getKind() {
        return f16663a;
    }

    @Override // ad.f
    @NotNull
    public String getSerialName() {
        return f16664b;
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
        return "NothingSerialDescriptor";
    }
}
