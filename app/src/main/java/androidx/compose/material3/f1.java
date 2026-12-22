package androidx.compose.material3;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f7426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ub.n f7427b;

    public f1(Object obj, @NotNull ub.n nVar) {
        this.f7426a = obj;
        this.f7427b = nVar;
    }

    public static /* synthetic */ f1 copy$default(f1 f1Var, Object obj, ub.n nVar, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = f1Var.f7426a;
        }
        if ((i10 & 2) != 0) {
            nVar = f1Var.f7427b;
        }
        return f1Var.copy(obj, nVar);
    }

    public final Object component1() {
        return this.f7426a;
    }

    @NotNull
    public final ub.n component2() {
        return this.f7427b;
    }

    @NotNull
    public final f1 copy(Object obj, @NotNull ub.n nVar) {
        return new f1(obj, nVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f1)) {
            return false;
        }
        f1 f1Var = (f1) obj;
        return Intrinsics.areEqual(this.f7426a, f1Var.f7426a) && Intrinsics.areEqual(this.f7427b, f1Var.f7427b);
    }

    public final Object getKey() {
        return this.f7426a;
    }

    @NotNull
    public final ub.n getTransition() {
        return this.f7427b;
    }

    public int hashCode() {
        Object obj = this.f7426a;
        return ((obj == null ? 0 : obj.hashCode()) * 31) + this.f7427b.hashCode();
    }

    @NotNull
    public String toString() {
        return "FadeInFadeOutAnimationItem(key=" + this.f7426a + ", transition=" + this.f7427b + ')';
    }
}
