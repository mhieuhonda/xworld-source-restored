package org.msgpack.core.buffer;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes7.dex */
public class f implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InputStream f36418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f36419b;

    public f(InputStream inputStream) {
        this(inputStream, 8192);
    }

    public static h newBufferInput(InputStream inputStream) {
        FileChannel channel;
        org.msgpack.core.i.checkNotNull(inputStream, "InputStream is null");
        return (!(inputStream instanceof FileInputStream) || (channel = ((FileInputStream) inputStream).getChannel()) == null) ? new f(inputStream) : new d(channel);
    }

    @Override // org.msgpack.core.buffer.h, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f36418a.close();
    }

    @Override // org.msgpack.core.buffer.h
    public g next() throws IOException {
        int i10 = this.f36418a.read(this.f36419b);
        if (i10 == -1) {
            return null;
        }
        return g.wrap(this.f36419b, 0, i10);
    }

    public InputStream reset(InputStream inputStream) throws IOException {
        InputStream inputStream2 = this.f36418a;
        this.f36418a = inputStream;
        return inputStream2;
    }

    public f(InputStream inputStream, int i10) {
        this.f36418a = (InputStream) org.msgpack.core.i.checkNotNull(inputStream, "input is null");
        this.f36419b = new byte[i10];
    }
}
