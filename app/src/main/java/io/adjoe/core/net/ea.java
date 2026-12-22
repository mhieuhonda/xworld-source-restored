package io.adjoe.core.net;

import io.adjoe.internal.SDKInfoProvider;
import io.adjoe.monitoring.SDKMonitoringMetadataProvider;
import io.adjoe.utils.DeviceInfoProvider;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class ea implements SDKMonitoringMetadataProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SDKInfoProvider f26035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DeviceInfoProvider f26036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final cf f26037c;

    public ea(SDKInfoProvider sdkInfoProvider, DeviceInfoProvider deviceInfoProvider, cf sharedPreferenceRepository) {
        Intrinsics.checkNotNullParameter(sdkInfoProvider, "sdkInfoProvider");
        Intrinsics.checkNotNullParameter(deviceInfoProvider, "deviceInfoProvider");
        Intrinsics.checkNotNullParameter(sharedPreferenceRepository, "sharedPreferenceRepository");
        this.f26035a = sdkInfoProvider;
        this.f26036b = deviceInfoProvider;
        this.f26037c = sharedPreferenceRepository;
    }

    @Override // io.adjoe.monitoring.SDKMonitoringMetadataProvider
    public final String getOSVersion() {
        return this.f26036b.getOSVersion();
    }

    @Override // io.adjoe.monitoring.SDKMonitoringMetadataProvider
    public final String getPlatform() {
        return "Android";
    }

    @Override // io.adjoe.monitoring.SDKMonitoringMetadataProvider
    public final String getSDKHash() {
        return (String) this.f26037c.a("h", String.class, null);
    }

    @Override // io.adjoe.monitoring.SDKMonitoringMetadataProvider
    public final String getSDKVersion() {
        return this.f26035a.getVersionName();
    }

    @Override // io.adjoe.monitoring.SDKMonitoringMetadataProvider
    public final String getWrapper() {
        String strA = ge.a();
        return strA == null ? "Java" : strA;
    }
}
