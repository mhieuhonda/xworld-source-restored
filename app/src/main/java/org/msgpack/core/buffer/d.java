package org.msgpack.core.buffer;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;

/* JADX INFO: loaded from: classes7.dex */
public class d implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ReadableByteChannel f36414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f36415b;

    public d(ReadableByteChannel readableByteChannel) {
        this(readableByteChannel, 8192);
    }

    @Override // org.msgpack.core.buffer.h, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f36414a.close();
    }

    @Override // org.msgpack.core.buffer.h
    public g next() throws IOException {
        ByteBuffer byteBufferSliceAsByteBuffer = this.f36415b.sliceAsByteBuffer();
        if (this.f36414a.read(byteBufferSliceAsByteBuffer) == -1) {
            return null;
        }
        byteBufferSliceAsByteBuffer.flip();
        return this.f36415b.slice(0, byteBufferSliceAsByteBuffer.limit());
    }

    public ReadableByteChannel reset(ReadableByteChannel readableByteChannel) throws IOException {
        ReadableByteChannel readableByteChannel2 = this.f36414a;
        this.f36414a = readableByteChannel;
        return readableByteChannel2;
    }

    public d(ReadableByteChannel readableByteChannel, int i10) {
        this.f36414a = (ReadableByteChannel) org.msgpack.core.i.checkNotNull(readableByteChannel, "input channel is null");
        org.msgpack.core.i.checkArgument(i10 > 0, "buffer size must be > 0: " + i10);
        this.f36415b = g.allocate(i10);
    }
}
