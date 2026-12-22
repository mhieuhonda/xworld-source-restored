package jn;

import android.util.Log;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.Request;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b implements Call.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Call.Factory f29793a;

    public b(@NotNull Call.Factory delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f29793a = delegate;
    }

    @NotNull
    public final Call.Factory getDelegate() {
        return this.f29793a;
    }

    public abstract HttpUrl getNewUrl(String str, @NotNull Request request);

    @Override // okhttp3.Call.Factory
    @NotNull
    public Call newCall(@NotNull Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        String strHeader = request.header("BaseUrlName");
        if (strHeader != null) {
            HttpUrl newUrl = getNewUrl(strHeader, request);
            if (newUrl != null) {
                return this.f29793a.newCall(request.newBuilder().url(newUrl).build());
            }
            Log.w("CallFactoryProxy", "getNewUrl() return null when baseUrlName == " + strHeader);
        }
        return this.f29793a.newCall(request);
    }
}
