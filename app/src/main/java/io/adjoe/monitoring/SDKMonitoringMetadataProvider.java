package io.adjoe.monitoring;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\b"}, d2 = {"Lio/adjoe/monitoring/SDKMonitoringMetadataProvider;", "", "getOSVersion", "", "getPlatform", "getSDKHash", "getSDKVersion", "getWrapper", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface SDKMonitoringMetadataProvider {
    @NotNull
    String getOSVersion();

    @NotNull
    String getPlatform();

    String getSDKHash();

    @NotNull
    String getSDKVersion();

    @NotNull
    String getWrapper();
}
