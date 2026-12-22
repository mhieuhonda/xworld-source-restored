package io.adjoe.johttp;

import com.reown.android.push.notifications.PushMessagingService;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B/\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006\u0012\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0004HÆ\u0003J\u001b\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006HÆ\u0003J\u000e\u0010\u0014\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\fJD\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u00062\b\b\u0002\u0010\t\u001a\u00028\u0000HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0004HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\t\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR#\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lio/adjoe/johttp/Response;", o5.a.GPS_DIRECTION_TRUE, "", ru.ok.android.sdk.d.PARAM_CODE, "", "headers", "", "", "", PushMessagingService.KEY_BODY, "(ILjava/util/Map;Ljava/lang/Object;)V", "getBody", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getCode", "()I", "getHeaders", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "(ILjava/util/Map;Ljava/lang/Object;)Lio/adjoe/johttp/Response;", "equals", "", "other", "hashCode", "toString", "johttp_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class Response<T> {
    private final T body;
    private final int code;
    private final Map<String, List<String>> headers;

    /* JADX WARN: Multi-variable type inference failed */
    public Response(int i10, Map<String, ? extends List<String>> headers, T t10) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.code = i10;
        this.headers = headers;
        this.body = t10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Response copy$default(Response response, int i10, Map map, Object obj, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            i10 = response.code;
        }
        if ((i11 & 2) != 0) {
            map = response.headers;
        }
        if ((i11 & 4) != 0) {
            obj = response.body;
        }
        return response.copy(i10, map, obj);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    public final Map<String, List<String>> component2() {
        return this.headers;
    }

    public final T component3() {
        return this.body;
    }

    public final Response<T> copy(int code, Map<String, ? extends List<String>> headers, T body) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        return new Response<>(code, headers, body);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Response)) {
            return false;
        }
        Response response = (Response) other;
        return this.code == response.code && Intrinsics.areEqual(this.headers, response.headers) && Intrinsics.areEqual(this.body, response.body);
    }

    public final T getBody() {
        return this.body;
    }

    public final int getCode() {
        return this.code;
    }

    public final Map<String, List<String>> getHeaders() {
        return this.headers;
    }

    public int hashCode() {
        int iHashCode = (this.headers.hashCode() + (this.code * 31)) * 31;
        T t10 = this.body;
        return iHashCode + (t10 == null ? 0 : t10.hashCode());
    }

    public String toString() {
        return "Response(code=" + this.code + ", headers=" + this.headers + ", body=" + this.body + ')';
    }
}
