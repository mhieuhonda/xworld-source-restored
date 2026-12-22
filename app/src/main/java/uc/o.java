package uc;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface o extends r {
    boolean areEqualTypeConstructors(@NotNull l lVar, @NotNull l lVar2);

    int argumentsCount(@NotNull g gVar);

    @NotNull
    j asArgumentList(@NotNull i iVar);

    b asCapturedType(@NotNull i iVar);

    c asDefinitelyNotNullType(@NotNull i iVar);

    d asDynamicType(@NotNull e eVar);

    e asFlexibleType(@NotNull g gVar);

    h asRawType(@NotNull e eVar);

    i asSimpleType(@NotNull g gVar);

    @NotNull
    k asTypeArgument(@NotNull g gVar);

    i captureFromArguments(@NotNull i iVar, @NotNull CaptureStatus captureStatus);

    @NotNull
    CaptureStatus captureStatus(@NotNull b bVar);

    List<i> fastCorrespondingSupertypes(@NotNull i iVar, @NotNull l lVar);

    @NotNull
    k get(@NotNull j jVar, int i10);

    @NotNull
    k getArgument(@NotNull g gVar, int i10);

    k getArgumentOrNull(@NotNull i iVar, int i10);

    @NotNull
    List<k> getArguments(@NotNull g gVar);

    @NotNull
    m getParameter(@NotNull l lVar, int i10);

    @NotNull
    List<m> getParameters(@NotNull l lVar);

    @NotNull
    g getType(@NotNull k kVar);

    m getTypeParameter(@NotNull s sVar);

    m getTypeParameterClassifier(@NotNull l lVar);

    @NotNull
    List<g> getUpperBounds(@NotNull m mVar);

    @NotNull
    TypeVariance getVariance(@NotNull k kVar);

    @NotNull
    TypeVariance getVariance(@NotNull m mVar);

    boolean hasFlexibleNullability(@NotNull g gVar);

    boolean hasRecursiveBounds(@NotNull m mVar, l lVar);

    @Override // uc.r, uc.q, uc.n
    /* synthetic */ boolean identicalArguments(@NotNull i iVar, @NotNull i iVar2);

    @NotNull
    g intersectTypes(@NotNull List<? extends g> list);

    boolean isAnyConstructor(@NotNull l lVar);

    boolean isCapturedType(@NotNull g gVar);

    boolean isClassType(@NotNull i iVar);

    boolean isClassTypeConstructor(@NotNull l lVar);

    boolean isCommonFinalClassConstructor(@NotNull l lVar);

    boolean isDefinitelyNotNullType(@NotNull g gVar);

    boolean isDenotable(@NotNull l lVar);

    boolean isDynamic(@NotNull g gVar);

    boolean isError(@NotNull g gVar);

    boolean isIntegerLiteralType(@NotNull i iVar);

    boolean isIntegerLiteralTypeConstructor(@NotNull l lVar);

    boolean isIntersection(@NotNull l lVar);

    boolean isMarkedNullable(@NotNull g gVar);

    boolean isMarkedNullable(@NotNull i iVar);

    boolean isNotNullTypeParameter(@NotNull g gVar);

    boolean isNothing(@NotNull g gVar);

    boolean isNothingConstructor(@NotNull l lVar);

    boolean isNullableType(@NotNull g gVar);

    boolean isOldCapturedType(@NotNull b bVar);

    boolean isPrimitiveType(@NotNull i iVar);

    boolean isProjectionNotNull(@NotNull b bVar);

    boolean isSingleClassifierType(@NotNull i iVar);

    boolean isStarProjection(@NotNull k kVar);

    boolean isStubType(@NotNull i iVar);

    boolean isStubTypeForBuilderInference(@NotNull i iVar);

    boolean isTypeVariableType(@NotNull g gVar);

    @NotNull
    i lowerBound(@NotNull e eVar);

    @NotNull
    i lowerBoundIfFlexible(@NotNull g gVar);

    g lowerType(@NotNull b bVar);

    @NotNull
    g makeDefinitelyNotNullOrNotNull(@NotNull g gVar);

    @NotNull
    i original(@NotNull c cVar);

    @NotNull
    i originalIfDefinitelyNotNullable(@NotNull i iVar);

    int parametersCount(@NotNull l lVar);

    @NotNull
    Collection<g> possibleIntegerTypes(@NotNull i iVar);

    @NotNull
    k projection(@NotNull a aVar);

    int size(@NotNull j jVar);

    @NotNull
    TypeCheckerState.b substitutionSupertypePolicy(@NotNull i iVar);

    @NotNull
    Collection<g> supertypes(@NotNull l lVar);

    @NotNull
    a typeConstructor(@NotNull b bVar);

    @NotNull
    l typeConstructor(@NotNull g gVar);

    @NotNull
    l typeConstructor(@NotNull i iVar);

    @NotNull
    i upperBound(@NotNull e eVar);

    @NotNull
    i upperBoundIfFlexible(@NotNull g gVar);

    @NotNull
    g withNullability(@NotNull g gVar, boolean z10);

    @NotNull
    i withNullability(@NotNull i iVar, boolean z10);
}
