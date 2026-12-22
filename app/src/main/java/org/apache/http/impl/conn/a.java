package org.apache.http.impl.conn;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.InetAddress;
import java.net.Socket;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.LongCompanionObject;
import org.apache.http.HttpException;
import org.apache.http.HttpHost;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements org.apache.http.conn.o, org.apache.http.protocol.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.apache.http.conn.b f34656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile org.apache.http.conn.q f34657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f34658c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f34659d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile long f34660e = LongCompanionObject.MAX_VALUE;

    public a(org.apache.http.conn.b bVar, org.apache.http.conn.q qVar) {
        this.f34656a = bVar;
        this.f34657b = qVar;
    }

    @Override // org.apache.http.conn.o, org.apache.http.conn.f
    public synchronized void abortConnection() {
        if (this.f34659d) {
            return;
        }
        this.f34659d = true;
        unmarkReusable();
        try {
            shutdown();
        } catch (IOException unused) {
        }
        this.f34656a.releaseConnection(this, this.f34660e, TimeUnit.MILLISECONDS);
    }

    @Deprecated
    public final void assertNotAborted() throws InterruptedIOException {
        if (isReleased()) {
            throw new InterruptedIOException("Connection has been shut down");
        }
    }

    public final void assertValid(org.apache.http.conn.q qVar) throws ConnectionShutdownException {
        if (isReleased() || qVar == null) {
            throw new ConnectionShutdownException();
        }
    }

    @Override // org.apache.http.conn.o, org.apache.http.conn.p
    public void bind(Socket socket) throws IOException {
        throw new UnsupportedOperationException();
    }

    @Override // org.apache.http.conn.o, org.apache.http.conn.n, org.apache.http.m, org.apache.http.i, java.io.Closeable, java.lang.AutoCloseable
    public abstract /* synthetic */ void close() throws IOException;

    public synchronized void detach() {
        this.f34657b = null;
        this.f34660e = LongCompanionObject.MAX_VALUE;
    }

    @Override // org.apache.http.conn.o, org.apache.http.conn.p, org.apache.http.h
    public void flush() throws IOException {
        org.apache.http.conn.q wrappedConnection = getWrappedConnection();
        assertValid(wrappedConnection);
        wrappedConnection.flush();
    }

    @Override // org.apache.http.protocol.f
    public Object getAttribute(String str) {
        org.apache.http.conn.q wrappedConnection = getWrappedConnection();
        assertValid(wrappedConnection);
        if (wrappedConnection instanceof org.apache.http.protocol.f) {
            return ((org.apache.http.protocol.f) wrappedConnection).getAttribute(str);
        }
        return null;
    }

    @Override // org.apache.http.conn.o, org.apache.http.conn.p
    public abstract /* synthetic */ String getId();

    @Override // org.apache.http.conn.o, org.apache.http.conn.n, org.apache.http.m
    public InetAddress getLocalAddress() {
        org.apache.http.conn.q wrappedConnection = getWrappedConnection();
        assertValid(wrappedConnection);
        return wrappedConnection.getLocalAddress();
    }

    @Override // org.apache.http.conn.o, org.apache.http.conn.n, org.apache.http.m
    public int getLocalPort() {
        org.apache.http.conn.q wrappedConnection = getWrappedConnection();
        assertValid(wrappedConnection);
        return wrappedConnection.getLocalPort();
    }

    public org.apache.http.conn.b getManager() {
        return this.f34656a;
    }

    @Override // org.apache.http.conn.o, org.apache.http.conn.n, org.apache.http.m, org.apache.http.i
    public org.apache.http.j getMetrics() {
        org.apache.http.conn.q wrappedConnection = getWrappedConnection();
        assertValid(wrappedConnection);
        return wrappedConnection.getMetrics();
    }

    @Override // org.apache.http.conn.o, org.apache.http.conn.n, org.apache.http.m
    public InetAddress getRemoteAddress() {
        org.apache.http.conn.q wrappedConnection = getWrappedConnection();
        assertValid(wrappedConnection);
        return wrappedConnection.getRemoteAddress();
    }

    @Override // org.apache.http.conn.o, org.apache.http.conn.n, org.apache.http.m
    public int getRemotePort() {
        org.apache.http.conn.q wrappedConnection = getWrappedConnection();
        assertValid(wrappedConnection);
        return wrappedConnection.getRemotePort();
    }

    @Override // org.apache.http.conn.o, org.apache.http.conn.n
    public abstract /* synthetic */ org.apache.http.conn.routing.a getRoute();

    @Override // org.apache.http.conn.o, org.apache.http.conn.n, org.apache.http.conn.p
    public SSLSession getSSLSession() {
        org.apache.http.conn.q wrappedConnection = getWrappedConnection();
        assertValid(wrappedConnection);
        if (!isOpen()) {
            return null;
        }
        Socket socket = wrappedConnection.getSocket();
        if (socket instanceof SSLSocket) {
            return ((SSLSocket) socket).getSession();
        }
        return null;
    }

    @Override // org.apache.http.conn.o, org.apache.http.conn.p
    public Socket getSocket() {
        org.apache.http.conn.q wrappedConnection = getWrappedConnection();
        assertValid(wrappedConnection);
        if (isOpen()) {
            return wrappedConnection.getSocket();
        }
        return null;
    }

    @Override // org.apache.http.conn.o, org.apache.http.conn.n, org.apache.http.m, org.apache.http.i
    public int getSocketTimeout() {
        org.apache.http.conn.q wrappedConnection = getWrappedConnection();
        assertValid(wrappedConnection);
        return wrappedConnection.getSocketTimeout();
    }

    @Override // org.apache.http.conn.o
    public abstract /* synthetic */ Object getState();

    public org.apache.http.conn.q getWrappedConnection() {
        return this.f34657b;
    }

    @Override // org.apache.http.conn.o
    public boolean isMarkedReusable() {
        return this.f34658c;
    }

    @Override // org.apache.http.conn.o, org.apache.http.conn.n, org.apache.http.m, org.apache.http.i
    public boolean isOpen() {
        org.apache.http.conn.q wrappedConnection = getWrappedConnection();
        if (wrappedConnection == null) {
            return false;
        }
        return wrappedConnection.isOpen();
    }

    public boolean isReleased() {
        return this.f34659d;
    }

    @Override // org.apache.http.conn.o, org.apache.http.conn.p, org.apache.http.h
    public boolean isResponseAvailable(int i10) throws IOException {
        org.apache.http.conn.q wrappedConnection = getWrappedConnection();
        assertValid(wrappedConnection);
        return wrappedConnection.isResponseAvailable(i10);
    }

    @Override // org.apache.http.conn.o, org.apache.http.conn.n
    public boolean isSecure() {
        org.apache.http.conn.q wrappedConnection = getWrappedConnection();
        assertValid(wrappedConnection);
        return wrappedConnection.isSecure();
    }

    @Override // org.apache.http.conn.o, org.apache.http.conn.n, org.apache.http.m, org.apache.http.i
    public boolean isStale() {
        org.apache.http.conn.q wrappedConnection;
        if (isReleased() || (wrappedConnection = getWrappedConnection()) == null) {
            return true;
        }
        return wrappedConnection.isStale();
    }

    @Override // org.apache.http.conn.o
    public abstract /* synthetic */ void layerProtocol(org.apache.http.protocol.f fVar, ff.d dVar) throws IOException;

    @Override // org.apache.http.conn.o
    public void markReusable() {
        this.f34658c = true;
    }

    @Override // org.apache.http.conn.o
    public abstract /* synthetic */ void open(org.apache.http.conn.routing.a aVar, org.apache.http.protocol.f fVar, ff.d dVar) throws IOException;

    @Override // org.apache.http.conn.o, org.apache.http.conn.p, org.apache.http.h
    public void receiveResponseEntity(org.apache.http.q qVar) throws HttpException, IOException {
        org.apache.http.conn.q wrappedConnection = getWrappedConnection();
        assertValid(wrappedConnection);
        unmarkReusable();
        wrappedConnection.receiveResponseEntity(qVar);
    }

    @Override // org.apache.http.conn.o, org.apache.http.conn.p, org.apache.http.h
    public org.apache.http.q receiveResponseHeader() throws HttpException, IOException {
        org.apache.http.conn.q wrappedConnection = getWrappedConnection();
        assertValid(wrappedConnection);
        unmarkReusable();
        return wrappedConnection.receiveResponseHeader();
    }

    @Override // org.apache.http.conn.o, org.apache.http.conn.f
    public synchronized void releaseConnection() {
        if (this.f34659d) {
            return;
        }
        this.f34659d = true;
        this.f34656a.releaseConnection(this, this.f34660e, TimeUnit.MILLISECONDS);
    }

    @Override // org.apache.http.protocol.f
    public Object removeAttribute(String str) {
        org.apache.http.conn.q wrappedConnection = getWrappedConnection();
        assertValid(wrappedConnection);
        if (wrappedConnection instanceof org.apache.http.protocol.f) {
            return ((org.apache.http.protocol.f) wrappedConnection).removeAttribute(str);
        }
        return null;
    }

    @Override // org.apache.http.conn.o, org.apache.http.conn.p, org.apache.http.h
    public void sendRequestEntity(org.apache.http.l lVar) throws HttpException, IOException {
        org.apache.http.conn.q wrappedConnection = getWrappedConnection();
        assertValid(wrappedConnection);
        unmarkReusable();
        wrappedConnection.sendRequestEntity(lVar);
    }

    @Override // org.apache.http.conn.o, org.apache.http.conn.p, org.apache.http.h
    public void sendRequestHeader(org.apache.http.o oVar) throws HttpException, IOException {
        org.apache.http.conn.q wrappedConnection = getWrappedConnection();
        assertValid(wrappedConnection);
        unmarkReusable();
        wrappedConnection.sendRequestHeader(oVar);
    }

    @Override // org.apache.http.protocol.f
    public void setAttribute(String str, Object obj) {
        org.apache.http.conn.q wrappedConnection = getWrappedConnection();
        assertValid(wrappedConnection);
        if (wrappedConnection instanceof org.apache.http.protocol.f) {
            ((org.apache.http.protocol.f) wrappedConnection).setAttribute(str, obj);
        }
    }

    @Override // org.apache.http.conn.o
    public void setIdleDuration(long j10, TimeUnit timeUnit) {
        if (j10 > 0) {
            this.f34660e = timeUnit.toMillis(j10);
        } else {
            this.f34660e = -1L;
        }
    }

    @Override // org.apache.http.conn.o, org.apache.http.conn.n, org.apache.http.m, org.apache.http.i
    public void setSocketTimeout(int i10) {
        org.apache.http.conn.q wrappedConnection = getWrappedConnection();
        assertValid(wrappedConnection);
        wrappedConnection.setSocketTimeout(i10);
    }

    @Override // org.apache.http.conn.o
    public abstract /* synthetic */ void setState(Object obj);

    @Override // org.apache.http.conn.o, org.apache.http.conn.n, org.apache.http.m, org.apache.http.i
    public abstract /* synthetic */ void shutdown() throws IOException;

    @Override // org.apache.http.conn.o
    public abstract /* synthetic */ void tunnelProxy(HttpHost httpHost, boolean z10, ff.d dVar) throws IOException;

    @Override // org.apache.http.conn.o
    public abstract /* synthetic */ void tunnelTarget(boolean z10, ff.d dVar) throws IOException;

    @Override // org.apache.http.conn.o
    public void unmarkReusable() {
        this.f34658c = false;
    }
}
