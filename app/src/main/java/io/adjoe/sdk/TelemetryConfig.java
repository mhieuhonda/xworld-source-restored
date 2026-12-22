package io.adjoe.sdk;

import io.adjoe.joshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@JsonClass
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/adjoe/sdk/TelemetryConfig;", "", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class TelemetryConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f27651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Boolean f27652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Boolean f27653c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Boolean f27654d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f27655e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f27656f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f27657g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f27658h;

    public TelemetryConfig(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Integer num, String str, String str2, String str3) {
        this.f27651a = bool;
        this.f27652b = bool2;
        this.f27653c = bool3;
        this.f27654d = bool4;
        this.f27655e = num;
        this.f27656f = str;
        this.f27657g = str2;
        this.f27658h = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TelemetryConfig)) {
            return false;
        }
        TelemetryConfig telemetryConfig = (TelemetryConfig) obj;
        return Intrinsics.areEqual(this.f27651a, telemetryConfig.f27651a) && Intrinsics.areEqual(this.f27652b, telemetryConfig.f27652b) && Intrinsics.areEqual(this.f27653c, telemetryConfig.f27653c) && Intrinsics.areEqual(this.f27654d, telemetryConfig.f27654d) && Intrinsics.areEqual(this.f27655e, telemetryConfig.f27655e) && Intrinsics.areEqual(this.f27656f, telemetryConfig.f27656f) && Intrinsics.areEqual(this.f27657g, telemetryConfig.f27657g) && Intrinsics.areEqual(this.f27658h, telemetryConfig.f27658h);
    }

    public final int hashCode() {
        Boolean bool = this.f27651a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.f27652b;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.f27653c;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.f27654d;
        int iHashCode4 = (iHashCode3 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Integer num = this.f27655e;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f27656f;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f27657g;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f27658h;
        return iHashCode7 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return "TelemetryConfig(enableSDKMetrics=" + this.f27651a + ", enableSDKLogs=" + this.f27652b + ", enableSoftwareLogging=" + this.f27653c + ", enableForceSendLogsEscalation=" + this.f27654d + ", stackTraceMaxDepth=" + this.f27655e + ", minimalLogsLevel=" + this.f27656f + ", minimalEscalationLogsLevel=" + this.f27657g + ", logsPublicKey=" + this.f27658h + ')';
    }
}
