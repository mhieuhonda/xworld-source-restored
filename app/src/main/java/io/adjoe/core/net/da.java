package io.adjoe.core.net;

import io.adjoe.logging.SDKLoggingRemoteConfigProvider;
import io.adjoe.sdk.TelemetryConfig;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class da implements SDKLoggingRemoteConfigProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hf f25994a;

    public da(hf telemetryConfigHolder) {
        Intrinsics.checkNotNullParameter(telemetryConfigHolder, "telemetryConfigHolder");
        this.f25994a = telemetryConfigHolder;
    }

    @Override // io.adjoe.logging.SDKLoggingRemoteConfigProvider
    public final boolean getEnableForceSendLogsEscalation() {
        Boolean bool;
        TelemetryConfig telemetryConfig = this.f25994a.f26190b;
        if (telemetryConfig == null || (bool = telemetryConfig.f27654d) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // io.adjoe.logging.SDKLoggingRemoteConfigProvider
    public final boolean getEnableSDKLogs() {
        Boolean bool;
        TelemetryConfig telemetryConfig = this.f25994a.f26190b;
        if (telemetryConfig == null || (bool = telemetryConfig.f27652b) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // io.adjoe.logging.SDKLoggingRemoteConfigProvider
    public final boolean getEnableSoftwareLogging() {
        Boolean bool;
        TelemetryConfig telemetryConfig = this.f25994a.f26190b;
        if (telemetryConfig == null || (bool = telemetryConfig.f27653c) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // io.adjoe.logging.SDKLoggingRemoteConfigProvider
    public final String getLogsPublicKey() {
        TelemetryConfig telemetryConfig = this.f25994a.f26190b;
        if (telemetryConfig != null) {
            return telemetryConfig.f27658h;
        }
        return null;
    }

    @Override // io.adjoe.logging.SDKLoggingRemoteConfigProvider
    public final String getMinimalEscalationLogsLevel() {
        TelemetryConfig telemetryConfig = this.f25994a.f26190b;
        if (telemetryConfig != null) {
            return telemetryConfig.f27657g;
        }
        return null;
    }

    @Override // io.adjoe.logging.SDKLoggingRemoteConfigProvider
    public final String getMinimalLogsLevel() {
        TelemetryConfig telemetryConfig = this.f25994a.f26190b;
        if (telemetryConfig != null) {
            return telemetryConfig.f27656f;
        }
        return null;
    }

    @Override // io.adjoe.logging.SDKLoggingRemoteConfigProvider
    public final int getStackTraceMaxDepth() {
        Integer num;
        TelemetryConfig telemetryConfig = this.f25994a.f26190b;
        if (telemetryConfig == null || (num = telemetryConfig.f27655e) == null) {
            return 3;
        }
        return num.intValue();
    }
}
