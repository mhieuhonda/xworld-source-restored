package jf;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;

/* JADX INFO: loaded from: classes7.dex */
public final class g {
    public static void formatAddress(StringBuilder sb2, SocketAddress socketAddress) {
        a.notNull(sb2, "Buffer");
        a.notNull(socketAddress, "Socket address");
        if (!(socketAddress instanceof InetSocketAddress)) {
            sb2.append(socketAddress);
            return;
        }
        InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddress;
        InetAddress address = inetSocketAddress.getAddress();
        Object hostAddress = address;
        if (address != null) {
            hostAddress = address.getHostAddress();
        }
        sb2.append(hostAddress);
        sb2.append(kotlinx.serialization.json.internal.b.COLON);
        sb2.append(inetSocketAddress.getPort());
    }
}
