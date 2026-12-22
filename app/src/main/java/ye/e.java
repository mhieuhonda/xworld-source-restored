package ye;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import org.apache.http.conn.ConnectTimeoutException;

/* JADX INFO: loaded from: classes7.dex */
public class e implements m, k {
    @Deprecated
    public e(a aVar) {
    }

    public static e getSocketFactory() {
        return new e();
    }

    @Override // ye.k, ye.b
    public Socket connectSocket(Socket socket, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, ff.d dVar) throws IOException {
        jf.a.notNull(inetSocketAddress, "Remote address");
        jf.a.notNull(dVar, "HTTP parameters");
        if (socket == null) {
            socket = createSocket();
        }
        if (inetSocketAddress2 != null) {
            socket.setReuseAddress(ff.b.getSoReuseaddr(dVar));
            socket.bind(inetSocketAddress2);
        }
        int connectionTimeout = ff.b.getConnectionTimeout(dVar);
        try {
            socket.setSoTimeout(ff.b.getSoTimeout(dVar));
            socket.connect(inetSocketAddress, connectionTimeout);
            return socket;
        } catch (SocketTimeoutException unused) {
            throw new ConnectTimeoutException("Connect to " + inetSocketAddress + " timed out");
        }
    }

    @Override // ye.k, ye.b
    public Socket createSocket(ff.d dVar) {
        return new Socket();
    }

    @Override // ye.m
    public final boolean isSecure(Socket socket) {
        return false;
    }

    public e() {
    }

    @Override // ye.m
    public Socket createSocket() {
        return new Socket();
    }

    @Override // ye.m
    @Deprecated
    public Socket connectSocket(Socket socket, String str, int i10, InetAddress inetAddress, int i11, ff.d dVar) throws IOException {
        InetSocketAddress inetSocketAddress;
        if (inetAddress != null || i11 > 0) {
            if (i11 <= 0) {
                i11 = 0;
            }
            inetSocketAddress = new InetSocketAddress(inetAddress, i11);
        } else {
            inetSocketAddress = null;
        }
        return connectSocket(socket, new InetSocketAddress(InetAddress.getByName(str), i10), inetSocketAddress, dVar);
    }
}
