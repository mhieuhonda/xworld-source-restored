package q9;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f43425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f43426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f43427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f43428d;

    public a(@NotNull String key, List<String> list, @NotNull List<String> methods, @NotNull List<String> events) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(methods, "methods");
        Intrinsics.checkNotNullParameter(events, "events");
        this.f43425a = key;
        this.f43426b = list;
        this.f43427c = methods;
        this.f43428d = events;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ a copy$default(a aVar, String str, List list, List list2, List list3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aVar.f43425a;
        }
        if ((i10 & 2) != 0) {
            list = aVar.f43426b;
        }
        if ((i10 & 4) != 0) {
            list2 = aVar.f43427c;
        }
        if ((i10 & 8) != 0) {
            list3 = aVar.f43428d;
        }
        return aVar.copy(str, list, list2, list3);
    }

    @NotNull
    public final String component1() {
        return this.f43425a;
    }

    public final List<String> component2() {
        return this.f43426b;
    }

    @NotNull
    public final List<String> component3() {
        return this.f43427c;
    }

    @NotNull
    public final List<String> component4() {
        return this.f43428d;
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
        return Intrinsics.areEqual(this.f43425a, aVar.f43425a) && Intrinsics.areEqual(this.f43426b, aVar.f43426b) && Intrinsics.areEqual(this.f43427c, aVar.f43427c) && Intrinsics.areEqual(this.f43428d, aVar.f43428d);
    }

    public final List<String> getChains() {
        return this.f43426b;
    }

    @NotNull
    public final List<String> getEvents() {
        return this.f43428d;
    }

    @NotNull
    public final String getKey() {
        return this.f43425a;
    }

    @NotNull
    public final List<String> getMethods() {
        return this.f43427c;
    }

    public int hashCode() {
        int iHashCode = this.f43425a.hashCode() * 31;
        List list = this.f43426b;
        return ((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.f43427c.hashCode()) * 31) + this.f43428d.hashCode();
    }

    @NotNull
    public String toString() {
        return "GetOptionalNamespaces(key=" + this.f43425a + ", chains=" + this.f43426b + ", methods=" + this.f43427c + ", events=" + this.f43428d + ")";
    }
}
