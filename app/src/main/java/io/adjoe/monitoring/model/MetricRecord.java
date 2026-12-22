package io.adjoe.monitoring.model;

import a2.k;
import androidx.compose.animation.f;
import io.adjoe.foundation.AbstractC1104a0;
import io.adjoe.joshi.JsonClass;
import io.adjoe.utils.Time;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@JsonClass
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/adjoe/monitoring/model/MetricRecord;", "", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class MetricRecord {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f27320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f27321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Time f27322e;

    public MetricRecord(String id2, String name, long j10, boolean z10, Time timestamp) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        this.f27318a = id2;
        this.f27319b = name;
        this.f27320c = j10;
        this.f27321d = z10;
        this.f27322e = timestamp;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MetricRecord)) {
            return false;
        }
        MetricRecord metricRecord = (MetricRecord) obj;
        return Intrinsics.areEqual(this.f27318a, metricRecord.f27318a) && Intrinsics.areEqual(this.f27319b, metricRecord.f27319b) && this.f27320c == metricRecord.f27320c && this.f27321d == metricRecord.f27321d && Intrinsics.areEqual(this.f27322e, metricRecord.f27322e);
    }

    public final int hashCode() {
        return this.f27322e.hashCode() + ((f.a(this.f27321d) + ((k.a(this.f27320c) + AbstractC1104a0.a(this.f27319b, this.f27318a.hashCode() * 31, 31)) * 31)) * 31);
    }

    public final String toString() {
        return "MetricRecord(id=" + this.f27318a + ", name=" + this.f27319b + ", durationNanos=" + this.f27320c + ", isError=" + this.f27321d + ", timestamp=" + this.f27322e + ')';
    }
}
