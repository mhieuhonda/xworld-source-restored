package h0;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public class l implements Closeable {
    private static final long[] MASKS = new long[64];
    private static final int MAXIMUM_CACHE_SIZE = 63;
    private long bitsCached = 0;
    private int bitsCachedSize = 0;
    private final ByteOrder byteOrder;

    /* JADX INFO: renamed from: in, reason: collision with root package name */
    private final o f25395in;

    static {
        for (int i10 = 1; i10 <= 63; i10++) {
            long[] jArr = MASKS;
            jArr[i10] = (jArr[i10 - 1] << 1) + 1;
        }
    }

    public l(InputStream inputStream, ByteOrder byteOrder) {
        this.f25395in = new o(inputStream);
        this.byteOrder = byteOrder;
    }

    public void alignWithByteBoundary() {
        int i10 = this.bitsCachedSize;
        int i11 = i10 % 8;
        if (i11 > 0) {
            if (this.byteOrder == ByteOrder.LITTLE_ENDIAN) {
                long j10 = this.bitsCached;
                long j11 = MASKS[i11];
                this.bitsCached = j10 >>> i11;
            } else {
                long j12 = MASKS[i11];
            }
            this.bitsCachedSize = i10 - i11;
        }
    }

    public long bitsAvailable() {
        return (((long) this.f25395in.available()) * 8) + ((long) this.bitsCachedSize);
    }

    public int bitsCached() {
        return this.bitsCachedSize;
    }

    public void clearBitCache() {
        this.bitsCached = 0L;
        this.bitsCachedSize = 0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f25395in.close();
    }

    public long getBytesRead() {
        return this.f25395in.getBytesRead();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
    
        if (r0 >= r12) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003d, code lost:
    
        r0 = r12 - r0;
        r3 = 8 - r0;
        r4 = r11.f25395in.read();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004a, code lost:
    
        if (r4 >= 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004c, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        if (r11.byteOrder != java.nio.ByteOrder.LITTLE_ENDIAN) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
    
        r1 = h0.l.MASKS;
        r11.bitsCached = ((r1[r0] & r4) << r11.bitsCachedSize) | r11.bitsCached;
        r4 = r4 >>> r0;
        r0 = r1[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0063, code lost:
    
        r0 = r0 & r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0065, code lost:
    
        r1 = r11.bitsCached << r0;
        r11.bitsCached = r1;
        r8 = h0.l.MASKS;
        r11.bitsCached = r1 | ((r4 >>> r3) & r8[r0]);
        r0 = r8[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0077, code lost:
    
        r4 = r11.bitsCached & h0.l.MASKS[r12];
        r11.bitsCached = r0;
        r11.bitsCachedSize = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0082, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0087, code lost:
    
        if (r11.byteOrder != java.nio.ByteOrder.LITTLE_ENDIAN) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0089, code lost:
    
        r1 = r11.bitsCached;
        r4 = h0.l.MASKS[r12] & r1;
        r11.bitsCached = r1 >>> r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0094, code lost:
    
        r4 = h0.l.MASKS[r12] & (r11.bitsCached >> (r0 - r12));
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009e, code lost:
    
        r11.bitsCachedSize = r0 - r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a1, code lost:
    
        return r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long readBits(int r12) {
        /*
            r11 = this;
            if (r12 < 0) goto La2
            r0 = 63
            if (r12 > r0) goto La2
        L6:
            int r0 = r11.bitsCachedSize
            r1 = 0
            if (r0 >= r12) goto L3b
            r3 = 57
            if (r0 >= r3) goto L3b
            h0.o r0 = r11.f25395in
            int r0 = r0.read()
            long r3 = (long) r0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L1e
            r0 = -1
            return r0
        L1e:
            java.nio.ByteOrder r0 = r11.byteOrder
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN
            r2 = 8
            if (r0 != r1) goto L2f
            long r0 = r11.bitsCached
            int r5 = r11.bitsCachedSize
            long r3 = r3 << r5
            long r0 = r0 | r3
            r11.bitsCached = r0
            goto L35
        L2f:
            long r0 = r11.bitsCached
            long r0 = r0 << r2
            long r0 = r0 | r3
            r11.bitsCached = r0
        L35:
            int r0 = r11.bitsCachedSize
            int r0 = r0 + r2
            r11.bitsCachedSize = r0
            goto L6
        L3b:
            if (r0 >= r12) goto L83
            int r0 = r12 - r0
            int r3 = 8 - r0
            h0.o r4 = r11.f25395in
            int r4 = r4.read()
            long r4 = (long) r4
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 >= 0) goto L4d
            return r4
        L4d:
            java.nio.ByteOrder r1 = r11.byteOrder
            java.nio.ByteOrder r2 = java.nio.ByteOrder.LITTLE_ENDIAN
            if (r1 != r2) goto L65
            long[] r1 = h0.l.MASKS
            r6 = r1[r0]
            long r6 = r6 & r4
            long r8 = r11.bitsCached
            int r2 = r11.bitsCachedSize
            long r6 = r6 << r2
            long r6 = r6 | r8
            r11.bitsCached = r6
            long r4 = r4 >>> r0
            r0 = r1[r3]
        L63:
            long r0 = r0 & r4
            goto L77
        L65:
            long r1 = r11.bitsCached
            long r1 = r1 << r0
            r11.bitsCached = r1
            long r6 = r4 >>> r3
            long[] r8 = h0.l.MASKS
            r9 = r8[r0]
            long r6 = r6 & r9
            long r1 = r1 | r6
            r11.bitsCached = r1
            r0 = r8[r3]
            goto L63
        L77:
            long r4 = r11.bitsCached
            long[] r2 = h0.l.MASKS
            r6 = r2[r12]
            long r4 = r4 & r6
            r11.bitsCached = r0
            r11.bitsCachedSize = r3
            return r4
        L83:
            java.nio.ByteOrder r1 = r11.byteOrder
            java.nio.ByteOrder r2 = java.nio.ByteOrder.LITTLE_ENDIAN
            if (r1 != r2) goto L94
            long r1 = r11.bitsCached
            long[] r3 = h0.l.MASKS
            r4 = r3[r12]
            long r4 = r4 & r1
            long r1 = r1 >>> r12
            r11.bitsCached = r1
            goto L9e
        L94:
            long r1 = r11.bitsCached
            int r3 = r0 - r12
            long r1 = r1 >> r3
            long[] r3 = h0.l.MASKS
            r4 = r3[r12]
            long r4 = r4 & r1
        L9e:
            int r0 = r0 - r12
            r11.bitsCachedSize = r0
            return r4
        La2:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "count must not be negative or greater than 63"
            r12.<init>(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.l.readBits(int):long");
    }
}
