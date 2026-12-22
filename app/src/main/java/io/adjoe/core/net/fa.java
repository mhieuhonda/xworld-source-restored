package io.adjoe.core.net;

import io.adjoe.monitoring.SDKMonitoringRemoteConfigProvider;
import io.adjoe.sdk.TelemetryConfig;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class fa implements SDKMonitoringRemoteConfigProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hf f26086a;

    public fa(hf telemetryConfigHolder) {
        Intrinsics.checkNotNullParameter(telemetryConfigHolder, "telemetryConfigHolder");
        this.f26086a = telemetryConfigHolder;
    }

    @Override // io.adjoe.monitoring.SDKMonitoringRemoteConfigProvider
    public final boolean getEnableSDKMetrics() {
        Boolean bool;
        TelemetryConfig telemetryConfig = this.f26086a.f26190b;
        if (telemetryConfig == null || (bool = telemetryConfig.f27651a) == null) {
            return false;
        }
        return bool.booleanValue();
    }
}
