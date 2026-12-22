package ye;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;

/* JADX INFO: loaded from: classes7.dex */
public class h implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f47945a;

    public h(b bVar) {
        this.f47945a = bVar;
    }

    @Override // ye.g, ye.k, ye.b
    public Socket connectSocket(Socket socket, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, ff.d dVar) throws IOException {
        return this.f47945a.connectSocket(socket, inetSocketAddress, inetSocketAddress2, dVar);
    }

    @Override // ye.g
    public Socket createLayeredSocket(Socket socket, String str, int i10, ff.d dVar) throws IOException {
        return this.f47945a.createLayeredSocket(socket, str, i10, true);
    }

    @Override // ye.g, ye.k, ye.b
    public Socket createSocket(ff.d dVar) throws IOException {
        return this.f47945a.createSocket(dVar);
    }

    @Override // ye.g, ye.k, ye.b, ye.c, ye.m
    public boolean isSecure(Socket socket) throws IllegalArgumentException {
        return this.f47945a.isSecure(socket);
    }
}
