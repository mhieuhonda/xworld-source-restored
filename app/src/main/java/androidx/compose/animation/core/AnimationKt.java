package androidx.compose.animation.core;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FloatCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class AnimationKt {
    public static final long MillisToNanos = 1000000;
    public static final long SecondsToMillis = 1000;

    @NotNull
    public static final u DecayAnimation(@NotNull f0 f0Var, float f10, float f11) {
        return new u(x.generateDecayAnimationSpec(f0Var), VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE), (Object) Float.valueOf(f10), (n) o.AnimationVector(f11));
    }

    public static /* synthetic */ u DecayAnimation$default(f0 f0Var, float f10, float f11, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            f11 = 0.0f;
        }
        return DecayAnimation(f0Var, f10, f11);
    }

    @NotNull
    public static final <T, V extends n> z0 TargetBasedAnimation(@NotNull f fVar, @NotNull d1 d1Var, T t10, T t11, T t12) {
        return new z0(fVar, d1Var, t10, t11, d1Var.getConvertToVector().invoke(t12));
    }

    @NotNull
    public static final <V extends n> z0 createAnimation(@NotNull g1 g1Var, @NotNull V v10, @NotNull V v11, @NotNull V v12) {
        return new z0(g1Var, VectorConvertersKt.TwoWayConverter(new Function1<V, V>() { // from class: androidx.compose.animation.core.AnimationKt.createAnimation.1
            /* JADX WARN: Incorrect return type in method signature: (TV;)TV; */
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final n invoke(@NotNull n nVar) {
                return nVar;
            }
        }, new Function1<V, V>() { // from class: androidx.compose.animation.core.AnimationKt.createAnimation.2
            /* JADX WARN: Incorrect return type in method signature: (TV;)TV; */
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final n invoke(@NotNull n nVar) {
                return nVar;
            }
        }), v10, v11, v12);
    }

    public static final long getDurationMillis(@NotNull c cVar) {
        return cVar.getDurationNanos() / 1000000;
    }

    public static final <T, V extends n> T getVelocityFromNanos(@NotNull c cVar, long j10) {
        return (T) cVar.getTypeConverter().getConvertFromVector().invoke(cVar.getVelocityVectorFromNanos(j10));
    }
}
