package go;

import kotlin.jvm.internal.LongCompanionObject;
import rxhttp.wrapper.cache.CacheMode;

/* JADX INFO: loaded from: classes8.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f25386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f25387b = LongCompanionObject.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CacheMode f25388c;

    public b(b bVar) {
        this.f25386a = bVar.f25386a;
        this.f25388c = bVar.f25388c;
        setCacheValidTime(bVar.f25387b);
    }

    public String getCacheKey() {
        return this.f25386a;
    }

    public CacheMode getCacheMode() {
        return this.f25388c;
    }

    public long getCacheValidTime() {
        return this.f25387b;
    }

    public void setCacheKey(String str) {
        this.f25386a = str;
    }

    public void setCacheMode(CacheMode cacheMode) {
        this.f25388c = cacheMode;
    }

    public void setCacheValidTime(long j10) {
        if (j10 > 0) {
            this.f25387b = j10;
            return;
        }
        throw new IllegalArgumentException("validTime > 0 required but it was " + j10);
    }

    public b(CacheMode cacheMode) {
        this.f25388c = cacheMode;
    }

    public b(CacheMode cacheMode, long j10) {
        this.f25388c = cacheMode;
        setCacheValidTime(j10);
    }
}
