package io.adjoe.logging.backend.dto;

import io.adjoe.joshi.Json;
import io.adjoe.joshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@JsonClass
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J$\u0010\u0007\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lio/adjoe/logging/backend/dto/SDKLogRequest;", "", "", "algorithm", "logs", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lio/adjoe/logging/backend/dto/SDKLogRequest;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class SDKLogRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27267b;

    public SDKLogRequest(@Json(name = "Algorithm") @NotNull String algorithm, @Json(name = "Data") @NotNull String logs) {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        Intrinsics.checkNotNullParameter(logs, "logs");
        this.f27266a = algorithm;
        this.f27267b = logs;
    }

    @NotNull
    public final SDKLogRequest copy(@Json(name = "Algorithm") @NotNull String algorithm, @Json(name = "Data") @NotNull String logs) {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        Intrinsics.checkNotNullParameter(logs, "logs");
        return new SDKLogRequest(algorithm, logs);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SDKLogRequest)) {
            return false;
        }
        SDKLogRequest sDKLogRequest = (SDKLogRequest) obj;
        return Intrinsics.areEqual(this.f27266a, sDKLogRequest.f27266a) && Intrinsics.areEqual(this.f27267b, sDKLogRequest.f27267b);
    }

    public final int hashCode() {
        return this.f27267b.hashCode() + (this.f27266a.hashCode() * 31);
    }

    public final String toString() {
        return "SDKLogRequest(algorithm=" + this.f27266a + ", logs=" + this.f27267b + ')';
    }
}
