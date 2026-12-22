package uc;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface n extends o {
    /* synthetic */ boolean areEqualTypeConstructors(@NotNull l lVar, @NotNull l lVar2);

    /* synthetic */ int argumentsCount(@NotNull g gVar);

    @NotNull
    /* synthetic */ j asArgumentList(@NotNull i iVar);

    /* synthetic */ b asCapturedType(@NotNull i iVar);

    /* synthetic */ c asDefinitelyNotNullType(@NotNull i iVar);

    /* synthetic */ d asDynamicType(@NotNull e eVar);

    /* synthetic */ e asFlexibleType(@NotNull g gVar);

    /* synthetic */ h asRawType(@NotNull e eVar);

    /* synthetic */ i asSimpleType(@NotNull g gVar);

    @NotNull
    /* synthetic */ k asTypeArgument(@NotNull g gVar);

    /* synthetic */ i captureFromArguments(@NotNull i iVar, @NotNull CaptureStatus captureStatus);

    @NotNull
    /* synthetic */ CaptureStatus captureStatus(@NotNull b bVar);

    /* synthetic */ List fastCorrespondingSupertypes(@NotNull i iVar, @NotNull l lVar);

    @NotNull
    /* synthetic */ k get(@NotNull j jVar, int i10);

    @NotNull
    /* synthetic */ k getArgument(@NotNull g gVar, int i10);

    /* synthetic */ k getArgumentOrNull(@NotNull i iVar, int i10);

    @NotNull
    /* synthetic */ List getArguments(@NotNull g gVar);

    @NotNull
    /* synthetic */ m getParameter(@NotNull l lVar, int i10);

    @NotNull
    /* synthetic */ List getParameters(@NotNull l lVar);

    @NotNull
    /* synthetic */ g getType(@NotNull k kVar);

    /* synthetic */ m getTypeParameter(@NotNull s sVar);

    /* synthetic */ m getTypeParameterClassifier(@NotNull l lVar);

    @NotNull
    /* synthetic */ List getUpperBounds(@NotNull m mVar);

    @NotNull
    /* synthetic */ TypeVariance getVariance(@NotNull k kVar);

    @NotNull
    /* synthetic */ TypeVariance getVariance(@NotNull m mVar);

    /* synthetic */ boolean hasFlexibleNullability(@NotNull g gVar);

    /* synthetic */ boolean hasRecursiveBounds(@NotNull m mVar, l lVar);

    /* synthetic */ boolean identicalArguments(@NotNull i iVar, @NotNull i iVar2);

    @NotNull
    /* synthetic */ g intersectTypes(@NotNull List list);

    /* synthetic */ boolean isAnyConstructor(@NotNull l lVar);

    /* synthetic */ boolean isCapturedType(@NotNull g gVar);

    /* synthetic */ boolean isClassType(@NotNull i iVar);

    /* synthetic */ boolean isClassTypeConstructor(@NotNull l lVar);

    /* synthetic */ boolean isCommonFinalClassConstructor(@NotNull l lVar);

    /* synthetic */ boolean isDefinitelyNotNullType(@NotNull g gVar);

    /* synthetic */ boolean isDenotable(@NotNull l lVar);

    /* synthetic */ boolean isDynamic(@NotNull g gVar);

    /* synthetic */ boolean isError(@NotNull g gVar);

    /* synthetic */ boolean isIntegerLiteralType(@NotNull i iVar);

    /* synthetic */ boolean isIntegerLiteralTypeConstructor(@NotNull l lVar);

    /* synthetic */ boolean isIntersection(@NotNull l lVar);

    /* synthetic */ boolean isMarkedNullable(@NotNull g gVar);

    /* synthetic */ boolean isMarkedNullable(@NotNull i iVar);

    /* synthetic */ boolean isNotNullTypeParameter(@NotNull g gVar);

    /* synthetic */ boolean isNothing(@NotNull g gVar);

    /* synthetic */ boolean isNothingConstructor(@NotNull l lVar);

    /* synthetic */ boolean isNullableType(@NotNull g gVar);

    /* synthetic */ boolean isOldCapturedType(@NotNull b bVar);

    /* synthetic */ boolean isPrimitiveType(@NotNull i iVar);

    /* synthetic */ boolean isProjectionNotNull(@NotNull b bVar);

    /* synthetic */ boolean isSingleClassifierType(@NotNull i iVar);

    /* synthetic */ boolean isStarProjection(@NotNull k kVar);

    /* synthetic */ boolean isStubType(@NotNull i iVar);

    /* synthetic */ boolean isStubTypeForBuilderInference(@NotNull i iVar);

    /* synthetic */ boolean isTypeVariableType(@NotNull g gVar);

    @NotNull
    /* synthetic */ i lowerBound(@NotNull e eVar);

    @NotNull
    /* synthetic */ i lowerBoundIfFlexible(@NotNull g gVar);

    /* synthetic */ g lowerType(@NotNull b bVar);

    @NotNull
    /* synthetic */ g makeDefinitelyNotNullOrNotNull(@NotNull g gVar);

    @NotNull
    /* synthetic */ i original(@NotNull c cVar);

    @NotNull
    /* synthetic */ i originalIfDefinitelyNotNullable(@NotNull i iVar);

    /* synthetic */ int parametersCount(@NotNull l lVar);

    @NotNull
    /* synthetic */ Collection possibleIntegerTypes(@NotNull i iVar);

    @NotNull
    /* synthetic */ k projection(@NotNull a aVar);

    /* synthetic */ int size(@NotNull j jVar);

    @NotNull
    /* synthetic */ TypeCheckerState.b substitutionSupertypePolicy(@NotNull i iVar);

    @NotNull
    /* synthetic */ Collection supertypes(@NotNull l lVar);

    @NotNull
    /* synthetic */ a typeConstructor(@NotNull b bVar);

    @NotNull
    /* synthetic */ l typeConstructor(@NotNull g gVar);

    @NotNull
    /* synthetic */ l typeConstructor(@NotNull i iVar);

    @NotNull
    /* synthetic */ i upperBound(@NotNull e eVar);

    @NotNull
    /* synthetic */ i upperBoundIfFlexible(@NotNull g gVar);

    @NotNull
    /* synthetic */ g withNullability(@NotNull g gVar, boolean z10);

    @NotNull
    /* synthetic */ i withNullability(@NotNull i iVar, boolean z10);
}
