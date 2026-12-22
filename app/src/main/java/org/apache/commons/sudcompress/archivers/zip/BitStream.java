package org.apache.commons.sudcompress.archivers.zip;

import h0.l;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
class BitStream extends l {
    public BitStream(InputStream inputStream) {
        super(inputStream, ByteOrder.LITTLE_ENDIAN);
    }

    public int nextBit() {
        return (int) readBits(1);
    }

    public long nextBits(int i10) throws IOException {
        if (i10 >= 0 && i10 <= 8) {
            return readBits(i10);
        }
        throw new IOException("Trying to read " + i10 + " bits, at most 8 are allowed");
    }

    public int nextByte() {
        return (int) readBits(8);
    }
}
