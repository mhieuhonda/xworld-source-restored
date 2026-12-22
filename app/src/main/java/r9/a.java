package r9;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f45128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f45129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f45130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f45131d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f45132e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f45133f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f45134g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f45135h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f45136i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Map f45137j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f45138k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Long f45139l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Map f45140m;

    /* JADX INFO: renamed from: r9.a$a, reason: collision with other inner class name */
    public static final class C0643a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final app.cash.sqldelight.a f45141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final app.cash.sqldelight.a f45142b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final app.cash.sqldelight.a f45143c;

        public C0643a(@NotNull app.cash.sqldelight.a iconsAdapter, @NotNull app.cash.sqldelight.a propertiesAdapter, @NotNull app.cash.sqldelight.a scoped_propertiesAdapter) {
            Intrinsics.checkNotNullParameter(iconsAdapter, "iconsAdapter");
            Intrinsics.checkNotNullParameter(propertiesAdapter, "propertiesAdapter");
            Intrinsics.checkNotNullParameter(scoped_propertiesAdapter, "scoped_propertiesAdapter");
            this.f45141a = iconsAdapter;
            this.f45142b = propertiesAdapter;
            this.f45143c = scoped_propertiesAdapter;
        }

        @NotNull
        public final app.cash.sqldelight.a getIconsAdapter() {
            return this.f45141a;
        }

        @NotNull
        public final app.cash.sqldelight.a getPropertiesAdapter() {
            return this.f45142b;
        }

        @NotNull
        public final app.cash.sqldelight.a getScoped_propertiesAdapter() {
            return this.f45143c;
        }
    }

    public a(long j10, @NotNull String pairingTopic, @NotNull String name, @NotNull String description, @NotNull String url, @NotNull List<String> icons, @NotNull String relay_protocol, String str, @NotNull String proposer_key, Map<String, String> map, @NotNull String redirect, Long l10, Map<String, String> map2) {
        Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(icons, "icons");
        Intrinsics.checkNotNullParameter(relay_protocol, "relay_protocol");
        Intrinsics.checkNotNullParameter(proposer_key, "proposer_key");
        Intrinsics.checkNotNullParameter(redirect, "redirect");
        this.f45128a = j10;
        this.f45129b = pairingTopic;
        this.f45130c = name;
        this.f45131d = description;
        this.f45132e = url;
        this.f45133f = icons;
        this.f45134g = relay_protocol;
        this.f45135h = str;
        this.f45136i = proposer_key;
        this.f45137j = map;
        this.f45138k = redirect;
        this.f45139l = l10;
        this.f45140m = map2;
    }

    public final long component1() {
        return this.f45128a;
    }

    public final Map<String, String> component10() {
        return this.f45137j;
    }

    @NotNull
    public final String component11() {
        return this.f45138k;
    }

    public final Long component12() {
        return this.f45139l;
    }

    public final Map<String, String> component13() {
        return this.f45140m;
    }

    @NotNull
    public final String component2() {
        return this.f45129b;
    }

    @NotNull
    public final String component3() {
        return this.f45130c;
    }

    @NotNull
    public final String component4() {
        return this.f45131d;
    }

    @NotNull
    public final String component5() {
        return this.f45132e;
    }

    @NotNull
    public final List<String> component6() {
        return this.f45133f;
    }

    @NotNull
    public final String component7() {
        return this.f45134g;
    }

    public final String component8() {
        return this.f45135h;
    }

    @NotNull
    public final String component9() {
        return this.f45136i;
    }

    @NotNull
    public final a copy(long j10, @NotNull String pairingTopic, @NotNull String name, @NotNull String description, @NotNull String url, @NotNull List<String> icons, @NotNull String relay_protocol, String str, @NotNull String proposer_key, Map<String, String> map, @NotNull String redirect, Long l10, Map<String, String> map2) {
        Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(icons, "icons");
        Intrinsics.checkNotNullParameter(relay_protocol, "relay_protocol");
        Intrinsics.checkNotNullParameter(proposer_key, "proposer_key");
        Intrinsics.checkNotNullParameter(redirect, "redirect");
        return new a(j10, pairingTopic, name, description, url, icons, relay_protocol, str, proposer_key, map, redirect, l10, map2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f45128a == aVar.f45128a && Intrinsics.areEqual(this.f45129b, aVar.f45129b) && Intrinsics.areEqual(this.f45130c, aVar.f45130c) && Intrinsics.areEqual(this.f45131d, aVar.f45131d) && Intrinsics.areEqual(this.f45132e, aVar.f45132e) && Intrinsics.areEqual(this.f45133f, aVar.f45133f) && Intrinsics.areEqual(this.f45134g, aVar.f45134g) && Intrinsics.areEqual(this.f45135h, aVar.f45135h) && Intrinsics.areEqual(this.f45136i, aVar.f45136i) && Intrinsics.areEqual(this.f45137j, aVar.f45137j) && Intrinsics.areEqual(this.f45138k, aVar.f45138k) && Intrinsics.areEqual(this.f45139l, aVar.f45139l) && Intrinsics.areEqual(this.f45140m, aVar.f45140m);
    }

    @NotNull
    public final String getDescription() {
        return this.f45131d;
    }

    public final Long getExpiry() {
        return this.f45139l;
    }

    @NotNull
    public final List<String> getIcons() {
        return this.f45133f;
    }

    @NotNull
    public final String getName() {
        return this.f45130c;
    }

    @NotNull
    public final String getPairingTopic() {
        return this.f45129b;
    }

    public final Map<String, String> getProperties() {
        return this.f45137j;
    }

    @NotNull
    public final String getProposer_key() {
        return this.f45136i;
    }

    @NotNull
    public final String getRedirect() {
        return this.f45138k;
    }

    public final String getRelay_data() {
        return this.f45135h;
    }

    @NotNull
    public final String getRelay_protocol() {
        return this.f45134g;
    }

    public final long getRequest_id() {
        return this.f45128a;
    }

    public final Map<String, String> getScoped_properties() {
        return this.f45140m;
    }

    @NotNull
    public final String getUrl() {
        return this.f45132e;
    }

    public int hashCode() {
        int iA = ((((((((((((a2.k.a(this.f45128a) * 31) + this.f45129b.hashCode()) * 31) + this.f45130c.hashCode()) * 31) + this.f45131d.hashCode()) * 31) + this.f45132e.hashCode()) * 31) + this.f45133f.hashCode()) * 31) + this.f45134g.hashCode()) * 31;
        String str = this.f45135h;
        int iHashCode = (((iA + (str == null ? 0 : str.hashCode())) * 31) + this.f45136i.hashCode()) * 31;
        Map map = this.f45137j;
        int iHashCode2 = (((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + this.f45138k.hashCode()) * 31;
        Long l10 = this.f45139l;
        int iHashCode3 = (iHashCode2 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Map map2 = this.f45140m;
        return iHashCode3 + (map2 != null ? map2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProposalDao(request_id=" + this.f45128a + ", pairingTopic=" + this.f45129b + ", name=" + this.f45130c + ", description=" + this.f45131d + ", url=" + this.f45132e + ", icons=" + this.f45133f + ", relay_protocol=" + this.f45134g + ", relay_data=" + this.f45135h + ", proposer_key=" + this.f45136i + ", properties=" + this.f45137j + ", redirect=" + this.f45138k + ", expiry=" + this.f45139l + ", scoped_properties=" + this.f45140m + ")";
    }
}
