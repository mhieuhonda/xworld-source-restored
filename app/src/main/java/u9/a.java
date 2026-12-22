package u9;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f46678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f46679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f46680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f46681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f46682e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f46683f;

    public a(long j10, @NotNull String key, List<String> list, @NotNull List<String> accounts, @NotNull List<String> methods, @NotNull List<String> events) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(accounts, "accounts");
        Intrinsics.checkNotNullParameter(methods, "methods");
        Intrinsics.checkNotNullParameter(events, "events");
        this.f46678a = j10;
        this.f46679b = key;
        this.f46680c = list;
        this.f46681d = accounts;
        this.f46682e = methods;
        this.f46683f = events;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ a copy$default(a aVar, long j10, String str, List list, List list2, List list3, List list4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = aVar.f46678a;
        }
        long j11 = j10;
        if ((i10 & 2) != 0) {
            str = aVar.f46679b;
        }
        String str2 = str;
        if ((i10 & 4) != 0) {
            list = aVar.f46680c;
        }
        List list5 = list;
        if ((i10 & 8) != 0) {
            list2 = aVar.f46681d;
        }
        List list6 = list2;
        if ((i10 & 16) != 0) {
            list3 = aVar.f46682e;
        }
        List list7 = list3;
        if ((i10 & 32) != 0) {
            list4 = aVar.f46683f;
        }
        return aVar.copy(j11, str2, list5, list6, list7, list4);
    }

    public final long component1() {
        return this.f46678a;
    }

    @NotNull
    public final String component2() {
        return this.f46679b;
    }

    public final List<String> component3() {
        return this.f46680c;
    }

    @NotNull
    public final List<String> component4() {
        return this.f46681d;
    }

    @NotNull
    public final List<String> component5() {
        return this.f46682e;
    }

    @NotNull
    public final List<String> component6() {
        return this.f46683f;
    }

    @NotNull
    public final a copy(long j10, @NotNull String key, List<String> list, @NotNull List<String> accounts, @NotNull List<String> methods, @NotNull List<String> events) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(accounts, "accounts");
        Intrinsics.checkNotNullParameter(methods, "methods");
        Intrinsics.checkNotNullParameter(events, "events");
        return new a(j10, key, list, accounts, methods, events);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f46678a == aVar.f46678a && Intrinsics.areEqual(this.f46679b, aVar.f46679b) && Intrinsics.areEqual(this.f46680c, aVar.f46680c) && Intrinsics.areEqual(this.f46681d, aVar.f46681d) && Intrinsics.areEqual(this.f46682e, aVar.f46682e) && Intrinsics.areEqual(this.f46683f, aVar.f46683f);
    }

    @NotNull
    public final List<String> getAccounts() {
        return this.f46681d;
    }

    public final List<String> getChains() {
        return this.f46680c;
    }

    @NotNull
    public final List<String> getEvents() {
        return this.f46683f;
    }

    @NotNull
    public final String getKey() {
        return this.f46679b;
    }

    @NotNull
    public final List<String> getMethods() {
        return this.f46682e;
    }

    public final long getSession_id() {
        return this.f46678a;
    }

    public int hashCode() {
        int iA = ((a2.k.a(this.f46678a) * 31) + this.f46679b.hashCode()) * 31;
        List list = this.f46680c;
        return ((((((iA + (list == null ? 0 : list.hashCode())) * 31) + this.f46681d.hashCode()) * 31) + this.f46682e.hashCode()) * 31) + this.f46683f.hashCode();
    }

    @NotNull
    public String toString() {
        return "GetTempNamespacesByRequestId(session_id=" + this.f46678a + ", key=" + this.f46679b + ", chains=" + this.f46680c + ", accounts=" + this.f46681d + ", methods=" + this.f46682e + ", events=" + this.f46683f + ")";
    }
}
