package org.msgpack.core.buffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class c implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ByteBuffer f36412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f36413b = false;

    public c(ByteBuffer byteBuffer) {
        this.f36412a = ((ByteBuffer) org.msgpack.core.i.checkNotNull(byteBuffer, "input ByteBuffer is null")).slice();
    }

    @Override // org.msgpack.core.buffer.h, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // org.msgpack.core.buffer.h
    public g next() {
        if (this.f36413b) {
            return null;
        }
        g gVarWrap = g.wrap(this.f36412a);
        this.f36413b = true;
        return gVarWrap;
    }

    public ByteBuffer reset(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2 = this.f36412a;
        this.f36412a = ((ByteBuffer) org.msgpack.core.i.checkNotNull(byteBuffer, "input ByteBuffer is null")).slice();
        this.f36413b = false;
        return byteBuffer2;
    }
}
