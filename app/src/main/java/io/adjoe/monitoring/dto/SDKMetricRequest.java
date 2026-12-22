package io.adjoe.monitoring.dto;

import a2.k;
import androidx.compose.animation.f;
import io.adjoe.foundation.AbstractC1104a0;
import io.adjoe.joshi.Json;
import io.adjoe.joshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@JsonClass
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ8\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u00062\b\b\u0003\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lio/adjoe/monitoring/dto/SDKMetricRequest;", "", "Lio/adjoe/monitoring/dto/Label;", "labels", "", "isError", "", "metricName", "", "duration", "<init>", "(Lio/adjoe/monitoring/dto/Label;ZLjava/lang/String;J)V", "copy", "(Lio/adjoe/monitoring/dto/Label;ZLjava/lang/String;J)Lio/adjoe/monitoring/dto/SDKMetricRequest;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class SDKMetricRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Label f27309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f27310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f27311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f27312d;

    public SDKMetricRequest(@Json(name = "Labels") @NotNull Label labels, @Json(name = "IsError") boolean z10, @Json(name = "Name") @NotNull String metricName, @Json(name = "Duration") long j10) {
        Intrinsics.checkNotNullParameter(labels, "labels");
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        this.f27309a = labels;
        this.f27310b = z10;
        this.f27311c = metricName;
        this.f27312d = j10;
    }

    @NotNull
    public final SDKMetricRequest copy(@Json(name = "Labels") @NotNull Label labels, @Json(name = "IsError") boolean isError, @Json(name = "Name") @NotNull String metricName, @Json(name = "Duration") long duration) {
        Intrinsics.checkNotNullParameter(labels, "labels");
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        return new SDKMetricRequest(labels, isError, metricName, duration);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SDKMetricRequest)) {
            return false;
        }
        SDKMetricRequest sDKMetricRequest = (SDKMetricRequest) obj;
        return Intrinsics.areEqual(this.f27309a, sDKMetricRequest.f27309a) && this.f27310b == sDKMetricRequest.f27310b && Intrinsics.areEqual(this.f27311c, sDKMetricRequest.f27311c) && this.f27312d == sDKMetricRequest.f27312d;
    }

    public final int hashCode() {
        return k.a(this.f27312d) + AbstractC1104a0.a(this.f27311c, (f.a(this.f27310b) + (this.f27309a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "SDKMetricRequest(labels=" + this.f27309a + ", isError=" + this.f27310b + ", metricName=" + this.f27311c + ", duration=" + this.f27312d + ')';
    }
}
