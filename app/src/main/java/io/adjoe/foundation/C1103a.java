package io.adjoe.foundation;

import io.adjoe.monitoring.AsyncTimer;
import io.adjoe.monitoring.MetricName;
import io.adjoe.monitoring.model.MetricRecord;
import io.adjoe.utils.IdGenerator;
import io.adjoe.utils.TimeKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.adjoe.foundation.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1103a implements AsyncTimer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MetricName f26997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o1 f26998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f26999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Long f27000d;

    public C1103a(MetricName metricName, L0 metricsBuilder, o1 onMetricIsReady) {
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        Intrinsics.checkNotNullParameter(metricsBuilder, "metricsBuilder");
        Intrinsics.checkNotNullParameter(onMetricIsReady, "onMetricIsReady");
        this.f26997a = metricName;
        this.f26998b = onMetricIsReady;
        this.f26999c = System.nanoTime();
    }

    @Override // io.adjoe.monitoring.AsyncTimer
    public final void cancel() {
        if (isFinished()) {
            return;
        }
        this.f27000d = Long.valueOf(System.nanoTime());
    }

    @Override // io.adjoe.monitoring.AsyncTimer
    public final void finish(boolean z10) {
        if (isFinished()) {
            return;
        }
        long jNanoTime = System.nanoTime();
        this.f27000d = Long.valueOf(jNanoTime);
        long j10 = jNanoTime - this.f26999c;
        MetricName metricName = this.f26997a;
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        this.f26998b.invoke(new MetricRecord(IdGenerator.INSTANCE.generateRandomId(), metricName.getMetric(), j10, z10, TimeKt.now()));
    }

    @Override // io.adjoe.monitoring.AsyncTimer
    public final long getElapsedNanos() {
        Long l10 = this.f27000d;
        return (l10 != null ? l10.longValue() : System.nanoTime()) - this.f26999c;
    }

    @Override // io.adjoe.monitoring.AsyncTimer
    public final boolean isFinished() {
        return this.f27000d != null;
    }
}
