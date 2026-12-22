package org.msgpack.core.buffer;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class b implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f36409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f36411c;

    public b() {
        this(8192);
    }

    @Override // org.msgpack.core.buffer.i
    public void add(byte[] bArr, int i10, int i11) {
        this.f36409a.add(g.wrap(bArr, i10, i11));
    }

    public void clear() {
        this.f36409a.clear();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.Flushable
    public void flush() {
    }

    public int getSize() {
        Iterator it = this.f36409a.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((g) it.next()).size();
        }
        return size;
    }

    @Override // org.msgpack.core.buffer.i
    public g next(int i10) {
        g gVar = this.f36411c;
        if (gVar != null && gVar.size() > i10) {
            return this.f36411c;
        }
        g gVarAllocate = g.allocate(Math.max(this.f36410b, i10));
        this.f36411c = gVarAllocate;
        return gVarAllocate;
    }

    public List<g> toBufferList() {
        return new ArrayList(this.f36409a);
    }

    public byte[] toByteArray() {
        byte[] bArr = new byte[getSize()];
        int size = 0;
        for (g gVar : this.f36409a) {
            gVar.getBytes(0, bArr, size, gVar.size());
            size += gVar.size();
        }
        return bArr;
    }

    public g toMessageBuffer() {
        return this.f36409a.size() == 1 ? (g) this.f36409a.get(0) : this.f36409a.isEmpty() ? g.allocate(0) : g.wrap(toByteArray());
    }

    @Override // org.msgpack.core.buffer.i
    public void write(byte[] bArr, int i10, int i11) {
        g gVarAllocate = g.allocate(i11);
        gVarAllocate.putBytes(0, bArr, i10, i11);
        this.f36409a.add(gVarAllocate);
    }

    @Override // org.msgpack.core.buffer.i
    public void writeBuffer(int i10) {
        this.f36409a.add(this.f36411c.slice(0, i10));
        if (this.f36411c.size() - i10 <= this.f36410b / 4) {
            this.f36411c = null;
        } else {
            g gVar = this.f36411c;
            this.f36411c = gVar.slice(i10, gVar.size() - i10);
        }
    }

    public b(int i10) {
        this.f36410b = i10;
        this.f36409a = new ArrayList();
    }
}
