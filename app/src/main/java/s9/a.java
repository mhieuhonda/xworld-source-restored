package s9;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f45567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f45568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f45569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f45570d;

    public a(@NotNull String key, List<String> list, @NotNull List<String> methods, @NotNull List<String> events) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(methods, "methods");
        Intrinsics.checkNotNullParameter(events, "events");
        this.f45567a = key;
        this.f45568b = list;
        this.f45569c = methods;
        this.f45570d = events;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ a copy$default(a aVar, String str, List list, List list2, List list3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aVar.f45567a;
        }
        if ((i10 & 2) != 0) {
            list = aVar.f45568b;
        }
        if ((i10 & 4) != 0) {
            list2 = aVar.f45569c;
        }
        if ((i10 & 8) != 0) {
            list3 = aVar.f45570d;
        }
        return aVar.copy(str, list, list2, list3);
    }

    @NotNull
    public final String component1() {
        return this.f45567a;
    }

    public final List<String> component2() {
        return this.f45568b;
    }

    @NotNull
    public final List<String> component3() {
        return this.f45569c;
    }

    @NotNull
    public final List<String> component4() {
        return this.f45570d;
    }

    @NotNull
    public final a copy(@NotNull String key, List<String> list, @NotNull List<String> methods, @NotNull List<String> events) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(methods, "methods");
        Intrinsics.checkNotNullParameter(events, "events");
        return new a(key, list, methods, events);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f45567a, aVar.f45567a) && Intrinsics.areEqual(this.f45568b, aVar.f45568b) && Intrinsics.areEqual(this.f45569c, aVar.f45569c) && Intrinsics.areEqual(this.f45570d, aVar.f45570d);
    }

    public final List<String> getChains() {
        return this.f45568b;
    }

    @NotNull
    public final List<String> getEvents() {
        return this.f45570d;
    }

    @NotNull
    public final String getKey() {
        return this.f45567a;
    }

    @NotNull
    public final List<String> getMethods() {
        return this.f45569c;
    }

    public int hashCode() {
        int iHashCode = this.f45567a.hashCode() * 31;
        List list = this.f45568b;
        return ((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.f45569c.hashCode()) * 31) + this.f45570d.hashCode();
    }

    @NotNull
    public String toString() {
        return "GetProposalNamespaces(key=" + this.f45567a + ", chains=" + this.f45568b + ", methods=" + this.f45569c + ", events=" + this.f45570d + ")";
    }
}
