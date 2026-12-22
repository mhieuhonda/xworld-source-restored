package vo;

import android.util.Log;
import tech.sud.logger.LogUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public String f47222Suddo = "HttpLoggingInterceptor";

    public final void Suddo(String str) {
        if (d.Sudint) {
            Log.i("okhttp.OkHttpClient", str);
        }
        LogUtils.file(this.f47222Suddo, str);
    }
}
