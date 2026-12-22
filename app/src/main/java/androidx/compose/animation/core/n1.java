package androidx.compose.animation.core;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class n1 implements m1 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f4453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n f4454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public n f4455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public n f4456d;

    public static final class a implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e0 f4457a;

        public a(e0 e0Var) {
            this.f4457a = e0Var;
        }

        @Override // androidx.compose.animation.core.p
        @NotNull
        public e0 get(int i10) {
            return this.f4457a;
        }
    }

    public n1(@NotNull p pVar) {
        this.f4453a = pVar;
    }

    @Override // androidx.compose.animation.core.m1, androidx.compose.animation.core.g1
    public long getDurationNanos(@NotNull n nVar, @NotNull n nVar2, @NotNull n nVar3) {
        Iterator<Integer> it = kotlin.ranges.f.until(0, nVar.getSize$animation_core_release()).iterator();
        long jMax = 0;
        while (it.hasNext()) {
            int iNextInt = ((kotlin.collections.w0) it).nextInt();
            jMax = Math.max(jMax, this.f4453a.get(iNextInt).getDurationNanos(nVar.get$animation_core_release(iNextInt), nVar2.get$animation_core_release(iNextInt), nVar3.get$animation_core_release(iNextInt)));
        }
        return jMax;
    }

    @Override // androidx.compose.animation.core.m1, androidx.compose.animation.core.g1
    @NotNull
    public n getEndVelocity(@NotNull n nVar, @NotNull n nVar2, @NotNull n nVar3) {
        if (this.f4456d == null) {
            this.f4456d = o.newInstance(nVar3);
        }
        n nVar4 = this.f4456d;
        if (nVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endVelocityVector");
            nVar4 = null;
        }
        int size$animation_core_release = nVar4.getSize$animation_core_release();
        for (int i10 = 0; i10 < size$animation_core_release; i10++) {
            n nVar5 = this.f4456d;
            if (nVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("endVelocityVector");
                nVar5 = null;
            }
            nVar5.set$animation_core_release(i10, this.f4453a.get(i10).getEndVelocity(nVar.get$animation_core_release(i10), nVar2.get$animation_core_release(i10), nVar3.get$animation_core_release(i10)));
        }
        n nVar6 = this.f4456d;
        if (nVar6 != null) {
            return nVar6;
        }
        Intrinsics.throwUninitializedPropertyAccessException("endVelocityVector");
        return null;
    }

    @Override // androidx.compose.animation.core.m1, androidx.compose.animation.core.g1
    @NotNull
    public n getValueFromNanos(long j10, @NotNull n nVar, @NotNull n nVar2, @NotNull n nVar3) {
        if (this.f4454b == null) {
            this.f4454b = o.newInstance(nVar);
        }
        n nVar4 = this.f4454b;
        if (nVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("valueVector");
            nVar4 = null;
        }
        int size$animation_core_release = nVar4.getSize$animation_core_release();
        for (int i10 = 0; i10 < size$animation_core_release; i10++) {
            n nVar5 = this.f4454b;
            if (nVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("valueVector");
                nVar5 = null;
            }
            nVar5.set$animation_core_release(i10, this.f4453a.get(i10).getValueFromNanos(j10, nVar.get$animation_core_release(i10), nVar2.get$animation_core_release(i10), nVar3.get$animation_core_release(i10)));
        }
        n nVar6 = this.f4454b;
        if (nVar6 != null) {
            return nVar6;
        }
        Intrinsics.throwUninitializedPropertyAccessException("valueVector");
        return null;
    }

    @Override // androidx.compose.animation.core.m1, androidx.compose.animation.core.g1
    @NotNull
    public n getVelocityFromNanos(long j10, @NotNull n nVar, @NotNull n nVar2, @NotNull n nVar3) {
        if (this.f4455c == null) {
            this.f4455c = o.newInstance(nVar3);
        }
        n nVar4 = this.f4455c;
        if (nVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
            nVar4 = null;
        }
        int size$animation_core_release = nVar4.getSize$animation_core_release();
        for (int i10 = 0; i10 < size$animation_core_release; i10++) {
            n nVar5 = this.f4455c;
            if (nVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
                nVar5 = null;
            }
            nVar5.set$animation_core_release(i10, this.f4453a.get(i10).getVelocityFromNanos(j10, nVar.get$animation_core_release(i10), nVar2.get$animation_core_release(i10), nVar3.get$animation_core_release(i10)));
        }
        n nVar6 = this.f4455c;
        if (nVar6 != null) {
            return nVar6;
        }
        Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
        return null;
    }

    @Override // androidx.compose.animation.core.m1, androidx.compose.animation.core.g1
    public /* bridge */ /* synthetic */ boolean isInfinite() {
        return l1.b(this);
    }

    public n1(@NotNull e0 e0Var) {
        this(new a(e0Var));
    }
}
