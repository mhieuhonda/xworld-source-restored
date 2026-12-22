package ye;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;

/* JADX INFO: loaded from: classes7.dex */
public interface m {
    Socket connectSocket(Socket socket, String str, int i10, InetAddress inetAddress, int i11, ff.d dVar) throws IOException;

    Socket createSocket() throws IOException;

    boolean isSecure(Socket socket) throws IllegalArgumentException;
}
