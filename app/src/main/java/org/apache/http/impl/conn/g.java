package org.apache.http.impl.conn;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import javax.net.ssl.SSLSession;
import org.apache.http.HttpException;

/* JADX INFO: loaded from: classes7.dex */
public class g implements org.apache.http.conn.p, org.apache.http.protocol.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile f f34697a;

    public g(f fVar) {
        this.f34697a = fVar;
    }

    public static f detach(org.apache.http.h hVar) {
        return g(hVar).d();
    }

    public static g g(org.apache.http.h hVar) {
        if (g.class.isInstance(hVar)) {
            return (g) g.class.cast(hVar);
        }
        throw new IllegalStateException("Unexpected connection proxy class: " + hVar.getClass());
    }

    public static f getPoolEntry(org.apache.http.h hVar) {
        f fVarF = g(hVar).f();
        if (fVarF != null) {
            return fVarF;
        }
        throw new ConnectionShutdownException();
    }

    public static org.apache.http.h newProxy(f fVar) {
        return new g(fVar);
    }

    @Override // org.apache.http.conn.p
    public void bind(Socket socket) throws IOException {
        h().bind(socket);
    }

    @Override // org.apache.http.conn.p, org.apache.http.h, org.apache.http.i, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        f fVar = this.f34697a;
        if (fVar != null) {
            fVar.closeConnection();
        }
    }

    public f d() {
        f fVar = this.f34697a;
        this.f34697a = null;
        return fVar;
    }

    public org.apache.http.conn.p e() {
        f fVar = this.f34697a;
        if (fVar == null) {
            return null;
        }
        return (org.apache.http.conn.p) fVar.getConnection();
    }

    public f f() {
        return this.f34697a;
    }

    @Override // org.apache.http.conn.p, org.apache.http.h
    public void flush() throws IOException {
        h().flush();
    }

    @Override // org.apache.http.protocol.f
    public Object getAttribute(String str) {
        org.apache.http.conn.p pVarH = h();
        if (pVarH instanceof org.apache.http.protocol.f) {
            return ((org.apache.http.protocol.f) pVarH).getAttribute(str);
        }
        return null;
    }

    @Override // org.apache.http.conn.p
    public String getId() {
        return h().getId();
    }

    @Override // org.apache.http.conn.p, org.apache.http.m
    public InetAddress getLocalAddress() {
        return h().getLocalAddress();
    }

    @Override // org.apache.http.conn.p, org.apache.http.m
    public int getLocalPort() {
        return h().getLocalPort();
    }

    @Override // org.apache.http.conn.p, org.apache.http.h, org.apache.http.i
    public org.apache.http.j getMetrics() {
        return h().getMetrics();
    }

    @Override // org.apache.http.conn.p, org.apache.http.m
    public InetAddress getRemoteAddress() {
        return h().getRemoteAddress();
    }

    @Override // org.apache.http.conn.p, org.apache.http.m
    public int getRemotePort() {
        return h().getRemotePort();
    }

    @Override // org.apache.http.conn.p
    public SSLSession getSSLSession() {
        return h().getSSLSession();
    }

    @Override // org.apache.http.conn.p
    public Socket getSocket() {
        return h().getSocket();
    }

    @Override // org.apache.http.conn.p, org.apache.http.h, org.apache.http.i
    public int getSocketTimeout() {
        return h().getSocketTimeout();
    }

    public org.apache.http.conn.p h() {
        org.apache.http.conn.p pVarE = e();
        if (pVarE != null) {
            return pVarE;
        }
        throw new ConnectionShutdownException();
    }

    @Override // org.apache.http.conn.p, org.apache.http.h, org.apache.http.i
    public boolean isOpen() {
        f fVar = this.f34697a;
        return (fVar == null || fVar.isClosed()) ? false : true;
    }

    @Override // org.apache.http.conn.p, org.apache.http.h
    public boolean isResponseAvailable(int i10) throws IOException {
        return h().isResponseAvailable(i10);
    }

    @Override // org.apache.http.conn.p, org.apache.http.h, org.apache.http.i
    public boolean isStale() {
        org.apache.http.conn.p pVarE = e();
        if (pVarE != null) {
            return pVarE.isStale();
        }
        return true;
    }

    @Override // org.apache.http.conn.p, org.apache.http.h
    public void receiveResponseEntity(org.apache.http.q qVar) throws HttpException, IOException {
        h().receiveResponseEntity(qVar);
    }

    @Override // org.apache.http.conn.p, org.apache.http.h
    public org.apache.http.q receiveResponseHeader() throws HttpException, IOException {
        return h().receiveResponseHeader();
    }

    @Override // org.apache.http.protocol.f
    public Object removeAttribute(String str) {
        org.apache.http.conn.p pVarH = h();
        if (pVarH instanceof org.apache.http.protocol.f) {
            return ((org.apache.http.protocol.f) pVarH).removeAttribute(str);
        }
        return null;
    }

    @Override // org.apache.http.conn.p, org.apache.http.h
    public void sendRequestEntity(org.apache.http.l lVar) throws HttpException, IOException {
        h().sendRequestEntity(lVar);
    }

    @Override // org.apache.http.conn.p, org.apache.http.h
    public void sendRequestHeader(org.apache.http.o oVar) throws HttpException, IOException {
        h().sendRequestHeader(oVar);
    }

    @Override // org.apache.http.protocol.f
    public void setAttribute(String str, Object obj) {
        org.apache.http.conn.p pVarH = h();
        if (pVarH instanceof org.apache.http.protocol.f) {
            ((org.apache.http.protocol.f) pVarH).setAttribute(str, obj);
        }
    }

    @Override // org.apache.http.conn.p, org.apache.http.h, org.apache.http.i
    public void setSocketTimeout(int i10) {
        h().setSocketTimeout(i10);
    }

    @Override // org.apache.http.conn.p, org.apache.http.h, org.apache.http.i
    public void shutdown() throws IOException {
        f fVar = this.f34697a;
        if (fVar != null) {
            fVar.shutdownConnection();
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("CPoolProxy{");
        org.apache.http.conn.p pVarE = e();
        if (pVarE != null) {
            sb2.append(pVarE);
        } else {
            sb2.append("detached");
        }
        sb2.append(kotlinx.serialization.json.internal.b.END_OBJ);
        return sb2.toString();
    }
}
