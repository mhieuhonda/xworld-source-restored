package org.apache.http.impl.io;

import java.io.IOException;
import java.net.Socket;

/* JADX INFO: loaded from: classes7.dex */
public class t extends c implements ef.b {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Socket f34916o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f34917p;

    public t(Socket socket, int i10, ff.d dVar) throws IOException {
        jf.a.notNull(socket, "Socket");
        this.f34916o = socket;
        this.f34917p = false;
        i10 = i10 < 0 ? socket.getReceiveBufferSize() : i10;
        init(socket.getInputStream(), i10 < 1024 ? 1024 : i10, dVar);
    }

    @Override // org.apache.http.impl.io.c
    public int fillBuffer() throws IOException {
        int iFillBuffer = super.fillBuffer();
        this.f34917p = iFillBuffer == -1;
        return iFillBuffer;
    }

    @Override // org.apache.http.impl.io.c, ef.h
    public boolean isDataAvailable(int i10) throws IOException {
        boolean zHasBufferedData = hasBufferedData();
        if (zHasBufferedData) {
            return zHasBufferedData;
        }
        int soTimeout = this.f34916o.getSoTimeout();
        try {
            this.f34916o.setSoTimeout(i10);
            fillBuffer();
            return hasBufferedData();
        } finally {
            this.f34916o.setSoTimeout(soTimeout);
        }
    }

    @Override // ef.b
    public boolean isEof() {
        return this.f34917p;
    }
}
