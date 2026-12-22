package io.adjoe.johttp;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u0005\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u001b\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J9\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u001a\b\u0002\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u00052\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR#\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lio/adjoe/johttp/RawResponse;", "", ru.ok.android.sdk.d.PARAM_CODE, "", "headers", "", "", "", "rawBody", "(ILjava/util/Map;Ljava/lang/String;)V", "getCode", "()I", "getHeaders", "()Ljava/util/Map;", "getRawBody", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class RawResponse {
    private final int code;
    private final Map<String, List<String>> headers;
    private final String rawBody;

    /* JADX WARN: Multi-variable type inference failed */
    public RawResponse(int i10, Map<String, ? extends List<String>> headers, String rawBody) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(rawBody, "rawBody");
        this.code = i10;
        this.headers = headers;
        this.rawBody = rawBody;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RawResponse copy$default(RawResponse rawResponse, int i10, Map map, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = rawResponse.code;
        }
        if ((i11 & 2) != 0) {
            map = rawResponse.headers;
        }
        if ((i11 & 4) != 0) {
            str = rawResponse.rawBody;
        }
        return rawResponse.copy(i10, map, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    public final Map<String, List<String>> component2() {
        return this.headers;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRawBody() {
        return this.rawBody;
    }

    public final RawResponse copy(int code, Map<String, ? extends List<String>> headers, String rawBody) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(rawBody, "rawBody");
        return new RawResponse(code, headers, rawBody);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RawResponse)) {
            return false;
        }
        RawResponse rawResponse = (RawResponse) other;
        return this.code == rawResponse.code && Intrinsics.areEqual(this.headers, rawResponse.headers) && Intrinsics.areEqual(this.rawBody, rawResponse.rawBody);
    }

    public final int getCode() {
        return this.code;
    }

    public final Map<String, List<String>> getHeaders() {
        return this.headers;
    }

    public final String getRawBody() {
        return this.rawBody;
    }

    public int hashCode() {
        return this.rawBody.hashCode() + ((this.headers.hashCode() + (this.code * 31)) * 31);
    }

    public String toString() {
        return "RawResponse(code=" + this.code + ", headers=" + this.headers + ", rawBody=" + this.rawBody + ')';
    }
}
