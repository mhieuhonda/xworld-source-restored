package androidx.compose.animation.core;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class z0 implements c {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g1 f4540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d1 f4541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f4542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f4543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f4544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f4545f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n f4546g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f4547h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final n f4548i;

    public z0(@NotNull g1 g1Var, @NotNull d1 d1Var, Object obj, Object obj2, n nVar) {
        this.f4540a = g1Var;
        this.f4541b = d1Var;
        this.f4542c = obj;
        this.f4543d = obj2;
        n nVarInvoke = getTypeConverter().getConvertToVector().invoke(obj);
        this.f4544e = nVarInvoke;
        n nVarInvoke2 = getTypeConverter().getConvertToVector().invoke(getTargetValue());
        this.f4545f = nVarInvoke2;
        n nVarNewInstance = (nVar == null || (nVarNewInstance = o.copy(nVar)) == null) ? o.newInstance(getTypeConverter().getConvertToVector().invoke(obj)) : nVarNewInstance;
        this.f4546g = nVarNewInstance;
        this.f4547h = g1Var.getDurationNanos(nVarInvoke, nVarInvoke2, nVarNewInstance);
        this.f4548i = g1Var.getEndVelocity(nVarInvoke, nVarInvoke2, nVarNewInstance);
    }

    @NotNull
    public final g1 getAnimationSpec$animation_core_release() {
        return this.f4540a;
    }

    @Override // androidx.compose.animation.core.c
    public long getDurationNanos() {
        return this.f4547h;
    }

    public final Object getInitialValue() {
        return this.f4542c;
    }

    @Override // androidx.compose.animation.core.c
    public Object getTargetValue() {
        return this.f4543d;
    }

    @Override // androidx.compose.animation.core.c
    @NotNull
    public d1 getTypeConverter() {
        return this.f4541b;
    }

    @Override // androidx.compose.animation.core.c
    public Object getValueFromNanos(long j10) {
        if (isFinishedFromNanos(j10)) {
            return getTargetValue();
        }
        n valueFromNanos = this.f4540a.getValueFromNanos(j10, this.f4544e, this.f4545f, this.f4546g);
        int size$animation_core_release = valueFromNanos.getSize$animation_core_release();
        for (int i10 = 0; i10 < size$animation_core_release; i10++) {
            if (Float.isNaN(valueFromNanos.get$animation_core_release(i10))) {
                throw new IllegalStateException(("AnimationVector cannot contain a NaN. " + valueFromNanos + ". Animation: " + this + ", playTimeNanos: " + j10).toString());
            }
        }
        return getTypeConverter().getConvertFromVector().invoke(valueFromNanos);
    }

    @Override // androidx.compose.animation.core.c
    @NotNull
    public n getVelocityVectorFromNanos(long j10) {
        return !isFinishedFromNanos(j10) ? this.f4540a.getVelocityFromNanos(j10, this.f4544e, this.f4545f, this.f4546g) : this.f4548i;
    }

    @Override // androidx.compose.animation.core.c
    public /* bridge */ /* synthetic */ boolean isFinishedFromNanos(long j10) {
        return b.a(this, j10);
    }

    @Override // androidx.compose.animation.core.c
    public boolean isInfinite() {
        return this.f4540a.isInfinite();
    }

    @NotNull
    public String toString() {
        return "TargetBasedAnimation: " + this.f4542c + " -> " + getTargetValue() + ",initial velocity: " + this.f4546g + ", duration: " + AnimationKt.getDurationMillis(this) + " ms,animationSpec: " + this.f4540a;
    }

    public /* synthetic */ z0(g1 g1Var, d1 d1Var, Object obj, Object obj2, n nVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(g1Var, d1Var, obj, obj2, (i10 & 16) != 0 ? null : nVar);
    }

    public /* synthetic */ z0(f fVar, d1 d1Var, Object obj, Object obj2, n nVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, d1Var, obj, obj2, (i10 & 16) != 0 ? null : nVar);
    }

    public z0(@NotNull f fVar, @NotNull d1 d1Var, Object obj, Object obj2, n nVar) {
        this(fVar.vectorize(d1Var), d1Var, obj, obj2, nVar);
    }
}
