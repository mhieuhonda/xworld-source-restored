package ye;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;

/* JADX INFO: loaded from: classes7.dex */
public interface g extends k {
    @Override // ye.k, ye.b
    /* synthetic */ Socket connectSocket(Socket socket, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, ff.d dVar) throws IOException;

    Socket createLayeredSocket(Socket socket, String str, int i10, ff.d dVar) throws IOException;

    @Override // ye.k, ye.b
    /* synthetic */ Socket createSocket(ff.d dVar) throws IOException;

    @Override // ye.k, ye.b, ye.c, ye.m
    /* synthetic */ boolean isSecure(Socket socket) throws IllegalArgumentException;
}
