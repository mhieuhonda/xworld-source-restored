package org.apache.http.impl;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import org.apache.http.impl.io.t;
import org.apache.http.impl.io.u;
import org.apache.http.m;

/* JADX INFO: loaded from: classes7.dex */
public class i extends a implements m {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile boolean f34835i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile Socket f34836j = null;

    public static void a(StringBuilder sb2, SocketAddress socketAddress) {
        if (!(socketAddress instanceof InetSocketAddress)) {
            sb2.append(socketAddress);
            return;
        }
        InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddress;
        sb2.append(inetSocketAddress.getAddress() != null ? inetSocketAddress.getAddress().getHostAddress() : inetSocketAddress.getAddress());
        sb2.append(kotlinx.serialization.json.internal.b.COLON);
        sb2.append(inetSocketAddress.getPort());
    }

    public void assertNotOpen() {
        jf.b.check(!this.f34835i, "Connection is already open");
    }

    @Override // org.apache.http.impl.a
    public void assertOpen() {
        jf.b.check(this.f34835i, "Connection is not open");
    }

    public void bind(Socket socket, ff.d dVar) throws IOException {
        jf.a.notNull(socket, "Socket");
        jf.a.notNull(dVar, "HTTP parameters");
        this.f34836j = socket;
        int intParameter = dVar.getIntParameter("http.socket.buffer-size", -1);
        init(createSessionInputBuffer(socket, intParameter, dVar), createSessionOutputBuffer(socket, intParameter, dVar), dVar);
        this.f34835i = true;
    }

    @Override // org.apache.http.impl.a, org.apache.http.h, org.apache.http.i, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f34835i) {
            this.f34835i = false;
            Socket socket = this.f34836j;
            try {
                doFlush();
                try {
                    try {
                        socket.shutdownOutput();
                    } catch (IOException | UnsupportedOperationException unused) {
                    }
                } catch (IOException unused2) {
                }
                socket.shutdownInput();
            } finally {
                socket.close();
            }
        }
    }

    public ef.h createSessionInputBuffer(Socket socket, int i10, ff.d dVar) throws IOException {
        return new t(socket, i10, dVar);
    }

    public ef.i createSessionOutputBuffer(Socket socket, int i10, ff.d dVar) throws IOException {
        return new u(socket, i10, dVar);
    }

    @Override // org.apache.http.m
    public InetAddress getLocalAddress() {
        if (this.f34836j != null) {
            return this.f34836j.getLocalAddress();
        }
        return null;
    }

    @Override // org.apache.http.m
    public int getLocalPort() {
        if (this.f34836j != null) {
            return this.f34836j.getLocalPort();
        }
        return -1;
    }

    @Override // org.apache.http.m
    public InetAddress getRemoteAddress() {
        if (this.f34836j != null) {
            return this.f34836j.getInetAddress();
        }
        return null;
    }

    @Override // org.apache.http.m
    public int getRemotePort() {
        if (this.f34836j != null) {
            return this.f34836j.getPort();
        }
        return -1;
    }

    public Socket getSocket() {
        return this.f34836j;
    }

    @Override // org.apache.http.impl.a, org.apache.http.h, org.apache.http.i
    public int getSocketTimeout() {
        if (this.f34836j == null) {
            return -1;
        }
        try {
            return this.f34836j.getSoTimeout();
        } catch (SocketException unused) {
            return -1;
        }
    }

    @Override // org.apache.http.impl.a, org.apache.http.h, org.apache.http.i
    public boolean isOpen() {
        return this.f34835i;
    }

    @Override // org.apache.http.impl.a, org.apache.http.h, org.apache.http.i
    public void setSocketTimeout(int i10) {
        assertOpen();
        if (this.f34836j != null) {
            try {
                this.f34836j.setSoTimeout(i10);
            } catch (SocketException unused) {
            }
        }
    }

    @Override // org.apache.http.impl.a, org.apache.http.h, org.apache.http.i
    public void shutdown() throws IOException {
        this.f34835i = false;
        Socket socket = this.f34836j;
        if (socket != null) {
            socket.close();
        }
    }

    public String toString() {
        if (this.f34836j == null) {
            return super.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        SocketAddress remoteSocketAddress = this.f34836j.getRemoteSocketAddress();
        SocketAddress localSocketAddress = this.f34836j.getLocalSocketAddress();
        if (remoteSocketAddress != null && localSocketAddress != null) {
            a(sb2, localSocketAddress);
            sb2.append("<->");
            a(sb2, remoteSocketAddress);
        }
        return sb2.toString();
    }
}
