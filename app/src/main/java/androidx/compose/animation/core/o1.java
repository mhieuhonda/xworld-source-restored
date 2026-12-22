package androidx.compose.animation.core;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class o1 implements i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f0 f4463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n f4464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public n f4465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public n f4466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f4467e;

    public o1(@NotNull f0 f0Var) {
        this.f4463a = f0Var;
        this.f4467e = f0Var.getAbsVelocityThreshold();
    }

    @Override // androidx.compose.animation.core.i1
    public float getAbsVelocityThreshold() {
        return this.f4467e;
    }

    @Override // androidx.compose.animation.core.i1
    public long getDurationNanos(@NotNull n nVar, @NotNull n nVar2) {
        if (this.f4465c == null) {
            this.f4465c = o.newInstance(nVar);
        }
        n nVar3 = this.f4465c;
        if (nVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
            nVar3 = null;
        }
        int size$animation_core_release = nVar3.getSize$animation_core_release();
        long jMax = 0;
        for (int i10 = 0; i10 < size$animation_core_release; i10++) {
            jMax = Math.max(jMax, this.f4463a.getDurationNanos(nVar.get$animation_core_release(i10), nVar2.get$animation_core_release(i10)));
        }
        return jMax;
    }

    @NotNull
    public final f0 getFloatDecaySpec() {
        return this.f4463a;
    }

    @Override // androidx.compose.animation.core.i1
    @NotNull
    public n getTargetValue(@NotNull n nVar, @NotNull n nVar2) {
        if (this.f4466d == null) {
            this.f4466d = o.newInstance(nVar);
        }
        n nVar3 = this.f4466d;
        if (nVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("targetVector");
            nVar3 = null;
        }
        int size$animation_core_release = nVar3.getSize$animation_core_release();
        for (int i10 = 0; i10 < size$animation_core_release; i10++) {
            n nVar4 = this.f4466d;
            if (nVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("targetVector");
                nVar4 = null;
            }
            nVar4.set$animation_core_release(i10, this.f4463a.getTargetValue(nVar.get$animation_core_release(i10), nVar2.get$animation_core_release(i10)));
        }
        n nVar5 = this.f4466d;
        if (nVar5 != null) {
            return nVar5;
        }
        Intrinsics.throwUninitializedPropertyAccessException("targetVector");
        return null;
    }

    @Override // androidx.compose.animation.core.i1
    @NotNull
    public n getValueFromNanos(long j10, @NotNull n nVar, @NotNull n nVar2) {
        if (this.f4464b == null) {
            this.f4464b = o.newInstance(nVar);
        }
        n nVar3 = this.f4464b;
        if (nVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("valueVector");
            nVar3 = null;
        }
        int size$animation_core_release = nVar3.getSize$animation_core_release();
        for (int i10 = 0; i10 < size$animation_core_release; i10++) {
            n nVar4 = this.f4464b;
            if (nVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("valueVector");
                nVar4 = null;
            }
            nVar4.set$animation_core_release(i10, this.f4463a.getValueFromNanos(j10, nVar.get$animation_core_release(i10), nVar2.get$animation_core_release(i10)));
        }
        n nVar5 = this.f4464b;
        if (nVar5 != null) {
            return nVar5;
        }
        Intrinsics.throwUninitializedPropertyAccessException("valueVector");
        return null;
    }

    @Override // androidx.compose.animation.core.i1
    @NotNull
    public n getVelocityFromNanos(long j10, @NotNull n nVar, @NotNull n nVar2) {
        if (this.f4465c == null) {
            this.f4465c = o.newInstance(nVar);
        }
        n nVar3 = this.f4465c;
        if (nVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
            nVar3 = null;
        }
        int size$animation_core_release = nVar3.getSize$animation_core_release();
        for (int i10 = 0; i10 < size$animation_core_release; i10++) {
            n nVar4 = this.f4465c;
            if (nVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
                nVar4 = null;
            }
            nVar4.set$animation_core_release(i10, this.f4463a.getVelocityFromNanos(j10, nVar.get$animation_core_release(i10), nVar2.get$animation_core_release(i10)));
        }
        n nVar5 = this.f4465c;
        if (nVar5 != null) {
            return nVar5;
        }
        Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
        return null;
    }
}
