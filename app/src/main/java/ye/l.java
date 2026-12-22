package ye;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;

/* JADX INFO: loaded from: classes7.dex */
public class l implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f47948a;

    public l(m mVar) {
        this.f47948a = mVar;
    }

    @Override // ye.k, ye.b
    public Socket connectSocket(Socket socket, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, ff.d dVar) throws IOException {
        InetAddress address;
        int port;
        String hostName = inetSocketAddress.getHostName();
        int port2 = inetSocketAddress.getPort();
        if (inetSocketAddress2 != null) {
            address = inetSocketAddress2.getAddress();
            port = inetSocketAddress2.getPort();
        } else {
            address = null;
            port = 0;
        }
        return this.f47948a.connectSocket(socket, hostName, port2, address, port, dVar);
    }

    @Override // ye.k, ye.b
    public Socket createSocket(ff.d dVar) throws IOException {
        return this.f47948a.createSocket();
    }

    public boolean equals(Object obj) {
        m mVar;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof l) {
            mVar = this.f47948a;
            obj = ((l) obj).f47948a;
        } else {
            mVar = this.f47948a;
        }
        return mVar.equals(obj);
    }

    public m getFactory() {
        return this.f47948a;
    }

    public int hashCode() {
        return this.f47948a.hashCode();
    }

    @Override // ye.k, ye.b, ye.c, ye.m
    public boolean isSecure(Socket socket) throws IllegalArgumentException {
        return this.f47948a.isSecure(socket);
    }
}
