package org.apache.http.impl;

import java.util.HashMap;
import java.util.Map;
import org.apache.http.j;

/* JADX INFO: loaded from: classes7.dex */
public class g implements j {
    public static final String RECEIVED_BYTES_COUNT = "http.received-bytes-count";
    public static final String REQUEST_COUNT = "http.request-count";
    public static final String RESPONSE_COUNT = "http.response-count";
    public static final String SENT_BYTES_COUNT = "http.sent-bytes-count";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ef.g f34830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ef.g f34831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f34832c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f34833d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map f34834e;

    public g(ef.g gVar, ef.g gVar2) {
        this.f34830a = gVar;
        this.f34831b = gVar2;
    }

    @Override // org.apache.http.j
    public Object getMetric(String str) {
        Map map = this.f34834e;
        Object obj = map != null ? map.get(str) : null;
        if (obj == null) {
            if (REQUEST_COUNT.equals(str)) {
                return Long.valueOf(this.f34832c);
            }
            if (RESPONSE_COUNT.equals(str)) {
                return Long.valueOf(this.f34833d);
            }
            if (RECEIVED_BYTES_COUNT.equals(str)) {
                ef.g gVar = this.f34830a;
                if (gVar != null) {
                    return Long.valueOf(gVar.getBytesTransferred());
                }
                return null;
            }
            if (SENT_BYTES_COUNT.equals(str)) {
                ef.g gVar2 = this.f34831b;
                if (gVar2 != null) {
                    return Long.valueOf(gVar2.getBytesTransferred());
                }
                return null;
            }
        }
        return obj;
    }

    @Override // org.apache.http.j
    public long getReceivedBytesCount() {
        ef.g gVar = this.f34830a;
        if (gVar != null) {
            return gVar.getBytesTransferred();
        }
        return -1L;
    }

    @Override // org.apache.http.j
    public long getRequestCount() {
        return this.f34832c;
    }

    @Override // org.apache.http.j
    public long getResponseCount() {
        return this.f34833d;
    }

    @Override // org.apache.http.j
    public long getSentBytesCount() {
        ef.g gVar = this.f34831b;
        if (gVar != null) {
            return gVar.getBytesTransferred();
        }
        return -1L;
    }

    public void incrementRequestCount() {
        this.f34832c++;
    }

    public void incrementResponseCount() {
        this.f34833d++;
    }

    @Override // org.apache.http.j
    public void reset() {
        ef.g gVar = this.f34831b;
        if (gVar != null) {
            gVar.reset();
        }
        ef.g gVar2 = this.f34830a;
        if (gVar2 != null) {
            gVar2.reset();
        }
        this.f34832c = 0L;
        this.f34833d = 0L;
        this.f34834e = null;
    }

    public void setMetric(String str, Object obj) {
        if (this.f34834e == null) {
            this.f34834e = new HashMap();
        }
        this.f34834e.put(str, obj);
    }
}
