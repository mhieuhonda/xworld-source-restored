package org.msgpack.core;

import java.io.IOException;
import java.util.List;
import org.msgpack.core.c;

/* JADX INFO: loaded from: classes7.dex */
public class b extends g {
    public b(c.b bVar) {
        this(new org.msgpack.core.buffer.b(bVar.getBufferSize()), bVar);
    }

    @Override // org.msgpack.core.g
    public void clear() {
        super.clear();
        q().clear();
    }

    public int getBufferSize() {
        return q().getSize();
    }

    public final org.msgpack.core.buffer.b q() {
        return (org.msgpack.core.buffer.b) this.out;
    }

    @Override // org.msgpack.core.g
    public org.msgpack.core.buffer.i reset(org.msgpack.core.buffer.i iVar) throws IOException {
        if (iVar instanceof org.msgpack.core.buffer.b) {
            return super.reset(iVar);
        }
        throw new IllegalArgumentException("MessageBufferPacker accepts only ArrayBufferOutput");
    }

    public List<org.msgpack.core.buffer.g> toBufferList() {
        try {
            flush();
            return q().toBufferList();
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    public byte[] toByteArray() {
        try {
            flush();
            return q().toByteArray();
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    public org.msgpack.core.buffer.g toMessageBuffer() {
        try {
            flush();
            return q().toMessageBuffer();
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    public b(org.msgpack.core.buffer.b bVar, c.b bVar2) {
        super(bVar, bVar2);
    }
}
