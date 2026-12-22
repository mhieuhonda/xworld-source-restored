package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class n0 {
    public static final IntersectionTypeConstructor a(IntersectionTypeConstructor intersectionTypeConstructor) {
        d0 d0Var;
        Collection<d0> supertypes = intersectionTypeConstructor.getSupertypes();
        ArrayList arrayList = new ArrayList(kotlin.collections.g0.collectionSizeOrDefault(supertypes, 10));
        Iterator<T> it = supertypes.iterator();
        boolean z10 = false;
        while (true) {
            d0Var = null;
            if (!it.hasNext()) {
                break;
            }
            d0 d0VarMakeDefinitelyNotNullOrNotNull$default = (d0) it.next();
            if (i1.isNullableType(d0VarMakeDefinitelyNotNullOrNotNull$default)) {
                d0VarMakeDefinitelyNotNullOrNotNull$default = makeDefinitelyNotNullOrNotNull$default(d0VarMakeDefinitelyNotNullOrNotNull$default.unwrap(), false, 1, null);
                z10 = true;
            }
            arrayList.add(d0VarMakeDefinitelyNotNullOrNotNull$default);
        }
        if (!z10) {
            return null;
        }
        d0 alternativeType = intersectionTypeConstructor.getAlternativeType();
        if (alternativeType != null) {
            if (i1.isNullableType(alternativeType)) {
                alternativeType = makeDefinitelyNotNullOrNotNull$default(alternativeType.unwrap(), false, 1, null);
            }
            d0Var = alternativeType;
        }
        return new IntersectionTypeConstructor(arrayList).setAlternative(d0Var);
    }

    public static final j0 b(d0 d0Var) {
        IntersectionTypeConstructor intersectionTypeConstructorA;
        z0 constructor = d0Var.getConstructor();
        IntersectionTypeConstructor intersectionTypeConstructor = constructor instanceof IntersectionTypeConstructor ? (IntersectionTypeConstructor) constructor : null;
        if (intersectionTypeConstructor == null || (intersectionTypeConstructorA = a(intersectionTypeConstructor)) == null) {
            return null;
        }
        return intersectionTypeConstructorA.createType();
    }

    public static final a getAbbreviatedType(@NotNull d0 d0Var) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        l1 l1VarUnwrap = d0Var.unwrap();
        if (l1VarUnwrap instanceof a) {
            return (a) l1VarUnwrap;
        }
        return null;
    }

    public static final j0 getAbbreviation(@NotNull d0 d0Var) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        a abbreviatedType = getAbbreviatedType(d0Var);
        if (abbreviatedType != null) {
            return abbreviatedType.getAbbreviation();
        }
        return null;
    }

    public static final boolean isDefinitelyNotNullType(@NotNull d0 d0Var) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        return d0Var.unwrap() instanceof n;
    }

    @NotNull
    public static final l1 makeDefinitelyNotNullOrNotNull(@NotNull l1 l1Var, boolean z10) {
        Intrinsics.checkNotNullParameter(l1Var, "<this>");
        n nVarMakeDefinitelyNotNull$default = n.a.makeDefinitelyNotNull$default(n.Companion, l1Var, z10, false, 4, null);
        if (nVarMakeDefinitelyNotNull$default != null) {
            return nVarMakeDefinitelyNotNull$default;
        }
        j0 j0VarB = b(l1Var);
        return j0VarB != null ? j0VarB : l1Var.makeNullableAsSpecified(false);
    }

    public static /* synthetic */ l1 makeDefinitelyNotNullOrNotNull$default(l1 l1Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return makeDefinitelyNotNullOrNotNull(l1Var, z10);
    }

    @NotNull
    public static final j0 makeSimpleTypeDefinitelyNotNullOrNotNull(@NotNull j0 j0Var, boolean z10) {
        Intrinsics.checkNotNullParameter(j0Var, "<this>");
        n nVarMakeDefinitelyNotNull$default = n.a.makeDefinitelyNotNull$default(n.Companion, j0Var, z10, false, 4, null);
        if (nVarMakeDefinitelyNotNull$default != null) {
            return nVarMakeDefinitelyNotNull$default;
        }
        j0 j0VarB = b(j0Var);
        return j0VarB == null ? j0Var.makeNullableAsSpecified(false) : j0VarB;
    }

    public static /* synthetic */ j0 makeSimpleTypeDefinitelyNotNullOrNotNull$default(j0 j0Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return makeSimpleTypeDefinitelyNotNullOrNotNull(j0Var, z10);
    }

    @NotNull
    public static final j0 withAbbreviation(@NotNull j0 j0Var, @NotNull j0 abbreviatedType) {
        Intrinsics.checkNotNullParameter(j0Var, "<this>");
        Intrinsics.checkNotNullParameter(abbreviatedType, "abbreviatedType");
        return e0.isError(j0Var) ? j0Var : new a(j0Var, abbreviatedType);
    }

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.types.checker.h withNotNullProjection(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "<this>");
        return new kotlin.reflect.jvm.internal.impl.types.checker.h(hVar.getCaptureStatus(), hVar.getConstructor(), hVar.getLowerType(), hVar.getAttributes(), hVar.isMarkedNullable(), true);
    }
}
