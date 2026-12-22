package org.apache.http.impl;

import java.io.IOException;
import java.net.SocketTimeoutException;
import org.apache.http.HttpException;
import org.apache.http.impl.io.k;
import org.apache.http.impl.io.n;
import org.apache.http.j;
import org.apache.http.l;
import org.apache.http.message.p;
import org.apache.http.o;
import org.apache.http.q;
import org.apache.http.r;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements org.apache.http.h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ef.h f34511c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ef.i f34512d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ef.b f34513e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ef.c f34514f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ef.e f34515g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public g f34516h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cf.b f34509a = createEntitySerializer();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final cf.a f34510b = createEntityDeserializer();

    public abstract void assertOpen() throws IllegalStateException;

    @Override // org.apache.http.h, org.apache.http.i, java.io.Closeable, java.lang.AutoCloseable
    public abstract /* synthetic */ void close() throws IOException;

    public g createConnectionMetrics(ef.g gVar, ef.g gVar2) {
        return new g(gVar, gVar2);
    }

    public cf.a createEntityDeserializer() {
        return new cf.a(new cf.c());
    }

    public cf.b createEntitySerializer() {
        return new cf.b(new cf.d());
    }

    public r createHttpResponseFactory() {
        return e.INSTANCE;
    }

    public ef.e createRequestWriter(ef.i iVar, ff.d dVar) {
        return new n(iVar, null, dVar);
    }

    public ef.c createResponseParser(ef.h hVar, r rVar, ff.d dVar) {
        return new k(hVar, (p) null, rVar, dVar);
    }

    public void doFlush() throws IOException {
        this.f34512d.flush();
    }

    @Override // org.apache.http.h
    public void flush() throws IOException {
        assertOpen();
        doFlush();
    }

    @Override // org.apache.http.h, org.apache.http.i
    public j getMetrics() {
        return this.f34516h;
    }

    @Override // org.apache.http.h, org.apache.http.i
    public abstract /* synthetic */ int getSocketTimeout();

    public void init(ef.h hVar, ef.i iVar, ff.d dVar) {
        this.f34511c = (ef.h) jf.a.notNull(hVar, "Input session buffer");
        this.f34512d = (ef.i) jf.a.notNull(iVar, "Output session buffer");
        if (hVar instanceof ef.b) {
            this.f34513e = (ef.b) hVar;
        }
        this.f34514f = createResponseParser(hVar, createHttpResponseFactory(), dVar);
        this.f34515g = createRequestWriter(iVar, dVar);
        this.f34516h = createConnectionMetrics(hVar.getMetrics(), iVar.getMetrics());
    }

    public boolean isEof() {
        ef.b bVar = this.f34513e;
        return bVar != null && bVar.isEof();
    }

    @Override // org.apache.http.h, org.apache.http.i
    public abstract /* synthetic */ boolean isOpen();

    @Override // org.apache.http.h
    public boolean isResponseAvailable(int i10) throws IOException {
        assertOpen();
        try {
            return this.f34511c.isDataAvailable(i10);
        } catch (SocketTimeoutException unused) {
            return false;
        }
    }

    @Override // org.apache.http.h, org.apache.http.i
    public boolean isStale() {
        if (!isOpen() || isEof()) {
            return true;
        }
        try {
            this.f34511c.isDataAvailable(1);
            return isEof();
        } catch (SocketTimeoutException unused) {
            return false;
        } catch (IOException unused2) {
            return true;
        }
    }

    @Override // org.apache.http.h
    public void receiveResponseEntity(q qVar) throws HttpException, IOException {
        jf.a.notNull(qVar, "HTTP response");
        assertOpen();
        qVar.setEntity(this.f34510b.deserialize(this.f34511c, qVar));
    }

    @Override // org.apache.http.h
    public q receiveResponseHeader() throws HttpException, IOException {
        assertOpen();
        q qVar = (q) this.f34514f.parse();
        if (qVar.getStatusLine().getStatusCode() >= 200) {
            this.f34516h.incrementResponseCount();
        }
        return qVar;
    }

    @Override // org.apache.http.h
    public void sendRequestEntity(l lVar) throws HttpException, IOException {
        jf.a.notNull(lVar, "HTTP request");
        assertOpen();
        if (lVar.getEntity() == null) {
            return;
        }
        this.f34509a.serialize(this.f34512d, lVar, lVar.getEntity());
    }

    @Override // org.apache.http.h
    public void sendRequestHeader(o oVar) throws HttpException, IOException {
        jf.a.notNull(oVar, "HTTP request");
        assertOpen();
        this.f34515g.write(oVar);
        this.f34516h.incrementRequestCount();
    }

    @Override // org.apache.http.h, org.apache.http.i
    public abstract /* synthetic */ void setSocketTimeout(int i10);

    @Override // org.apache.http.h, org.apache.http.i
    public abstract /* synthetic */ void shutdown() throws IOException;
}
