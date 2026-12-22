package ad;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class p implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f237b;

    public p(@NotNull String serialName, @NotNull f original) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(original, "original");
        this.f236a = original;
        this.f237b = serialName;
    }

    @Override // ad.f
    @NotNull
    public List<Annotation> getAnnotations() {
        return this.f236a.getAnnotations();
    }

    @Override // ad.f
    @NotNull
    public List<Annotation> getElementAnnotations(int i10) {
        return this.f236a.getElementAnnotations(i10);
    }

    @Override // ad.f
    @NotNull
    public f getElementDescriptor(int i10) {
        return this.f236a.getElementDescriptor(i10);
    }

    @Override // ad.f
    public int getElementIndex(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f236a.getElementIndex(name);
    }

    @Override // ad.f
    @NotNull
    public String getElementName(int i10) {
        return this.f236a.getElementName(i10);
    }

    @Override // ad.f
    public int getElementsCount() {
        return this.f236a.getElementsCount();
    }

    @Override // ad.f
    @NotNull
    public n getKind() {
        return this.f236a.getKind();
    }

    @Override // ad.f
    @NotNull
    public String getSerialName() {
        return this.f237b;
    }

    @Override // ad.f
    public boolean isElementOptional(int i10) {
        return this.f236a.isElementOptional(i10);
    }

    @Override // ad.f
    public boolean isInline() {
        return this.f236a.isInline();
    }

    @Override // ad.f
    public boolean isNullable() {
        return this.f236a.isNullable();
    }
}
