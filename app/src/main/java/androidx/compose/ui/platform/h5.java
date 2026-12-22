package androidx.compose.ui.platform;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class h5 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f10000b;

    public h5(@NotNull String str, Object obj) {
        this.f9999a = str;
        this.f10000b = obj;
    }

    public static /* synthetic */ h5 copy$default(h5 h5Var, String str, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            str = h5Var.f9999a;
        }
        if ((i10 & 2) != 0) {
            obj = h5Var.f10000b;
        }
        return h5Var.copy(str, obj);
    }

    @NotNull
    public final String component1() {
        return this.f9999a;
    }

    public final Object component2() {
        return this.f10000b;
    }

    @NotNull
    public final h5 copy(@NotNull String str, Object obj) {
        return new h5(str, obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h5)) {
            return false;
        }
        h5 h5Var = (h5) obj;
        return Intrinsics.areEqual(this.f9999a, h5Var.f9999a) && Intrinsics.areEqual(this.f10000b, h5Var.f10000b);
    }

    @NotNull
    public final String getName() {
        return this.f9999a;
    }

    public final Object getValue() {
        return this.f10000b;
    }

    public int hashCode() {
        int iHashCode = this.f9999a.hashCode() * 31;
        Object obj = this.f10000b;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    @NotNull
    public String toString() {
        return "ValueElement(name=" + this.f9999a + ", value=" + this.f10000b + ')';
    }
}
