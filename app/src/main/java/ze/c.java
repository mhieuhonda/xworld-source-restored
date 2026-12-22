package ze;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import org.apache.http.HttpHost;
import org.apache.http.protocol.f;

/* JADX INFO: loaded from: classes7.dex */
public class c implements a {
    public static final c INSTANCE = new c();

    public static c getSocketFactory() {
        return INSTANCE;
    }

    @Override // ze.a
    public Socket connectSocket(int i10, Socket socket, HttpHost httpHost, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, f fVar) throws IOException {
        if (socket == null) {
            socket = createSocket(fVar);
        }
        if (inetSocketAddress2 != null) {
            socket.bind(inetSocketAddress2);
        }
        try {
            socket.connect(inetSocketAddress, i10);
            return socket;
        } catch (IOException e10) {
            try {
                socket.close();
            } catch (IOException unused) {
            }
            throw e10;
        }
    }

    @Override // ze.a
    public Socket createSocket(f fVar) throws IOException {
        return new Socket();
    }
}
