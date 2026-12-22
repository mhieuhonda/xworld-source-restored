package io.adjoe.logging;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u0004\u0018\u00010\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\rR\u0012\u0010\u0012\u001a\u00020\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lio/adjoe/logging/SDKLoggingRemoteConfigProvider;", "", "enableForceSendLogsEscalation", "", "getEnableForceSendLogsEscalation", "()Z", "enableSDKLogs", "getEnableSDKLogs", "enableSoftwareLogging", "getEnableSoftwareLogging", "logsPublicKey", "", "getLogsPublicKey", "()Ljava/lang/String;", "minimalEscalationLogsLevel", "getMinimalEscalationLogsLevel", "minimalLogsLevel", "getMinimalLogsLevel", "stackTraceMaxDepth", "", "getStackTraceMaxDepth", "()I", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface SDKLoggingRemoteConfigProvider {
    boolean getEnableForceSendLogsEscalation();

    boolean getEnableSDKLogs();

    boolean getEnableSoftwareLogging();

    String getLogsPublicKey();

    String getMinimalEscalationLogsLevel();

    String getMinimalLogsLevel();

    int getStackTraceMaxDepth();
}
