package ze;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import org.apache.http.HttpHost;
import org.apache.http.protocol.f;

/* JADX INFO: loaded from: classes7.dex */
public interface b extends a {
    @Override // ze.a
    /* synthetic */ Socket connectSocket(int i10, Socket socket, HttpHost httpHost, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, f fVar) throws IOException;

    Socket createLayeredSocket(Socket socket, String str, int i10, f fVar) throws IOException;

    @Override // ze.a
    /* synthetic */ Socket createSocket(f fVar) throws IOException;
}
