package androidx.privacysandbox.ads.adservices.customaudience;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y5.p f14531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f14532b;

    public p0(@NotNull y5.p buyer, @NotNull String name) {
        Intrinsics.checkNotNullParameter(buyer, "buyer");
        Intrinsics.checkNotNullParameter(name, "name");
        this.f14531a = buyer;
        this.f14532b = name;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        return Intrinsics.areEqual(this.f14531a, p0Var.f14531a) && Intrinsics.areEqual(this.f14532b, p0Var.f14532b);
    }

    @NotNull
    public final y5.p getBuyer() {
        return this.f14531a;
    }

    @NotNull
    public final String getName() {
        return this.f14532b;
    }

    public int hashCode() {
        return (this.f14531a.hashCode() * 31) + this.f14532b.hashCode();
    }

    @NotNull
    public String toString() {
        return "LeaveCustomAudience: buyer=" + this.f14531a + ", name=" + this.f14532b;
    }
}
