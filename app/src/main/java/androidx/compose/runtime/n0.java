package androidx.compose.runtime;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class n0 implements w3 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s1 f8117a;

    public n0(@NotNull s1 s1Var) {
        this.f8117a = s1Var;
    }

    public static /* synthetic */ n0 copy$default(n0 n0Var, s1 s1Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            s1Var = n0Var.f8117a;
        }
        return n0Var.copy(s1Var);
    }

    @NotNull
    public final s1 component1() {
        return this.f8117a;
    }

    @NotNull
    public final n0 copy(@NotNull s1 s1Var) {
        return new n0(s1Var);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n0) && Intrinsics.areEqual(this.f8117a, ((n0) obj).f8117a);
    }

    @NotNull
    public final s1 getState() {
        return this.f8117a;
    }

    public int hashCode() {
        return this.f8117a.hashCode();
    }

    @Override // androidx.compose.runtime.w3
    public Object readValue(@NotNull x1 x1Var) {
        return this.f8117a.getValue();
    }

    @Override // androidx.compose.runtime.w3
    @NotNull
    public f2 toProvided(@NotNull s sVar) {
        return new f2(sVar, null, false, null, this.f8117a, null, true);
    }

    @NotNull
    public String toString() {
        return "DynamicValueHolder(state=" + this.f8117a + ')';
    }
}
