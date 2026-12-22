package androidx.privacysandbox.ads.adservices.appsetid;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    @NotNull
    public static final C0214a Companion = new C0214a(null);
    public static final int SCOPE_APP = 1;
    public static final int SCOPE_DEVELOPER = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f14514b;

    /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.appsetid.a$a, reason: collision with other inner class name */
    public static final class C0214a {
        public /* synthetic */ C0214a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0214a() {
        }
    }

    public a(@NotNull String id2, int i10) {
        Intrinsics.checkNotNullParameter(id2, "id");
        this.f14513a = id2;
        this.f14514b = i10;
        if (i10 != 1 && i10 != 2) {
            throw new IllegalArgumentException("Scope undefined.");
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f14513a, aVar.f14513a) && this.f14514b == aVar.f14514b;
    }

    @NotNull
    public final String getId() {
        return this.f14513a;
    }

    public final int getScope() {
        return this.f14514b;
    }

    public int hashCode() {
        return (this.f14513a.hashCode() * 31) + this.f14514b;
    }

    @NotNull
    public String toString() {
        return "AppSetId: id=" + this.f14513a + ", scope=" + (this.f14514b == 1 ? "SCOPE_APP" : "SCOPE_DEVELOPER");
    }
}
