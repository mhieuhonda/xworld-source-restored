package b9;

import a2.k;
import com.reown.android.internal.common.model.AppMetaData;
import com.reown.android.internal.common.model.Expiry;
import com.reown.android.internal.common.model.Namespace;
import com.reown.android.internal.common.model.Redirect;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q8.e;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f16150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f16151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f16152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f16153d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f16154e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f16155f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f16156g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f16157h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Map f16158i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Map f16159j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Map f16160k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f16161l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f16162m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f16163n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Expiry f16164o;

    public a(long j10, @NotNull e pairingTopic, @NotNull String name, @NotNull String description, @NotNull String url, @NotNull List<String> icons, @NotNull String redirect, @NotNull Map<String, Namespace.Proposal> requiredNamespaces, @NotNull Map<String, Namespace.Proposal> optionalNamespaces, Map<String, String> map, Map<String, String> map2, @NotNull String proposerPublicKey, @NotNull String relayProtocol, String str, Expiry expiry) {
        Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(icons, "icons");
        Intrinsics.checkNotNullParameter(redirect, "redirect");
        Intrinsics.checkNotNullParameter(requiredNamespaces, "requiredNamespaces");
        Intrinsics.checkNotNullParameter(optionalNamespaces, "optionalNamespaces");
        Intrinsics.checkNotNullParameter(proposerPublicKey, "proposerPublicKey");
        Intrinsics.checkNotNullParameter(relayProtocol, "relayProtocol");
        this.f16150a = j10;
        this.f16151b = pairingTopic;
        this.f16152c = name;
        this.f16153d = description;
        this.f16154e = url;
        this.f16155f = icons;
        this.f16156g = redirect;
        this.f16157h = requiredNamespaces;
        this.f16158i = optionalNamespaces;
        this.f16159j = map;
        this.f16160k = map2;
        this.f16161l = proposerPublicKey;
        this.f16162m = relayProtocol;
        this.f16163n = str;
        this.f16164o = expiry;
    }

    public final long component1() {
        return this.f16150a;
    }

    public final Map<String, String> component10() {
        return this.f16159j;
    }

    public final Map<String, String> component11() {
        return this.f16160k;
    }

    @NotNull
    public final String component12() {
        return this.f16161l;
    }

    @NotNull
    public final String component13() {
        return this.f16162m;
    }

    public final String component14() {
        return this.f16163n;
    }

    public final Expiry component15() {
        return this.f16164o;
    }

    @NotNull
    public final e component2() {
        return this.f16151b;
    }

    @NotNull
    public final String component3() {
        return this.f16152c;
    }

    @NotNull
    public final String component4() {
        return this.f16153d;
    }

    @NotNull
    public final String component5() {
        return this.f16154e;
    }

    @NotNull
    public final List<String> component6() {
        return this.f16155f;
    }

    @NotNull
    public final String component7() {
        return this.f16156g;
    }

    @NotNull
    public final Map<String, Namespace.Proposal> component8() {
        return this.f16157h;
    }

    @NotNull
    public final Map<String, Namespace.Proposal> component9() {
        return this.f16158i;
    }

    @NotNull
    public final a copy(long j10, @NotNull e pairingTopic, @NotNull String name, @NotNull String description, @NotNull String url, @NotNull List<String> icons, @NotNull String redirect, @NotNull Map<String, Namespace.Proposal> requiredNamespaces, @NotNull Map<String, Namespace.Proposal> optionalNamespaces, Map<String, String> map, Map<String, String> map2, @NotNull String proposerPublicKey, @NotNull String relayProtocol, String str, Expiry expiry) {
        Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(icons, "icons");
        Intrinsics.checkNotNullParameter(redirect, "redirect");
        Intrinsics.checkNotNullParameter(requiredNamespaces, "requiredNamespaces");
        Intrinsics.checkNotNullParameter(optionalNamespaces, "optionalNamespaces");
        Intrinsics.checkNotNullParameter(proposerPublicKey, "proposerPublicKey");
        Intrinsics.checkNotNullParameter(relayProtocol, "relayProtocol");
        return new a(j10, pairingTopic, name, description, url, icons, redirect, requiredNamespaces, optionalNamespaces, map, map2, proposerPublicKey, relayProtocol, str, expiry);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f16150a == aVar.f16150a && Intrinsics.areEqual(this.f16151b, aVar.f16151b) && Intrinsics.areEqual(this.f16152c, aVar.f16152c) && Intrinsics.areEqual(this.f16153d, aVar.f16153d) && Intrinsics.areEqual(this.f16154e, aVar.f16154e) && Intrinsics.areEqual(this.f16155f, aVar.f16155f) && Intrinsics.areEqual(this.f16156g, aVar.f16156g) && Intrinsics.areEqual(this.f16157h, aVar.f16157h) && Intrinsics.areEqual(this.f16158i, aVar.f16158i) && Intrinsics.areEqual(this.f16159j, aVar.f16159j) && Intrinsics.areEqual(this.f16160k, aVar.f16160k) && Intrinsics.areEqual(this.f16161l, aVar.f16161l) && Intrinsics.areEqual(this.f16162m, aVar.f16162m) && Intrinsics.areEqual(this.f16163n, aVar.f16163n) && Intrinsics.areEqual(this.f16164o, aVar.f16164o);
    }

    @NotNull
    public final AppMetaData getAppMetaData() {
        return new AppMetaData(this.f16153d, this.f16154e, this.f16155f, this.f16152c, new Redirect(this.f16156g, null, false, 6, null), null, 32, null);
    }

    @NotNull
    public final String getDescription() {
        return this.f16153d;
    }

    public final Expiry getExpiry() {
        return this.f16164o;
    }

    @NotNull
    public final List<String> getIcons() {
        return this.f16155f;
    }

    @NotNull
    public final String getName() {
        return this.f16152c;
    }

    @NotNull
    public final Map<String, Namespace.Proposal> getOptionalNamespaces() {
        return this.f16158i;
    }

    @NotNull
    public final e getPairingTopic() {
        return this.f16151b;
    }

    public final Map<String, String> getProperties() {
        return this.f16159j;
    }

    @NotNull
    public final String getProposerPublicKey() {
        return this.f16161l;
    }

    @NotNull
    public final String getRedirect() {
        return this.f16156g;
    }

    public final String getRelayData() {
        return this.f16163n;
    }

    @NotNull
    public final String getRelayProtocol() {
        return this.f16162m;
    }

    public final long getRequestId() {
        return this.f16150a;
    }

    @NotNull
    public final Map<String, Namespace.Proposal> getRequiredNamespaces() {
        return this.f16157h;
    }

    public final Map<String, String> getScopedProperties() {
        return this.f16160k;
    }

    @NotNull
    public final String getUrl() {
        return this.f16154e;
    }

    public int hashCode() {
        int iA = ((((((((((((((((k.a(this.f16150a) * 31) + this.f16151b.hashCode()) * 31) + this.f16152c.hashCode()) * 31) + this.f16153d.hashCode()) * 31) + this.f16154e.hashCode()) * 31) + this.f16155f.hashCode()) * 31) + this.f16156g.hashCode()) * 31) + this.f16157h.hashCode()) * 31) + this.f16158i.hashCode()) * 31;
        Map map = this.f16159j;
        int iHashCode = (iA + (map == null ? 0 : map.hashCode())) * 31;
        Map map2 = this.f16160k;
        int iHashCode2 = (((((iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31) + this.f16161l.hashCode()) * 31) + this.f16162m.hashCode()) * 31;
        String str = this.f16163n;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Expiry expiry = this.f16164o;
        return iHashCode3 + (expiry != null ? expiry.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProposalVO(requestId=" + this.f16150a + ", pairingTopic=" + this.f16151b + ", name=" + this.f16152c + ", description=" + this.f16153d + ", url=" + this.f16154e + ", icons=" + this.f16155f + ", redirect=" + this.f16156g + ", requiredNamespaces=" + this.f16157h + ", optionalNamespaces=" + this.f16158i + ", properties=" + this.f16159j + ", scopedProperties=" + this.f16160k + ", proposerPublicKey=" + this.f16161l + ", relayProtocol=" + this.f16162m + ", relayData=" + this.f16163n + ", expiry=" + this.f16164o + ")";
    }
}
