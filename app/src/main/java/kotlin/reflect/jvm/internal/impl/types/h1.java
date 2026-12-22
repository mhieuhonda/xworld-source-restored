package kotlin.reflect.jvm.internal.impl.types;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface h1 extends uc.o {
    @Override // uc.o, uc.q, uc.n
    /* synthetic */ boolean areEqualTypeConstructors(@NotNull uc.l lVar, @NotNull uc.l lVar2);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ int argumentsCount(@NotNull uc.g gVar);

    @Override // uc.o, uc.q, uc.n
    @NotNull
    /* synthetic */ uc.j asArgumentList(@NotNull uc.i iVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ uc.b asCapturedType(@NotNull uc.i iVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ uc.c asDefinitelyNotNullType(@NotNull uc.i iVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ uc.d asDynamicType(@NotNull uc.e eVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ uc.e asFlexibleType(@NotNull uc.g gVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ uc.h asRawType(@NotNull uc.e eVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ uc.i asSimpleType(@NotNull uc.g gVar);

    @Override // uc.o, uc.q, uc.n
    @NotNull
    /* synthetic */ uc.k asTypeArgument(@NotNull uc.g gVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ uc.i captureFromArguments(@NotNull uc.i iVar, @NotNull CaptureStatus captureStatus);

    @Override // uc.o, uc.q, uc.n
    @NotNull
    /* synthetic */ CaptureStatus captureStatus(@NotNull uc.b bVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ List fastCorrespondingSupertypes(@NotNull uc.i iVar, @NotNull uc.l lVar);

    @Override // uc.o, uc.q, uc.n
    @NotNull
    /* synthetic */ uc.k get(@NotNull uc.j jVar, int i10);

    @Override // uc.o, uc.q, uc.n
    @NotNull
    /* synthetic */ uc.k getArgument(@NotNull uc.g gVar, int i10);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ uc.k getArgumentOrNull(@NotNull uc.i iVar, int i10);

    @Override // uc.o, uc.q, uc.n
    @NotNull
    /* synthetic */ List getArguments(@NotNull uc.g gVar);

    kotlin.reflect.jvm.internal.impl.name.d getClassFqNameUnsafe(@NotNull uc.l lVar);

    @Override // uc.o, uc.q, uc.n
    @NotNull
    /* synthetic */ uc.m getParameter(@NotNull uc.l lVar, int i10);

    @Override // uc.o, uc.q, uc.n
    @NotNull
    /* synthetic */ List getParameters(@NotNull uc.l lVar);

    PrimitiveType getPrimitiveArrayType(@NotNull uc.l lVar);

    PrimitiveType getPrimitiveType(@NotNull uc.l lVar);

    @NotNull
    uc.g getRepresentativeUpperBound(@NotNull uc.m mVar);

    @Override // uc.o, uc.q, uc.n
    @NotNull
    /* synthetic */ uc.g getType(@NotNull uc.k kVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ uc.m getTypeParameter(@NotNull uc.s sVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ uc.m getTypeParameterClassifier(@NotNull uc.l lVar);

    uc.g getUnsubstitutedUnderlyingType(@NotNull uc.g gVar);

    @Override // uc.o, uc.q, uc.n
    @NotNull
    /* synthetic */ List getUpperBounds(@NotNull uc.m mVar);

    @Override // uc.o, uc.q, uc.n
    @NotNull
    /* synthetic */ TypeVariance getVariance(@NotNull uc.k kVar);

    @Override // uc.o, uc.q, uc.n
    @NotNull
    /* synthetic */ TypeVariance getVariance(@NotNull uc.m mVar);

    boolean hasAnnotation(@NotNull uc.g gVar, @NotNull kotlin.reflect.jvm.internal.impl.name.c cVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ boolean hasFlexibleNullability(@NotNull uc.g gVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ boolean hasRecursiveBounds(@NotNull uc.m mVar, uc.l lVar);

    @Override // uc.o, uc.r, uc.q, uc.n
    /* synthetic */ boolean identicalArguments(@NotNull uc.i iVar, @NotNull uc.i iVar2);

    @Override // uc.o, uc.q, uc.n
    @NotNull
    /* synthetic */ uc.g intersectTypes(@NotNull List list);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ boolean isAnyConstructor(@NotNull uc.l lVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ boolean isCapturedType(@NotNull uc.g gVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ boolean isClassType(@NotNull uc.i iVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ boolean isClassTypeConstructor(@NotNull uc.l lVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ boolean isCommonFinalClassConstructor(@NotNull uc.l lVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ boolean isDefinitelyNotNullType(@NotNull uc.g gVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ boolean isDenotable(@NotNull uc.l lVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ boolean isDynamic(@NotNull uc.g gVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ boolean isError(@NotNull uc.g gVar);

    boolean isInlineClass(@NotNull uc.l lVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ boolean isIntegerLiteralType(@NotNull uc.i iVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ boolean isIntegerLiteralTypeConstructor(@NotNull uc.l lVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ boolean isIntersection(@NotNull uc.l lVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ boolean isMarkedNullable(@NotNull uc.g gVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ boolean isMarkedNullable(@NotNull uc.i iVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ boolean isNotNullTypeParameter(@NotNull uc.g gVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ boolean isNothing(@NotNull uc.g gVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ boolean isNothingConstructor(@NotNull uc.l lVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ boolean isNullableType(@NotNull uc.g gVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ boolean isOldCapturedType(@NotNull uc.b bVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ boolean isPrimitiveType(@NotNull uc.i iVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ boolean isProjectionNotNull(@NotNull uc.b bVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ boolean isSingleClassifierType(@NotNull uc.i iVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ boolean isStarProjection(@NotNull uc.k kVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ boolean isStubType(@NotNull uc.i iVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ boolean isStubTypeForBuilderInference(@NotNull uc.i iVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ boolean isTypeVariableType(@NotNull uc.g gVar);

    boolean isUnderKotlinPackage(@NotNull uc.l lVar);

    @Override // uc.o, uc.q, uc.n
    @NotNull
    /* synthetic */ uc.i lowerBound(@NotNull uc.e eVar);

    @Override // uc.o, uc.q, uc.n
    @NotNull
    /* synthetic */ uc.i lowerBoundIfFlexible(@NotNull uc.g gVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ uc.g lowerType(@NotNull uc.b bVar);

    @Override // uc.o, uc.q, uc.n
    @NotNull
    /* synthetic */ uc.g makeDefinitelyNotNullOrNotNull(@NotNull uc.g gVar);

    @NotNull
    uc.g makeNullable(@NotNull uc.g gVar);

    @Override // uc.o, uc.q, uc.n
    @NotNull
    /* synthetic */ uc.i original(@NotNull uc.c cVar);

    @Override // uc.o, uc.q, uc.n
    @NotNull
    /* synthetic */ uc.i originalIfDefinitelyNotNullable(@NotNull uc.i iVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ int parametersCount(@NotNull uc.l lVar);

    @Override // uc.o, uc.q, uc.n
    @NotNull
    /* synthetic */ Collection possibleIntegerTypes(@NotNull uc.i iVar);

    @Override // uc.o, uc.q, uc.n
    @NotNull
    /* synthetic */ uc.k projection(@NotNull uc.a aVar);

    @Override // uc.o, uc.q, uc.n
    /* synthetic */ int size(@NotNull uc.j jVar);

    @Override // uc.o, uc.q, uc.n
    @NotNull
    /* synthetic */ TypeCheckerState.b substitutionSupertypePolicy(@NotNull uc.i iVar);

    @Override // uc.o, uc.q, uc.n
    @NotNull
    /* synthetic */ Collection supertypes(@NotNull uc.l lVar);

    @Override // uc.o, uc.q, uc.n
    @NotNull
    /* synthetic */ uc.a typeConstructor(@NotNull uc.b bVar);

    @Override // uc.o, uc.q, uc.n
    @NotNull
    /* synthetic */ uc.l typeConstructor(@NotNull uc.g gVar);

    @Override // uc.o, uc.q, uc.n
    @NotNull
    /* synthetic */ uc.l typeConstructor(@NotNull uc.i iVar);

    @Override // uc.o, uc.q, uc.n
    @NotNull
    /* synthetic */ uc.i upperBound(@NotNull uc.e eVar);

    @Override // uc.o, uc.q, uc.n
    @NotNull
    /* synthetic */ uc.i upperBoundIfFlexible(@NotNull uc.g gVar);

    @Override // uc.o, uc.q, uc.n
    @NotNull
    /* synthetic */ uc.g withNullability(@NotNull uc.g gVar, boolean z10);

    @Override // uc.o, uc.q, uc.n
    @NotNull
    /* synthetic */ uc.i withNullability(@NotNull uc.i iVar, boolean z10);
}
