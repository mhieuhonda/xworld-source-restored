package p9;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f37465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f37466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f37467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f37468e;

    public a(@NotNull String key, List<String> list, @NotNull List<String> accounts, @NotNull List<String> methods, @NotNull List<String> events) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(accounts, "accounts");
        Intrinsics.checkNotNullParameter(methods, "methods");
        Intrinsics.checkNotNullParameter(events, "events");
        this.f37464a = key;
        this.f37465b = list;
        this.f37466c = accounts;
        this.f37467d = methods;
        this.f37468e = events;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ a copy$default(a aVar, String str, List list, List list2, List list3, List list4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aVar.f37464a;
        }
        if ((i10 & 2) != 0) {
            list = aVar.f37465b;
        }
        if ((i10 & 4) != 0) {
            list2 = aVar.f37466c;
        }
        if ((i10 & 8) != 0) {
            list3 = aVar.f37467d;
        }
        if ((i10 & 16) != 0) {
            list4 = aVar.f37468e;
        }
        List list5 = list4;
        List list6 = list2;
        return aVar.copy(str, list, list6, list3, list5);
    }

    @NotNull
    public final String component1() {
        return this.f37464a;
    }

    public final List<String> component2() {
        return this.f37465b;
    }

    @NotNull
    public final List<String> component3() {
        return this.f37466c;
    }

    @NotNull
    public final List<String> component4() {
        return this.f37467d;
    }

    @NotNull
    public final List<String> component5() {
        return this.f37468e;
    }

    @NotNull
    public final a copy(@NotNull String key, List<String> list, @NotNull List<String> accounts, @NotNull List<String> methods, @NotNull List<String> events) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(accounts, "accounts");
        Intrinsics.checkNotNullParameter(methods, "methods");
        Intrinsics.checkNotNullParameter(events, "events");
        return new a(key, list, accounts, methods, events);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f37464a, aVar.f37464a) && Intrinsics.areEqual(this.f37465b, aVar.f37465b) && Intrinsics.areEqual(this.f37466c, aVar.f37466c) && Intrinsics.areEqual(this.f37467d, aVar.f37467d) && Intrinsics.areEqual(this.f37468e, aVar.f37468e);
    }

    @NotNull
    public final List<String> getAccounts() {
        return this.f37466c;
    }

    public final List<String> getChains() {
        return this.f37465b;
    }

    @NotNull
    public final List<String> getEvents() {
        return this.f37468e;
    }

    @NotNull
    public final String getKey() {
        return this.f37464a;
    }

    @NotNull
    public final List<String> getMethods() {
        return this.f37467d;
    }

    public int hashCode() {
        int iHashCode = this.f37464a.hashCode() * 31;
        List list = this.f37465b;
        return ((((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.f37466c.hashCode()) * 31) + this.f37467d.hashCode()) * 31) + this.f37468e.hashCode();
    }

    @NotNull
    public String toString() {
        return "GetNamespaces(key=" + this.f37464a + ", chains=" + this.f37465b + ", accounts=" + this.f37466c + ", methods=" + this.f37467d + ", events=" + this.f37468e + ")";
    }
}
