package ye;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import org.apache.http.params.BasicHttpParams;

/* JADX INFO: loaded from: classes7.dex */
public class n implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f47949a;

    public n(k kVar) {
        this.f47949a = kVar;
    }

    @Override // ye.m
    public Socket connectSocket(Socket socket, String str, int i10, InetAddress inetAddress, int i11, ff.d dVar) throws IOException {
        InetSocketAddress inetSocketAddress;
        if (inetAddress != null || i11 > 0) {
            if (i11 <= 0) {
                i11 = 0;
            }
            inetSocketAddress = new InetSocketAddress(inetAddress, i11);
        } else {
            inetSocketAddress = null;
        }
        return this.f47949a.connectSocket(socket, new InetSocketAddress(InetAddress.getByName(str), i10), inetSocketAddress, dVar);
    }

    @Override // ye.m
    public Socket createSocket() throws IOException {
        return this.f47949a.createSocket(new BasicHttpParams());
    }

    public boolean equals(Object obj) {
        k kVar;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof n) {
            kVar = this.f47949a;
            obj = ((n) obj).f47949a;
        } else {
            kVar = this.f47949a;
        }
        return kVar.equals(obj);
    }

    public k getFactory() {
        return this.f47949a;
    }

    public int hashCode() {
        return this.f47949a.hashCode();
    }

    @Override // ye.m
    public boolean isSecure(Socket socket) throws IllegalArgumentException {
        return this.f47949a.isSecure(socket);
    }
}
