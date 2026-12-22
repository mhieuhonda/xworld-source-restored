package ye;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;

/* JADX INFO: loaded from: classes7.dex */
public interface k {
    Socket connectSocket(Socket socket, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, ff.d dVar) throws IOException;

    Socket createSocket(ff.d dVar) throws IOException;

    boolean isSecure(Socket socket) throws IllegalArgumentException;
}
