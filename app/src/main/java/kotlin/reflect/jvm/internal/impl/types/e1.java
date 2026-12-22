package kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class e1 extends d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Variance f32267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f32268b;

    public e1(@NotNull Variance variance, @NotNull d0 d0Var) {
        if (variance == null) {
            a(0);
        }
        if (d0Var == null) {
            a(1);
        }
        this.f32267a = variance;
        this.f32268b = d0Var;
    }

    public static /* synthetic */ void a(int i10) {
        String str = (i10 == 4 || i10 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5) ? 2 : 3];
        switch (i10) {
            case 1:
            case 2:
            case 3:
                objArr[0] = "type";
                break;
            case 4:
            case 5:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
                break;
            case 6:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "projection";
                break;
        }
        if (i10 == 4) {
            objArr[1] = "getProjectionKind";
        } else if (i10 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
        } else {
            objArr[1] = "getType";
        }
        if (i10 == 3) {
            objArr[2] = "replaceType";
        } else if (i10 != 4 && i10 != 5) {
            if (i10 != 6) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "refine";
            }
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.d1, kotlin.reflect.jvm.internal.impl.types.c1
    @NotNull
    public Variance getProjectionKind() {
        Variance variance = this.f32267a;
        if (variance == null) {
            a(4);
        }
        return variance;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.d1, kotlin.reflect.jvm.internal.impl.types.c1
    @NotNull
    public d0 getType() {
        d0 d0Var = this.f32268b;
        if (d0Var == null) {
            a(5);
        }
        return d0Var;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.d1, kotlin.reflect.jvm.internal.impl.types.c1
    public boolean isStarProjection() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.d1, kotlin.reflect.jvm.internal.impl.types.c1
    @NotNull
    public c1 refine(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.f fVar) {
        if (fVar == null) {
            a(6);
        }
        return new e1(this.f32267a, fVar.refineType((uc.g) this.f32268b));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e1(@NotNull d0 d0Var) {
        this(Variance.INVARIANT, d0Var);
        if (d0Var == null) {
            a(2);
        }
    }
}
