package androidx.privacysandbox.ads.adservices.topics;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f14570b;

    /* JADX WARN: Multi-variable type inference failed */
    public b() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.areEqual(this.f14569a, bVar.f14569a) && this.f14570b == bVar.f14570b;
    }

    @NotNull
    public final String getAdsSdkName() {
        return this.f14569a;
    }

    public int hashCode() {
        return (this.f14569a.hashCode() * 31) + androidx.compose.animation.f.a(this.f14570b);
    }

    public final boolean shouldRecordObservation() {
        return this.f14570b;
    }

    @NotNull
    public String toString() {
        return "GetTopicsRequest: adsSdkName=" + this.f14569a + ", shouldRecordObservation=" + this.f14570b;
    }

    public b(@NotNull String adsSdkName, boolean z10) {
        Intrinsics.checkNotNullParameter(adsSdkName, "adsSdkName");
        this.f14569a = adsSdkName;
        this.f14570b = z10;
    }

    public /* synthetic */ b(String str, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? false : z10);
    }
}
