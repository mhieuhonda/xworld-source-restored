package io.adjoe.logging.backend.dto;

import io.adjoe.joshi.Json;
import io.adjoe.joshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@JsonClass
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lio/adjoe/logging/backend/dto/BatchSDKLogsRequest;", "", "Lio/adjoe/logging/backend/dto/SDKMetaDataRequest;", "metadata", "Lio/adjoe/logging/backend/dto/SDKLogRequest;", "logs", "<init>", "(Lio/adjoe/logging/backend/dto/SDKMetaDataRequest;Lio/adjoe/logging/backend/dto/SDKLogRequest;)V", "copy", "(Lio/adjoe/logging/backend/dto/SDKMetaDataRequest;Lio/adjoe/logging/backend/dto/SDKLogRequest;)Lio/adjoe/logging/backend/dto/BatchSDKLogsRequest;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class BatchSDKLogsRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SDKMetaDataRequest f27248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SDKLogRequest f27249b;

    public BatchSDKLogsRequest(@Json(name = "Metadata") @NotNull SDKMetaDataRequest metadata, @Json(name = "Logs") @NotNull SDKLogRequest logs) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(logs, "logs");
        this.f27248a = metadata;
        this.f27249b = logs;
    }

    @NotNull
    public final BatchSDKLogsRequest copy(@Json(name = "Metadata") @NotNull SDKMetaDataRequest metadata, @Json(name = "Logs") @NotNull SDKLogRequest logs) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(logs, "logs");
        return new BatchSDKLogsRequest(metadata, logs);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BatchSDKLogsRequest)) {
            return false;
        }
        BatchSDKLogsRequest batchSDKLogsRequest = (BatchSDKLogsRequest) obj;
        return Intrinsics.areEqual(this.f27248a, batchSDKLogsRequest.f27248a) && Intrinsics.areEqual(this.f27249b, batchSDKLogsRequest.f27249b);
    }

    public final int hashCode() {
        return this.f27249b.hashCode() + (this.f27248a.hashCode() * 31);
    }

    public final String toString() {
        return "BatchSDKLogsRequest(metadata=" + this.f27248a + ", logs=" + this.f27249b + ')';
    }
}
