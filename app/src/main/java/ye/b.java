package ye;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;

/* JADX INFO: loaded from: classes7.dex */
public interface b extends k {
    /* synthetic */ Socket connectSocket(Socket socket, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, ff.d dVar) throws IOException;

    Socket createLayeredSocket(Socket socket, String str, int i10, boolean z10) throws IOException;

    /* synthetic */ Socket createSocket(ff.d dVar) throws IOException;

    /* synthetic */ boolean isSecure(Socket socket) throws IllegalArgumentException;
}
