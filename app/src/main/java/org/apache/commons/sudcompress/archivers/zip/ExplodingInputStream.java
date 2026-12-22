package org.apache.commons.sudcompress.archivers.zip;

import h0.n;
import h0.o;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
class ExplodingInputStream extends InputStream {
    private BitStream bits;
    private final int dictionarySize;
    private BinaryTree distanceTree;

    /* JADX INFO: renamed from: in, reason: collision with root package name */
    private final InputStream f34464in;
    private BinaryTree lengthTree;
    private BinaryTree literalTree;
    private final int minimumMatchLength;
    private final int numberOfTrees;
    private final CircularBuffer buffer = new CircularBuffer(32768);
    private long uncompressedCount = 0;
    private long treeSizes = 0;

    public ExplodingInputStream(int i10, int i11, InputStream inputStream) {
        if (i10 != 4096 && i10 != 8192) {
            throw new IllegalArgumentException("The dictionary size must be 4096 or 8192");
        }
        if (i11 != 2 && i11 != 3) {
            throw new IllegalArgumentException("The number of trees must be 2 or 3");
        }
        this.dictionarySize = i10;
        this.numberOfTrees = i11;
        this.minimumMatchLength = i11;
        this.f34464in = inputStream;
    }

    private void fillBuffer() throws IOException {
        init();
        int iNextBit = this.bits.nextBit();
        if (iNextBit == -1) {
            return;
        }
        if (iNextBit == 1) {
            BinaryTree binaryTree = this.literalTree;
            int iNextByte = binaryTree != null ? binaryTree.read(this.bits) : this.bits.nextByte();
            if (iNextByte == -1) {
                return;
            }
            this.buffer.put(iNextByte);
            return;
        }
        int i10 = this.dictionarySize == 4096 ? 6 : 7;
        int iNextBits = (int) this.bits.nextBits(i10);
        int i11 = this.distanceTree.read(this.bits);
        if (i11 != -1 || iNextBits > 0) {
            int i12 = (i11 << i10) | iNextBits;
            int i13 = this.lengthTree.read(this.bits);
            if (i13 == 63) {
                long jNextBits = this.bits.nextBits(8);
                if (jNextBits == -1) {
                    return;
                } else {
                    i13 = (int) (((long) i13) + jNextBits);
                }
            }
            this.buffer.copy(i12 + 1, i13 + this.minimumMatchLength);
        }
    }

    private void init() throws IOException {
        if (this.bits == null) {
            o oVar = new o(new n(this.f34464in));
            try {
                if (this.numberOfTrees == 3) {
                    this.literalTree = BinaryTree.decode(oVar, 256);
                }
                this.lengthTree = BinaryTree.decode(oVar, 64);
                this.distanceTree = BinaryTree.decode(oVar, 64);
                this.treeSizes += oVar.getBytesRead();
                oVar.close();
                this.bits = new BitStream(this.f34464in);
            } catch (Throwable th2) {
                try {
                    oVar.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f34464in.close();
    }

    public long getCompressedCount() {
        return this.bits.getBytesRead() + this.treeSizes;
    }

    public long getUncompressedCount() {
        return this.uncompressedCount;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (!this.buffer.available()) {
            fillBuffer();
        }
        int i10 = this.buffer.get();
        if (i10 > -1) {
            this.uncompressedCount++;
        }
        return i10;
    }
}
