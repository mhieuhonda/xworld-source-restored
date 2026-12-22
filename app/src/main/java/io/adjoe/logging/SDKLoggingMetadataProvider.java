package io.adjoe.logging;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\n\u0010\t\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\n\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\n\u0010\f\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\r\u001a\u00020\u0003H&¨\u0006\u000e"}, d2 = {"Lio/adjoe/logging/SDKLoggingMetadataProvider;", "", "getAppID", "", "getDeviceID", "getDeviceModel", "getExternalUserUUID", "getOSVersion", "getPlatform", "getRewardsConnectUUID", "getSDKHash", "getSDKVersion", "getUserUUID", "getWrapper", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface SDKLoggingMetadataProvider {
    @NotNull
    String getAppID();

    String getDeviceID();

    @NotNull
    String getDeviceModel();

    String getExternalUserUUID();

    @NotNull
    String getOSVersion();

    @NotNull
    String getPlatform();

    String getRewardsConnectUUID();

    String getSDKHash();

    @NotNull
    String getSDKVersion();

    String getUserUUID();

    @NotNull
    String getWrapper();
}
