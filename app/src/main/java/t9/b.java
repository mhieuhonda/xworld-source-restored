package t9;

import com.reown.android.internal.common.model.TransportType;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f45985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f45986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f45987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f45988d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f45989e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f45990f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f45991g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f45992h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f45993i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f45994j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Map f45995k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TransportType f45996l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Map f45997m;

    public b(long j10, @NotNull String topic, long j11, @NotNull String relay_protocol, String str, String str2, @NotNull String self_participant, String str3, boolean z10, @NotNull String pairingTopic, Map<String, String> map, TransportType transportType, Map<String, String> map2) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(relay_protocol, "relay_protocol");
        Intrinsics.checkNotNullParameter(self_participant, "self_participant");
        Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
        this.f45985a = j10;
        this.f45986b = topic;
        this.f45987c = j11;
        this.f45988d = relay_protocol;
        this.f45989e = str;
        this.f45990f = str2;
        this.f45991g = self_participant;
        this.f45992h = str3;
        this.f45993i = z10;
        this.f45994j = pairingTopic;
        this.f45995k = map;
        this.f45996l = transportType;
        this.f45997m = map2;
    }

    public final long component1() {
        return this.f45985a;
    }

    @NotNull
    public final String component10() {
        return this.f45994j;
    }

    public final Map<String, String> component11() {
        return this.f45995k;
    }

    public final TransportType component12() {
        return this.f45996l;
    }

    public final Map<String, String> component13() {
        return this.f45997m;
    }

    @NotNull
    public final String component2() {
        return this.f45986b;
    }

    public final long component3() {
        return this.f45987c;
    }

    @NotNull
    public final String component4() {
        return this.f45988d;
    }

    public final String component5() {
        return this.f45989e;
    }

    public final String component6() {
        return this.f45990f;
    }

    @NotNull
    public final String component7() {
        return this.f45991g;
    }

    public final String component8() {
        return this.f45992h;
    }

    public final boolean component9() {
        return this.f45993i;
    }

    @NotNull
    public final b copy(long j10, @NotNull String topic, long j11, @NotNull String relay_protocol, String str, String str2, @NotNull String self_participant, String str3, boolean z10, @NotNull String pairingTopic, Map<String, String> map, TransportType transportType, Map<String, String> map2) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(relay_protocol, "relay_protocol");
        Intrinsics.checkNotNullParameter(self_participant, "self_participant");
        Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
        return new b(j10, topic, j11, relay_protocol, str, str2, self_participant, str3, z10, pairingTopic, map, transportType, map2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f45985a == bVar.f45985a && Intrinsics.areEqual(this.f45986b, bVar.f45986b) && this.f45987c == bVar.f45987c && Intrinsics.areEqual(this.f45988d, bVar.f45988d) && Intrinsics.areEqual(this.f45989e, bVar.f45989e) && Intrinsics.areEqual(this.f45990f, bVar.f45990f) && Intrinsics.areEqual(this.f45991g, bVar.f45991g) && Intrinsics.areEqual(this.f45992h, bVar.f45992h) && this.f45993i == bVar.f45993i && Intrinsics.areEqual(this.f45994j, bVar.f45994j) && Intrinsics.areEqual(this.f45995k, bVar.f45995k) && this.f45996l == bVar.f45996l && Intrinsics.areEqual(this.f45997m, bVar.f45997m);
    }

    public final String getController_key() {
        return this.f45990f;
    }

    public final long getExpiry() {
        return this.f45987c;
    }

    public final long getId() {
        return this.f45985a;
    }

    @NotNull
    public final String getPairingTopic() {
        return this.f45994j;
    }

    public final String getPeer_participant() {
        return this.f45992h;
    }

    public final Map<String, String> getProperties() {
        return this.f45995k;
    }

    public final String getRelay_data() {
        return this.f45989e;
    }

    @NotNull
    public final String getRelay_protocol() {
        return this.f45988d;
    }

    public final Map<String, String> getScoped_properties() {
        return this.f45997m;
    }

    @NotNull
    public final String getSelf_participant() {
        return this.f45991g;
    }

    @NotNull
    public final String getTopic() {
        return this.f45986b;
    }

    public final TransportType getTransport_type() {
        return this.f45996l;
    }

    public int hashCode() {
        int iA = ((((((a2.k.a(this.f45985a) * 31) + this.f45986b.hashCode()) * 31) + a2.k.a(this.f45987c)) * 31) + this.f45988d.hashCode()) * 31;
        String str = this.f45989e;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f45990f;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f45991g.hashCode()) * 31;
        String str3 = this.f45992h;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + androidx.compose.animation.f.a(this.f45993i)) * 31) + this.f45994j.hashCode()) * 31;
        Map map = this.f45995k;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        TransportType transportType = this.f45996l;
        int iHashCode5 = (iHashCode4 + (transportType == null ? 0 : transportType.hashCode())) * 31;
        Map map2 = this.f45997m;
        return iHashCode5 + (map2 != null ? map2.hashCode() : 0);
    }

    public final boolean is_acknowledged() {
        return this.f45993i;
    }

    @NotNull
    public String toString() {
        return "GetSessionByTopic(id=" + this.f45985a + ", topic=" + this.f45986b + ", expiry=" + this.f45987c + ", relay_protocol=" + this.f45988d + ", relay_data=" + this.f45989e + ", controller_key=" + this.f45990f + ", self_participant=" + this.f45991g + ", peer_participant=" + this.f45992h + ", is_acknowledged=" + this.f45993i + ", pairingTopic=" + this.f45994j + ", properties=" + this.f45995k + ", transport_type=" + this.f45996l + ", scoped_properties=" + this.f45997m + ")";
    }
}
