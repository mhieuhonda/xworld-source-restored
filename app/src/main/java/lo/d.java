package lo;

import com.google.common.net.HttpHeaders;
import ho.h;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class d implements Interceptor {
    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        h hVar = (h) request.tag(h.class);
        if (hVar != null) {
            long jOffsetSize = hVar.offsetSize();
            if (jOffsetSize >= 0) {
                request = request.newBuilder().addHeader(HttpHeaders.RANGE, "bytes=" + jOffsetSize + "-").tag((Class<? super ko.a>) ko.a.class, new ko.a(jOffsetSize)).build();
            }
        }
        return chain.proceed(request);
    }
}
