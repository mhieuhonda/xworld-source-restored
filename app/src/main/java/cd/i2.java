package cd;

import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class i2 {
    public static final /* synthetic */ <SD extends ad.f> boolean equalsImpl(SD sd2, Object obj, Function1<? super SD, Boolean> typeParamsAreEqual) {
        Intrinsics.checkNotNullParameter(sd2, "<this>");
        Intrinsics.checkNotNullParameter(typeParamsAreEqual, "typeParamsAreEqual");
        if (sd2 == obj) {
            return true;
        }
        Intrinsics.reifiedOperationMarker(3, "SD");
        if (!(obj instanceof ad.f)) {
            return false;
        }
        ad.f fVar = (ad.f) obj;
        if (!Intrinsics.areEqual(sd2.getSerialName(), fVar.getSerialName()) || !typeParamsAreEqual.invoke(obj).booleanValue() || sd2.getElementsCount() != fVar.getElementsCount()) {
            return false;
        }
        int elementsCount = sd2.getElementsCount();
        for (int i10 = 0; i10 < elementsCount; i10++) {
            if (!Intrinsics.areEqual(sd2.getElementDescriptor(i10).getSerialName(), fVar.getElementDescriptor(i10).getSerialName()) || !Intrinsics.areEqual(sd2.getElementDescriptor(i10).getKind(), fVar.getElementDescriptor(i10).getKind())) {
                return false;
            }
        }
        return true;
    }

    public static final int hashCodeImpl(@NotNull ad.f fVar, @NotNull ad.f[] typeParams) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(typeParams, "typeParams");
        int iHashCode = (fVar.getSerialName().hashCode() * 31) + Arrays.hashCode(typeParams);
        Iterable<ad.f> elementDescriptors = ad.j.getElementDescriptors(fVar);
        Iterator<ad.f> it = elementDescriptors.iterator();
        int iHashCode2 = 1;
        int i10 = 1;
        while (true) {
            int iHashCode3 = 0;
            if (!it.hasNext()) {
                break;
            }
            int i11 = i10 * 31;
            String serialName = it.next().getSerialName();
            if (serialName != null) {
                iHashCode3 = serialName.hashCode();
            }
            i10 = i11 + iHashCode3;
        }
        Iterator<ad.f> it2 = elementDescriptors.iterator();
        while (it2.hasNext()) {
            int i12 = iHashCode2 * 31;
            ad.n kind = it2.next().getKind();
            iHashCode2 = i12 + (kind != null ? kind.hashCode() : 0);
        }
        return (((iHashCode * 31) + i10) * 31) + iHashCode2;
    }
}
