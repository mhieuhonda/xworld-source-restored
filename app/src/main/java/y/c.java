package y;

import b0.m;
import h0.l;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes.dex */
public final class c extends w.a {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public InputStream f47789Suddo;
    public long Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public b f47790Sudif;
    public final byte[] Sudint;

    public c(InputStream inputStream) {
        b bVar = new b(inputStream);
        this.Sudint = new byte[1];
        this.f47790Sudif = bVar;
        this.f47789Suddo = inputStream;
    }

    @Override // java.io.InputStream
    public final int available() {
        b bVar = this.f47790Sudif;
        if (bVar != null) {
            return bVar.f47788Sudif.Suddo();
        }
        return 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        try {
            h0.a.Suddo(this.f47790Sudif);
            this.f47790Sudif = null;
        } finally {
            InputStream inputStream = this.f47789Suddo;
            if (inputStream != null) {
                inputStream.close();
                this.f47789Suddo = null;
            }
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        int i10;
        do {
            i10 = read(this.Sudint);
            if (i10 == -1) {
                return -1;
            }
        } while (i10 == 0);
        if (i10 == 1) {
            return this.Sudint[0] & 255;
        }
        throw new IllegalStateException(m.Suddo(i10, "Invalid return value from read: "));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws EOFException {
        b bVar;
        int i12;
        int iSuddo;
        long bits;
        int[] iArr;
        int i13 = 0;
        if (i11 == 0) {
            return 0;
        }
        b bVar2 = this.f47790Sudif;
        if (bVar2 == null) {
            return -1;
        }
        while (true) {
            if (bVar2.f47787Suddo && !bVar2.f47788Sudif.Sudif()) {
                iSuddo = -1;
                break;
            }
            char c10 = 1;
            if (bVar2.f47788Sudif.Sudfor() == 1) {
                bVar2.f47787Suddo = b.Suddo(bVar2.Sudfor, 1) == 1 ? 1 : i13;
                int i14 = 2;
                int iSuddo2 = (int) b.Suddo(bVar2.Sudfor, 2);
                int i15 = 16;
                if (iSuddo2 == 0) {
                    bVar = bVar2;
                    i12 = i13;
                    bVar.Sudfor.alignWithByteBoundary();
                    long jSuddo = b.Suddo(bVar.Sudfor, 16);
                    if ((WebSocketProtocol.PAYLOAD_SHORT_MAX & (jSuddo ^ WebSocketProtocol.PAYLOAD_SHORT_MAX)) == b.Suddo(bVar.Sudfor, 16)) {
                        bVar.f47788Sudif = new a(bVar, jSuddo);
                    } else {
                        throw new IllegalStateException("Illegal LEN / NLEN values");
                    }
                } else if (iSuddo2 == 1) {
                    bVar = bVar2;
                    i12 = i13;
                    bVar.f47788Sudif = new g(bVar, 4, b.f47786Sudchar, b.Sudelse);
                } else if (iSuddo2 == 2) {
                    int[] iArr2 = new int[(int) (b.Suddo(bVar2.Sudfor, 5) + 257)];
                    int[] iArr3 = new int[(int) (b.Suddo(bVar2.Sudfor, 5) + 1)];
                    int[][] iArr4 = new int[2][];
                    iArr4[i13] = iArr2;
                    iArr4[1] = iArr3;
                    l lVar = bVar2.Sudfor;
                    int[] iArr5 = iArr4[i13];
                    int[] iArr6 = iArr4[1];
                    int iSuddo3 = (int) (b.Suddo(lVar, 4) + 4);
                    int[] iArr7 = new int[19];
                    int i16 = i13;
                    while (true) {
                        char c11 = c10;
                        if (i16 < iSuddo3) {
                            int i17 = b.Sudcase[i16];
                            b bVar3 = bVar2;
                            long bits2 = lVar.readBits(3);
                            if (bits2 != -1) {
                                iArr7[i17] = (int) bits2;
                                i16++;
                                c10 = c11;
                                bVar2 = bVar3;
                            } else {
                                throw new EOFException("Truncated Deflate64 Stream");
                            }
                        } else {
                            b bVar4 = bVar2;
                            e eVarSuddo = b.Suddo(iArr7);
                            int length = iArr5.length + iArr6.length;
                            int[] iArr8 = new int[length];
                            int i18 = 0;
                            int i19 = 0;
                            int i20 = -1;
                            while (i18 < length) {
                                if (i19 > 0) {
                                    iArr8[i18] = i20;
                                    i19--;
                                    i18++;
                                } else {
                                    int iSuddo4 = b.Suddo(lVar, eVarSuddo);
                                    if (iSuddo4 < i15) {
                                        iArr8[i18] = iSuddo4;
                                        i18++;
                                        i20 = iSuddo4;
                                    } else {
                                        if (iSuddo4 == i15) {
                                            long bits3 = lVar.readBits(i14);
                                            if (bits3 == -1) {
                                                throw new EOFException("Truncated Deflate64 Stream");
                                            }
                                            bits = bits3;
                                        } else if (iSuddo4 == 17) {
                                            bits = lVar.readBits(3);
                                            if (bits == -1) {
                                                throw new EOFException("Truncated Deflate64 Stream");
                                            }
                                            i20 = 0;
                                        } else {
                                            iArr = iArr5;
                                            if (iSuddo4 == 18) {
                                                long bits4 = lVar.readBits(7);
                                                if (bits4 == -1) {
                                                    throw new EOFException("Truncated Deflate64 Stream");
                                                }
                                                i19 = (int) (bits4 + 11);
                                                iArr5 = iArr;
                                                i14 = 2;
                                                i15 = 16;
                                                i20 = 0;
                                            } else {
                                                iArr5 = iArr;
                                                i14 = 2;
                                                i15 = 16;
                                            }
                                        }
                                        iArr = iArr5;
                                        i19 = (int) (bits + 3);
                                        iArr5 = iArr;
                                        i14 = 2;
                                        i15 = 16;
                                    }
                                }
                            }
                            int[] iArr9 = iArr5;
                            i12 = 0;
                            System.arraycopy(iArr8, 0, iArr9, 0, iArr9.length);
                            System.arraycopy(iArr8, iArr9.length, iArr6, 0, iArr6.length);
                            bVar = bVar4;
                            bVar.f47788Sudif = new g(bVar, 3, iArr4[0], iArr4[c11]);
                        }
                    }
                } else {
                    throw new IllegalStateException(m.Suddo(iSuddo2, "Unsupported compression: "));
                }
            } else {
                bVar = bVar2;
                i12 = i13;
                iSuddo = bVar.f47788Sudif.Suddo(bArr, i10, i11);
                if (iSuddo != 0) {
                    break;
                }
            }
            i13 = i12;
            bVar2 = bVar;
        }
        this.Sudfor = this.f47790Sudif.Sudfor.getBytesRead();
        count(iSuddo);
        if (iSuddo == -1) {
            h0.a.Suddo(this.f47790Sudif);
            this.f47790Sudif = null;
        }
        return iSuddo;
    }
}
