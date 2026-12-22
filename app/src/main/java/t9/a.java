package t9;

import com.reown.android.internal.common.model.TransportType;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f45972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f45973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f45974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f45975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f45976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f45977f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f45978g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f45979h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f45980i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f45981j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Map f45982k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TransportType f45983l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Map f45984m;

    public a(long j10, @NotNull String topic, long j11, @NotNull String relay_protocol, String str, String str2, @NotNull String self_participant, String str3, boolean z10, @NotNull String pairingTopic, Map<String, String> map, TransportType transportType, Map<String, String> map2) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(relay_protocol, "relay_protocol");
        Intrinsics.checkNotNullParameter(self_participant, "self_participant");
        Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
        this.f45972a = j10;
        this.f45973b = topic;
        this.f45974c = j11;
        this.f45975d = relay_protocol;
        this.f45976e = str;
        this.f45977f = str2;
        this.f45978g = self_participant;
        this.f45979h = str3;
        this.f45980i = z10;
        this.f45981j = pairingTopic;
        this.f45982k = map;
        this.f45983l = transportType;
        this.f45984m = map2;
    }

    public final long component1() {
        return this.f45972a;
    }

    @NotNull
    public final String component10() {
        return this.f45981j;
    }

    public final Map<String, String> component11() {
        return this.f45982k;
    }

    public final TransportType component12() {
        return this.f45983l;
    }

    public final Map<String, String> component13() {
        return this.f45984m;
    }

    @NotNull
    public final String component2() {
        return this.f45973b;
    }

    public final long component3() {
        return this.f45974c;
    }

    @NotNull
    public final String component4() {
        return this.f45975d;
    }

    public final String component5() {
        return this.f45976e;
    }

    public final String component6() {
        return this.f45977f;
    }

    @NotNull
    public final String component7() {
        return this.f45978g;
    }

    public final String component8() {
        return this.f45979h;
    }

    public final boolean component9() {
        return this.f45980i;
    }

    @NotNull
    public final a copy(long j10, @NotNull String topic, long j11, @NotNull String relay_protocol, String str, String str2, @NotNull String self_participant, String str3, boolean z10, @NotNull String pairingTopic, Map<String, String> map, TransportType transportType, Map<String, String> map2) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(relay_protocol, "relay_protocol");
        Intrinsics.checkNotNullParameter(self_participant, "self_participant");
        Intrinsics.checkNotNullParameter(pairingTopic, "pairingTopic");
        return new a(j10, topic, j11, relay_protocol, str, str2, self_participant, str3, z10, pairingTopic, map, transportType, map2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f45972a == aVar.f45972a && Intrinsics.areEqual(this.f45973b, aVar.f45973b) && this.f45974c == aVar.f45974c && Intrinsics.areEqual(this.f45975d, aVar.f45975d) && Intrinsics.areEqual(this.f45976e, aVar.f45976e) && Intrinsics.areEqual(this.f45977f, aVar.f45977f) && Intrinsics.areEqual(this.f45978g, aVar.f45978g) && Intrinsics.areEqual(this.f45979h, aVar.f45979h) && this.f45980i == aVar.f45980i && Intrinsics.areEqual(this.f45981j, aVar.f45981j) && Intrinsics.areEqual(this.f45982k, aVar.f45982k) && this.f45983l == aVar.f45983l && Intrinsics.areEqual(this.f45984m, aVar.f45984m);
    }

    public final String getController_key() {
        return this.f45977f;
    }

    public final long getExpiry() {
        return this.f45974c;
    }

    public final long getId() {
        return this.f45972a;
    }

    @NotNull
    public final String getPairingTopic() {
        return this.f45981j;
    }

    public final String getPeer_participant() {
        return this.f45979h;
    }

    public final Map<String, String> getProperties() {
        return this.f45982k;
    }

    public final String getRelay_data() {
        return this.f45976e;
    }

    @NotNull
    public final String getRelay_protocol() {
        return this.f45975d;
    }

    public final Map<String, String> getScoped_properties() {
        return this.f45984m;
    }

    @NotNull
    public final String getSelf_participant() {
        return this.f45978g;
    }

    @NotNull
    public final String getTopic() {
        return this.f45973b;
    }

    public final TransportType getTransport_type() {
        return this.f45983l;
    }

    public int hashCode() {
        int iA = ((((((a2.k.a(this.f45972a) * 31) + this.f45973b.hashCode()) * 31) + a2.k.a(this.f45974c)) * 31) + this.f45975d.hashCode()) * 31;
        String str = this.f45976e;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f45977f;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f45978g.hashCode()) * 31;
        String str3 = this.f45979h;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + androidx.compose.animation.f.a(this.f45980i)) * 31) + this.f45981j.hashCode()) * 31;
        Map map = this.f45982k;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        TransportType transportType = this.f45983l;
        int iHashCode5 = (iHashCode4 + (transportType == null ? 0 : transportType.hashCode())) * 31;
        Map map2 = this.f45984m;
        return iHashCode5 + (map2 != null ? map2.hashCode() : 0);
    }

    public final boolean is_acknowledged() {
        return this.f45980i;
    }

    @NotNull
    public String toString() {
        return "GetListOfSessionDaos(id=" + this.f45972a + ", topic=" + this.f45973b + ", expiry=" + this.f45974c + ", relay_protocol=" + this.f45975d + ", relay_data=" + this.f45976e + ", controller_key=" + this.f45977f + ", self_participant=" + this.f45978g + ", peer_participant=" + this.f45979h + ", is_acknowledged=" + this.f45980i + ", pairingTopic=" + this.f45981j + ", properties=" + this.f45982k + ", transport_type=" + this.f45983l + ", scoped_properties=" + this.f45984m + ")";
    }
}
