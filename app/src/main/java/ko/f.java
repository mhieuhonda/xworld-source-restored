package ko;

import j$.util.Objects;
import okhttp3.Headers;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Response f30245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f30246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ResponseBody f30247c;

    public f(Response response, Object obj, ResponseBody responseBody) {
        this.f30245a = response;
        this.f30246b = obj;
        this.f30247c = responseBody;
    }

    public static <T> f error(ResponseBody responseBody, Response response) {
        Objects.requireNonNull(responseBody, "body == null");
        Objects.requireNonNull(response, "rawResponse == null");
        if (response.getIsSuccessful()) {
            throw new IllegalArgumentException("rawResponse should not be successful response");
        }
        return new f(response, null, responseBody);
    }

    public static <T> f success(T t10, Response response) {
        Objects.requireNonNull(response, "rawResponse == null");
        if (response.getIsSuccessful()) {
            return new f(response, t10, null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    public Object body() {
        return this.f30246b;
    }

    public int code() {
        return this.f30245a.code();
    }

    public ResponseBody errorBody() {
        return this.f30247c;
    }

    public Headers headers() {
        return this.f30245a.headers();
    }

    public boolean isSuccessful() {
        return this.f30245a.getIsSuccessful();
    }

    public String message() {
        return this.f30245a.message();
    }

    public Response raw() {
        return this.f30245a;
    }

    public String toString() {
        return this.f30245a.toString();
    }
}
