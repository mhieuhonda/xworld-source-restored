package androidx.emoji2.text.flatbuffer;

import java.io.IOException;
import java.io.InputStream;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ByteBuffer f13765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f13768d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13769e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13770f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f13771g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f13772h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f13773i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f13774j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f13775k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f13776l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public b f13777m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Utf8 f13778n;

    public static class a extends InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ByteBuffer f13779a;

        public a(ByteBuffer byteBuffer) {
            this.f13779a = byteBuffer;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            try {
                return this.f13779a.get() & 255;
            } catch (BufferUnderflowException unused) {
                return -1;
            }
        }
    }

    public static abstract class b {
        public abstract ByteBuffer newByteBuffer(int i10);

        public void releaseByteBuffer(ByteBuffer byteBuffer) {
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.flatbuffer.c$c, reason: collision with other inner class name */
    public static final class C0205c extends b {
        public static final C0205c INSTANCE = new C0205c();

        @Override // androidx.emoji2.text.flatbuffer.c.b
        public ByteBuffer newByteBuffer(int i10) {
            return ByteBuffer.allocate(i10).order(ByteOrder.LITTLE_ENDIAN);
        }
    }

    public c(int i10, b bVar) {
        this(i10, bVar, null, Utf8.getDefault());
    }

    public static ByteBuffer a(ByteBuffer byteBuffer, b bVar) {
        int iCapacity = byteBuffer.capacity();
        if (((-1073741824) & iCapacity) != 0) {
            throw new AssertionError("FlatBuffers: cannot grow buffer beyond 2 gigabytes.");
        }
        int i10 = iCapacity == 0 ? 1 : iCapacity << 1;
        byteBuffer.position(0);
        ByteBuffer byteBufferNewByteBuffer = bVar.newByteBuffer(i10);
        byteBufferNewByteBuffer.position(byteBufferNewByteBuffer.clear().capacity() - iCapacity);
        byteBufferNewByteBuffer.put(byteBuffer);
        return byteBufferNewByteBuffer;
    }

    public static boolean isFieldPresent(g gVar, int i10) {
        return gVar.__offset(i10) != 0;
    }

    public void Nested(int i10) {
        if (i10 != offset()) {
            throw new AssertionError("FlatBuffers: struct must be serialized inline.");
        }
    }

    public void addBoolean(boolean z10) {
        prep(1, 0);
        putBoolean(z10);
    }

    public void addByte(byte b10) {
        prep(1, 0);
        putByte(b10);
    }

    public void addDouble(double d10) {
        prep(8, 0);
        putDouble(d10);
    }

    public void addFloat(float f10) {
        prep(4, 0);
        putFloat(f10);
    }

    public void addInt(int i10) {
        prep(4, 0);
        putInt(i10);
    }

    public void addLong(long j10) {
        prep(8, 0);
        putLong(j10);
    }

    public void addOffset(int i10) {
        prep(4, 0);
        putInt((offset() - i10) + 4);
    }

    public void addShort(short s10) {
        prep(2, 0);
        putShort(s10);
    }

    public void addStruct(int i10, int i11, int i12) {
        if (i11 != i12) {
            Nested(i11);
            slot(i10);
        }
    }

    public void clear() {
        this.f13766b = this.f13765a.capacity();
        this.f13765a.clear();
        this.f13767c = 1;
        while (true) {
            int i10 = this.f13769e;
            if (i10 <= 0) {
                this.f13769e = 0;
                this.f13770f = false;
                this.f13771g = false;
                this.f13772h = 0;
                this.f13774j = 0;
                this.f13775k = 0;
                return;
            }
            int[] iArr = this.f13768d;
            int i11 = i10 - 1;
            this.f13769e = i11;
            iArr[i11] = 0;
        }
    }

    public int createByteVector(byte[] bArr) {
        int length = bArr.length;
        startVector(1, length, 1);
        ByteBuffer byteBuffer = this.f13765a;
        int i10 = this.f13766b - length;
        this.f13766b = i10;
        byteBuffer.position(i10);
        this.f13765a.put(bArr);
        return endVector();
    }

    public <T extends g> int createSortedVectorOfTables(T t10, int[] iArr) {
        t10.sortTables(iArr, this.f13765a);
        return createVectorOfTables(iArr);
    }

    public int createString(CharSequence charSequence) {
        int iEncodedLength = this.f13778n.encodedLength(charSequence);
        addByte((byte) 0);
        startVector(1, iEncodedLength, 1);
        ByteBuffer byteBuffer = this.f13765a;
        int i10 = this.f13766b - iEncodedLength;
        this.f13766b = i10;
        byteBuffer.position(i10);
        this.f13778n.encodeUtf8(charSequence, this.f13765a);
        return endVector();
    }

    public ByteBuffer createUnintializedVector(int i10, int i11, int i12) {
        int i13 = i10 * i11;
        startVector(i10, i11, i12);
        ByteBuffer byteBuffer = this.f13765a;
        int i14 = this.f13766b - i13;
        this.f13766b = i14;
        byteBuffer.position(i14);
        ByteBuffer byteBufferOrder = this.f13765a.slice().order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.limit(i13);
        return byteBufferOrder;
    }

    public int createVectorOfTables(int[] iArr) {
        notNested();
        startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            addOffset(iArr[length]);
        }
        return endVector();
    }

    public ByteBuffer dataBuffer() {
        finished();
        return this.f13765a;
    }

    public int endTable() {
        int i10;
        if (this.f13768d == null || !this.f13770f) {
            throw new AssertionError("FlatBuffers: endTable called without startTable");
        }
        addInt(0);
        int iOffset = offset();
        int i11 = this.f13769e - 1;
        while (i11 >= 0 && this.f13768d[i11] == 0) {
            i11--;
        }
        for (int i12 = i11; i12 >= 0; i12--) {
            int i13 = this.f13768d[i12];
            addShort((short) (i13 != 0 ? iOffset - i13 : 0));
        }
        addShort((short) (iOffset - this.f13772h));
        addShort((short) ((i11 + 3) * 2));
        int i14 = 0;
        loop2: while (true) {
            if (i14 >= this.f13774j) {
                i10 = 0;
                break;
            }
            int iCapacity = this.f13765a.capacity() - this.f13773i[i14];
            int i15 = this.f13766b;
            short s10 = this.f13765a.getShort(iCapacity);
            if (s10 == this.f13765a.getShort(i15)) {
                for (int i16 = 2; i16 < s10; i16 += 2) {
                    if (this.f13765a.getShort(iCapacity + i16) != this.f13765a.getShort(i15 + i16)) {
                        break;
                    }
                }
                i10 = this.f13773i[i14];
                break loop2;
            }
            i14++;
        }
        if (i10 != 0) {
            int iCapacity2 = this.f13765a.capacity() - iOffset;
            this.f13766b = iCapacity2;
            this.f13765a.putInt(iCapacity2, i10 - iOffset);
        } else {
            int i17 = this.f13774j;
            int[] iArr = this.f13773i;
            if (i17 == iArr.length) {
                this.f13773i = Arrays.copyOf(iArr, i17 * 2);
            }
            int[] iArr2 = this.f13773i;
            int i18 = this.f13774j;
            this.f13774j = i18 + 1;
            iArr2[i18] = offset();
            ByteBuffer byteBuffer = this.f13765a;
            byteBuffer.putInt(byteBuffer.capacity() - iOffset, offset() - iOffset);
        }
        this.f13770f = false;
        return iOffset;
    }

    public int endVector() {
        if (!this.f13770f) {
            throw new AssertionError("FlatBuffers: endVector called without startVector");
        }
        this.f13770f = false;
        putInt(this.f13775k);
        return offset();
    }

    public void finish(int i10, boolean z10) {
        prep(this.f13767c, (z10 ? 4 : 0) + 4);
        addOffset(i10);
        if (z10) {
            addInt(this.f13765a.capacity() - this.f13766b);
        }
        this.f13765a.position(this.f13766b);
        this.f13771g = true;
    }

    public void finishSizePrefixed(int i10) {
        finish(i10, true);
    }

    public void finished() {
        if (!this.f13771g) {
            throw new AssertionError("FlatBuffers: you can only access the serialized buffer after it has been finished by FlatBufferBuilder.finish().");
        }
    }

    public c forceDefaults(boolean z10) {
        this.f13776l = z10;
        return this;
    }

    public c init(ByteBuffer byteBuffer, b bVar) {
        this.f13777m = bVar;
        this.f13765a = byteBuffer;
        byteBuffer.clear();
        this.f13765a.order(ByteOrder.LITTLE_ENDIAN);
        this.f13767c = 1;
        this.f13766b = this.f13765a.capacity();
        this.f13769e = 0;
        this.f13770f = false;
        this.f13771g = false;
        this.f13772h = 0;
        this.f13774j = 0;
        this.f13775k = 0;
        return this;
    }

    public void notNested() {
        if (this.f13770f) {
            throw new AssertionError("FlatBuffers: object serialization must not be nested.");
        }
    }

    public int offset() {
        return this.f13765a.capacity() - this.f13766b;
    }

    public void pad(int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            ByteBuffer byteBuffer = this.f13765a;
            int i12 = this.f13766b - 1;
            this.f13766b = i12;
            byteBuffer.put(i12, (byte) 0);
        }
    }

    public void prep(int i10, int i11) {
        if (i10 > this.f13767c) {
            this.f13767c = i10;
        }
        int i12 = ((~((this.f13765a.capacity() - this.f13766b) + i11)) + 1) & (i10 - 1);
        while (this.f13766b < i12 + i10 + i11) {
            int iCapacity = this.f13765a.capacity();
            ByteBuffer byteBuffer = this.f13765a;
            ByteBuffer byteBufferA = a(byteBuffer, this.f13777m);
            this.f13765a = byteBufferA;
            if (byteBuffer != byteBufferA) {
                this.f13777m.releaseByteBuffer(byteBuffer);
            }
            this.f13766b += this.f13765a.capacity() - iCapacity;
        }
        pad(i12);
    }

    public void putBoolean(boolean z10) {
        ByteBuffer byteBuffer = this.f13765a;
        int i10 = this.f13766b - 1;
        this.f13766b = i10;
        byteBuffer.put(i10, z10 ? (byte) 1 : (byte) 0);
    }

    public void putByte(byte b10) {
        ByteBuffer byteBuffer = this.f13765a;
        int i10 = this.f13766b - 1;
        this.f13766b = i10;
        byteBuffer.put(i10, b10);
    }

    public void putDouble(double d10) {
        ByteBuffer byteBuffer = this.f13765a;
        int i10 = this.f13766b - 8;
        this.f13766b = i10;
        byteBuffer.putDouble(i10, d10);
    }

    public void putFloat(float f10) {
        ByteBuffer byteBuffer = this.f13765a;
        int i10 = this.f13766b - 4;
        this.f13766b = i10;
        byteBuffer.putFloat(i10, f10);
    }

    public void putInt(int i10) {
        ByteBuffer byteBuffer = this.f13765a;
        int i11 = this.f13766b - 4;
        this.f13766b = i11;
        byteBuffer.putInt(i11, i10);
    }

    public void putLong(long j10) {
        ByteBuffer byteBuffer = this.f13765a;
        int i10 = this.f13766b - 8;
        this.f13766b = i10;
        byteBuffer.putLong(i10, j10);
    }

    public void putShort(short s10) {
        ByteBuffer byteBuffer = this.f13765a;
        int i10 = this.f13766b - 2;
        this.f13766b = i10;
        byteBuffer.putShort(i10, s10);
    }

    public void required(int i10, int i11) {
        int iCapacity = this.f13765a.capacity() - i10;
        if (this.f13765a.getShort((iCapacity - this.f13765a.getInt(iCapacity)) + i11) != 0) {
            return;
        }
        throw new AssertionError("FlatBuffers: field " + i11 + " must be set");
    }

    public byte[] sizedByteArray(int i10, int i11) {
        finished();
        byte[] bArr = new byte[i11];
        this.f13765a.position(i10);
        this.f13765a.get(bArr);
        return bArr;
    }

    public InputStream sizedInputStream() {
        finished();
        ByteBuffer byteBufferDuplicate = this.f13765a.duplicate();
        byteBufferDuplicate.position(this.f13766b);
        byteBufferDuplicate.limit(this.f13765a.capacity());
        return new a(byteBufferDuplicate);
    }

    public void slot(int i10) {
        this.f13768d[i10] = offset();
    }

    public void startTable(int i10) {
        notNested();
        int[] iArr = this.f13768d;
        if (iArr == null || iArr.length < i10) {
            this.f13768d = new int[i10];
        }
        this.f13769e = i10;
        Arrays.fill(this.f13768d, 0, i10, 0);
        this.f13770f = true;
        this.f13772h = offset();
    }

    public void startVector(int i10, int i11, int i12) {
        notNested();
        this.f13775k = i11;
        int i13 = i10 * i11;
        prep(4, i13);
        prep(i12, i13);
        this.f13770f = true;
    }

    public c(int i10, b bVar, ByteBuffer byteBuffer, Utf8 utf8) {
        this.f13767c = 1;
        this.f13768d = null;
        this.f13769e = 0;
        this.f13770f = false;
        this.f13771g = false;
        this.f13773i = new int[16];
        this.f13774j = 0;
        this.f13775k = 0;
        this.f13776l = false;
        i10 = i10 <= 0 ? 1 : i10;
        this.f13777m = bVar;
        if (byteBuffer != null) {
            this.f13765a = byteBuffer;
            byteBuffer.clear();
            this.f13765a.order(ByteOrder.LITTLE_ENDIAN);
        } else {
            this.f13765a = bVar.newByteBuffer(i10);
        }
        this.f13778n = utf8;
        this.f13766b = this.f13765a.capacity();
    }

    public void addBoolean(int i10, boolean z10, boolean z11) {
        if (this.f13776l || z10 != z11) {
            addBoolean(z10);
            slot(i10);
        }
    }

    public void addByte(int i10, byte b10, int i11) {
        if (this.f13776l || b10 != i11) {
            addByte(b10);
            slot(i10);
        }
    }

    public void addDouble(int i10, double d10, double d11) {
        if (this.f13776l || d10 != d11) {
            addDouble(d10);
            slot(i10);
        }
    }

    public void addFloat(int i10, float f10, double d10) {
        if (this.f13776l || f10 != d10) {
            addFloat(f10);
            slot(i10);
        }
    }

    public void addInt(int i10, int i11, int i12) {
        if (this.f13776l || i11 != i12) {
            addInt(i11);
            slot(i10);
        }
    }

    public void addLong(int i10, long j10, long j11) {
        if (this.f13776l || j10 != j11) {
            addLong(j10);
            slot(i10);
        }
    }

    public void addShort(int i10, short s10, int i11) {
        if (this.f13776l || s10 != i11) {
            addShort(s10);
            slot(i10);
        }
    }

    public void finishSizePrefixed(int i10, String str) {
        finish(i10, str, true);
    }

    public void addOffset(int i10, int i11, int i12) {
        if (this.f13776l || i11 != i12) {
            addOffset(i11);
            slot(i10);
        }
    }

    public byte[] sizedByteArray() {
        return sizedByteArray(this.f13766b, this.f13765a.capacity() - this.f13766b);
    }

    public int createByteVector(byte[] bArr, int i10, int i11) {
        startVector(1, i11, 1);
        ByteBuffer byteBuffer = this.f13765a;
        int i12 = this.f13766b - i11;
        this.f13766b = i12;
        byteBuffer.position(i12);
        this.f13765a.put(bArr, i10, i11);
        return endVector();
    }

    public void finish(int i10) {
        finish(i10, false);
    }

    public int createString(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        addByte((byte) 0);
        startVector(1, iRemaining, 1);
        ByteBuffer byteBuffer2 = this.f13765a;
        int i10 = this.f13766b - iRemaining;
        this.f13766b = i10;
        byteBuffer2.position(i10);
        this.f13765a.put(byteBuffer);
        return endVector();
    }

    public void finish(int i10, String str, boolean z10) {
        prep(this.f13767c, (z10 ? 4 : 0) + 8);
        if (str.length() == 4) {
            for (int i11 = 3; i11 >= 0; i11--) {
                addByte((byte) str.charAt(i11));
            }
            finish(i10, z10);
            return;
        }
        throw new AssertionError("FlatBuffers: file identifier must be length 4");
    }

    public int createByteVector(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        startVector(1, iRemaining, 1);
        ByteBuffer byteBuffer2 = this.f13765a;
        int i10 = this.f13766b - iRemaining;
        this.f13766b = i10;
        byteBuffer2.position(i10);
        this.f13765a.put(byteBuffer);
        return endVector();
    }

    public void finish(int i10, String str) {
        finish(i10, str, false);
    }

    public c(int i10) {
        this(i10, C0205c.INSTANCE, null, Utf8.getDefault());
    }

    public c() {
        this(1024);
    }

    public c(ByteBuffer byteBuffer, b bVar) {
        this(byteBuffer.capacity(), bVar, byteBuffer, Utf8.getDefault());
    }

    public c(ByteBuffer byteBuffer) {
        this(byteBuffer, new C0205c());
    }
}
