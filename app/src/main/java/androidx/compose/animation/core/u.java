package androidx.compose.animation.core;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class u implements c {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i1 f4506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d1 f4507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f4508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f4509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f4510e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f4511f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f4512g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f4513h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f4514i;

    public u(@NotNull i1 i1Var, @NotNull d1 d1Var, Object obj, @NotNull n nVar) {
        this.f4506a = i1Var;
        this.f4507b = d1Var;
        this.f4508c = obj;
        n nVarInvoke = getTypeConverter().getConvertToVector().invoke(obj);
        this.f4509d = nVarInvoke;
        this.f4510e = o.copy(nVar);
        this.f4512g = getTypeConverter().getConvertFromVector().invoke(i1Var.getTargetValue(nVarInvoke, nVar));
        this.f4513h = i1Var.getDurationNanos(nVarInvoke, nVar);
        n nVarCopy = o.copy(i1Var.getVelocityFromNanos(getDurationNanos(), nVarInvoke, nVar));
        this.f4511f = nVarCopy;
        int size$animation_core_release = nVarCopy.getSize$animation_core_release();
        for (int i10 = 0; i10 < size$animation_core_release; i10++) {
            n nVar2 = this.f4511f;
            nVar2.set$animation_core_release(i10, kotlin.ranges.f.coerceIn(nVar2.get$animation_core_release(i10), -this.f4506a.getAbsVelocityThreshold(), this.f4506a.getAbsVelocityThreshold()));
        }
    }

    @Override // androidx.compose.animation.core.c
    public long getDurationNanos() {
        return this.f4513h;
    }

    public final Object getInitialValue() {
        return this.f4508c;
    }

    @NotNull
    public final n getInitialVelocityVector() {
        return this.f4510e;
    }

    @Override // androidx.compose.animation.core.c
    public Object getTargetValue() {
        return this.f4512g;
    }

    @Override // androidx.compose.animation.core.c
    @NotNull
    public d1 getTypeConverter() {
        return this.f4507b;
    }

    @Override // androidx.compose.animation.core.c
    public Object getValueFromNanos(long j10) {
        return !isFinishedFromNanos(j10) ? getTypeConverter().getConvertFromVector().invoke(this.f4506a.getValueFromNanos(j10, this.f4509d, this.f4510e)) : getTargetValue();
    }

    @Override // androidx.compose.animation.core.c
    @NotNull
    public n getVelocityVectorFromNanos(long j10) {
        return !isFinishedFromNanos(j10) ? this.f4506a.getVelocityFromNanos(j10, this.f4509d, this.f4510e) : this.f4511f;
    }

    @Override // androidx.compose.animation.core.c
    public /* bridge */ /* synthetic */ boolean isFinishedFromNanos(long j10) {
        return b.a(this, j10);
    }

    @Override // androidx.compose.animation.core.c
    public boolean isInfinite() {
        return this.f4514i;
    }

    public u(@NotNull v vVar, @NotNull d1 d1Var, Object obj, @NotNull n nVar) {
        this(vVar.vectorize(d1Var), d1Var, obj, nVar);
    }

    public u(@NotNull v vVar, @NotNull d1 d1Var, Object obj, Object obj2) {
        this(vVar.vectorize(d1Var), d1Var, obj, d1Var.getConvertToVector().invoke(obj2));
    }
}
