package mo;

import java.util.List;
import java.util.Map;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import rxhttp.wrapper.cache.CacheMode;
import rxhttp.wrapper.param.Method;

/* JADX INFO: loaded from: classes8.dex */
public abstract class q implements j, h, f, m {
    public static String DATA_DECRYPT = "data-decrypt";

    public static d deleteBody(@NotNull String str) {
        return new d(str, Method.DELETE);
    }

    public static e deleteForm(@NotNull String str) {
        return new e(str, Method.DELETE);
    }

    public static o deleteJson(@NotNull String str) {
        return new o(str, Method.DELETE);
    }

    public static n deleteJsonArray(@NotNull String str) {
        return new n(str, Method.DELETE);
    }

    public static p get(@NotNull String str) {
        return new p(str, Method.GET);
    }

    public static p head(@NotNull String str) {
        return new p(str, Method.HEAD);
    }

    public static d patchBody(@NotNull String str) {
        return new d(str, Method.PATCH);
    }

    public static e patchForm(@NotNull String str) {
        return new e(str, Method.PATCH);
    }

    public static o patchJson(@NotNull String str) {
        return new o(str, Method.PATCH);
    }

    public static n patchJsonArray(@NotNull String str) {
        return new n(str, Method.PATCH);
    }

    public static d postBody(@NotNull String str) {
        return new d(str, Method.POST);
    }

    public static e postForm(@NotNull String str) {
        return new e(str, Method.POST);
    }

    public static o postJson(@NotNull String str) {
        return new o(str, Method.POST);
    }

    public static n postJsonArray(@NotNull String str) {
        return new n(str, Method.POST);
    }

    public static d putBody(@NotNull String str) {
        return new d(str, Method.PUT);
    }

    public static e putForm(@NotNull String str) {
        return new e(str, Method.PUT);
    }

    public static o putJson(@NotNull String str) {
        return new o(str, Method.PUT);
    }

    public static n putJsonArray(@NotNull String str) {
        return new n(str, Method.PUT);
    }

    @Override // mo.j
    public abstract /* synthetic */ q add(String str, Object obj);

    @Override // mo.j
    public /* bridge */ /* synthetic */ q addAll(@NotNull Map map) {
        return i.a(this, map);
    }

    @Override // mo.j
    public /* bridge */ /* synthetic */ q addAllEncodedQuery(String str, List list) {
        return i.b(this, str, list);
    }

    public /* bridge */ /* synthetic */ q addAllHeader(@NotNull Map map) {
        return g.a(this, map);
    }

    @Override // mo.j
    public /* bridge */ /* synthetic */ q addAllQuery(String str, List list) {
        return i.d(this, str, list);
    }

    @Override // mo.j
    public abstract /* synthetic */ q addEncodedPath(String str, Object obj);

    @Override // mo.j
    public abstract /* synthetic */ q addEncodedQuery(String str, Object obj);

    public /* bridge */ /* synthetic */ q addHeader(String str) {
        return g.c(this, str);
    }

    public /* bridge */ /* synthetic */ q addNonAsciiHeader(String str, String str2) {
        return g.e(this, str, str2);
    }

    @Override // mo.j
    public abstract /* synthetic */ q addPath(String str, Object obj);

    @Override // mo.j
    public abstract /* synthetic */ q addQuery(String str, Object obj);

    public abstract /* synthetic */ Request buildRequest();

    public /* bridge */ /* synthetic */ RequestBody buildRequestBody() {
        return l.a(this);
    }

    @Override // mo.j
    public abstract /* synthetic */ q cacheControl(CacheControl cacheControl);

    public abstract /* synthetic */ String getCacheKey();

    public abstract /* synthetic */ CacheMode getCacheMode();

    public abstract /* synthetic */ go.b getCacheStrategy();

    public abstract /* synthetic */ long getCacheValidTime();

    public /* bridge */ /* synthetic */ String getHeader(String str) {
        return g.f(this, str);
    }

    public abstract /* synthetic */ Headers getHeaders();

    public abstract /* synthetic */ Headers.Builder getHeadersBuilder();

    public abstract /* synthetic */ HttpUrl getHttpUrl();

    public abstract /* synthetic */ Method getMethod();

    public abstract /* synthetic */ RequestBody getRequestBody();

    public abstract /* synthetic */ String getSimpleUrl();

    public abstract /* synthetic */ String getUrl();

    @Override // mo.j
    public abstract /* synthetic */ boolean isAssemblyEnabled();

    public /* bridge */ /* synthetic */ q removeAllHeader(String str) {
        return g.g(this, str);
    }

    @Override // mo.j
    public abstract /* synthetic */ q removeAllQuery(String str);

    public /* bridge */ /* synthetic */ q setAllHeader(@NotNull Map map) {
        return g.h(this, map);
    }

    @Override // mo.j
    public abstract /* synthetic */ q setAssemblyEnabled(boolean z10);

    public abstract /* synthetic */ q setCacheKey(String str);

    public abstract /* synthetic */ q setCacheMode(CacheMode cacheMode);

    public abstract /* synthetic */ q setCacheValidTime(long j10);

    @Override // mo.j
    public /* bridge */ /* synthetic */ q setEncodedQuery(String str, Object obj) {
        return i.f(this, str, obj);
    }

    public /* bridge */ /* synthetic */ q setHeader(String str, String str2) {
        return g.i(this, str, str2);
    }

    public abstract /* synthetic */ q setHeadersBuilder(Headers.Builder builder);

    public /* bridge */ /* synthetic */ q setNonAsciiHeader(String str, String str2) {
        return g.j(this, str, str2);
    }

    @Override // mo.j
    public /* bridge */ /* synthetic */ q setQuery(String str, Object obj) {
        return i.g(this, str, obj);
    }

    public /* bridge */ /* synthetic */ q setRangeHeader(long j10) {
        return g.k(this, j10);
    }

    @Override // mo.j
    public abstract /* synthetic */ q setUrl(@NotNull String str);

    @Override // mo.j
    public abstract /* synthetic */ q tag(Class cls, Object obj);

    @Override // mo.j
    public /* bridge */ /* synthetic */ q tag(Object obj) {
        return i.h(this, obj);
    }

    @Override // mo.j
    public /* bridge */ /* synthetic */ q addAllEncodedQuery(@NotNull Map map) {
        return i.c(this, map);
    }

    public /* bridge */ /* synthetic */ q addAllHeader(Headers headers) {
        return g.b(this, headers);
    }

    @Override // mo.j
    public /* bridge */ /* synthetic */ q addAllQuery(@NotNull Map map) {
        return i.e(this, map);
    }

    public /* bridge */ /* synthetic */ q addHeader(String str, String str2) {
        return g.d(this, str, str2);
    }

    public /* bridge */ /* synthetic */ q setRangeHeader(long j10, long j11) {
        return g.l(this, j10, j11);
    }
}
