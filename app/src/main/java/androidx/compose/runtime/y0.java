package androidx.compose.runtime;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class y0 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8377b;

    public y0(Object obj, Object obj2) {
        this.f8376a = obj;
        this.f8377b = obj2;
    }

    public static /* synthetic */ y0 copy$default(y0 y0Var, Object obj, Object obj2, int i10, Object obj3) {
        if ((i10 & 1) != 0) {
            obj = y0Var.f8376a;
        }
        if ((i10 & 2) != 0) {
            obj2 = y0Var.f8377b;
        }
        return y0Var.copy(obj, obj2);
    }

    public final int a(Object obj) {
        if (obj instanceof Enum) {
            return ((Enum) obj).ordinal();
        }
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final Object component1() {
        return this.f8376a;
    }

    public final Object component2() {
        return this.f8377b;
    }

    @NotNull
    public final y0 copy(Object obj, Object obj2) {
        return new y0(obj, obj2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) obj;
        return Intrinsics.areEqual(this.f8376a, y0Var.f8376a) && Intrinsics.areEqual(this.f8377b, y0Var.f8377b);
    }

    public final Object getLeft() {
        return this.f8376a;
    }

    public final Object getRight() {
        return this.f8377b;
    }

    public int hashCode() {
        return (a(this.f8376a) * 31) + a(this.f8377b);
    }

    @NotNull
    public String toString() {
        return "JoinedKey(left=" + this.f8376a + ", right=" + this.f8377b + ')';
    }
}
