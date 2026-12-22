package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    @NotNull
    public static final d INSTANCE = new d();

    public final boolean a(uc.o oVar, uc.i iVar, uc.i iVar2) {
        if (oVar.argumentsCount(iVar) == oVar.argumentsCount(iVar2) && oVar.isMarkedNullable(iVar) == oVar.isMarkedNullable(iVar2)) {
            if ((oVar.asDefinitelyNotNullType(iVar) == null) == (oVar.asDefinitelyNotNullType(iVar2) == null) && oVar.areEqualTypeConstructors(oVar.typeConstructor(iVar), oVar.typeConstructor(iVar2))) {
                if (oVar.identicalArguments(iVar, iVar2)) {
                    return true;
                }
                int iArgumentsCount = oVar.argumentsCount(iVar);
                for (int i10 = 0; i10 < iArgumentsCount; i10++) {
                    uc.k argument = oVar.getArgument(iVar, i10);
                    uc.k argument2 = oVar.getArgument(iVar2, i10);
                    if (oVar.isStarProjection(argument) != oVar.isStarProjection(argument2)) {
                        return false;
                    }
                    if (!oVar.isStarProjection(argument) && (oVar.getVariance(argument) != oVar.getVariance(argument2) || !b(oVar, oVar.getType(argument), oVar.getType(argument2)))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final boolean b(uc.o oVar, uc.g gVar, uc.g gVar2) {
        if (gVar == gVar2) {
            return true;
        }
        uc.i iVarAsSimpleType = oVar.asSimpleType(gVar);
        uc.i iVarAsSimpleType2 = oVar.asSimpleType(gVar2);
        if (iVarAsSimpleType != null && iVarAsSimpleType2 != null) {
            return a(oVar, iVarAsSimpleType, iVarAsSimpleType2);
        }
        uc.e eVarAsFlexibleType = oVar.asFlexibleType(gVar);
        uc.e eVarAsFlexibleType2 = oVar.asFlexibleType(gVar2);
        return eVarAsFlexibleType != null && eVarAsFlexibleType2 != null && a(oVar, oVar.lowerBound(eVarAsFlexibleType), oVar.lowerBound(eVarAsFlexibleType2)) && a(oVar, oVar.upperBound(eVarAsFlexibleType), oVar.upperBound(eVarAsFlexibleType2));
    }

    public final boolean strictEqualTypes(@NotNull uc.o context, @NotNull uc.g a10, @NotNull uc.g b10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(a10, "a");
        Intrinsics.checkNotNullParameter(b10, "b");
        return b(context, a10, b10);
    }
}
