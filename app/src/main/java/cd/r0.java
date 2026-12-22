package cd;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class r0 extends h2 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f16670m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(@NotNull String name, @NotNull m0 generatedSerializer) {
        super(name, generatedSerializer, 1);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(generatedSerializer, "generatedSerializer");
        this.f16670m = true;
    }

    @Override // cd.h2
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        ad.f fVar = (ad.f) obj;
        if (!Intrinsics.areEqual(getSerialName(), fVar.getSerialName())) {
            return false;
        }
        r0 r0Var = (r0) obj;
        if (!r0Var.isInline() || !Arrays.equals(getTypeParameterDescriptors$kotlinx_serialization_core(), r0Var.getTypeParameterDescriptors$kotlinx_serialization_core()) || getElementsCount() != fVar.getElementsCount()) {
            return false;
        }
        int elementsCount = getElementsCount();
        for (int i10 = 0; i10 < elementsCount; i10++) {
            if (!Intrinsics.areEqual(getElementDescriptor(i10).getSerialName(), fVar.getElementDescriptor(i10).getSerialName()) || !Intrinsics.areEqual(getElementDescriptor(i10).getKind(), fVar.getElementDescriptor(i10).getKind())) {
                return false;
            }
        }
        return true;
    }

    @Override // cd.h2
    public int hashCode() {
        return super.hashCode() * 31;
    }

    @Override // cd.h2, ad.f
    public boolean isInline() {
        return this.f16670m;
    }
}
