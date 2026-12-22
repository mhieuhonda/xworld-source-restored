package com.reown.sign.client;

import com.reown.android.Core;
import com.reown.android.CoreInterface;
import com.reown.sign.client.Sign$Model;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationUnit;
import kotlin.time.e;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: com.reown.sign.client.a$a, reason: collision with other inner class name */
    public static final class C0323a extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20566a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map f20567b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Map f20568c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Map f20569d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f20570e;

        public /* synthetic */ C0323a(String str, Map map, Map map2, Map map3, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, map, (i10 & 4) != 0 ? null : map2, (i10 & 8) != 0 ? null : map3, (i10 & 16) != 0 ? null : str2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ C0323a copy$default(C0323a c0323a, String str, Map map, Map map2, Map map3, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = c0323a.f20566a;
            }
            if ((i10 & 2) != 0) {
                map = c0323a.f20567b;
            }
            if ((i10 & 4) != 0) {
                map2 = c0323a.f20568c;
            }
            if ((i10 & 8) != 0) {
                map3 = c0323a.f20569d;
            }
            if ((i10 & 16) != 0) {
                str2 = c0323a.f20570e;
            }
            String str3 = str2;
            Map map4 = map2;
            return c0323a.copy(str, map, map4, map3, str3);
        }

        @NotNull
        public final String component1() {
            return this.f20566a;
        }

        @NotNull
        public final Map<String, Sign$Model.j.b> component2() {
            return this.f20567b;
        }

        public final Map<String, String> component3() {
            return this.f20568c;
        }

        public final Map<String, String> component4() {
            return this.f20569d;
        }

        public final String component5() {
            return this.f20570e;
        }

        @NotNull
        public final C0323a copy(@NotNull String proposerPublicKey, @NotNull Map<String, Sign$Model.j.b> namespaces, Map<String, String> map, Map<String, String> map2, String str) {
            Intrinsics.checkNotNullParameter(proposerPublicKey, "proposerPublicKey");
            Intrinsics.checkNotNullParameter(namespaces, "namespaces");
            return new C0323a(proposerPublicKey, namespaces, map, map2, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0323a)) {
                return false;
            }
            C0323a c0323a = (C0323a) obj;
            return Intrinsics.areEqual(this.f20566a, c0323a.f20566a) && Intrinsics.areEqual(this.f20567b, c0323a.f20567b) && Intrinsics.areEqual(this.f20568c, c0323a.f20568c) && Intrinsics.areEqual(this.f20569d, c0323a.f20569d) && Intrinsics.areEqual(this.f20570e, c0323a.f20570e);
        }

        @NotNull
        public final Map<String, Sign$Model.j.b> getNamespaces() {
            return this.f20567b;
        }

        public final Map<String, String> getProperties() {
            return this.f20568c;
        }

        @NotNull
        public final String getProposerPublicKey() {
            return this.f20566a;
        }

        public final String getRelayProtocol() {
            return this.f20570e;
        }

        public final Map<String, String> getScopedProperties() {
            return this.f20569d;
        }

        public int hashCode() {
            int iHashCode = ((this.f20566a.hashCode() * 31) + this.f20567b.hashCode()) * 31;
            Map map = this.f20568c;
            int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
            Map map2 = this.f20569d;
            int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
            String str = this.f20570e;
            return iHashCode3 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Approve(proposerPublicKey=" + this.f20566a + ", namespaces=" + this.f20567b + ", properties=" + this.f20568c + ", scopedProperties=" + this.f20569d + ", relayProtocol=" + this.f20570e + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0323a(@NotNull String proposerPublicKey, @NotNull Map<String, Sign$Model.j.b> namespaces, Map<String, String> map, Map<String, String> map2, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(proposerPublicKey, "proposerPublicKey");
            Intrinsics.checkNotNullParameter(namespaces, "namespaces");
            this.f20566a = proposerPublicKey;
            this.f20567b = namespaces;
            this.f20568c = map;
            this.f20569d = map2;
            this.f20570e = str;
        }
    }

    public static final class b extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f20571a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List f20572b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j10, @NotNull List<Sign$Model.Cacao> cacaos) {
            super(null);
            Intrinsics.checkNotNullParameter(cacaos, "cacaos");
            this.f20571a = j10;
            this.f20572b = cacaos;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ b copy$default(b bVar, long j10, List list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = bVar.f20571a;
            }
            if ((i10 & 2) != 0) {
                list = bVar.f20572b;
            }
            return bVar.copy(j10, list);
        }

        public final long component1() {
            return this.f20571a;
        }

        @NotNull
        public final List<Sign$Model.Cacao> component2() {
            return this.f20572b;
        }

        @NotNull
        public final b copy(long j10, @NotNull List<Sign$Model.Cacao> cacaos) {
            Intrinsics.checkNotNullParameter(cacaos, "cacaos");
            return new b(j10, cacaos);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f20571a == bVar.f20571a && Intrinsics.areEqual(this.f20572b, bVar.f20572b);
        }

        @NotNull
        public final List<Sign$Model.Cacao> getCacaos() {
            return this.f20572b;
        }

        public final long getId() {
            return this.f20571a;
        }

        public int hashCode() {
            return (a2.k.a(this.f20571a) * 31) + this.f20572b.hashCode();
        }

        @NotNull
        public String toString() {
            return "ApproveAuthenticate(id=" + this.f20571a + ", cacaos=" + this.f20572b + ")";
        }
    }

    public static final class c extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20573a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List f20574b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f20575c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f20576d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f20577e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f20578f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f20579g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final String f20580h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final String f20581i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final List f20582j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final List f20583k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final Long f20584l;

        public /* synthetic */ c(String str, List list, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List list2, List list3, Long l10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : str, list, str2, str3, str4, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : str6, (i10 & 128) != 0 ? null : str7, (i10 & 256) != 0 ? null : str8, (i10 & 512) != 0 ? null : list2, (i10 & 1024) != 0 ? null : list3, (i10 & 2048) != 0 ? null : l10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ c copy$default(c cVar, String str, List list, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List list2, List list3, Long l10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = cVar.f20573a;
            }
            if ((i10 & 2) != 0) {
                list = cVar.f20574b;
            }
            if ((i10 & 4) != 0) {
                str2 = cVar.f20575c;
            }
            if ((i10 & 8) != 0) {
                str3 = cVar.f20576d;
            }
            if ((i10 & 16) != 0) {
                str4 = cVar.f20577e;
            }
            if ((i10 & 32) != 0) {
                str5 = cVar.f20578f;
            }
            if ((i10 & 64) != 0) {
                str6 = cVar.f20579g;
            }
            if ((i10 & 128) != 0) {
                str7 = cVar.f20580h;
            }
            if ((i10 & 256) != 0) {
                str8 = cVar.f20581i;
            }
            if ((i10 & 512) != 0) {
                list2 = cVar.f20582j;
            }
            if ((i10 & 1024) != 0) {
                list3 = cVar.f20583k;
            }
            if ((i10 & 2048) != 0) {
                l10 = cVar.f20584l;
            }
            List list4 = list3;
            Long l11 = l10;
            String str9 = str8;
            List list5 = list2;
            String str10 = str6;
            String str11 = str7;
            String str12 = str4;
            String str13 = str5;
            return cVar.copy(str, list, str2, str3, str12, str13, str10, str11, str9, list5, list4, l11);
        }

        public final String component1() {
            return this.f20573a;
        }

        public final List<String> component10() {
            return this.f20582j;
        }

        public final List<String> component11() {
            return this.f20583k;
        }

        public final Long component12() {
            return this.f20584l;
        }

        @NotNull
        public final List<String> component2() {
            return this.f20574b;
        }

        @NotNull
        public final String component3() {
            return this.f20575c;
        }

        @NotNull
        public final String component4() {
            return this.f20576d;
        }

        @NotNull
        public final String component5() {
            return this.f20577e;
        }

        public final String component6() {
            return this.f20578f;
        }

        public final String component7() {
            return this.f20579g;
        }

        public final String component8() {
            return this.f20580h;
        }

        public final String component9() {
            return this.f20581i;
        }

        @NotNull
        public final c copy(String str, @NotNull List<String> chains, @NotNull String domain, @NotNull String nonce, @NotNull String uri, String str2, String str3, String str4, String str5, List<String> list, List<String> list2, Long l10) {
            Intrinsics.checkNotNullParameter(chains, "chains");
            Intrinsics.checkNotNullParameter(domain, "domain");
            Intrinsics.checkNotNullParameter(nonce, "nonce");
            Intrinsics.checkNotNullParameter(uri, "uri");
            return new c(str, chains, domain, nonce, uri, str2, str3, str4, str5, list, list2, l10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.areEqual(this.f20573a, cVar.f20573a) && Intrinsics.areEqual(this.f20574b, cVar.f20574b) && Intrinsics.areEqual(this.f20575c, cVar.f20575c) && Intrinsics.areEqual(this.f20576d, cVar.f20576d) && Intrinsics.areEqual(this.f20577e, cVar.f20577e) && Intrinsics.areEqual(this.f20578f, cVar.f20578f) && Intrinsics.areEqual(this.f20579g, cVar.f20579g) && Intrinsics.areEqual(this.f20580h, cVar.f20580h) && Intrinsics.areEqual(this.f20581i, cVar.f20581i) && Intrinsics.areEqual(this.f20582j, cVar.f20582j) && Intrinsics.areEqual(this.f20583k, cVar.f20583k) && Intrinsics.areEqual(this.f20584l, cVar.f20584l);
        }

        @NotNull
        public final List<String> getChains() {
            return this.f20574b;
        }

        @NotNull
        public final String getDomain() {
            return this.f20575c;
        }

        public final String getExp() {
            return this.f20579g;
        }

        public final Long getExpiry() {
            return this.f20584l;
        }

        public final List<String> getMethods() {
            return this.f20583k;
        }

        public final String getNbf() {
            return this.f20578f;
        }

        @NotNull
        public final String getNonce() {
            return this.f20576d;
        }

        public final String getPairingTopic() {
            return this.f20573a;
        }

        public final String getRequestId() {
            return this.f20581i;
        }

        public final List<String> getResources() {
            return this.f20582j;
        }

        public final String getStatement() {
            return this.f20580h;
        }

        @NotNull
        public final String getUri() {
            return this.f20577e;
        }

        public int hashCode() {
            String str = this.f20573a;
            int iHashCode = (((((((((str == null ? 0 : str.hashCode()) * 31) + this.f20574b.hashCode()) * 31) + this.f20575c.hashCode()) * 31) + this.f20576d.hashCode()) * 31) + this.f20577e.hashCode()) * 31;
            String str2 = this.f20578f;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f20579g;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f20580h;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.f20581i;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            List list = this.f20582j;
            int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
            List list2 = this.f20583k;
            int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
            Long l10 = this.f20584l;
            return iHashCode7 + (l10 != null ? l10.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Authenticate(pairingTopic=" + this.f20573a + ", chains=" + this.f20574b + ", domain=" + this.f20575c + ", nonce=" + this.f20576d + ", uri=" + this.f20577e + ", nbf=" + this.f20578f + ", exp=" + this.f20579g + ", statement=" + this.f20580h + ", requestId=" + this.f20581i + ", resources=" + this.f20582j + ", methods=" + this.f20583k + ", expiry=" + this.f20584l + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, @NotNull List<String> chains, @NotNull String domain, @NotNull String nonce, @NotNull String uri, String str2, String str3, String str4, String str5, List<String> list, List<String> list2, Long l10) {
            super(null);
            Intrinsics.checkNotNullParameter(chains, "chains");
            Intrinsics.checkNotNullParameter(domain, "domain");
            Intrinsics.checkNotNullParameter(nonce, "nonce");
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.f20573a = str;
            this.f20574b = chains;
            this.f20575c = domain;
            this.f20576d = nonce;
            this.f20577e = uri;
            this.f20578f = str2;
            this.f20579g = str3;
            this.f20580h = str4;
            this.f20581i = str5;
            this.f20582j = list;
            this.f20583k = list2;
            this.f20584l = l10;
        }
    }

    public static final class d extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Map f20585a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map f20586b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Map f20587c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Map f20588d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Core.Model.Pairing f20589e;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ d(Map map, Map map2, Map map3, Map map4, Core.Model.Pairing pairing, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            Core.Model.Pairing pairing2;
            Map map5;
            map = (i10 & 1) != 0 ? null : map;
            map2 = (i10 & 2) != 0 ? null : map2;
            map3 = (i10 & 4) != 0 ? null : map3;
            if ((i10 & 8) != 0) {
                pairing2 = pairing;
                map5 = null;
            } else {
                pairing2 = pairing;
                map5 = map4;
            }
            this(map, map2, map3, map5, pairing2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ d copy$default(d dVar, Map map, Map map2, Map map3, Map map4, Core.Model.Pairing pairing, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                map = dVar.f20585a;
            }
            if ((i10 & 2) != 0) {
                map2 = dVar.f20586b;
            }
            if ((i10 & 4) != 0) {
                map3 = dVar.f20587c;
            }
            if ((i10 & 8) != 0) {
                map4 = dVar.f20588d;
            }
            if ((i10 & 16) != 0) {
                pairing = dVar.f20589e;
            }
            Core.Model.Pairing pairing2 = pairing;
            Map map5 = map3;
            return dVar.copy(map, map2, map5, map4, pairing2);
        }

        public final Map<String, Sign$Model.j.a> component1() {
            return this.f20585a;
        }

        public final Map<String, Sign$Model.j.a> component2() {
            return this.f20586b;
        }

        public final Map<String, String> component3() {
            return this.f20587c;
        }

        public final Map<String, String> component4() {
            return this.f20588d;
        }

        @NotNull
        public final Core.Model.Pairing component5() {
            return this.f20589e;
        }

        @NotNull
        public final d copy(Map<String, Sign$Model.j.a> map, Map<String, Sign$Model.j.a> map2, Map<String, String> map3, Map<String, String> map4, @NotNull Core.Model.Pairing pairing) {
            Intrinsics.checkNotNullParameter(pairing, "pairing");
            return new d(map, map2, map3, map4, pairing);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.areEqual(this.f20585a, dVar.f20585a) && Intrinsics.areEqual(this.f20586b, dVar.f20586b) && Intrinsics.areEqual(this.f20587c, dVar.f20587c) && Intrinsics.areEqual(this.f20588d, dVar.f20588d) && Intrinsics.areEqual(this.f20589e, dVar.f20589e);
        }

        public final Map<String, Sign$Model.j.a> getNamespaces() {
            return this.f20585a;
        }

        public final Map<String, Sign$Model.j.a> getOptionalNamespaces() {
            return this.f20586b;
        }

        @NotNull
        public final Core.Model.Pairing getPairing() {
            return this.f20589e;
        }

        public final Map<String, String> getProperties() {
            return this.f20587c;
        }

        public final Map<String, String> getScopedProperties() {
            return this.f20588d;
        }

        public int hashCode() {
            Map map = this.f20585a;
            int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
            Map map2 = this.f20586b;
            int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
            Map map3 = this.f20587c;
            int iHashCode3 = (iHashCode2 + (map3 == null ? 0 : map3.hashCode())) * 31;
            Map map4 = this.f20588d;
            return ((iHashCode3 + (map4 != null ? map4.hashCode() : 0)) * 31) + this.f20589e.hashCode();
        }

        @NotNull
        public String toString() {
            return "Connect(namespaces=" + this.f20585a + ", optionalNamespaces=" + this.f20586b + ", properties=" + this.f20587c + ", scopedProperties=" + this.f20588d + ", pairing=" + this.f20589e + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Map<String, Sign$Model.j.a> map, Map<String, Sign$Model.j.a> map2, Map<String, String> map3, Map<String, String> map4, @NotNull Core.Model.Pairing pairing) {
            super(null);
            Intrinsics.checkNotNullParameter(pairing, "pairing");
            this.f20585a = map;
            this.f20586b = map2;
            this.f20587c = map3;
            this.f20588d = map4;
            this.f20589e = pairing;
        }
    }

    public static final class e extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Map f20590a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map f20591b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Map f20592c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Core.Model.Pairing f20593d;

        public /* synthetic */ e(Map map, Map map2, Map map3, Core.Model.Pairing pairing, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : map, (i10 & 2) != 0 ? null : map2, (i10 & 4) != 0 ? null : map3, pairing);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ e copy$default(e eVar, Map map, Map map2, Map map3, Core.Model.Pairing pairing, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                map = eVar.f20590a;
            }
            if ((i10 & 2) != 0) {
                map2 = eVar.f20591b;
            }
            if ((i10 & 4) != 0) {
                map3 = eVar.f20592c;
            }
            if ((i10 & 8) != 0) {
                pairing = eVar.f20593d;
            }
            return eVar.copy(map, map2, map3, pairing);
        }

        public final Map<String, Sign$Model.j.a> component1() {
            return this.f20590a;
        }

        public final Map<String, String> component2() {
            return this.f20591b;
        }

        public final Map<String, String> component3() {
            return this.f20592c;
        }

        @NotNull
        public final Core.Model.Pairing component4() {
            return this.f20593d;
        }

        @NotNull
        public final e copy(Map<String, Sign$Model.j.a> map, Map<String, String> map2, Map<String, String> map3, @NotNull Core.Model.Pairing pairing) {
            Intrinsics.checkNotNullParameter(pairing, "pairing");
            return new e(map, map2, map3, pairing);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return Intrinsics.areEqual(this.f20590a, eVar.f20590a) && Intrinsics.areEqual(this.f20591b, eVar.f20591b) && Intrinsics.areEqual(this.f20592c, eVar.f20592c) && Intrinsics.areEqual(this.f20593d, eVar.f20593d);
        }

        @NotNull
        public final Core.Model.Pairing getPairing() {
            return this.f20593d;
        }

        public final Map<String, String> getProperties() {
            return this.f20591b;
        }

        public final Map<String, String> getScopedProperties() {
            return this.f20592c;
        }

        public final Map<String, Sign$Model.j.a> getSessionNamespaces() {
            return this.f20590a;
        }

        public int hashCode() {
            Map map = this.f20590a;
            int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
            Map map2 = this.f20591b;
            int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
            Map map3 = this.f20592c;
            return ((iHashCode2 + (map3 != null ? map3.hashCode() : 0)) * 31) + this.f20593d.hashCode();
        }

        @NotNull
        public String toString() {
            return "ConnectParams(sessionNamespaces=" + this.f20590a + ", properties=" + this.f20591b + ", scopedProperties=" + this.f20592c + ", pairing=" + this.f20593d + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Map<String, Sign$Model.j.a> map, Map<String, String> map2, Map<String, String> map3, @NotNull Core.Model.Pairing pairing) {
            super(null);
            Intrinsics.checkNotNullParameter(pairing, "pairing");
            this.f20590a = map;
            this.f20591b = map2;
            this.f20592c = map3;
            this.f20593d = pairing;
        }
    }

    public static final class f extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20594a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f20595b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(@NotNull String topic, @NotNull String encryptedMessage) {
            super(null);
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(encryptedMessage, "encryptedMessage");
            this.f20594a = topic;
            this.f20595b = encryptedMessage;
        }

        public static /* synthetic */ f copy$default(f fVar, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = fVar.f20594a;
            }
            if ((i10 & 2) != 0) {
                str2 = fVar.f20595b;
            }
            return fVar.copy(str, str2);
        }

        @NotNull
        public final String component1() {
            return this.f20594a;
        }

        @NotNull
        public final String component2() {
            return this.f20595b;
        }

        @NotNull
        public final f copy(@NotNull String topic, @NotNull String encryptedMessage) {
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(encryptedMessage, "encryptedMessage");
            return new f(topic, encryptedMessage);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return Intrinsics.areEqual(this.f20594a, fVar.f20594a) && Intrinsics.areEqual(this.f20595b, fVar.f20595b);
        }

        @NotNull
        public final String getEncryptedMessage() {
            return this.f20595b;
        }

        @NotNull
        public final String getTopic() {
            return this.f20594a;
        }

        public int hashCode() {
            return (this.f20594a.hashCode() * 31) + this.f20595b.hashCode();
        }

        @NotNull
        public String toString() {
            return "DecryptMessage(topic=" + this.f20594a + ", encryptedMessage=" + this.f20595b + ")";
        }
    }

    public static final class g extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20596a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(@NotNull String sessionTopic) {
            super(null);
            Intrinsics.checkNotNullParameter(sessionTopic, "sessionTopic");
            this.f20596a = sessionTopic;
        }

        public static /* synthetic */ g copy$default(g gVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = gVar.f20596a;
            }
            return gVar.copy(str);
        }

        @NotNull
        public final String component1() {
            return this.f20596a;
        }

        @NotNull
        public final g copy(@NotNull String sessionTopic) {
            Intrinsics.checkNotNullParameter(sessionTopic, "sessionTopic");
            return new g(sessionTopic);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof g) && Intrinsics.areEqual(this.f20596a, ((g) obj).f20596a);
        }

        @NotNull
        public final String getSessionTopic() {
            return this.f20596a;
        }

        public int hashCode() {
            return this.f20596a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Disconnect(sessionTopic=" + this.f20596a + ")";
        }
    }

    public static final class h extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20597a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Sign$Model.t f20598b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f20599c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(@NotNull String topic, @NotNull Sign$Model.t event, @NotNull String chainId) {
            super(null);
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(chainId, "chainId");
            this.f20597a = topic;
            this.f20598b = event;
            this.f20599c = chainId;
        }

        public static /* synthetic */ h copy$default(h hVar, String str, Sign$Model.t tVar, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = hVar.f20597a;
            }
            if ((i10 & 2) != 0) {
                tVar = hVar.f20598b;
            }
            if ((i10 & 4) != 0) {
                str2 = hVar.f20599c;
            }
            return hVar.copy(str, tVar, str2);
        }

        @NotNull
        public final String component1() {
            return this.f20597a;
        }

        @NotNull
        public final Sign$Model.t component2() {
            return this.f20598b;
        }

        @NotNull
        public final String component3() {
            return this.f20599c;
        }

        @NotNull
        public final h copy(@NotNull String topic, @NotNull Sign$Model.t event, @NotNull String chainId) {
            Intrinsics.checkNotNullParameter(topic, "topic");
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(chainId, "chainId");
            return new h(topic, event, chainId);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return Intrinsics.areEqual(this.f20597a, hVar.f20597a) && Intrinsics.areEqual(this.f20598b, hVar.f20598b) && Intrinsics.areEqual(this.f20599c, hVar.f20599c);
        }

        @NotNull
        public final String getChainId() {
            return this.f20599c;
        }

        @NotNull
        public final Sign$Model.t getEvent() {
            return this.f20598b;
        }

        @NotNull
        public final String getTopic() {
            return this.f20597a;
        }

        public int hashCode() {
            return (((this.f20597a.hashCode() * 31) + this.f20598b.hashCode()) * 31) + this.f20599c.hashCode();
        }

        @NotNull
        public String toString() {
            return "Emit(topic=" + this.f20597a + ", event=" + this.f20598b + ", chainId=" + this.f20599c + ")";
        }
    }

    public static final class i extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20600a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(@NotNull String topic) {
            super(null);
            Intrinsics.checkNotNullParameter(topic, "topic");
            this.f20600a = topic;
        }

        public static /* synthetic */ i copy$default(i iVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = iVar.f20600a;
            }
            return iVar.copy(str);
        }

        @NotNull
        public final String component1() {
            return this.f20600a;
        }

        @NotNull
        public final i copy(@NotNull String topic) {
            Intrinsics.checkNotNullParameter(topic, "topic");
            return new i(topic);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof i) && Intrinsics.areEqual(this.f20600a, ((i) obj).f20600a);
        }

        @NotNull
        public final String getTopic() {
            return this.f20600a;
        }

        public int hashCode() {
            return this.f20600a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Extend(topic=" + this.f20600a + ")";
        }
    }

    public static final class j extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Sign$Model.l f20601a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f20602b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(@NotNull Sign$Model.l payloadParams, @NotNull String iss) {
            super(null);
            Intrinsics.checkNotNullParameter(payloadParams, "payloadParams");
            Intrinsics.checkNotNullParameter(iss, "iss");
            this.f20601a = payloadParams;
            this.f20602b = iss;
        }

        public static /* synthetic */ j copy$default(j jVar, Sign$Model.l lVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                lVar = jVar.f20601a;
            }
            if ((i10 & 2) != 0) {
                str = jVar.f20602b;
            }
            return jVar.copy(lVar, str);
        }

        @NotNull
        public final Sign$Model.l component1() {
            return this.f20601a;
        }

        @NotNull
        public final String component2() {
            return this.f20602b;
        }

        @NotNull
        public final j copy(@NotNull Sign$Model.l payloadParams, @NotNull String iss) {
            Intrinsics.checkNotNullParameter(payloadParams, "payloadParams");
            Intrinsics.checkNotNullParameter(iss, "iss");
            return new j(payloadParams, iss);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return Intrinsics.areEqual(this.f20601a, jVar.f20601a) && Intrinsics.areEqual(this.f20602b, jVar.f20602b);
        }

        @NotNull
        public final String getIss() {
            return this.f20602b;
        }

        @NotNull
        public final Sign$Model.l getPayloadParams() {
            return this.f20601a;
        }

        public int hashCode() {
            return (this.f20601a.hashCode() * 31) + this.f20602b.hashCode();
        }

        @NotNull
        public String toString() {
            return "FormatMessage(payloadParams=" + this.f20601a + ", iss=" + this.f20602b + ")";
        }
    }

    public static final class k extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CoreInterface f20603a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(@NotNull CoreInterface core) {
            super(null);
            Intrinsics.checkNotNullParameter(core, "core");
            this.f20603a = core;
        }

        public static /* synthetic */ k copy$default(k kVar, CoreInterface coreInterface, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                coreInterface = kVar.f20603a;
            }
            return kVar.copy(coreInterface);
        }

        @NotNull
        public final CoreInterface component1() {
            return this.f20603a;
        }

        @NotNull
        public final k copy(@NotNull CoreInterface core) {
            Intrinsics.checkNotNullParameter(core, "core");
            return new k(core);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof k) && Intrinsics.areEqual(this.f20603a, ((k) obj).f20603a);
        }

        @NotNull
        public final CoreInterface getCore() {
            return this.f20603a;
        }

        public int hashCode() {
            return this.f20603a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Init(core=" + this.f20603a + ")";
        }
    }

    public static final class l extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20604a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f20605b;

        public /* synthetic */ l(String str, long j10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, j10);
        }

        /* JADX INFO: renamed from: copy-HG0u8IE$default, reason: not valid java name */
        public static /* synthetic */ l m4350copyHG0u8IE$default(l lVar, String str, long j10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = lVar.f20604a;
            }
            if ((i10 & 2) != 0) {
                j10 = lVar.f20605b;
            }
            return lVar.m4352copyHG0u8IE(str, j10);
        }

        @NotNull
        public final String component1() {
            return this.f20604a;
        }

        /* JADX INFO: renamed from: component2-UwyO8pc, reason: not valid java name */
        public final long m4351component2UwyO8pc() {
            return this.f20605b;
        }

        @NotNull
        /* JADX INFO: renamed from: copy-HG0u8IE, reason: not valid java name */
        public final l m4352copyHG0u8IE(@NotNull String topic, long j10) {
            Intrinsics.checkNotNullParameter(topic, "topic");
            return new l(topic, j10, null);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            return Intrinsics.areEqual(this.f20604a, lVar.f20604a) && kotlin.time.e.m5070equalsimpl0(this.f20605b, lVar.f20605b);
        }

        /* JADX INFO: renamed from: getTimeout-UwyO8pc, reason: not valid java name */
        public final long m4353getTimeoutUwyO8pc() {
            return this.f20605b;
        }

        @NotNull
        public final String getTopic() {
            return this.f20604a;
        }

        public int hashCode() {
            return (this.f20604a.hashCode() * 31) + kotlin.time.e.m5083hashCodeimpl(this.f20605b);
        }

        @NotNull
        public String toString() {
            return "Ping(topic=" + this.f20604a + ", timeout=" + kotlin.time.e.m5100toStringimpl(this.f20605b) + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String topic, long j10) {
            super(null);
            Intrinsics.checkNotNullParameter(topic, "topic");
            this.f20604a = topic;
            this.f20605b = j10;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ l(String str, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i10 & 2) != 0) {
                e.Companion companion = kotlin.time.e.INSTANCE;
                j10 = kotlin.time.g.toDuration(30, DurationUnit.SECONDS);
            }
            this(str, j10, null);
        }
    }

    public static final class m extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20606a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f20607b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(@NotNull String proposerPublicKey, @NotNull String reason) {
            super(null);
            Intrinsics.checkNotNullParameter(proposerPublicKey, "proposerPublicKey");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.f20606a = proposerPublicKey;
            this.f20607b = reason;
        }

        public static /* synthetic */ m copy$default(m mVar, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = mVar.f20606a;
            }
            if ((i10 & 2) != 0) {
                str2 = mVar.f20607b;
            }
            return mVar.copy(str, str2);
        }

        @NotNull
        public final String component1() {
            return this.f20606a;
        }

        @NotNull
        public final String component2() {
            return this.f20607b;
        }

        @NotNull
        public final m copy(@NotNull String proposerPublicKey, @NotNull String reason) {
            Intrinsics.checkNotNullParameter(proposerPublicKey, "proposerPublicKey");
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new m(proposerPublicKey, reason);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof m)) {
                return false;
            }
            m mVar = (m) obj;
            return Intrinsics.areEqual(this.f20606a, mVar.f20606a) && Intrinsics.areEqual(this.f20607b, mVar.f20607b);
        }

        @NotNull
        public final String getProposerPublicKey() {
            return this.f20606a;
        }

        @NotNull
        public final String getReason() {
            return this.f20607b;
        }

        public int hashCode() {
            return (this.f20606a.hashCode() * 31) + this.f20607b.hashCode();
        }

        @NotNull
        public String toString() {
            return "Reject(proposerPublicKey=" + this.f20606a + ", reason=" + this.f20607b + ")";
        }
    }

    public static final class n extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f20608a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f20609b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(long j10, @NotNull String reason) {
            super(null);
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.f20608a = j10;
            this.f20609b = reason;
        }

        public static /* synthetic */ n copy$default(n nVar, long j10, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = nVar.f20608a;
            }
            if ((i10 & 2) != 0) {
                str = nVar.f20609b;
            }
            return nVar.copy(j10, str);
        }

        public final long component1() {
            return this.f20608a;
        }

        @NotNull
        public final String component2() {
            return this.f20609b;
        }

        @NotNull
        public final n copy(long j10, @NotNull String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new n(j10, reason);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof n)) {
                return false;
            }
            n nVar = (n) obj;
            return this.f20608a == nVar.f20608a && Intrinsics.areEqual(this.f20609b, nVar.f20609b);
        }

        public final long getId() {
            return this.f20608a;
        }

        @NotNull
        public final String getReason() {
            return this.f20609b;
        }

        public int hashCode() {
            return (a2.k.a(this.f20608a) * 31) + this.f20609b.hashCode();
        }

        @NotNull
        public String toString() {
            return "RejectAuthenticate(id=" + this.f20608a + ", reason=" + this.f20609b + ")";
        }
    }

    public static final class o extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20610a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f20611b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f20612c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f20613d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Long f20614e;

        public /* synthetic */ o(String str, String str2, String str3, String str4, Long l10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, (i10 & 16) != 0 ? null : l10);
        }

        public static /* synthetic */ o copy$default(o oVar, String str, String str2, String str3, String str4, Long l10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = oVar.f20610a;
            }
            if ((i10 & 2) != 0) {
                str2 = oVar.f20611b;
            }
            if ((i10 & 4) != 0) {
                str3 = oVar.f20612c;
            }
            if ((i10 & 8) != 0) {
                str4 = oVar.f20613d;
            }
            if ((i10 & 16) != 0) {
                l10 = oVar.f20614e;
            }
            Long l11 = l10;
            String str5 = str3;
            return oVar.copy(str, str2, str5, str4, l11);
        }

        @NotNull
        public final String component1() {
            return this.f20610a;
        }

        @NotNull
        public final String component2() {
            return this.f20611b;
        }

        @NotNull
        public final String component3() {
            return this.f20612c;
        }

        @NotNull
        public final String component4() {
            return this.f20613d;
        }

        public final Long component5() {
            return this.f20614e;
        }

        @NotNull
        public final o copy(@NotNull String sessionTopic, @NotNull String method, @NotNull String params, @NotNull String chainId, Long l10) {
            Intrinsics.checkNotNullParameter(sessionTopic, "sessionTopic");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(chainId, "chainId");
            return new o(sessionTopic, method, params, chainId, l10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof o)) {
                return false;
            }
            o oVar = (o) obj;
            return Intrinsics.areEqual(this.f20610a, oVar.f20610a) && Intrinsics.areEqual(this.f20611b, oVar.f20611b) && Intrinsics.areEqual(this.f20612c, oVar.f20612c) && Intrinsics.areEqual(this.f20613d, oVar.f20613d) && Intrinsics.areEqual(this.f20614e, oVar.f20614e);
        }

        @NotNull
        public final String getChainId() {
            return this.f20613d;
        }

        public final Long getExpiry() {
            return this.f20614e;
        }

        @NotNull
        public final String getMethod() {
            return this.f20611b;
        }

        @NotNull
        public final String getParams() {
            return this.f20612c;
        }

        @NotNull
        public final String getSessionTopic() {
            return this.f20610a;
        }

        public int hashCode() {
            int iHashCode = ((((((this.f20610a.hashCode() * 31) + this.f20611b.hashCode()) * 31) + this.f20612c.hashCode()) * 31) + this.f20613d.hashCode()) * 31;
            Long l10 = this.f20614e;
            return iHashCode + (l10 == null ? 0 : l10.hashCode());
        }

        @NotNull
        public String toString() {
            return "Request(sessionTopic=" + this.f20610a + ", method=" + this.f20611b + ", params=" + this.f20612c + ", chainId=" + this.f20613d + ", expiry=" + this.f20614e + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(@NotNull String sessionTopic, @NotNull String method, @NotNull String params, @NotNull String chainId, Long l10) {
            super(null);
            Intrinsics.checkNotNullParameter(sessionTopic, "sessionTopic");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(chainId, "chainId");
            this.f20610a = sessionTopic;
            this.f20611b = method;
            this.f20612c = params;
            this.f20613d = chainId;
            this.f20614e = l10;
        }
    }

    public static final class p extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20615a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Sign$Model.h f20616b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(@NotNull String sessionTopic, @NotNull Sign$Model.h jsonRpcResponse) {
            super(null);
            Intrinsics.checkNotNullParameter(sessionTopic, "sessionTopic");
            Intrinsics.checkNotNullParameter(jsonRpcResponse, "jsonRpcResponse");
            this.f20615a = sessionTopic;
            this.f20616b = jsonRpcResponse;
        }

        public static /* synthetic */ p copy$default(p pVar, String str, Sign$Model.h hVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = pVar.f20615a;
            }
            if ((i10 & 2) != 0) {
                hVar = pVar.f20616b;
            }
            return pVar.copy(str, hVar);
        }

        @NotNull
        public final String component1() {
            return this.f20615a;
        }

        @NotNull
        public final Sign$Model.h component2() {
            return this.f20616b;
        }

        @NotNull
        public final p copy(@NotNull String sessionTopic, @NotNull Sign$Model.h jsonRpcResponse) {
            Intrinsics.checkNotNullParameter(sessionTopic, "sessionTopic");
            Intrinsics.checkNotNullParameter(jsonRpcResponse, "jsonRpcResponse");
            return new p(sessionTopic, jsonRpcResponse);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof p)) {
                return false;
            }
            p pVar = (p) obj;
            return Intrinsics.areEqual(this.f20615a, pVar.f20615a) && Intrinsics.areEqual(this.f20616b, pVar.f20616b);
        }

        @NotNull
        public final Sign$Model.h getJsonRpcResponse() {
            return this.f20616b;
        }

        @NotNull
        public final String getSessionTopic() {
            return this.f20615a;
        }

        public int hashCode() {
            return (this.f20615a.hashCode() * 31) + this.f20616b.hashCode();
        }

        @NotNull
        public String toString() {
            return "Response(sessionTopic=" + this.f20615a + ", jsonRpcResponse=" + this.f20616b + ")";
        }
    }

    public static final class q extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20617a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map f20618b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(@NotNull String sessionTopic, @NotNull Map<String, Sign$Model.j.b> namespaces) {
            super(null);
            Intrinsics.checkNotNullParameter(sessionTopic, "sessionTopic");
            Intrinsics.checkNotNullParameter(namespaces, "namespaces");
            this.f20617a = sessionTopic;
            this.f20618b = namespaces;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ q copy$default(q qVar, String str, Map map, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = qVar.f20617a;
            }
            if ((i10 & 2) != 0) {
                map = qVar.f20618b;
            }
            return qVar.copy(str, map);
        }

        @NotNull
        public final String component1() {
            return this.f20617a;
        }

        @NotNull
        public final Map<String, Sign$Model.j.b> component2() {
            return this.f20618b;
        }

        @NotNull
        public final q copy(@NotNull String sessionTopic, @NotNull Map<String, Sign$Model.j.b> namespaces) {
            Intrinsics.checkNotNullParameter(sessionTopic, "sessionTopic");
            Intrinsics.checkNotNullParameter(namespaces, "namespaces");
            return new q(sessionTopic, namespaces);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof q)) {
                return false;
            }
            q qVar = (q) obj;
            return Intrinsics.areEqual(this.f20617a, qVar.f20617a) && Intrinsics.areEqual(this.f20618b, qVar.f20618b);
        }

        @NotNull
        public final Map<String, Sign$Model.j.b> getNamespaces() {
            return this.f20618b;
        }

        @NotNull
        public final String getSessionTopic() {
            return this.f20617a;
        }

        public int hashCode() {
            return (this.f20617a.hashCode() * 31) + this.f20618b.hashCode();
        }

        @NotNull
        public String toString() {
            return "Update(sessionTopic=" + this.f20617a + ", namespaces=" + this.f20618b + ")";
        }
    }

    public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public a() {
    }
}
