package pro.xworld.app.webview.cacheload;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes8.dex */
public class f implements Interceptor {
    @Override // okhttp3.Interceptor
    @NonNull
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        String strHeader = request.header(h.KEY_CACHE);
        Response responseProceed = chain.proceed(request);
        return (strHeader == null || TextUtils.isEmpty(strHeader) || !strHeader.equals("NORMAL")) ? responseProceed.newBuilder().removeHeader("pragma").removeHeader(HttpHeaders.CACHE_CONTROL).header(HttpHeaders.CACHE_CONTROL, "max-age=3153600000").build() : responseProceed;
    }
}
