package org.msgpack.core.buffer;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes7.dex */
public class e implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WritableByteChannel f36416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f36417b;

    public e(WritableByteChannel writableByteChannel) {
        this(writableByteChannel, 8192);
    }

    @Override // org.msgpack.core.buffer.i
    public void add(byte[] bArr, int i10, int i11) throws IOException {
        write(bArr, i10, i11);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f36416a.close();
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
    }

    @Override // org.msgpack.core.buffer.i
    public g next(int i10) throws IOException {
        if (this.f36417b.size() < i10) {
            this.f36417b = g.allocate(i10);
        }
        return this.f36417b;
    }

    public WritableByteChannel reset(WritableByteChannel writableByteChannel) throws IOException {
        WritableByteChannel writableByteChannel2 = this.f36416a;
        this.f36416a = writableByteChannel;
        return writableByteChannel2;
    }

    @Override // org.msgpack.core.buffer.i
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i10, i11);
        while (byteBufferWrap.hasRemaining()) {
            this.f36416a.write(byteBufferWrap);
        }
    }

    @Override // org.msgpack.core.buffer.i
    public void writeBuffer(int i10) throws IOException {
        ByteBuffer byteBufferSliceAsByteBuffer = this.f36417b.sliceAsByteBuffer(0, i10);
        while (byteBufferSliceAsByteBuffer.hasRemaining()) {
            this.f36416a.write(byteBufferSliceAsByteBuffer);
        }
    }

    public e(WritableByteChannel writableByteChannel, int i10) {
        this.f36416a = (WritableByteChannel) org.msgpack.core.i.checkNotNull(writableByteChannel, "output channel is null");
        this.f36417b = g.allocate(i10);
    }
}
