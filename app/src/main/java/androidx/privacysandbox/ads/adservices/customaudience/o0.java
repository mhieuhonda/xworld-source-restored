package androidx.privacysandbox.ads.adservices.customaudience;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f14530a;

    public o0(@NotNull a customAudience) {
        Intrinsics.checkNotNullParameter(customAudience, "customAudience");
        this.f14530a = customAudience;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o0) {
            return Intrinsics.areEqual(this.f14530a, ((o0) obj).f14530a);
        }
        return false;
    }

    @NotNull
    public final a getCustomAudience() {
        return this.f14530a;
    }

    public int hashCode() {
        return this.f14530a.hashCode();
    }

    @NotNull
    public String toString() {
        return "JoinCustomAudience: customAudience=" + this.f14530a;
    }
}
