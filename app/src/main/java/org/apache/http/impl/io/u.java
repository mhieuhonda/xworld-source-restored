package org.apache.http.impl.io;

import java.io.IOException;
import java.net.Socket;

/* JADX INFO: loaded from: classes7.dex */
public class u extends d {
    public u(Socket socket, int i10, ff.d dVar) throws IOException {
        jf.a.notNull(socket, "Socket");
        i10 = i10 < 0 ? socket.getSendBufferSize() : i10;
        init(socket.getOutputStream(), i10 < 1024 ? 1024 : i10, dVar);
    }
}
