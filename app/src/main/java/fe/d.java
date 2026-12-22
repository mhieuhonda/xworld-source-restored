package fe;

import com.google.common.base.Ascii;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.text.Charsets;
import okio.ByteString;
import okio.SegmentedByteString;
import okio.Source;
import org.jetbrains.annotations.NotNull;
import org.msgpack.core.c;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements f, e, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f24773a;
    public z0 head;

    public static final class a implements Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public z0 f24774a;
        public d buffer;
        public byte[] data;
        public boolean readWrite;
        public long offset = -1;
        public int start = -1;
        public int end = -1;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.buffer == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            this.buffer = null;
            setSegment$okio(null);
            this.offset = -1L;
            this.data = null;
            this.start = -1;
            this.end = -1;
        }

        public final long expandBuffer(int i10) {
            if (i10 <= 0) {
                throw new IllegalArgumentException(("minByteCount <= 0: " + i10).toString());
            }
            if (i10 > 8192) {
                throw new IllegalArgumentException(("minByteCount > Segment.SIZE: " + i10).toString());
            }
            d dVar = this.buffer;
            if (dVar == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.readWrite) {
                throw new IllegalStateException("expandBuffer() only permitted for read/write buffers");
            }
            long size = dVar.size();
            z0 z0VarWritableSegment$okio = dVar.writableSegment$okio(i10);
            int i11 = 8192 - z0VarWritableSegment$okio.limit;
            z0VarWritableSegment$okio.limit = 8192;
            long j10 = i11;
            dVar.setSize$okio(size + j10);
            setSegment$okio(z0VarWritableSegment$okio);
            this.offset = size;
            this.data = z0VarWritableSegment$okio.data;
            this.start = 8192 - i11;
            this.end = 8192;
            return j10;
        }

        public final z0 getSegment$okio() {
            return this.f24774a;
        }

        public final int next() {
            long j10 = this.offset;
            d dVar = this.buffer;
            Intrinsics.checkNotNull(dVar);
            if (j10 == dVar.size()) {
                throw new IllegalStateException("no more bytes");
            }
            long j11 = this.offset;
            return seek(j11 == -1 ? 0L : j11 + ((long) (this.end - this.start)));
        }

        public final long resizeBuffer(long j10) {
            d dVar = this.buffer;
            if (dVar == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.readWrite) {
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
            }
            long size = dVar.size();
            if (j10 <= size) {
                if (j10 < 0) {
                    throw new IllegalArgumentException(("newSize < 0: " + j10).toString());
                }
                long j11 = size - j10;
                while (true) {
                    if (j11 <= 0) {
                        break;
                    }
                    z0 z0Var = dVar.head;
                    Intrinsics.checkNotNull(z0Var);
                    z0 z0Var2 = z0Var.prev;
                    Intrinsics.checkNotNull(z0Var2);
                    int i10 = z0Var2.limit;
                    long j12 = i10 - z0Var2.pos;
                    if (j12 > j11) {
                        z0Var2.limit = i10 - ((int) j11);
                        break;
                    }
                    dVar.head = z0Var2.pop();
                    a1.recycle(z0Var2);
                    j11 -= j12;
                }
                setSegment$okio(null);
                this.offset = j10;
                this.data = null;
                this.start = -1;
                this.end = -1;
            } else if (j10 > size) {
                long j13 = j10 - size;
                boolean z10 = true;
                while (j13 > 0) {
                    z0 z0VarWritableSegment$okio = dVar.writableSegment$okio(1);
                    int iMin = (int) Math.min(j13, 8192 - z0VarWritableSegment$okio.limit);
                    z0VarWritableSegment$okio.limit += iMin;
                    j13 -= (long) iMin;
                    if (z10) {
                        setSegment$okio(z0VarWritableSegment$okio);
                        this.offset = size;
                        this.data = z0VarWritableSegment$okio.data;
                        int i11 = z0VarWritableSegment$okio.limit;
                        this.start = i11 - iMin;
                        this.end = i11;
                        z10 = false;
                    }
                }
            }
            dVar.setSize$okio(j10);
            return size;
        }

        public final int seek(long j10) {
            z0 z0VarPush;
            d dVar = this.buffer;
            if (dVar == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (j10 < -1 || j10 > dVar.size()) {
                throw new ArrayIndexOutOfBoundsException("offset=" + j10 + " > size=" + dVar.size());
            }
            if (j10 == -1 || j10 == dVar.size()) {
                setSegment$okio(null);
                this.offset = j10;
                this.data = null;
                this.start = -1;
                this.end = -1;
                return -1;
            }
            long size = dVar.size();
            z0 segment$okio = dVar.head;
            long j11 = 0;
            if (getSegment$okio() != null) {
                long j12 = this.offset;
                int i10 = this.start;
                z0 segment$okio2 = getSegment$okio();
                Intrinsics.checkNotNull(segment$okio2);
                long j13 = j12 - ((long) (i10 - segment$okio2.pos));
                if (j13 > j10) {
                    z0VarPush = segment$okio;
                    segment$okio = getSegment$okio();
                    size = j13;
                } else {
                    z0VarPush = getSegment$okio();
                    j11 = j13;
                }
            } else {
                z0VarPush = segment$okio;
            }
            if (size - j10 > j10 - j11) {
                while (true) {
                    Intrinsics.checkNotNull(z0VarPush);
                    int i11 = z0VarPush.limit;
                    int i12 = z0VarPush.pos;
                    if (j10 < ((long) (i11 - i12)) + j11) {
                        break;
                    }
                    j11 += (long) (i11 - i12);
                    z0VarPush = z0VarPush.next;
                }
            } else {
                while (size > j10) {
                    Intrinsics.checkNotNull(segment$okio);
                    segment$okio = segment$okio.prev;
                    Intrinsics.checkNotNull(segment$okio);
                    size -= (long) (segment$okio.limit - segment$okio.pos);
                }
                j11 = size;
                z0VarPush = segment$okio;
            }
            if (this.readWrite) {
                Intrinsics.checkNotNull(z0VarPush);
                if (z0VarPush.shared) {
                    z0 z0VarUnsharedCopy = z0VarPush.unsharedCopy();
                    if (dVar.head == z0VarPush) {
                        dVar.head = z0VarUnsharedCopy;
                    }
                    z0VarPush = z0VarPush.push(z0VarUnsharedCopy);
                    z0 z0Var = z0VarPush.prev;
                    Intrinsics.checkNotNull(z0Var);
                    z0Var.pop();
                }
            }
            setSegment$okio(z0VarPush);
            this.offset = j10;
            Intrinsics.checkNotNull(z0VarPush);
            this.data = z0VarPush.data;
            int i13 = z0VarPush.pos + ((int) (j10 - j11));
            this.start = i13;
            int i14 = z0VarPush.limit;
            this.end = i14;
            return i14 - i13;
        }

        public final void setSegment$okio(z0 z0Var) {
            this.f24774a = z0Var;
        }
    }

    public static final class c extends OutputStream {
        public c() {
        }

        public String toString() {
            return d.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i10) {
            d.this.writeByte(i10);
        }

        @Override // java.io.OutputStream
        public void write(byte[] data, int i10, int i11) {
            Intrinsics.checkNotNullParameter(data, "data");
            d.this.write(data, i10, i11);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }
    }

    public static /* synthetic */ d copyTo$default(d dVar, OutputStream outputStream, long j10, long j11, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        long j12 = j10;
        if ((i10 & 4) != 0) {
            j11 = dVar.f24773a - j12;
        }
        return dVar.copyTo(outputStream, j12, j11);
    }

    public static /* synthetic */ a readAndWriteUnsafe$default(d dVar, a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = fe.a.getDEFAULT__new_UnsafeCursor();
        }
        return dVar.readAndWriteUnsafe(aVar);
    }

    public static /* synthetic */ a readUnsafe$default(d dVar, a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = fe.a.getDEFAULT__new_UnsafeCursor();
        }
        return dVar.readUnsafe(aVar);
    }

    public static /* synthetic */ d writeTo$default(d dVar, OutputStream outputStream, long j10, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            j10 = dVar.f24773a;
        }
        return dVar.writeTo(outputStream, j10);
    }

    /* JADX INFO: renamed from: -deprecated_getByte, reason: not valid java name */
    public final byte m4840deprecated_getByte(long j10) {
        return getByte(j10);
    }

    /* JADX INFO: renamed from: -deprecated_size, reason: not valid java name */
    public final long m4841deprecated_size() {
        return this.f24773a;
    }

    public final ByteString b(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        z0 z0Var = this.head;
        if (z0Var != null) {
            byte[] bArr = z0Var.data;
            int i10 = z0Var.pos;
            messageDigest.update(bArr, i10, z0Var.limit - i10);
            z0 z0Var2 = z0Var.next;
            Intrinsics.checkNotNull(z0Var2);
            while (z0Var2 != z0Var) {
                byte[] bArr2 = z0Var2.data;
                int i11 = z0Var2.pos;
                messageDigest.update(bArr2, i11, z0Var2.limit - i11);
                z0Var2 = z0Var2.next;
                Intrinsics.checkNotNull(z0Var2);
            }
        }
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return new ByteString(bArrDigest);
    }

    public final ByteString c(String str, ByteString byteString) throws NoSuchAlgorithmException {
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(new SecretKeySpec(byteString.internalArray$okio(), str));
            z0 z0Var = this.head;
            if (z0Var != null) {
                byte[] bArr = z0Var.data;
                int i10 = z0Var.pos;
                mac.update(bArr, i10, z0Var.limit - i10);
                z0 z0Var2 = z0Var.next;
                Intrinsics.checkNotNull(z0Var2);
                while (z0Var2 != z0Var) {
                    byte[] bArr2 = z0Var2.data;
                    int i11 = z0Var2.pos;
                    mac.update(bArr2, i11, z0Var2.limit - i11);
                    z0Var2 = z0Var2.next;
                    Intrinsics.checkNotNull(z0Var2);
                }
            }
            byte[] bArrDoFinal = mac.doFinal();
            Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
            return new ByteString(bArrDoFinal);
        } catch (InvalidKeyException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public final void clear() throws EOFException {
        skip(size());
    }

    public final long completeSegmentByteCount() {
        long size = size();
        if (size == 0) {
            return 0L;
        }
        z0 z0Var = this.head;
        Intrinsics.checkNotNull(z0Var);
        z0 z0Var2 = z0Var.prev;
        Intrinsics.checkNotNull(z0Var2);
        int i10 = z0Var2.limit;
        return (i10 >= 8192 || !z0Var2.owner) ? size : size - ((long) (i10 - z0Var2.pos));
    }

    @NotNull
    public final d copy() {
        d dVar = new d();
        if (size() == 0) {
            return dVar;
        }
        z0 z0Var = this.head;
        Intrinsics.checkNotNull(z0Var);
        z0 z0VarSharedCopy = z0Var.sharedCopy();
        dVar.head = z0VarSharedCopy;
        z0VarSharedCopy.prev = z0VarSharedCopy;
        z0VarSharedCopy.next = z0VarSharedCopy;
        for (z0 z0Var2 = z0Var.next; z0Var2 != z0Var; z0Var2 = z0Var2.next) {
            z0 z0Var3 = z0VarSharedCopy.prev;
            Intrinsics.checkNotNull(z0Var3);
            Intrinsics.checkNotNull(z0Var2);
            z0Var3.push(z0Var2.sharedCopy());
        }
        dVar.setSize$okio(size());
        return dVar;
    }

    @NotNull
    public final d copyTo(@NotNull OutputStream out) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        return copyTo$default(this, out, 0L, 0L, 6, (Object) null);
    }

    public final void d(InputStream inputStream, long j10, boolean z10) throws IOException {
        while (true) {
            if (j10 <= 0 && !z10) {
                return;
            }
            z0 z0VarWritableSegment$okio = writableSegment$okio(1);
            int i10 = inputStream.read(z0VarWritableSegment$okio.data, z0VarWritableSegment$okio.limit, (int) Math.min(j10, 8192 - z0VarWritableSegment$okio.limit));
            if (i10 == -1) {
                if (z0VarWritableSegment$okio.pos == z0VarWritableSegment$okio.limit) {
                    this.head = z0VarWritableSegment$okio.pop();
                    a1.recycle(z0VarWritableSegment$okio);
                }
                if (!z10) {
                    throw new EOFException();
                }
                return;
            }
            z0VarWritableSegment$okio.limit += i10;
            long j11 = i10;
            this.f24773a += j11;
            j10 -= j11;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (size() != dVar.size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        z0 z0Var = this.head;
        Intrinsics.checkNotNull(z0Var);
        z0 z0Var2 = dVar.head;
        Intrinsics.checkNotNull(z0Var2);
        int i10 = z0Var.pos;
        int i11 = z0Var2.pos;
        long j10 = 0;
        while (j10 < size()) {
            long jMin = Math.min(z0Var.limit - i10, z0Var2.limit - i11);
            long j11 = 0;
            while (j11 < jMin) {
                int i12 = i10 + 1;
                int i13 = i11 + 1;
                if (z0Var.data[i10] != z0Var2.data[i11]) {
                    return false;
                }
                j11++;
                i10 = i12;
                i11 = i13;
            }
            if (i10 == z0Var.limit) {
                z0Var = z0Var.next;
                Intrinsics.checkNotNull(z0Var);
                i10 = z0Var.pos;
            }
            if (i11 == z0Var2.limit) {
                z0Var2 = z0Var2.next;
                Intrinsics.checkNotNull(z0Var2);
                i11 = z0Var2.pos;
            }
            j10 += jMin;
        }
        return true;
    }

    @Override // fe.f
    public boolean exhausted() {
        return this.f24773a == 0;
    }

    public final byte getByte(long j10) {
        fe.a.checkOffsetAndCount(size(), j10, 1L);
        z0 z0Var = this.head;
        if (z0Var == null) {
            Intrinsics.checkNotNull(null);
            throw null;
        }
        if (size() - j10 < j10) {
            long size = size();
            while (size > j10) {
                z0Var = z0Var.prev;
                Intrinsics.checkNotNull(z0Var);
                size -= (long) (z0Var.limit - z0Var.pos);
            }
            Intrinsics.checkNotNull(z0Var);
            return z0Var.data[(int) ((((long) z0Var.pos) + j10) - size)];
        }
        long j11 = 0;
        while (true) {
            long j12 = ((long) (z0Var.limit - z0Var.pos)) + j11;
            if (j12 > j10) {
                Intrinsics.checkNotNull(z0Var);
                return z0Var.data[(int) ((((long) z0Var.pos) + j10) - j11)];
            }
            z0Var = z0Var.next;
            Intrinsics.checkNotNull(z0Var);
            j11 = j12;
        }
    }

    public int hashCode() {
        z0 z0Var = this.head;
        if (z0Var == null) {
            return 0;
        }
        int i10 = 1;
        do {
            int i11 = z0Var.limit;
            for (int i12 = z0Var.pos; i12 < i11; i12++) {
                i10 = (i10 * 31) + z0Var.data[i12];
            }
            z0Var = z0Var.next;
            Intrinsics.checkNotNull(z0Var);
        } while (z0Var != this.head);
        return i10;
    }

    @NotNull
    public final ByteString hmacSha1(@NotNull ByteString key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return c("HmacSHA1", key);
    }

    @NotNull
    public final ByteString hmacSha256(@NotNull ByteString key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return c("HmacSHA256", key);
    }

    @NotNull
    public final ByteString hmacSha512(@NotNull ByteString key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return c("HmacSHA512", key);
    }

    @Override // fe.f
    public long indexOf(byte b10) {
        return indexOf(b10, 0L, LongCompanionObject.MAX_VALUE);
    }

    @Override // fe.f
    public long indexOfElement(@NotNull ByteString targetBytes) {
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        return indexOfElement(targetBytes, 0L);
    }

    @Override // fe.f
    @NotNull
    public InputStream inputStream() {
        return new b();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @NotNull
    public final ByteString md5() {
        return b("MD5");
    }

    @Override // fe.e
    @NotNull
    public OutputStream outputStream() {
        return new c();
    }

    @Override // fe.f
    @NotNull
    public f peek() {
        return p0.buffer(new v0(this));
    }

    @Override // fe.f
    public boolean rangeEquals(long j10, @NotNull ByteString bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return rangeEquals(j10, bytes, 0, bytes.size());
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(@NotNull ByteBuffer sink) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        z0 z0Var = this.head;
        if (z0Var == null) {
            return -1;
        }
        int iMin = Math.min(sink.remaining(), z0Var.limit - z0Var.pos);
        sink.put(z0Var.data, z0Var.pos, iMin);
        int i10 = z0Var.pos + iMin;
        z0Var.pos = i10;
        this.f24773a -= (long) iMin;
        if (i10 == z0Var.limit) {
            this.head = z0Var.pop();
            a1.recycle(z0Var);
        }
        return iMin;
    }

    @Override // fe.f
    public long readAll(@NotNull b1 sink) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long size = size();
        if (size > 0) {
            sink.write(this, size);
        }
        return size;
    }

    @NotNull
    public final a readAndWriteUnsafe() {
        return readAndWriteUnsafe$default(this, null, 1, null);
    }

    @Override // fe.f
    public byte readByte() throws EOFException {
        if (size() == 0) {
            throw new EOFException();
        }
        z0 z0Var = this.head;
        Intrinsics.checkNotNull(z0Var);
        int i10 = z0Var.pos;
        int i11 = z0Var.limit;
        int i12 = i10 + 1;
        byte b10 = z0Var.data[i10];
        setSize$okio(size() - 1);
        if (i12 != i11) {
            z0Var.pos = i12;
            return b10;
        }
        this.head = z0Var.pop();
        a1.recycle(z0Var);
        return b10;
    }

    @Override // fe.f
    @NotNull
    public byte[] readByteArray() {
        return readByteArray(size());
    }

    @Override // fe.f
    @NotNull
    public ByteString readByteString() {
        return readByteString(size());
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        r1 = new fe.d().writeDecimalLong(r8).writeByte((int) r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0052, code lost:
    
        if (r2 != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0054, code lost:
    
        r1.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0071, code lost:
    
        throw new java.lang.NumberFormatException("Number too large: " + r1.readUtf8());
     */
    @Override // fe.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long readDecimalLong() throws java.io.EOFException {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fe.d.readDecimalLong():long");
    }

    @NotNull
    public final d readFrom(@NotNull InputStream input) throws IOException {
        Intrinsics.checkNotNullParameter(input, "input");
        d(input, LongCompanionObject.MAX_VALUE, true);
        return this;
    }

    @Override // fe.f
    public void readFully(@NotNull d sink, long j10) throws EOFException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (size() >= j10) {
            sink.write(this, j10);
        } else {
            sink.write(this, size());
            throw new EOFException();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a7 A[EDGE_INSN: B:43:0x00a7->B:37:0x00a7 BREAK  A[LOOP:0: B:5:0x000d->B:45:?], SYNTHETIC] */
    @Override // fe.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long readHexadecimalUnsignedLong() throws java.io.EOFException {
        /*
            r14 = this;
            long r0 = r14.size()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lb1
            r0 = 0
            r1 = r0
            r4 = r2
        Ld:
            fe.z0 r6 = r14.head
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            byte[] r7 = r6.data
            int r8 = r6.pos
            int r9 = r6.limit
        L18:
            if (r8 >= r9) goto L93
            r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L27
            r11 = 57
            if (r10 > r11) goto L27
            int r11 = r10 + (-48)
            goto L3c
        L27:
            r11 = 97
            if (r10 < r11) goto L32
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L32
            int r11 = r10 + (-87)
            goto L3c
        L32:
            r11 = 65
            if (r10 < r11) goto L74
            r11 = 70
            if (r10 > r11) goto L74
            int r11 = r10 + (-55)
        L3c:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 != 0) goto L4c
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L18
        L4c:
            fe.d r0 = new fe.d
            r0.<init>()
            fe.d r0 = r0.writeHexadecimalUnsignedLong(r4)
            fe.d r0 = r0.writeByte(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Number too large: "
            r2.append(r3)
            java.lang.String r0 = r0.readUtf8()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L74:
            if (r0 == 0) goto L78
            r1 = 1
            goto L93
        L78:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            r1.append(r2)
            java.lang.String r2 = fe.a.toHexString(r10)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L93:
            if (r8 != r9) goto L9f
            fe.z0 r7 = r6.pop()
            r14.head = r7
            fe.a1.recycle(r6)
            goto La1
        L9f:
            r6.pos = r8
        La1:
            if (r1 != 0) goto La7
            fe.z0 r6 = r14.head
            if (r6 != 0) goto Ld
        La7:
            long r1 = r14.size()
            long r6 = (long) r0
            long r1 = r1 - r6
            r14.setSize$okio(r1)
            return r4
        Lb1:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: fe.d.readHexadecimalUnsignedLong():long");
    }

    @Override // fe.f
    public int readInt() throws EOFException {
        if (size() < 4) {
            throw new EOFException();
        }
        z0 z0Var = this.head;
        Intrinsics.checkNotNull(z0Var);
        int i10 = z0Var.pos;
        int i11 = z0Var.limit;
        if (i11 - i10 < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = z0Var.data;
        int i12 = i10 + 3;
        int i13 = ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 2] & 255) << 8);
        int i14 = i10 + 4;
        int i15 = (bArr[i12] & 255) | i13;
        setSize$okio(size() - 4);
        if (i14 != i11) {
            z0Var.pos = i14;
            return i15;
        }
        this.head = z0Var.pop();
        a1.recycle(z0Var);
        return i15;
    }

    @Override // fe.f
    public int readIntLe() throws EOFException {
        return fe.a.reverseBytes(readInt());
    }

    @Override // fe.f
    public long readLong() throws EOFException {
        if (size() < 8) {
            throw new EOFException();
        }
        z0 z0Var = this.head;
        Intrinsics.checkNotNull(z0Var);
        int i10 = z0Var.pos;
        int i11 = z0Var.limit;
        if (i11 - i10 < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        byte[] bArr = z0Var.data;
        int i12 = i10 + 7;
        long j10 = ((((long) bArr[i10 + 3]) & 255) << 32) | ((((long) bArr[i10]) & 255) << 56) | ((((long) bArr[i10 + 1]) & 255) << 48) | ((((long) bArr[i10 + 2]) & 255) << 40) | ((((long) bArr[i10 + 4]) & 255) << 24) | ((((long) bArr[i10 + 5]) & 255) << 16) | ((((long) bArr[i10 + 6]) & 255) << 8);
        int i13 = i10 + 8;
        long j11 = j10 | (((long) bArr[i12]) & 255);
        setSize$okio(size() - 8);
        if (i13 != i11) {
            z0Var.pos = i13;
            return j11;
        }
        this.head = z0Var.pop();
        a1.recycle(z0Var);
        return j11;
    }

    @Override // fe.f
    public long readLongLe() throws EOFException {
        return fe.a.reverseBytes(readLong());
    }

    @Override // fe.f
    public short readShort() throws EOFException {
        if (size() < 2) {
            throw new EOFException();
        }
        z0 z0Var = this.head;
        Intrinsics.checkNotNull(z0Var);
        int i10 = z0Var.pos;
        int i11 = z0Var.limit;
        if (i11 - i10 < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = z0Var.data;
        int i12 = i10 + 1;
        int i13 = (bArr[i10] & 255) << 8;
        int i14 = i10 + 2;
        int i15 = (bArr[i12] & 255) | i13;
        setSize$okio(size() - 2);
        if (i14 == i11) {
            this.head = z0Var.pop();
            a1.recycle(z0Var);
        } else {
            z0Var.pos = i14;
        }
        return (short) i15;
    }

    @Override // fe.f
    public short readShortLe() throws EOFException {
        return fe.a.reverseBytes(readShort());
    }

    @Override // fe.f
    @NotNull
    public String readString(@NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        return readString(this.f24773a, charset);
    }

    @NotNull
    public final a readUnsafe() {
        return readUnsafe$default(this, null, 1, null);
    }

    @Override // fe.f
    @NotNull
    public String readUtf8() {
        return readString(this.f24773a, Charsets.UTF_8);
    }

    @Override // fe.f
    public int readUtf8CodePoint() throws EOFException {
        int i10;
        int i11;
        int i12;
        if (size() == 0) {
            throw new EOFException();
        }
        byte b10 = getByte(0L);
        if ((b10 & 128) == 0) {
            i10 = b10 & 127;
            i12 = 0;
            i11 = 1;
        } else if ((b10 & c.a.NEGFIXINT_PREFIX) == 192) {
            i10 = b10 & Ascii.US;
            i11 = 2;
            i12 = 128;
        } else if ((b10 & 240) == 224) {
            i10 = b10 & Ascii.SI;
            i11 = 3;
            i12 = 2048;
        } else {
            if ((b10 & 248) != 240) {
                skip(1L);
                return f1.REPLACEMENT_CODE_POINT;
            }
            i10 = b10 & 7;
            i11 = 4;
            i12 = 65536;
        }
        long j10 = i11;
        if (size() < j10) {
            throw new EOFException("size < " + i11 + ": " + size() + " (to read code point prefixed 0x" + fe.a.toHexString(b10) + ')');
        }
        for (int i13 = 1; i13 < i11; i13++) {
            long j11 = i13;
            byte b11 = getByte(j11);
            if ((b11 & c.a.NIL) != 128) {
                skip(j11);
                return f1.REPLACEMENT_CODE_POINT;
            }
            i10 = (i10 << 6) | (b11 & f1.REPLACEMENT_BYTE);
        }
        skip(j10);
        return i10 > 1114111 ? f1.REPLACEMENT_CODE_POINT : ((55296 > i10 || i10 >= 57344) && i10 >= i12) ? i10 : f1.REPLACEMENT_CODE_POINT;
    }

    @Override // fe.f
    public String readUtf8Line() throws EOFException {
        long jIndexOf = indexOf((byte) 10);
        if (jIndexOf != -1) {
            return okio.internal.a.readUtf8Line(this, jIndexOf);
        }
        if (size() != 0) {
            return readUtf8(size());
        }
        return null;
    }

    @Override // fe.f
    @NotNull
    public String readUtf8LineStrict() throws EOFException {
        return readUtf8LineStrict(LongCompanionObject.MAX_VALUE);
    }

    @Override // fe.f
    public boolean request(long j10) {
        return this.f24773a >= j10;
    }

    @Override // fe.f
    public void require(long j10) throws EOFException {
        if (this.f24773a < j10) {
            throw new EOFException();
        }
    }

    @Override // fe.f
    public int select(@NotNull t0 options) throws EOFException {
        Intrinsics.checkNotNullParameter(options, "options");
        int iSelectPrefix$default = okio.internal.a.selectPrefix$default(this, options, false, 2, null);
        if (iSelectPrefix$default == -1) {
            return -1;
        }
        skip(options.getByteStrings$okio()[iSelectPrefix$default].size());
        return iSelectPrefix$default;
    }

    public final void setSize$okio(long j10) {
        this.f24773a = j10;
    }

    @NotNull
    public final ByteString sha1() {
        return b("SHA-1");
    }

    @NotNull
    public final ByteString sha256() {
        return b(org.bouncycastle.pqc.crypto.xmss.n.SHA_256);
    }

    @NotNull
    public final ByteString sha512() {
        return b(org.bouncycastle.pqc.crypto.xmss.n.SHA_512);
    }

    public final long size() {
        return this.f24773a;
    }

    @Override // fe.f
    public void skip(long j10) throws EOFException {
        while (j10 > 0) {
            z0 z0Var = this.head;
            if (z0Var == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j10, z0Var.limit - z0Var.pos);
            long j11 = iMin;
            setSize$okio(size() - j11);
            j10 -= j11;
            int i10 = z0Var.pos + iMin;
            z0Var.pos = i10;
            if (i10 == z0Var.limit) {
                this.head = z0Var.pop();
                a1.recycle(z0Var);
            }
        }
    }

    @NotNull
    public final ByteString snapshot() {
        if (size() <= 2147483647L) {
            return snapshot((int) size());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + size()).toString());
    }

    @Override // fe.f, okio.Source
    @NotNull
    public d1 timeout() {
        return d1.NONE;
    }

    @NotNull
    public String toString() {
        return snapshot().toString();
    }

    @NotNull
    public final z0 writableSegment$okio(int i10) {
        if (i10 < 1 || i10 > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        z0 z0Var = this.head;
        if (z0Var != null) {
            Intrinsics.checkNotNull(z0Var);
            z0 z0Var2 = z0Var.prev;
            Intrinsics.checkNotNull(z0Var2);
            return (z0Var2.limit + i10 > 8192 || !z0Var2.owner) ? z0Var2.push(a1.take()) : z0Var2;
        }
        z0 z0VarTake = a1.take();
        this.head = z0VarTake;
        z0VarTake.prev = z0VarTake;
        z0VarTake.next = z0VarTake;
        return z0VarTake;
    }

    @Override // fe.e
    public long writeAll(@NotNull Source source) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        long j10 = 0;
        while (true) {
            long j11 = source.read(this, 8192L);
            if (j11 == -1) {
                return j10;
            }
            j10 += j11;
        }
    }

    @NotNull
    public final d writeTo(@NotNull OutputStream out) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        return writeTo$default(this, out, 0L, 2, null);
    }

    public static final class b extends InputStream {
        public b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(d.this.size(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream
        public int read() {
            if (d.this.size() > 0) {
                return d.this.readByte() & 255;
            }
            return -1;
        }

        public String toString() {
            return d.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] sink, int i10, int i11) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            return d.this.read(sink, i10, i11);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }

    @NotNull
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public d m4842clone() {
        return copy();
    }

    @NotNull
    public final d copyTo(@NotNull OutputStream out, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        return copyTo$default(this, out, j10, 0L, 4, (Object) null);
    }

    @Override // fe.e
    @NotNull
    public d emit() {
        return this;
    }

    @Override // fe.e
    @NotNull
    public d emitCompleteSegments() {
        return this;
    }

    @Override // fe.f
    public long indexOf(byte b10, long j10) {
        return indexOf(b10, j10, LongCompanionObject.MAX_VALUE);
    }

    @Override // fe.f
    public long indexOfElement(@NotNull ByteString targetBytes, long j10) {
        int i10;
        int i11;
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        long size = 0;
        if (j10 < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j10).toString());
        }
        z0 z0Var = this.head;
        if (z0Var == null) {
            return -1L;
        }
        if (size() - j10 < j10) {
            size = size();
            while (size > j10) {
                z0Var = z0Var.prev;
                Intrinsics.checkNotNull(z0Var);
                size -= (long) (z0Var.limit - z0Var.pos);
            }
            if (targetBytes.size() == 2) {
                byte b10 = targetBytes.getByte(0);
                byte b11 = targetBytes.getByte(1);
                while (size < size()) {
                    byte[] bArr = z0Var.data;
                    i10 = (int) ((((long) z0Var.pos) + j10) - size);
                    int i12 = z0Var.limit;
                    while (i10 < i12) {
                        byte b12 = bArr[i10];
                        if (b12 == b10 || b12 == b11) {
                            i11 = z0Var.pos;
                        } else {
                            i10++;
                        }
                    }
                    size += (long) (z0Var.limit - z0Var.pos);
                    z0Var = z0Var.next;
                    Intrinsics.checkNotNull(z0Var);
                    j10 = size;
                }
            } else {
                byte[] bArrInternalArray$okio = targetBytes.internalArray$okio();
                while (size < size()) {
                    byte[] bArr2 = z0Var.data;
                    i10 = (int) ((((long) z0Var.pos) + j10) - size);
                    int i13 = z0Var.limit;
                    while (i10 < i13) {
                        byte b13 = bArr2[i10];
                        for (byte b14 : bArrInternalArray$okio) {
                            if (b13 == b14) {
                                i11 = z0Var.pos;
                            }
                        }
                        i10++;
                    }
                    size += (long) (z0Var.limit - z0Var.pos);
                    z0Var = z0Var.next;
                    Intrinsics.checkNotNull(z0Var);
                    j10 = size;
                }
            }
            return -1L;
        }
        while (true) {
            long j11 = ((long) (z0Var.limit - z0Var.pos)) + size;
            if (j11 > j10) {
                break;
            }
            z0Var = z0Var.next;
            Intrinsics.checkNotNull(z0Var);
            size = j11;
        }
        if (targetBytes.size() == 2) {
            byte b15 = targetBytes.getByte(0);
            byte b16 = targetBytes.getByte(1);
            while (size < size()) {
                byte[] bArr3 = z0Var.data;
                i10 = (int) ((((long) z0Var.pos) + j10) - size);
                int i14 = z0Var.limit;
                while (i10 < i14) {
                    byte b17 = bArr3[i10];
                    if (b17 == b15 || b17 == b16) {
                        i11 = z0Var.pos;
                    } else {
                        i10++;
                    }
                }
                size += (long) (z0Var.limit - z0Var.pos);
                z0Var = z0Var.next;
                Intrinsics.checkNotNull(z0Var);
                j10 = size;
            }
        } else {
            byte[] bArrInternalArray$okio2 = targetBytes.internalArray$okio();
            while (size < size()) {
                byte[] bArr4 = z0Var.data;
                i10 = (int) ((((long) z0Var.pos) + j10) - size);
                int i15 = z0Var.limit;
                while (i10 < i15) {
                    byte b18 = bArr4[i10];
                    for (byte b19 : bArrInternalArray$okio2) {
                        if (b18 == b19) {
                            i11 = z0Var.pos;
                        }
                    }
                    i10++;
                }
                size += (long) (z0Var.limit - z0Var.pos);
                z0Var = z0Var.next;
                Intrinsics.checkNotNull(z0Var);
                j10 = size;
            }
        }
        return -1L;
        return ((long) (i10 - i11)) + size;
    }

    @Override // fe.f
    public boolean rangeEquals(long j10, @NotNull ByteString bytes, int i10, int i11) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return i11 >= 0 && j10 >= 0 && ((long) i11) + j10 <= size() && i10 >= 0 && i10 + i11 <= bytes.size() && (i11 == 0 || okio.internal.a.commonIndexOf(this, bytes, j10, j10 + 1, i10, i11) != -1);
    }

    @NotNull
    public final a readAndWriteUnsafe(@NotNull a unsafeCursor) {
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        return okio.internal.a.commonReadAndWriteUnsafe(this, unsafeCursor);
    }

    @Override // fe.f
    @NotNull
    public byte[] readByteArray(long j10) throws EOFException {
        if (j10 < 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        }
        if (size() < j10) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j10];
        readFully(bArr);
        return bArr;
    }

    @Override // fe.f
    @NotNull
    public ByteString readByteString(long j10) throws EOFException {
        if (j10 < 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        }
        if (size() < j10) {
            throw new EOFException();
        }
        if (j10 < 4096) {
            return new ByteString(readByteArray(j10));
        }
        ByteString byteStringSnapshot = snapshot((int) j10);
        skip(j10);
        return byteStringSnapshot;
    }

    @NotNull
    public final d readFrom(@NotNull InputStream input, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(input, "input");
        if (j10 >= 0) {
            d(input, j10, false);
            return this;
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
    }

    @Override // fe.f
    @NotNull
    public String readString(long j10, @NotNull Charset charset) throws EOFException {
        Intrinsics.checkNotNullParameter(charset, "charset");
        if (j10 < 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        }
        if (this.f24773a < j10) {
            throw new EOFException();
        }
        if (j10 == 0) {
            return "";
        }
        z0 z0Var = this.head;
        Intrinsics.checkNotNull(z0Var);
        int i10 = z0Var.pos;
        if (((long) i10) + j10 > z0Var.limit) {
            return new String(readByteArray(j10), charset);
        }
        int i11 = (int) j10;
        String str = new String(z0Var.data, i10, i11, charset);
        int i12 = z0Var.pos + i11;
        z0Var.pos = i12;
        this.f24773a -= j10;
        if (i12 == z0Var.limit) {
            this.head = z0Var.pop();
            a1.recycle(z0Var);
        }
        return str;
    }

    @NotNull
    public final a readUnsafe(@NotNull a unsafeCursor) {
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        return okio.internal.a.commonReadUnsafe(this, unsafeCursor);
    }

    @Override // fe.f
    @NotNull
    public String readUtf8(long j10) throws EOFException {
        return readString(j10, Charsets.UTF_8);
    }

    @Override // fe.f
    @NotNull
    public String readUtf8LineStrict(long j10) throws EOFException {
        if (j10 < 0) {
            throw new IllegalArgumentException(("limit < 0: " + j10).toString());
        }
        long j11 = LongCompanionObject.MAX_VALUE;
        if (j10 != LongCompanionObject.MAX_VALUE) {
            j11 = j10 + 1;
        }
        long j12 = j11;
        long jIndexOf = indexOf((byte) 10, 0L, j12);
        if (jIndexOf != -1) {
            return okio.internal.a.readUtf8Line(this, jIndexOf);
        }
        if (j12 < size() && getByte(j12 - 1) == 13 && getByte(j12) == 10) {
            return okio.internal.a.readUtf8Line(this, j12);
        }
        d dVar = new d();
        copyTo(dVar, 0L, Math.min(32, size()));
        throw new EOFException("\\n not found: limit=" + Math.min(size(), j10) + " content=" + dVar.readByteString().hex() + (char) 8230);
    }

    @Override // fe.e
    @NotNull
    public d writeByte(int i10) {
        z0 z0VarWritableSegment$okio = writableSegment$okio(1);
        byte[] bArr = z0VarWritableSegment$okio.data;
        int i11 = z0VarWritableSegment$okio.limit;
        z0VarWritableSegment$okio.limit = i11 + 1;
        bArr[i11] = (byte) i10;
        setSize$okio(size() + 1);
        return this;
    }

    @Override // fe.e
    @NotNull
    public d writeDecimalLong(long j10) {
        boolean z10;
        if (j10 == 0) {
            return writeByte(48);
        }
        if (j10 < 0) {
            j10 = -j10;
            if (j10 < 0) {
                return writeUtf8("-9223372036854775808");
            }
            z10 = true;
        } else {
            z10 = false;
        }
        int iA = okio.internal.a.a(j10);
        if (z10) {
            iA++;
        }
        z0 z0VarWritableSegment$okio = writableSegment$okio(iA);
        byte[] bArr = z0VarWritableSegment$okio.data;
        int i10 = z0VarWritableSegment$okio.limit + iA;
        while (j10 != 0) {
            long j11 = 10;
            i10--;
            bArr[i10] = okio.internal.a.getHEX_DIGIT_BYTES()[(int) (j10 % j11)];
            j10 /= j11;
        }
        if (z10) {
            bArr[i10 - 1] = 45;
        }
        z0VarWritableSegment$okio.limit += iA;
        setSize$okio(size() + ((long) iA));
        return this;
    }

    @Override // fe.e
    @NotNull
    public d writeHexadecimalUnsignedLong(long j10) {
        if (j10 == 0) {
            return writeByte(48);
        }
        long j11 = (j10 >>> 1) | j10;
        long j12 = j11 | (j11 >>> 2);
        long j13 = j12 | (j12 >>> 4);
        long j14 = j13 | (j13 >>> 8);
        long j15 = j14 | (j14 >>> 16);
        long j16 = j15 | (j15 >>> 32);
        long j17 = j16 - ((j16 >>> 1) & 6148914691236517205L);
        long j18 = ((j17 >>> 2) & 3689348814741910323L) + (j17 & 3689348814741910323L);
        long j19 = ((j18 >>> 4) + j18) & 1085102592571150095L;
        long j20 = j19 + (j19 >>> 8);
        long j21 = j20 + (j20 >>> 16);
        int i10 = (int) ((((j21 & 63) + ((j21 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        z0 z0VarWritableSegment$okio = writableSegment$okio(i10);
        byte[] bArr = z0VarWritableSegment$okio.data;
        int i11 = z0VarWritableSegment$okio.limit;
        for (int i12 = (i11 + i10) - 1; i12 >= i11; i12--) {
            bArr[i12] = okio.internal.a.getHEX_DIGIT_BYTES()[(int) (15 & j10)];
            j10 >>>= 4;
        }
        z0VarWritableSegment$okio.limit += i10;
        setSize$okio(size() + ((long) i10));
        return this;
    }

    @Override // fe.e
    @NotNull
    public d writeInt(int i10) {
        z0 z0VarWritableSegment$okio = writableSegment$okio(4);
        byte[] bArr = z0VarWritableSegment$okio.data;
        int i11 = z0VarWritableSegment$okio.limit;
        bArr[i11] = (byte) ((i10 >>> 24) & 255);
        bArr[i11 + 1] = (byte) ((i10 >>> 16) & 255);
        bArr[i11 + 2] = (byte) ((i10 >>> 8) & 255);
        bArr[i11 + 3] = (byte) (i10 & 255);
        z0VarWritableSegment$okio.limit = i11 + 4;
        setSize$okio(size() + 4);
        return this;
    }

    @Override // fe.e
    @NotNull
    public d writeIntLe(int i10) {
        return writeInt(fe.a.reverseBytes(i10));
    }

    @Override // fe.e
    @NotNull
    public d writeLong(long j10) {
        z0 z0VarWritableSegment$okio = writableSegment$okio(8);
        byte[] bArr = z0VarWritableSegment$okio.data;
        int i10 = z0VarWritableSegment$okio.limit;
        bArr[i10] = (byte) ((j10 >>> 56) & 255);
        bArr[i10 + 1] = (byte) ((j10 >>> 48) & 255);
        bArr[i10 + 2] = (byte) ((j10 >>> 40) & 255);
        bArr[i10 + 3] = (byte) ((j10 >>> 32) & 255);
        bArr[i10 + 4] = (byte) ((j10 >>> 24) & 255);
        bArr[i10 + 5] = (byte) ((j10 >>> 16) & 255);
        bArr[i10 + 6] = (byte) ((j10 >>> 8) & 255);
        bArr[i10 + 7] = (byte) (j10 & 255);
        z0VarWritableSegment$okio.limit = i10 + 8;
        setSize$okio(size() + 8);
        return this;
    }

    @Override // fe.e
    @NotNull
    public d writeLongLe(long j10) {
        return writeLong(fe.a.reverseBytes(j10));
    }

    @Override // fe.e
    @NotNull
    public d writeShort(int i10) {
        z0 z0VarWritableSegment$okio = writableSegment$okio(2);
        byte[] bArr = z0VarWritableSegment$okio.data;
        int i11 = z0VarWritableSegment$okio.limit;
        bArr[i11] = (byte) ((i10 >>> 8) & 255);
        bArr[i11 + 1] = (byte) (i10 & 255);
        z0VarWritableSegment$okio.limit = i11 + 2;
        setSize$okio(size() + 2);
        return this;
    }

    @Override // fe.e
    @NotNull
    public d writeShortLe(int i10) {
        return writeShort((int) fe.a.reverseBytes((short) i10));
    }

    @NotNull
    public final d writeTo(@NotNull OutputStream out, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        fe.a.checkOffsetAndCount(this.f24773a, 0L, j10);
        z0 z0Var = this.head;
        long j11 = j10;
        while (j11 > 0) {
            Intrinsics.checkNotNull(z0Var);
            int iMin = (int) Math.min(j11, z0Var.limit - z0Var.pos);
            out.write(z0Var.data, z0Var.pos, iMin);
            int i10 = z0Var.pos + iMin;
            z0Var.pos = i10;
            long j12 = iMin;
            this.f24773a -= j12;
            j11 -= j12;
            if (i10 == z0Var.limit) {
                z0 z0VarPop = z0Var.pop();
                this.head = z0VarPop;
                a1.recycle(z0Var);
                z0Var = z0VarPop;
            }
        }
        return this;
    }

    @Override // fe.e
    @NotNull
    public d writeUtf8CodePoint(int i10) {
        if (i10 < 128) {
            writeByte(i10);
            return this;
        }
        if (i10 < 2048) {
            z0 z0VarWritableSegment$okio = writableSegment$okio(2);
            byte[] bArr = z0VarWritableSegment$okio.data;
            int i11 = z0VarWritableSegment$okio.limit;
            bArr[i11] = (byte) ((i10 >> 6) | 192);
            bArr[i11 + 1] = (byte) ((i10 & 63) | 128);
            z0VarWritableSegment$okio.limit = i11 + 2;
            setSize$okio(size() + 2);
            return this;
        }
        if (55296 <= i10 && i10 < 57344) {
            writeByte(63);
            return this;
        }
        if (i10 < 65536) {
            z0 z0VarWritableSegment$okio2 = writableSegment$okio(3);
            byte[] bArr2 = z0VarWritableSegment$okio2.data;
            int i12 = z0VarWritableSegment$okio2.limit;
            bArr2[i12] = (byte) ((i10 >> 12) | 224);
            bArr2[i12 + 1] = (byte) (((i10 >> 6) & 63) | 128);
            bArr2[i12 + 2] = (byte) ((i10 & 63) | 128);
            z0VarWritableSegment$okio2.limit = i12 + 3;
            setSize$okio(size() + 3);
            return this;
        }
        if (i10 > 1114111) {
            throw new IllegalArgumentException("Unexpected code point: 0x" + fe.a.toHexString(i10));
        }
        z0 z0VarWritableSegment$okio3 = writableSegment$okio(4);
        byte[] bArr3 = z0VarWritableSegment$okio3.data;
        int i13 = z0VarWritableSegment$okio3.limit;
        bArr3[i13] = (byte) ((i10 >> 18) | 240);
        bArr3[i13 + 1] = (byte) (((i10 >> 12) & 63) | 128);
        bArr3[i13 + 2] = (byte) (((i10 >> 6) & 63) | 128);
        bArr3[i13 + 3] = (byte) ((i10 & 63) | 128);
        z0VarWritableSegment$okio3.limit = i13 + 4;
        setSize$okio(size() + 4);
        return this;
    }

    public static /* synthetic */ d copyTo$default(d dVar, d dVar2, long j10, long j11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        return dVar.copyTo(dVar2, j10, j11);
    }

    @NotNull
    public final d copyTo(@NotNull OutputStream out, long j10, long j11) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        long j12 = j10;
        fe.a.checkOffsetAndCount(this.f24773a, j12, j11);
        if (j11 != 0) {
            z0 z0Var = this.head;
            while (true) {
                Intrinsics.checkNotNull(z0Var);
                int i10 = z0Var.limit;
                int i11 = z0Var.pos;
                if (j12 < i10 - i11) {
                    break;
                }
                j12 -= (long) (i10 - i11);
                z0Var = z0Var.next;
            }
            z0 z0Var2 = z0Var;
            long j13 = j11;
            while (j13 > 0) {
                Intrinsics.checkNotNull(z0Var2);
                int i12 = (int) (((long) z0Var2.pos) + j12);
                int iMin = (int) Math.min(z0Var2.limit - i12, j13);
                out.write(z0Var2.data, i12, iMin);
                j13 -= (long) iMin;
                z0Var2 = z0Var2.next;
                j12 = 0;
            }
        }
        return this;
    }

    @Override // fe.f
    public long indexOf(@NotNull ByteString bytes) throws IOException {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return indexOf(bytes, 0L);
    }

    @Override // fe.e
    @NotNull
    public d writeString(@NotNull String string, @NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(charset, "charset");
        return writeString(string, 0, string.length(), charset);
    }

    @Override // fe.e
    @NotNull
    public d writeUtf8(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        return writeUtf8(string, 0, string.length());
    }

    public static /* synthetic */ d copyTo$default(d dVar, d dVar2, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        return dVar.copyTo(dVar2, j10);
    }

    @Override // fe.f
    public long indexOf(@NotNull ByteString bytes, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return indexOf(bytes, j10, LongCompanionObject.MAX_VALUE);
    }

    @Override // fe.f
    public <T> T select(@NotNull e1 options) throws IOException {
        Intrinsics.checkNotNullParameter(options, "options");
        int iSelect = select(options.getOptions$okio());
        if (iSelect == -1) {
            return null;
        }
        return (T) options.get(iSelect);
    }

    @NotNull
    public final ByteString snapshot(int i10) {
        if (i10 == 0) {
            return ByteString.EMPTY;
        }
        fe.a.checkOffsetAndCount(size(), 0L, i10);
        z0 z0Var = this.head;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i12 < i10) {
            Intrinsics.checkNotNull(z0Var);
            int i14 = z0Var.limit;
            int i15 = z0Var.pos;
            if (i14 != i15) {
                i12 += i14 - i15;
                i13++;
                z0Var = z0Var.next;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        byte[][] bArr = new byte[i13][];
        int[] iArr = new int[i13 * 2];
        z0 z0Var2 = this.head;
        int i16 = 0;
        while (i11 < i10) {
            Intrinsics.checkNotNull(z0Var2);
            bArr[i16] = z0Var2.data;
            i11 += z0Var2.limit - z0Var2.pos;
            iArr[i16] = Math.min(i11, i10);
            iArr[i16 + i13] = z0Var2.pos;
            z0Var2.shared = true;
            i16++;
            z0Var2 = z0Var2.next;
        }
        return new SegmentedByteString(bArr, iArr);
    }

    @Override // fe.e
    @NotNull
    public d writeUtf8(@NotNull String string, int i10, int i11) {
        char cCharAt;
        Intrinsics.checkNotNullParameter(string, "string");
        if (i10 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i10).toString());
        }
        if (i11 >= i10) {
            if (i11 > string.length()) {
                throw new IllegalArgumentException(("endIndex > string.length: " + i11 + " > " + string.length()).toString());
            }
            while (i10 < i11) {
                char cCharAt2 = string.charAt(i10);
                if (cCharAt2 < 128) {
                    z0 z0VarWritableSegment$okio = writableSegment$okio(1);
                    byte[] bArr = z0VarWritableSegment$okio.data;
                    int i12 = z0VarWritableSegment$okio.limit - i10;
                    int iMin = Math.min(i11, 8192 - i12);
                    int i13 = i10 + 1;
                    bArr[i10 + i12] = (byte) cCharAt2;
                    while (true) {
                        i10 = i13;
                        if (i10 >= iMin || (cCharAt = string.charAt(i10)) >= 128) {
                            break;
                        }
                        i13 = i10 + 1;
                        bArr[i10 + i12] = (byte) cCharAt;
                    }
                    int i14 = z0VarWritableSegment$okio.limit;
                    int i15 = (i12 + i10) - i14;
                    z0VarWritableSegment$okio.limit = i14 + i15;
                    setSize$okio(size() + ((long) i15));
                } else {
                    if (cCharAt2 < 2048) {
                        z0 z0VarWritableSegment$okio2 = writableSegment$okio(2);
                        byte[] bArr2 = z0VarWritableSegment$okio2.data;
                        int i16 = z0VarWritableSegment$okio2.limit;
                        bArr2[i16] = (byte) ((cCharAt2 >> 6) | 192);
                        bArr2[i16 + 1] = (byte) ((cCharAt2 & '?') | 128);
                        z0VarWritableSegment$okio2.limit = i16 + 2;
                        setSize$okio(size() + 2);
                    } else if (cCharAt2 >= 55296 && cCharAt2 <= 57343) {
                        int i17 = i10 + 1;
                        char cCharAt3 = i17 < i11 ? string.charAt(i17) : (char) 0;
                        if (cCharAt2 <= 56319 && 56320 <= cCharAt3 && cCharAt3 < 57344) {
                            int i18 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                            z0 z0VarWritableSegment$okio3 = writableSegment$okio(4);
                            byte[] bArr3 = z0VarWritableSegment$okio3.data;
                            int i19 = z0VarWritableSegment$okio3.limit;
                            bArr3[i19] = (byte) ((i18 >> 18) | 240);
                            bArr3[i19 + 1] = (byte) (((i18 >> 12) & 63) | 128);
                            bArr3[i19 + 2] = (byte) (((i18 >> 6) & 63) | 128);
                            bArr3[i19 + 3] = (byte) ((i18 & 63) | 128);
                            z0VarWritableSegment$okio3.limit = i19 + 4;
                            setSize$okio(size() + 4);
                            i10 += 2;
                        } else {
                            writeByte(63);
                            i10 = i17;
                        }
                    } else {
                        z0 z0VarWritableSegment$okio4 = writableSegment$okio(3);
                        byte[] bArr4 = z0VarWritableSegment$okio4.data;
                        int i20 = z0VarWritableSegment$okio4.limit;
                        bArr4[i20] = (byte) ((cCharAt2 >> '\f') | 224);
                        bArr4[i20 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                        bArr4[i20 + 2] = (byte) ((cCharAt2 & '?') | 128);
                        z0VarWritableSegment$okio4.limit = i20 + 3;
                        setSize$okio(size() + 3);
                    }
                    i10++;
                }
            }
            return this;
        }
        throw new IllegalArgumentException(("endIndex < beginIndex: " + i11 + " < " + i10).toString());
    }

    @Override // fe.f
    public long indexOf(@NotNull ByteString bytes, long j10, long j11) throws IOException {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return okio.internal.a.commonIndexOf$default(this, bytes, j10, j11, 0, 0, 24, null);
    }

    @Override // fe.f
    public void readFully(@NotNull byte[] sink) throws EOFException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        int i10 = 0;
        while (i10 < sink.length) {
            int i11 = read(sink, i10, sink.length - i10);
            if (i11 == -1) {
                throw new EOFException();
            }
            i10 += i11;
        }
    }

    @Override // fe.e
    @NotNull
    public d writeString(@NotNull String string, int i10, int i11, @NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(charset, "charset");
        if (i10 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i10).toString());
        }
        if (i11 >= i10) {
            if (i11 <= string.length()) {
                if (Intrinsics.areEqual(charset, Charsets.UTF_8)) {
                    return writeUtf8(string, i10, i11);
                }
                String strSubstring = string.substring(i10, i11);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                byte[] bytes = strSubstring.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                return write(bytes, 0, bytes.length);
            }
            throw new IllegalArgumentException(("endIndex > string.length: " + i11 + " > " + string.length()).toString());
        }
        throw new IllegalArgumentException(("endIndex < beginIndex: " + i11 + " < " + i10).toString());
    }

    @Override // fe.f
    public long indexOf(byte b10, long j10, long j11) {
        z0 z0Var;
        int i10;
        long size = 0;
        if (0 > j10 || j10 > j11) {
            throw new IllegalArgumentException(("size=" + size() + " fromIndex=" + j10 + " toIndex=" + j11).toString());
        }
        if (j11 > size()) {
            j11 = size();
        }
        if (j10 == j11 || (z0Var = this.head) == null) {
            return -1L;
        }
        if (size() - j10 < j10) {
            size = size();
            while (size > j10) {
                z0Var = z0Var.prev;
                Intrinsics.checkNotNull(z0Var);
                size -= (long) (z0Var.limit - z0Var.pos);
            }
            while (size < j11) {
                byte[] bArr = z0Var.data;
                int iMin = (int) Math.min(z0Var.limit, (((long) z0Var.pos) + j11) - size);
                i10 = (int) ((((long) z0Var.pos) + j10) - size);
                while (i10 < iMin) {
                    if (bArr[i10] != b10) {
                        i10++;
                    }
                }
                size += (long) (z0Var.limit - z0Var.pos);
                z0Var = z0Var.next;
                Intrinsics.checkNotNull(z0Var);
                j10 = size;
            }
            return -1L;
        }
        while (true) {
            long j12 = ((long) (z0Var.limit - z0Var.pos)) + size;
            if (j12 > j10) {
                break;
            }
            z0Var = z0Var.next;
            Intrinsics.checkNotNull(z0Var);
            size = j12;
        }
        while (size < j11) {
            byte[] bArr2 = z0Var.data;
            int iMin2 = (int) Math.min(z0Var.limit, (((long) z0Var.pos) + j11) - size);
            i10 = (int) ((((long) z0Var.pos) + j10) - size);
            while (i10 < iMin2) {
                if (bArr2[i10] != b10) {
                    i10++;
                }
            }
            size += (long) (z0Var.limit - z0Var.pos);
            z0Var = z0Var.next;
            Intrinsics.checkNotNull(z0Var);
            j10 = size;
        }
        return -1L;
        return ((long) (i10 - z0Var.pos)) + size;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(@NotNull ByteBuffer source) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        int iRemaining = source.remaining();
        int i10 = iRemaining;
        while (i10 > 0) {
            z0 z0VarWritableSegment$okio = writableSegment$okio(1);
            int iMin = Math.min(i10, 8192 - z0VarWritableSegment$okio.limit);
            source.get(z0VarWritableSegment$okio.data, z0VarWritableSegment$okio.limit, iMin);
            i10 -= iMin;
            z0VarWritableSegment$okio.limit += iMin;
        }
        this.f24773a += (long) iRemaining;
        return iRemaining;
    }

    @Override // fe.f
    public int read(@NotNull byte[] sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        return read(sink, 0, sink.length);
    }

    @Override // fe.f
    public int read(@NotNull byte[] sink, int i10, int i11) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        fe.a.checkOffsetAndCount(sink.length, i10, i11);
        z0 z0Var = this.head;
        if (z0Var == null) {
            return -1;
        }
        int iMin = Math.min(i11, z0Var.limit - z0Var.pos);
        byte[] bArr = z0Var.data;
        int i12 = z0Var.pos;
        kotlin.collections.p.copyInto(bArr, sink, i10, i12, i12 + iMin);
        z0Var.pos += iMin;
        setSize$okio(size() - ((long) iMin));
        if (z0Var.pos == z0Var.limit) {
            this.head = z0Var.pop();
            a1.recycle(z0Var);
        }
        return iMin;
    }

    @NotNull
    public final d copyTo(@NotNull d out, long j10) {
        Intrinsics.checkNotNullParameter(out, "out");
        return copyTo(out, j10, this.f24773a - j10);
    }

    @Override // fe.e
    @NotNull
    public d write(@NotNull ByteString byteString) {
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        byteString.write$okio(this, 0, byteString.size());
        return this;
    }

    @NotNull
    public final d copyTo(@NotNull d out, long j10, long j11) {
        Intrinsics.checkNotNullParameter(out, "out");
        long j12 = j10;
        fe.a.checkOffsetAndCount(size(), j12, j11);
        if (j11 != 0) {
            out.setSize$okio(out.size() + j11);
            z0 z0Var = this.head;
            while (true) {
                Intrinsics.checkNotNull(z0Var);
                int i10 = z0Var.limit;
                int i11 = z0Var.pos;
                if (j12 < i10 - i11) {
                    break;
                }
                j12 -= (long) (i10 - i11);
                z0Var = z0Var.next;
            }
            z0 z0Var2 = z0Var;
            long j13 = j11;
            while (j13 > 0) {
                Intrinsics.checkNotNull(z0Var2);
                z0 z0VarSharedCopy = z0Var2.sharedCopy();
                int i12 = z0VarSharedCopy.pos + ((int) j12);
                z0VarSharedCopy.pos = i12;
                z0VarSharedCopy.limit = Math.min(i12 + ((int) j13), z0VarSharedCopy.limit);
                z0 z0Var3 = out.head;
                if (z0Var3 == null) {
                    z0VarSharedCopy.prev = z0VarSharedCopy;
                    z0VarSharedCopy.next = z0VarSharedCopy;
                    out.head = z0VarSharedCopy;
                } else {
                    Intrinsics.checkNotNull(z0Var3);
                    z0 z0Var4 = z0Var3.prev;
                    Intrinsics.checkNotNull(z0Var4);
                    z0Var4.push(z0VarSharedCopy);
                }
                j13 -= (long) (z0VarSharedCopy.limit - z0VarSharedCopy.pos);
                z0Var2 = z0Var2.next;
                j12 = 0;
            }
        }
        return this;
    }

    @Override // fe.e
    @NotNull
    public d write(@NotNull ByteString byteString, int i10, int i11) {
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        byteString.write$okio(this, i10, i11);
        return this;
    }

    @Override // fe.e
    @NotNull
    public d write(@NotNull byte[] source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return write(source, 0, source.length);
    }

    @Override // fe.e
    @NotNull
    public d write(@NotNull byte[] source, int i10, int i11) {
        Intrinsics.checkNotNullParameter(source, "source");
        long j10 = i11;
        fe.a.checkOffsetAndCount(source.length, i10, j10);
        int i12 = i11 + i10;
        while (i10 < i12) {
            z0 z0VarWritableSegment$okio = writableSegment$okio(1);
            int iMin = Math.min(i12 - i10, 8192 - z0VarWritableSegment$okio.limit);
            int i13 = i10 + iMin;
            kotlin.collections.p.copyInto(source, z0VarWritableSegment$okio.data, z0VarWritableSegment$okio.limit, i10, i13);
            z0VarWritableSegment$okio.limit += iMin;
            i10 = i13;
        }
        setSize$okio(size() + j10);
        return this;
    }

    @Override // fe.f, okio.Source
    public long read(@NotNull d sink, long j10) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (size() == 0) {
            return -1L;
        }
        if (j10 > size()) {
            j10 = size();
        }
        sink.write(this, j10);
        return j10;
    }

    @Override // fe.f, fe.e
    @NotNull
    public d buffer() {
        return this;
    }

    @Override // fe.f, okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // fe.e, fe.b1, java.io.Flushable
    public void flush() {
    }

    @Override // fe.f, fe.e
    @NotNull
    public d getBuffer() {
        return this;
    }

    @Override // fe.e
    @NotNull
    public d write(@NotNull Source source, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        while (j10 > 0) {
            long j11 = source.read(this, j10);
            if (j11 == -1) {
                throw new EOFException();
            }
            j10 -= j11;
        }
        return this;
    }

    @Override // fe.e, fe.b1
    public void write(@NotNull d source, long j10) {
        z0 z0Var;
        Intrinsics.checkNotNullParameter(source, "source");
        if (source != this) {
            fe.a.checkOffsetAndCount(source.size(), 0L, j10);
            while (j10 > 0) {
                z0 z0Var2 = source.head;
                Intrinsics.checkNotNull(z0Var2);
                int i10 = z0Var2.limit;
                Intrinsics.checkNotNull(source.head);
                if (j10 < i10 - r1.pos) {
                    z0 z0Var3 = this.head;
                    if (z0Var3 != null) {
                        Intrinsics.checkNotNull(z0Var3);
                        z0Var = z0Var3.prev;
                    } else {
                        z0Var = null;
                    }
                    if (z0Var != null && z0Var.owner) {
                        if ((((long) z0Var.limit) + j10) - ((long) (z0Var.shared ? 0 : z0Var.pos)) <= 8192) {
                            z0 z0Var4 = source.head;
                            Intrinsics.checkNotNull(z0Var4);
                            z0Var4.writeTo(z0Var, (int) j10);
                            source.setSize$okio(source.size() - j10);
                            setSize$okio(size() + j10);
                            return;
                        }
                    }
                    z0 z0Var5 = source.head;
                    Intrinsics.checkNotNull(z0Var5);
                    source.head = z0Var5.split((int) j10);
                }
                z0 z0Var6 = source.head;
                Intrinsics.checkNotNull(z0Var6);
                long j11 = z0Var6.limit - z0Var6.pos;
                source.head = z0Var6.pop();
                z0 z0Var7 = this.head;
                if (z0Var7 == null) {
                    this.head = z0Var6;
                    z0Var6.prev = z0Var6;
                    z0Var6.next = z0Var6;
                } else {
                    Intrinsics.checkNotNull(z0Var7);
                    z0 z0Var8 = z0Var7.prev;
                    Intrinsics.checkNotNull(z0Var8);
                    z0Var8.push(z0Var6).compact();
                }
                source.setSize$okio(source.size() - j11);
                setSize$okio(size() + j11);
                j10 -= j11;
            }
            return;
        }
        throw new IllegalArgumentException("source == this");
    }
}
