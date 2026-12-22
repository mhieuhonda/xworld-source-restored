package h1;

import java.util.Map;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public final class d implements c, a {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final OkHttpClient f25398Suddo;
    public Request Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final Request.Builder f25399Sudif;
    public Response Sudint;

    public d(OkHttpClient okHttpClient, String str) {
        Request.Builder builderUrl = new Request.Builder().url(str);
        this.f25398Suddo = okHttpClient;
        this.f25399Sudif = builderUrl;
    }

    public final void Suddo(Map map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        for (Class cls : map.keySet()) {
            this.f25399Sudif.tag((Class<? super Object>) cls, map.get(cls));
        }
    }

    public final String Suddo(String str) {
        Response response = this.Sudint;
        if (response == null) {
            return null;
        }
        return response.header(str);
    }
}
