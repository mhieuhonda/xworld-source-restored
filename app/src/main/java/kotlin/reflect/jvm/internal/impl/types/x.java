package kotlin.reflect.jvm.internal.impl.types;

import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class x {
    public static final uc.g a(h1 h1Var, uc.g gVar, HashSet hashSet) {
        uc.g gVarA;
        uc.l lVarTypeConstructor = h1Var.typeConstructor(gVar);
        if (!hashSet.add(lVarTypeConstructor)) {
            return null;
        }
        uc.m typeParameterClassifier = h1Var.getTypeParameterClassifier(lVarTypeConstructor);
        if (typeParameterClassifier != null) {
            uc.g representativeUpperBound = h1Var.getRepresentativeUpperBound(typeParameterClassifier);
            uc.g gVarA2 = a(h1Var, representativeUpperBound, hashSet);
            if (gVarA2 != null) {
                return ((gVarA2 instanceof uc.i) && h1Var.isPrimitiveType((uc.i) gVarA2) && h1Var.isNullableType(gVar) && (h1Var.isInlineClass(h1Var.typeConstructor(representativeUpperBound)) || ((representativeUpperBound instanceof uc.i) && h1Var.isPrimitiveType((uc.i) representativeUpperBound)))) ? h1Var.makeNullable(representativeUpperBound) : (h1Var.isNullableType(gVarA2) || !h1Var.isMarkedNullable(gVar)) ? gVarA2 : h1Var.makeNullable(gVarA2);
            }
            return null;
        }
        if (h1Var.isInlineClass(lVarTypeConstructor)) {
            uc.g unsubstitutedUnderlyingType = h1Var.getUnsubstitutedUnderlyingType(gVar);
            if (unsubstitutedUnderlyingType == null || (gVarA = a(h1Var, unsubstitutedUnderlyingType, hashSet)) == null) {
                return null;
            }
            if (!h1Var.isNullableType(gVar)) {
                return gVarA;
            }
            if (!h1Var.isNullableType(gVarA) && (!(gVarA instanceof uc.i) || !h1Var.isPrimitiveType((uc.i) gVarA))) {
                return h1Var.makeNullable(gVarA);
            }
        }
        return gVar;
    }

    public static final uc.g computeExpandedTypeForInlineClass(@NotNull h1 h1Var, @NotNull uc.g inlineClassType) {
        Intrinsics.checkNotNullParameter(h1Var, "<this>");
        Intrinsics.checkNotNullParameter(inlineClassType, "inlineClassType");
        return a(h1Var, inlineClassType, new HashSet());
    }
}
