package androidx.compose.runtime;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class v1 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8342a;

    public v1(@NotNull String str) {
        this.f8342a = str;
    }

    public static /* synthetic */ v1 copy$default(v1 v1Var, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = v1Var.f8342a;
        }
        return v1Var.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.f8342a;
    }

    @NotNull
    public final v1 copy(@NotNull String str) {
        return new v1(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v1) && Intrinsics.areEqual(this.f8342a, ((v1) obj).f8342a);
    }

    @NotNull
    public final String getKey() {
        return this.f8342a;
    }

    public int hashCode() {
        return this.f8342a.hashCode();
    }

    @NotNull
    public String toString() {
        return "OpaqueKey(key=" + this.f8342a + ')';
    }
}
