package a9;

import a2.k;
import com.reown.android.internal.common.model.Expiry;
import com.reown.android.internal.common.model.TransportType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q8.e;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f184e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Expiry f185f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TransportType f186g;

    public a(long j10, @NotNull e topic, @NotNull String method, String str, Object obj, Expiry expiry, TransportType transportType) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(method, "method");
        this.f180a = j10;
        this.f181b = topic;
        this.f182c = method;
        this.f183d = str;
        this.f184e = obj;
        this.f185f = expiry;
        this.f186g = transportType;
    }

    public static /* synthetic */ a copy$default(a aVar, long j10, e eVar, String str, String str2, Object obj, Expiry expiry, TransportType transportType, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            j10 = aVar.f180a;
        }
        long j11 = j10;
        if ((i10 & 2) != 0) {
            eVar = aVar.f181b;
        }
        e eVar2 = eVar;
        if ((i10 & 4) != 0) {
            str = aVar.f182c;
        }
        String str3 = str;
        if ((i10 & 8) != 0) {
            str2 = aVar.f183d;
        }
        String str4 = str2;
        if ((i10 & 16) != 0) {
            obj = aVar.f184e;
        }
        return aVar.copy(j11, eVar2, str3, str4, obj, (i10 & 32) != 0 ? aVar.f185f : expiry, (i10 & 64) != 0 ? aVar.f186g : transportType);
    }

    public final long component1() {
        return this.f180a;
    }

    @NotNull
    public final e component2() {
        return this.f181b;
    }

    @NotNull
    public final String component3() {
        return this.f182c;
    }

    public final String component4() {
        return this.f183d;
    }

    public final Object component5() {
        return this.f184e;
    }

    public final Expiry component6() {
        return this.f185f;
    }

    public final TransportType component7() {
        return this.f186g;
    }

    @NotNull
    public final a copy(long j10, @NotNull e topic, @NotNull String method, String str, Object obj, Expiry expiry, TransportType transportType) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(method, "method");
        return new a(j10, topic, method, str, obj, expiry, transportType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f180a == aVar.f180a && Intrinsics.areEqual(this.f181b, aVar.f181b) && Intrinsics.areEqual(this.f182c, aVar.f182c) && Intrinsics.areEqual(this.f183d, aVar.f183d) && Intrinsics.areEqual(this.f184e, aVar.f184e) && Intrinsics.areEqual(this.f185f, aVar.f185f) && this.f186g == aVar.f186g;
    }

    public final String getChainId() {
        return this.f183d;
    }

    public final Expiry getExpiry() {
        return this.f185f;
    }

    public final long getId() {
        return this.f180a;
    }

    @NotNull
    public final String getMethod() {
        return this.f182c;
    }

    public final Object getParams() {
        return this.f184e;
    }

    @NotNull
    public final e getTopic() {
        return this.f181b;
    }

    public final TransportType getTransportType() {
        return this.f186g;
    }

    public int hashCode() {
        int iA = ((((k.a(this.f180a) * 31) + this.f181b.hashCode()) * 31) + this.f182c.hashCode()) * 31;
        String str = this.f183d;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        Object obj = this.f184e;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        Expiry expiry = this.f185f;
        int iHashCode3 = (iHashCode2 + (expiry == null ? 0 : expiry.hashCode())) * 31;
        TransportType transportType = this.f186g;
        return iHashCode3 + (transportType != null ? transportType.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Request(id=" + this.f180a + ", topic=" + this.f181b + ", method=" + this.f182c + ", chainId=" + this.f183d + ", params=" + this.f184e + ", expiry=" + this.f185f + ", transportType=" + this.f186g + ")";
    }

    public /* synthetic */ a(long j10, e eVar, String str, String str2, Object obj, Expiry expiry, TransportType transportType, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, eVar, str, str2, obj, (i10 & 32) != 0 ? null : expiry, transportType);
    }
}
