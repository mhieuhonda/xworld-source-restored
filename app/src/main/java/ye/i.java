package ye;

import java.io.IOException;
import java.net.Socket;

/* JADX INFO: loaded from: classes7.dex */
public class i extends l implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f47946b;

    public i(c cVar) {
        super(cVar);
        this.f47946b = cVar;
    }

    @Override // ye.g
    public Socket createLayeredSocket(Socket socket, String str, int i10, ff.d dVar) throws IOException {
        return this.f47946b.createSocket(socket, str, i10, true);
    }
}
