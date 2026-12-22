package ye;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;

/* JADX INFO: loaded from: classes7.dex */
public interface c extends m {
    @Override // ye.m
    /* synthetic */ Socket connectSocket(Socket socket, String str, int i10, InetAddress inetAddress, int i11, ff.d dVar) throws IOException;

    @Override // ye.m
    /* synthetic */ Socket createSocket() throws IOException;

    Socket createSocket(Socket socket, String str, int i10, boolean z10) throws IOException;

    @Override // ye.m
    /* synthetic */ boolean isSecure(Socket socket) throws IllegalArgumentException;
}
