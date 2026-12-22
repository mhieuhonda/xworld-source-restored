package rxhttp;

import ho.e;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.LongCompanionObject;
import mo.q;
import okhttp3.Call;
import okhttp3.Dispatcher;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import rxhttp.wrapper.cache.CacheMode;
import rxhttp.wrapper.utils.l;

/* JADX INFO: loaded from: classes8.dex */
public class c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f45344f = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public OkHttpClient f45345a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public go.d f45348d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f45346b = jo.a.create();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f45347c = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public go.b f45349e = new go.b(CacheMode.ONLY_NETWORK);

    public static OkHttpClient a() {
        return new OkHttpClient.Builder().build();
    }

    public static void cancelAll() {
        cancelAll(f45344f.f45345a);
    }

    public static go.d getCache() {
        return f45344f.f45348d;
    }

    public static go.d getCacheOrThrow() {
        go.d dVar = f45344f.f45348d;
        if (dVar != null) {
            return dVar;
        }
        throw new IllegalArgumentException("Call 'setCache(File,long)' method to set the cache directory and size before using the cache");
    }

    public static go.b getCacheStrategy() {
        return new go.b(f45344f.f45349e);
    }

    public static e getConverter() {
        return f45344f.f45346b;
    }

    public static List<String> getExcludeCacheKeys() {
        return f45344f.f45347c;
    }

    public static OkHttpClient getOkHttpClient() {
        c cVar = f45344f;
        if (cVar.f45345a == null) {
            init(a());
        }
        return cVar.f45345a;
    }

    public static c init(OkHttpClient okHttpClient) {
        c cVar = f45344f;
        cVar.f45345a = okHttpClient;
        return cVar;
    }

    public static boolean isInit() {
        return f45344f.f45345a != null;
    }

    public static OkHttpClient.Builder newOkClientBuilder() {
        return getOkHttpClient().newBuilder();
    }

    public static void onParamAssembly(@NotNull q qVar) {
        if (qVar.isAssemblyEnabled()) {
            f45344f.getClass();
        }
    }

    public static String onResultDecoder(String str) throws IOException {
        f45344f.getClass();
        return str;
    }

    public c setCache(File file, long j10) {
        return setCache(file, j10, CacheMode.ONLY_NETWORK, LongCompanionObject.MAX_VALUE);
    }

    public c setConverter(e eVar) {
        if (eVar == null) {
            throw new IllegalArgumentException("converter can not be null");
        }
        this.f45346b = eVar;
        return this;
    }

    public c setDebug(boolean z10) {
        return setDebug(z10, false, -1);
    }

    public c setExcludeCacheKeys(String... strArr) {
        this.f45347c = Arrays.asList(strArr);
        return this;
    }

    public static void cancelAll(Object obj) {
        cancelAll(f45344f.f45345a, obj);
    }

    public c setCache(File file, long j10, long j11) {
        return setCache(file, j10, CacheMode.ONLY_NETWORK, j11);
    }

    public c setDebug(boolean z10, boolean z11) {
        return setDebug(z10, z11, -1);
    }

    public static void cancelAll(OkHttpClient okHttpClient) {
        if (okHttpClient == null) {
            return;
        }
        okHttpClient.dispatcher().cancelAll();
    }

    public c setCache(File file, long j10, CacheMode cacheMode) {
        return setCache(file, j10, cacheMode, LongCompanionObject.MAX_VALUE);
    }

    public c setDebug(boolean z10, boolean z11, int i10) {
        l.setDebug(z10, z11, i10);
        return this;
    }

    public static void cancelAll(OkHttpClient okHttpClient, Object obj) {
        if (obj == null || okHttpClient == null) {
            return;
        }
        Dispatcher dispatcher = okHttpClient.dispatcher();
        for (Call call : dispatcher.queuedCalls()) {
            if (obj.equals(call.request().tag())) {
                call.cancel();
            }
        }
        for (Call call2 : dispatcher.runningCalls()) {
            if (obj.equals(call2.request().tag())) {
                call2.cancel();
            }
        }
    }

    public c setCache(File file, long j10, CacheMode cacheMode, long j11) {
        if (j10 > 0) {
            this.f45348d = new go.a(file, j10).internalCache;
            this.f45349e = new go.b(cacheMode, j11);
            return this;
        }
        throw new IllegalArgumentException("maxSize > 0 required but it was " + j10);
    }

    public c setOnParamAssembly(ho.a aVar) {
        return this;
    }

    public c setResultDecoder(ho.c cVar) {
        return this;
    }
}
