package ye;

import java.io.IOException;
import java.net.Socket;

/* JADX INFO: loaded from: classes7.dex */
public class d extends n implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f47939b;

    public d(b bVar) {
        super(bVar);
        this.f47939b = bVar;
    }

    @Override // ye.c
    public Socket createSocket(Socket socket, String str, int i10, boolean z10) throws IOException {
        return this.f47939b.createLayeredSocket(socket, str, i10, z10);
    }
}
