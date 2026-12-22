package androidx.camera.core.impl.utils;

import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public final class b extends InputStream implements DataInput {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ByteOrder f2903e = ByteOrder.LITTLE_ENDIAN;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ByteOrder f2904f = ByteOrder.BIG_ENDIAN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DataInputStream f2905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteOrder f2906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2908d;

    public b(InputStream inputStream) {
        this(inputStream, ByteOrder.BIG_ENDIAN);
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f2905a.available();
    }

    public int getLength() {
        return this.f2907c;
    }

    @Override // java.io.InputStream
    public void mark(int i10) {
        synchronized (this.f2905a) {
            this.f2905a.mark(i10);
        }
    }

    public int peek() {
        return this.f2908d;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        this.f2908d++;
        return this.f2905a.read();
    }

    @Override // java.io.DataInput
    public boolean readBoolean() throws IOException {
        this.f2908d++;
        return this.f2905a.readBoolean();
    }

    @Override // java.io.DataInput
    public byte readByte() throws IOException {
        int i10 = this.f2908d + 1;
        this.f2908d = i10;
        if (i10 > this.f2907c) {
            throw new EOFException();
        }
        int i11 = this.f2905a.read();
        if (i11 >= 0) {
            return (byte) i11;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public char readChar() throws IOException {
        this.f2908d += 2;
        return this.f2905a.readChar();
    }

    @Override // java.io.DataInput
    public double readDouble() throws IOException {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public float readFloat() throws IOException {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.f2908d + i11;
        this.f2908d = i12;
        if (i12 > this.f2907c) {
            throw new EOFException();
        }
        if (this.f2905a.read(bArr, i10, i11) != i11) {
            throw new IOException("Couldn't read up to the length of buffer");
        }
    }

    @Override // java.io.DataInput
    public int readInt() throws IOException {
        int i10 = this.f2908d + 4;
        this.f2908d = i10;
        if (i10 > this.f2907c) {
            throw new EOFException();
        }
        int i11 = this.f2905a.read();
        int i12 = this.f2905a.read();
        int i13 = this.f2905a.read();
        int i14 = this.f2905a.read();
        if ((i11 | i12 | i13 | i14) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f2906b;
        if (byteOrder == f2903e) {
            return (i14 << 24) + (i13 << 16) + (i12 << 8) + i11;
        }
        if (byteOrder == f2904f) {
            return (i11 << 24) + (i12 << 16) + (i13 << 8) + i14;
        }
        throw new IOException("Invalid byte order: " + this.f2906b);
    }

    @Override // java.io.DataInput
    public String readLine() {
        throw new UnsupportedOperationException("readLine() not implemented.");
    }

    @Override // java.io.DataInput
    public long readLong() throws IOException {
        int i10 = this.f2908d + 8;
        this.f2908d = i10;
        if (i10 > this.f2907c) {
            throw new EOFException();
        }
        int i11 = this.f2905a.read();
        int i12 = this.f2905a.read();
        int i13 = this.f2905a.read();
        int i14 = this.f2905a.read();
        int i15 = this.f2905a.read();
        int i16 = this.f2905a.read();
        int i17 = this.f2905a.read();
        int i18 = this.f2905a.read();
        if ((i11 | i12 | i13 | i14 | i15 | i16 | i17 | i18) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f2906b;
        if (byteOrder == f2903e) {
            return (((long) i18) << 56) + (((long) i17) << 48) + (((long) i16) << 40) + (((long) i15) << 32) + (((long) i14) << 24) + (((long) i13) << 16) + (((long) i12) << 8) + ((long) i11);
        }
        if (byteOrder == f2904f) {
            return (((long) i11) << 56) + (((long) i12) << 48) + (((long) i13) << 40) + (((long) i14) << 32) + (((long) i15) << 24) + (((long) i16) << 16) + (((long) i17) << 8) + ((long) i18);
        }
        throw new IOException("Invalid byte order: " + this.f2906b);
    }

    @Override // java.io.DataInput
    public short readShort() throws IOException {
        int i10 = this.f2908d + 2;
        this.f2908d = i10;
        if (i10 > this.f2907c) {
            throw new EOFException();
        }
        int i11 = this.f2905a.read();
        int i12 = this.f2905a.read();
        if ((i11 | i12) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f2906b;
        if (byteOrder == f2903e) {
            return (short) ((i12 << 8) + i11);
        }
        if (byteOrder == f2904f) {
            return (short) ((i11 << 8) + i12);
        }
        throw new IOException("Invalid byte order: " + this.f2906b);
    }

    @Override // java.io.DataInput
    public String readUTF() throws IOException {
        this.f2908d += 2;
        return this.f2905a.readUTF();
    }

    @Override // java.io.DataInput
    public int readUnsignedByte() throws IOException {
        this.f2908d++;
        return this.f2905a.readUnsignedByte();
    }

    public long readUnsignedInt() throws IOException {
        return ((long) readInt()) & 4294967295L;
    }

    @Override // java.io.DataInput
    public int readUnsignedShort() throws IOException {
        int i10 = this.f2908d + 2;
        this.f2908d = i10;
        if (i10 > this.f2907c) {
            throw new EOFException();
        }
        int i11 = this.f2905a.read();
        int i12 = this.f2905a.read();
        if ((i11 | i12) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f2906b;
        if (byteOrder == f2903e) {
            return (i12 << 8) + i11;
        }
        if (byteOrder == f2904f) {
            return (i11 << 8) + i12;
        }
        throw new IOException("Invalid byte order: " + this.f2906b);
    }

    public void seek(long j10) throws IOException {
        int i10 = this.f2908d;
        if (i10 > j10) {
            this.f2908d = 0;
            this.f2905a.reset();
            this.f2905a.mark(this.f2907c);
        } else {
            j10 -= (long) i10;
        }
        int i11 = (int) j10;
        if (skipBytes(i11) != i11) {
            throw new IOException("Couldn't seek up to the byteCount");
        }
    }

    public void setByteOrder(ByteOrder byteOrder) {
        this.f2906b = byteOrder;
    }

    @Override // java.io.DataInput
    public int skipBytes(int i10) throws IOException {
        int iMin = Math.min(i10, this.f2907c - this.f2908d);
        int iSkipBytes = 0;
        while (iSkipBytes < iMin) {
            iSkipBytes += this.f2905a.skipBytes(iMin - iSkipBytes);
        }
        this.f2908d += iSkipBytes;
        return iSkipBytes;
    }

    public b(InputStream inputStream, ByteOrder byteOrder) throws IOException {
        this.f2906b = ByteOrder.BIG_ENDIAN;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.f2905a = dataInputStream;
        int iAvailable = dataInputStream.available();
        this.f2907c = iAvailable;
        this.f2908d = 0;
        dataInputStream.mark(iAvailable);
        this.f2906b = byteOrder;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.f2905a.read(bArr, i10, i11);
        this.f2908d += i12;
        return i12;
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr) throws IOException {
        int length = this.f2908d + bArr.length;
        this.f2908d = length;
        if (length <= this.f2907c) {
            if (this.f2905a.read(bArr, 0, bArr.length) != bArr.length) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
            return;
        }
        throw new EOFException();
    }

    public b(byte[] bArr) {
        this(new ByteArrayInputStream(bArr));
    }
}
