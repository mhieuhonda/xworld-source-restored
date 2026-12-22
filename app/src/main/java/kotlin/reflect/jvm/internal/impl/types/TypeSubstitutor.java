package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.builtins.g;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.typesApproximation.CapturedTypeApproximationKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class TypeSubstitutor {
    public static final TypeSubstitutor EMPTY = create(f1.EMPTY);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f1 f32230a;

    public static final class SubstitutionException extends Exception {
        public SubstitutionException(String str) {
            super(str);
        }
    }

    public enum VarianceConflictType {
        NO_CONFLICT,
        IN_IN_OUT_POSITION,
        OUT_IN_IN_POSITION
    }

    public static class a implements Function1 {
        private static /* synthetic */ void a(int i10) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "name", "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor$1", "invoke"));
        }

        @Override // kotlin.jvm.functions.Function1
        public Boolean invoke(@NotNull kotlin.reflect.jvm.internal.impl.name.c cVar) {
            if (cVar == null) {
                a(0);
            }
            return Boolean.valueOf(!cVar.equals(g.a.unsafeVariance));
        }
    }

    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32231a;

        static {
            int[] iArr = new int[VarianceConflictType.values().length];
            f32231a = iArr;
            try {
                iArr[VarianceConflictType.OUT_IN_IN_POSITION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32231a[VarianceConflictType.IN_IN_OUT_POSITION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32231a[VarianceConflictType.NO_CONFLICT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public TypeSubstitutor(@NotNull f1 f1Var) {
        if (f1Var == null) {
            a(7);
        }
        this.f32230a = f1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void a(int r13) {
        /*
            Method dump skipped, instruction units count: 660
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor.a(int):void");
    }

    public static void b(int i10, c1 c1Var, f1 f1Var) {
        if (i10 <= 100) {
            return;
        }
        throw new IllegalStateException("Recursion too deep. Most likely infinite loop while substituting " + f(c1Var) + "; substitution: " + f(f1Var));
    }

    public static VarianceConflictType c(Variance variance, Variance variance2) {
        Variance variance3 = Variance.IN_VARIANCE;
        return (variance == variance3 && variance2 == Variance.OUT_VARIANCE) ? VarianceConflictType.OUT_IN_IN_POSITION : (variance == Variance.OUT_VARIANCE && variance2 == variance3) ? VarianceConflictType.IN_IN_OUT_POSITION : VarianceConflictType.NO_CONFLICT;
    }

    @NotNull
    public static Variance combine(@NotNull Variance variance, @NotNull c1 c1Var) {
        if (variance == null) {
            a(35);
        }
        if (c1Var == null) {
            a(36);
        }
        if (!c1Var.isStarProjection()) {
            return combine(variance, c1Var.getProjectionKind());
        }
        Variance variance2 = Variance.OUT_VARIANCE;
        if (variance2 == null) {
            a(37);
        }
        return variance2;
    }

    @NotNull
    public static TypeSubstitutor create(@NotNull f1 f1Var) {
        if (f1Var == null) {
            a(0);
        }
        return new TypeSubstitutor(f1Var);
    }

    @NotNull
    public static TypeSubstitutor createChainedSubstitutor(@NotNull f1 f1Var, @NotNull f1 f1Var2) {
        if (f1Var == null) {
            a(3);
        }
        if (f1Var2 == null) {
            a(4);
        }
        return create(s.create(f1Var, f1Var2));
    }

    public static kotlin.reflect.jvm.internal.impl.descriptors.annotations.e d(kotlin.reflect.jvm.internal.impl.descriptors.annotations.e eVar) {
        if (eVar == null) {
            a(33);
        }
        return !eVar.hasAnnotation(g.a.unsafeVariance) ? eVar : new kotlin.reflect.jvm.internal.impl.descriptors.annotations.h(eVar, new a());
    }

    public static c1 e(d0 d0Var, c1 c1Var, kotlin.reflect.jvm.internal.impl.descriptors.x0 x0Var, c1 c1Var2) {
        if (d0Var == null) {
            a(26);
        }
        if (c1Var == null) {
            a(27);
        }
        if (c1Var2 == null) {
            a(28);
        }
        if (!d0Var.getAnnotations().hasAnnotation(g.a.unsafeVariance)) {
            if (c1Var == null) {
                a(29);
            }
            return c1Var;
        }
        z0 constructor = c1Var.getType().getConstructor();
        if (!(constructor instanceof NewCapturedTypeConstructor)) {
            return c1Var;
        }
        c1 projection = ((NewCapturedTypeConstructor) constructor).getProjection();
        Variance projectionKind = projection.getProjectionKind();
        VarianceConflictType varianceConflictTypeC = c(c1Var2.getProjectionKind(), projectionKind);
        VarianceConflictType varianceConflictType = VarianceConflictType.OUT_IN_IN_POSITION;
        return varianceConflictTypeC == varianceConflictType ? new e1(projection.getType()) : (x0Var != null && c(x0Var.getVariance(), projectionKind) == varianceConflictType) ? new e1(projection.getType()) : c1Var;
    }

    public static String f(Object obj) {
        try {
            return obj.toString();
        } catch (Throwable th2) {
            if (kotlin.reflect.jvm.internal.impl.utils.d.isProcessCanceledException(th2)) {
                throw th2;
            }
            return "[Exception while computing toString(): " + th2 + "]";
        }
    }

    public final c1 g(c1 c1Var, int i10) {
        d0 type = c1Var.getType();
        Variance projectionKind = c1Var.getProjectionKind();
        if (type.getConstructor().mo5012getDeclarationDescriptor() instanceof kotlin.reflect.jvm.internal.impl.descriptors.x0) {
            return c1Var;
        }
        j0 abbreviation = n0.getAbbreviation(type);
        d0 d0VarSubstitute = abbreviation != null ? replaceWithNonApproximatingSubstitution().substitute(abbreviation, Variance.INVARIANT) : null;
        d0 d0VarReplace = g1.replace(type, (List<? extends c1>) h(type.getConstructor().getParameters(), type.getArguments(), i10), this.f32230a.filterAnnotations(type.getAnnotations()));
        if ((d0VarReplace instanceof j0) && (d0VarSubstitute instanceof j0)) {
            d0VarReplace = n0.withAbbreviation((j0) d0VarReplace, (j0) d0VarSubstitute);
        }
        return new e1(projectionKind, d0VarReplace);
    }

    @NotNull
    public f1 getSubstitution() {
        f1 f1Var = this.f32230a;
        if (f1Var == null) {
            a(8);
        }
        return f1Var;
    }

    public final List h(List list, List list2, int i10) throws SubstitutionException {
        ArrayList arrayList = new ArrayList(list.size());
        boolean z10 = false;
        for (int i11 = 0; i11 < list.size(); i11++) {
            kotlin.reflect.jvm.internal.impl.descriptors.x0 x0Var = (kotlin.reflect.jvm.internal.impl.descriptors.x0) list.get(i11);
            c1 c1Var = (c1) list2.get(i11);
            c1 c1VarI = i(c1Var, x0Var, i10 + 1);
            int i12 = b.f32231a[c(x0Var.getVariance(), c1VarI.getProjectionKind()).ordinal()];
            if (i12 == 1 || i12 == 2) {
                c1VarI = i1.makeStarProjection(x0Var);
            } else if (i12 == 3) {
                Variance variance = x0Var.getVariance();
                Variance variance2 = Variance.INVARIANT;
                if (variance != variance2 && !c1VarI.isStarProjection()) {
                    c1VarI = new e1(variance2, c1VarI.getType());
                }
            }
            if (c1VarI != c1Var) {
                z10 = true;
            }
            arrayList.add(c1VarI);
        }
        return !z10 ? list2 : arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final c1 i(c1 c1Var, kotlin.reflect.jvm.internal.impl.descriptors.x0 x0Var, int i10) throws SubstitutionException {
        if (c1Var == null) {
            a(18);
        }
        b(i10, c1Var, this.f32230a);
        if (!c1Var.isStarProjection()) {
            d0 type = c1Var.getType();
            if (type instanceof j1) {
                j1 j1Var = (j1) type;
                l1 origin = j1Var.getOrigin();
                d0 enhancement = j1Var.getEnhancement();
                c1 c1VarI = i(new e1(c1Var.getProjectionKind(), origin), x0Var, i10 + 1);
                return c1VarI.isStarProjection() ? c1VarI : new e1(c1VarI.getProjectionKind(), k1.wrapEnhancement(c1VarI.getType().unwrap(), substitute(enhancement, c1Var.getProjectionKind())));
            }
            if (!u.isDynamic(type) && !(type.unwrap() instanceof i0)) {
                c1 c1VarMo5016get = this.f32230a.mo5016get(type);
                c1 c1VarE = c1VarMo5016get != null ? e(type, c1VarMo5016get, x0Var, c1Var) : null;
                Variance projectionKind = c1Var.getProjectionKind();
                if (c1VarE == null && b0.isFlexible(type) && !y0.isCustomTypeParameter(type)) {
                    y yVarAsFlexibleType = b0.asFlexibleType(type);
                    int i11 = i10 + 1;
                    c1 c1VarI2 = i(new e1(projectionKind, yVarAsFlexibleType.getLowerBound()), x0Var, i11);
                    c1 c1VarI3 = i(new e1(projectionKind, yVarAsFlexibleType.getUpperBound()), x0Var, i11);
                    Variance projectionKind2 = c1VarI2.getProjectionKind();
                    if (c1VarI2.getType() != yVarAsFlexibleType.getLowerBound() || c1VarI3.getType() != yVarAsFlexibleType.getUpperBound()) {
                        return new e1(projectionKind2, KotlinTypeFactory.flexibleType(g1.asSimpleType(c1VarI2.getType()), g1.asSimpleType(c1VarI3.getType())));
                    }
                } else if (!kotlin.reflect.jvm.internal.impl.builtins.f.isNothing(type) && !e0.isError(type)) {
                    if (c1VarE != null) {
                        VarianceConflictType varianceConflictTypeC = c(projectionKind, c1VarE.getProjectionKind());
                        if (!CapturedTypeConstructorKt.isCaptured(type)) {
                            int i12 = b.f32231a[varianceConflictTypeC.ordinal()];
                            if (i12 == 1) {
                                throw new SubstitutionException("Out-projection in in-position");
                            }
                            if (i12 == 2) {
                                return new e1(Variance.OUT_VARIANCE, type.getConstructor().getBuiltIns().getNullableAnyType());
                            }
                        }
                        l customTypeParameter = y0.getCustomTypeParameter(type);
                        if (c1VarE.isStarProjection()) {
                            return c1VarE;
                        }
                        d0 d0VarSubstitutionResult = customTypeParameter != null ? customTypeParameter.substitutionResult(c1VarE.getType()) : i1.makeNullableIfNeeded(c1VarE.getType(), type.isMarkedNullable());
                        if (!type.getAnnotations().isEmpty()) {
                            d0VarSubstitutionResult = TypeUtilsKt.replaceAnnotations(d0VarSubstitutionResult, new CompositeAnnotations(d0VarSubstitutionResult.getAnnotations(), d(this.f32230a.filterAnnotations(type.getAnnotations()))));
                        }
                        if (varianceConflictTypeC == VarianceConflictType.NO_CONFLICT) {
                            projectionKind = combine(projectionKind, c1VarE.getProjectionKind());
                        }
                        return new e1(projectionKind, d0VarSubstitutionResult);
                    }
                    c1Var = g(c1Var, i10);
                    if (c1Var == null) {
                        a(25);
                    }
                }
            }
        }
        return c1Var;
    }

    public boolean isEmpty() {
        return this.f32230a.isEmpty();
    }

    @NotNull
    public TypeSubstitutor replaceWithNonApproximatingSubstitution() {
        f1 f1Var = this.f32230a;
        return ((f1Var instanceof c0) && f1Var.approximateContravariantCapturedTypes()) ? new TypeSubstitutor(new c0(((c0) this.f32230a).getParameters(), ((c0) this.f32230a).getArguments(), false)) : this;
    }

    @NotNull
    public d0 safeSubstitute(@NotNull d0 d0Var, @NotNull Variance variance) {
        if (d0Var == null) {
            a(9);
        }
        if (variance == null) {
            a(10);
        }
        if (isEmpty()) {
            if (d0Var == null) {
                a(11);
            }
            return d0Var;
        }
        try {
            d0 type = i(new e1(variance, d0Var), null, 0).getType();
            if (type == null) {
                a(12);
            }
            return type;
        } catch (SubstitutionException e10) {
            sc.f fVarCreateErrorType = sc.h.createErrorType(ErrorTypeKind.UNABLE_TO_SUBSTITUTE_TYPE, e10.getMessage());
            if (fVarCreateErrorType == null) {
                a(13);
            }
            return fVarCreateErrorType;
        }
    }

    public d0 substitute(@NotNull d0 d0Var, @NotNull Variance variance) {
        if (d0Var == null) {
            a(14);
        }
        if (variance == null) {
            a(15);
        }
        c1 c1VarSubstitute = substitute(new e1(variance, getSubstitution().prepareTopLevelType(d0Var, variance)));
        if (c1VarSubstitute == null) {
            return null;
        }
        return c1VarSubstitute.getType();
    }

    public c1 substituteWithoutApproximation(@NotNull c1 c1Var) {
        if (c1Var == null) {
            a(17);
        }
        if (isEmpty()) {
            return c1Var;
        }
        try {
            return i(c1Var, null, 0);
        } catch (SubstitutionException unused) {
            return null;
        }
    }

    @NotNull
    public static TypeSubstitutor create(@NotNull d0 d0Var) {
        if (d0Var == null) {
            a(6);
        }
        return create(a1.create(d0Var.getConstructor(), d0Var.getArguments()));
    }

    @NotNull
    public static Variance combine(@NotNull Variance variance, @NotNull Variance variance2) {
        if (variance == null) {
            a(38);
        }
        if (variance2 == null) {
            a(39);
        }
        Variance variance3 = Variance.INVARIANT;
        if (variance == variance3) {
            if (variance2 == null) {
                a(40);
            }
            return variance2;
        }
        if (variance2 == variance3) {
            if (variance == null) {
                a(41);
            }
            return variance;
        }
        if (variance == variance2) {
            if (variance2 == null) {
                a(42);
            }
            return variance2;
        }
        throw new AssertionError("Variance conflict: type parameter variance '" + variance + "' and projection kind '" + variance2 + "' cannot be combined");
    }

    public c1 substitute(@NotNull c1 c1Var) {
        if (c1Var == null) {
            a(16);
        }
        c1 c1VarSubstituteWithoutApproximation = substituteWithoutApproximation(c1Var);
        return (this.f32230a.approximateCapturedTypes() || this.f32230a.approximateContravariantCapturedTypes()) ? CapturedTypeApproximationKt.approximateCapturedTypesIfNecessary(c1VarSubstituteWithoutApproximation, this.f32230a.approximateContravariantCapturedTypes()) : c1VarSubstituteWithoutApproximation;
    }
}
