package gf;

import org.apache.http.pool.PoolStats;

/* JADX INFO: loaded from: classes7.dex */
public interface d {
    int getDefaultMaxPerRoute();

    int getMaxPerRoute(Object obj);

    int getMaxTotal();

    PoolStats getStats(Object obj);

    PoolStats getTotalStats();

    void setDefaultMaxPerRoute(int i10);

    void setMaxPerRoute(Object obj, int i10);

    void setMaxTotal(int i10);
}
