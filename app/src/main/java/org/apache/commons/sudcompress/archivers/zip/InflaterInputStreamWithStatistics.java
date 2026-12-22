package org.apache.commons.sudcompress.archivers.zip;

import java.io.IOException;
import java.io.InputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;

/* JADX INFO: loaded from: classes7.dex */
class InflaterInputStreamWithStatistics extends InflaterInputStream {
    private long compressedCount;
    private long uncompressedCount;

    public InflaterInputStreamWithStatistics(InputStream inputStream) {
        super(inputStream);
        this.compressedCount = 0L;
        this.uncompressedCount = 0L;
    }

    @Override // java.util.zip.InflaterInputStream
    public void fill() throws IOException {
        super.fill();
        this.compressedCount += (long) ((InflaterInputStream) this).inf.getRemaining();
    }

    public long getCompressedCount() {
        return this.compressedCount;
    }

    public long getUncompressedCount() {
        return this.uncompressedCount;
    }

    @Override // java.util.zip.InflaterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i10 = super.read();
        if (i10 > -1) {
            this.uncompressedCount++;
        }
        return i10;
    }

    @Override // java.util.zip.InflaterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = super.read(bArr, i10, i11);
        if (i12 > -1) {
            this.uncompressedCount += (long) i12;
        }
        return i12;
    }

    public InflaterInputStreamWithStatistics(InputStream inputStream, Inflater inflater) {
        super(inputStream, inflater);
        this.compressedCount = 0L;
        this.uncompressedCount = 0L;
    }

    public InflaterInputStreamWithStatistics(InputStream inputStream, Inflater inflater, int i10) {
        super(inputStream, inflater, i10);
        this.compressedCount = 0L;
        this.uncompressedCount = 0L;
    }
}
