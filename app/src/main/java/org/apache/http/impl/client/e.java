package org.apache.http.impl.client;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Map;
import org.apache.http.HttpHost;
import org.apache.http.conn.UnsupportedSchemeException;

/* JADX INFO: loaded from: classes7.dex */
public class e implements ne.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.apache.commons.logging.a f34579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f34580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final org.apache.http.conn.r f34581c;

    public e(org.apache.http.conn.r rVar) {
        this.f34579a = org.apache.commons.logging.h.getLog(getClass());
        this.f34580b = new ConcurrentHashMap();
        this.f34581c = rVar == null ? org.apache.http.impl.conn.q.INSTANCE : rVar;
    }

    @Override // ne.a
    public void clear() {
        this.f34580b.clear();
    }

    @Override // ne.a
    public me.b get(HttpHost httpHost) {
        jf.a.notNull(httpHost, "HTTP host");
        byte[] bArr = (byte[]) this.f34580b.get(getKey(httpHost));
        if (bArr == null) {
            return null;
        }
        try {
            ObjectInputStream objectInputStream = new ObjectInputStream(new ByteArrayInputStream(bArr));
            me.b bVar = (me.b) objectInputStream.readObject();
            objectInputStream.close();
            return bVar;
        } catch (IOException e10) {
            if (!this.f34579a.isWarnEnabled()) {
                return null;
            }
            this.f34579a.warn("Unexpected I/O error while de-serializing auth scheme", e10);
            return null;
        } catch (ClassNotFoundException e11) {
            if (!this.f34579a.isWarnEnabled()) {
                return null;
            }
            this.f34579a.warn("Unexpected error while de-serializing auth scheme", e11);
            return null;
        }
    }

    public HttpHost getKey(HttpHost httpHost) {
        if (httpHost.getPort() <= 0) {
            try {
                return new HttpHost(httpHost.getHostName(), this.f34581c.resolve(httpHost), httpHost.getSchemeName());
            } catch (UnsupportedSchemeException unused) {
            }
        }
        return httpHost;
    }

    @Override // ne.a
    public void put(HttpHost httpHost, me.b bVar) {
        jf.a.notNull(httpHost, "HTTP host");
        if (bVar == null) {
            return;
        }
        if (!(bVar instanceof Serializable)) {
            if (this.f34579a.isDebugEnabled()) {
                this.f34579a.debug("Auth scheme " + bVar.getClass() + " is not serializable");
                return;
            }
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeObject(bVar);
            objectOutputStream.close();
            this.f34580b.put(getKey(httpHost), byteArrayOutputStream.toByteArray());
        } catch (IOException e10) {
            if (this.f34579a.isWarnEnabled()) {
                this.f34579a.warn("Unexpected I/O error while serializing auth scheme", e10);
            }
        }
    }

    @Override // ne.a
    public void remove(HttpHost httpHost) {
        jf.a.notNull(httpHost, "HTTP host");
        this.f34580b.remove(getKey(httpHost));
    }

    public String toString() {
        return this.f34580b.toString();
    }

    public e() {
        this(null);
    }
}
