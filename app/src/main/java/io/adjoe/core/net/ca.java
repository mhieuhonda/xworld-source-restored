package io.adjoe.core.net;

import io.adjoe.internal.SDKInfoProvider;
import io.adjoe.logging.SDKLoggingMetadataProvider;
import io.adjoe.passkey.PasskeyData;
import io.adjoe.utils.ApplicationInfoProvider;
import io.adjoe.utils.DeviceInfoProvider;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class ca implements SDKLoggingMetadataProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ApplicationInfoProvider f25956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SDKInfoProvider f25957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DeviceInfoProvider f25958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final cf f25959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i7 f25960e;

    public ca(ApplicationInfoProvider applicationInfoProvider, SDKInfoProvider sdkInfoProvider, DeviceInfoProvider deviceInfoProvider, cf sharedPreferenceRepository, i7 passkeyHolder) {
        Intrinsics.checkNotNullParameter(applicationInfoProvider, "applicationInfoProvider");
        Intrinsics.checkNotNullParameter(sdkInfoProvider, "sdkInfoProvider");
        Intrinsics.checkNotNullParameter(deviceInfoProvider, "deviceInfoProvider");
        Intrinsics.checkNotNullParameter(sharedPreferenceRepository, "sharedPreferenceRepository");
        Intrinsics.checkNotNullParameter(passkeyHolder, "passkeyHolder");
        this.f25956a = applicationInfoProvider;
        this.f25957b = sdkInfoProvider;
        this.f25958c = deviceInfoProvider;
        this.f25959d = sharedPreferenceRepository;
        this.f25960e = passkeyHolder;
    }

    @Override // io.adjoe.logging.SDKLoggingMetadataProvider
    public final String getAppID() {
        return this.f25956a.getCurrentPackageName();
    }

    @Override // io.adjoe.logging.SDKLoggingMetadataProvider
    public final String getDeviceID() {
        return (String) this.f25959d.a("c", String.class, null);
    }

    @Override // io.adjoe.logging.SDKLoggingMetadataProvider
    public final String getDeviceModel() {
        return this.f25958c.getDeviceModel();
    }

    @Override // io.adjoe.logging.SDKLoggingMetadataProvider
    public final String getExternalUserUUID() {
        return (String) this.f25959d.a("g", String.class, null);
    }

    @Override // io.adjoe.logging.SDKLoggingMetadataProvider
    public final String getOSVersion() {
        return this.f25958c.getOSVersion();
    }

    @Override // io.adjoe.logging.SDKLoggingMetadataProvider
    public final String getPlatform() {
        return "Android";
    }

    @Override // io.adjoe.logging.SDKLoggingMetadataProvider
    public final String getRewardsConnectUUID() {
        PasskeyData passkeyData = this.f25960e.f26206b;
        if (passkeyData != null) {
            return passkeyData.getUuid();
        }
        return null;
    }

    @Override // io.adjoe.logging.SDKLoggingMetadataProvider
    public final String getSDKHash() {
        return (String) this.f25959d.a("h", String.class, null);
    }

    @Override // io.adjoe.logging.SDKLoggingMetadataProvider
    public final String getSDKVersion() {
        return this.f25957b.getVersionName();
    }

    @Override // io.adjoe.logging.SDKLoggingMetadataProvider
    public final String getUserUUID() {
        return (String) this.f25959d.a("f", String.class, null);
    }

    @Override // io.adjoe.logging.SDKLoggingMetadataProvider
    public final String getWrapper() {
        String strA = ge.a();
        return strA == null ? "Java" : strA;
    }
}
