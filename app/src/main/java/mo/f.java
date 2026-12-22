package mo;

import rxhttp.wrapper.cache.CacheMode;

/* JADX INFO: loaded from: classes8.dex */
public interface f {
    String getCacheKey();

    CacheMode getCacheMode();

    go.b getCacheStrategy();

    long getCacheValidTime();

    q setCacheKey(String str);

    q setCacheMode(CacheMode cacheMode);

    q setCacheValidTime(long j10);
}
