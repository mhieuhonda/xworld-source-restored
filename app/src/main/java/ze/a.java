package ze;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import org.apache.http.HttpHost;
import org.apache.http.protocol.f;

/* JADX INFO: loaded from: classes7.dex */
public interface a {
    Socket connectSocket(int i10, Socket socket, HttpHost httpHost, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, f fVar) throws IOException;

    Socket createSocket(f fVar) throws IOException;
}
