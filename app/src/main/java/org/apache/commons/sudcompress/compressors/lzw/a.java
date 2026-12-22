package org.apache.commons.sudcompress.compressors.lzw;

import Sudbreak.Suddo;
import h0.l;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a extends w.a {
    protected static final int DEFAULT_CODE_SIZE = 9;
    protected static final int UNUSED_PREFIX = -1;
    private byte[] characters;
    private int clearCode;
    private int codeSize;

    /* JADX INFO: renamed from: in, reason: collision with root package name */
    protected final l f34469in;
    private final byte[] oneByte;
    private byte[] outputStack;
    private int outputStackLocation;
    private int[] prefixes;
    private int previousCode;
    private byte previousCodeFirstChar;
    private int tableSize;

    public a(InputStream inputStream) {
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        this.oneByte = new byte[1];
        this.clearCode = -1;
        this.codeSize = 9;
        this.previousCode = -1;
        this.f34469in = new l(inputStream, byteOrder);
    }

    public abstract int addEntry(int i10, byte b10);

    public int addEntry(int i10, byte b10, int i11) {
        int i12 = this.tableSize;
        if (i12 >= i11) {
            return -1;
        }
        this.prefixes[i12] = i10;
        this.characters[i12] = b10;
        this.tableSize = i12 + 1;
        return i12;
    }

    public int addRepeatOfPreviousCode() throws IOException {
        int i10 = this.previousCode;
        if (i10 != -1) {
            return addEntry(i10, this.previousCodeFirstChar);
        }
        throw new IOException("The first code can't be a reference to its preceding code");
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f34469in.close();
    }

    public abstract int decompressNextSymbol();

    public int expandCodeToOutputStack(int i10, boolean z10) {
        int i11 = i10;
        while (i11 >= 0) {
            byte[] bArr = this.outputStack;
            int i12 = this.outputStackLocation - 1;
            this.outputStackLocation = i12;
            bArr[i12] = this.characters[i11];
            i11 = this.prefixes[i11];
        }
        int i13 = this.previousCode;
        if (i13 != -1 && !z10) {
            addEntry(i13, this.outputStack[this.outputStackLocation]);
        }
        this.previousCode = i10;
        byte[] bArr2 = this.outputStack;
        int i14 = this.outputStackLocation;
        this.previousCodeFirstChar = bArr2[i14];
        return i14;
    }

    public int getClearCode() {
        return this.clearCode;
    }

    public int getCodeSize() {
        return this.codeSize;
    }

    public long getCompressedCount() {
        return this.f34469in.getBytesRead();
    }

    public int getPrefix(int i10) {
        return this.prefixes[i10];
    }

    public int getPrefixesLength() {
        return this.prefixes.length;
    }

    public int getTableSize() {
        return this.tableSize;
    }

    public void incrementCodeSize() {
        this.codeSize++;
    }

    public void initializeTables(int i10, int i11) throws Suddo {
        if (i10 <= 0) {
            throw new IllegalArgumentException("maxCodeSize is " + i10 + ", must be bigger than 0");
        }
        if (i11 > -1) {
            long j10 = (((long) (1 << i10)) * 6) >> 10;
            if (j10 > i11) {
                throw new Suddo(i11, j10);
            }
        }
        initializeTables(i10);
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i10 = read(this.oneByte);
        return i10 < 0 ? i10 : this.oneByte[0] & 255;
    }

    public int readNextCode() {
        int i10 = this.codeSize;
        if (i10 <= 31) {
            return (int) this.f34469in.readBits(i10);
        }
        throw new IllegalArgumentException("Code size must not be bigger than 31");
    }

    public void resetCodeSize() {
        setCodeSize(9);
    }

    public void resetPreviousCode() {
        this.previousCode = -1;
    }

    public void setClearCode(int i10) {
        this.clearCode = 1 << (i10 - 1);
    }

    public void setCodeSize(int i10) {
        this.codeSize = i10;
    }

    public void setPrefix(int i10, int i11) {
        this.prefixes[i10] = i11;
    }

    public void setTableSize(int i10) {
        this.tableSize = i10;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        int iMin;
        int iMin2;
        if (i11 == 0) {
            return 0;
        }
        int length = this.outputStack.length - this.outputStackLocation;
        if (length > 0) {
            iMin = Math.min(length, i11);
            System.arraycopy(this.outputStack, this.outputStackLocation, bArr, i10, iMin);
            this.outputStackLocation += iMin;
        } else {
            iMin = 0;
        }
        while (true) {
            int i12 = i11 - iMin;
            if (i12 > 0) {
                int iDecompressNextSymbol = decompressNextSymbol();
                if (iDecompressNextSymbol < 0) {
                    if (iMin <= 0) {
                        return iDecompressNextSymbol;
                    }
                    count(iMin);
                    return iMin;
                }
                int i13 = i10 + iMin;
                int length2 = this.outputStack.length - this.outputStackLocation;
                if (length2 > 0) {
                    iMin2 = Math.min(length2, i12);
                    System.arraycopy(this.outputStack, this.outputStackLocation, bArr, i13, iMin2);
                    this.outputStackLocation += iMin2;
                } else {
                    iMin2 = 0;
                }
                iMin += iMin2;
            } else {
                count(iMin);
                return iMin;
            }
        }
    }

    public void initializeTables(int i10) {
        if (i10 > 0) {
            int i11 = 1 << i10;
            this.prefixes = new int[i11];
            this.characters = new byte[i11];
            this.outputStack = new byte[i11];
            this.outputStackLocation = i11;
            for (int i12 = 0; i12 < 256; i12++) {
                this.prefixes[i12] = -1;
                this.characters[i12] = (byte) i12;
            }
            return;
        }
        throw new IllegalArgumentException("maxCodeSize is " + i10 + ", must be bigger than 0");
    }
}
