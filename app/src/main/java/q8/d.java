package q8;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f43422a;

    public d(@NotNull String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        this.f43422a = id2;
    }

    public static /* synthetic */ d copy$default(d dVar, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = dVar.f43422a;
        }
        return dVar.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.f43422a;
    }

    @NotNull
    public final d copy(@NotNull String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return new d(id2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.areEqual(this.f43422a, ((d) obj).f43422a);
    }

    @NotNull
    public final String getId() {
        return this.f43422a;
    }

    public int hashCode() {
        return this.f43422a.hashCode();
    }

    @NotNull
    public String toString() {
        return "SubscriptionId(id=" + this.f43422a + ")";
    }
}
