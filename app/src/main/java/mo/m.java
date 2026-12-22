package mo;

import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.RequestBody;
import rxhttp.wrapper.param.Method;

/* JADX INFO: loaded from: classes8.dex */
public interface m {
    Request buildRequest();

    RequestBody buildRequestBody();

    Headers getHeaders();

    HttpUrl getHttpUrl();

    Method getMethod();

    RequestBody getRequestBody();

    String getSimpleUrl();

    String getUrl();
}
