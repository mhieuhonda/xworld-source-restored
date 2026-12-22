package kotlin.reflect.jvm.internal.impl.protobuf;

import com.google.common.base.Ascii;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.protobuf.n;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f31782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f31783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f31786e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InputStream f31787f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f31788g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f31789h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f31790i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f31791j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f31792k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f31793l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f31794m;

    public e(InputStream inputStream) {
        this.f31789h = false;
        this.f31791j = Integer.MAX_VALUE;
        this.f31793l = 64;
        this.f31794m = androidx.core.view.accessibility.b.TYPE_VIEW_TARGETED_BY_SCROLL;
        this.f31782a = new byte[4096];
        this.f31784c = 0;
        this.f31786e = 0;
        this.f31790i = 0;
        this.f31787f = inputStream;
        this.f31783b = false;
    }

    public static e b(m mVar) {
        e eVar = new e(mVar);
        try {
            eVar.pushLimit(mVar.size());
            return eVar;
        } catch (InvalidProtocolBufferException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static int decodeZigZag32(int i10) {
        return (-(i10 & 1)) ^ (i10 >>> 1);
    }

    public static long decodeZigZag64(long j10) {
        return (-(j10 & 1)) ^ (j10 >>> 1);
    }

    public static e newInstance(InputStream inputStream) {
        return new e(inputStream);
    }

    public final void a(int i10) throws InvalidProtocolBufferException {
        if (this.f31784c - this.f31786e < i10) {
            f(i10);
        }
    }

    public final byte[] c(int i10) throws IOException {
        if (i10 <= 0) {
            if (i10 == 0) {
                return h.EMPTY_BYTE_ARRAY;
            }
            throw InvalidProtocolBufferException.negativeSize();
        }
        int i11 = this.f31790i;
        int i12 = this.f31786e;
        int i13 = i11 + i12 + i10;
        int i14 = this.f31791j;
        if (i13 > i14) {
            skipRawBytes((i14 - i11) - i12);
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        if (i10 < 4096) {
            byte[] bArr = new byte[i10];
            int i15 = this.f31784c - i12;
            System.arraycopy(this.f31782a, i12, bArr, 0, i15);
            this.f31786e = this.f31784c;
            int i16 = i10 - i15;
            a(i16);
            System.arraycopy(this.f31782a, 0, bArr, i15, i16);
            this.f31786e = i16;
            return bArr;
        }
        int i17 = this.f31784c;
        this.f31790i = i11 + i17;
        this.f31786e = 0;
        this.f31784c = 0;
        int length = i17 - i12;
        int i18 = i10 - length;
        ArrayList<byte[]> arrayList = new ArrayList();
        while (i18 > 0) {
            int iMin = Math.min(i18, 4096);
            byte[] bArr2 = new byte[iMin];
            int i19 = 0;
            while (i19 < iMin) {
                InputStream inputStream = this.f31787f;
                int i20 = inputStream == null ? -1 : inputStream.read(bArr2, i19, iMin - i19);
                if (i20 == -1) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                this.f31790i += i20;
                i19 += i20;
            }
            i18 -= iMin;
            arrayList.add(bArr2);
        }
        byte[] bArr3 = new byte[i10];
        System.arraycopy(this.f31782a, i12, bArr3, 0, length);
        for (byte[] bArr4 : arrayList) {
            System.arraycopy(bArr4, 0, bArr3, length, bArr4.length);
            length += bArr4.length;
        }
        return bArr3;
    }

    public void checkLastTagWas(int i10) throws InvalidProtocolBufferException {
        if (this.f31788g != i10) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
    }

    public long d() throws IOException {
        long j10 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            byte rawByte = readRawByte();
            j10 |= ((long) (rawByte & 127)) << i10;
            if ((rawByte & 128) == 0) {
                return j10;
            }
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    public final void e() {
        int i10 = this.f31784c + this.f31785d;
        this.f31784c = i10;
        int i11 = this.f31790i + i10;
        int i12 = this.f31791j;
        if (i11 <= i12) {
            this.f31785d = 0;
            return;
        }
        int i13 = i11 - i12;
        this.f31785d = i13;
        this.f31784c = i10 - i13;
    }

    public final void f(int i10) throws InvalidProtocolBufferException {
        if (!h(i10)) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    public final void g(int i10) throws IOException {
        if (i10 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int i11 = this.f31790i;
        int i12 = this.f31786e;
        int i13 = i11 + i12 + i10;
        int i14 = this.f31791j;
        if (i13 > i14) {
            skipRawBytes((i14 - i11) - i12);
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i15 = this.f31784c;
        int i16 = i15 - i12;
        this.f31786e = i15;
        f(1);
        while (true) {
            int i17 = i10 - i16;
            int i18 = this.f31784c;
            if (i17 <= i18) {
                this.f31786e = i17;
                return;
            } else {
                i16 += i18;
                this.f31786e = i18;
                f(1);
            }
        }
    }

    public int getBytesUntilLimit() {
        int i10 = this.f31791j;
        if (i10 == Integer.MAX_VALUE) {
            return -1;
        }
        return i10 - (this.f31790i + this.f31786e);
    }

    public final boolean h(int i10) throws IOException {
        int i11 = this.f31786e;
        int i12 = i11 + i10;
        int i13 = this.f31784c;
        if (i12 <= i13) {
            StringBuilder sb2 = new StringBuilder(77);
            sb2.append("refillBuffer() called when ");
            sb2.append(i10);
            sb2.append(" bytes were already available in buffer");
            throw new IllegalStateException(sb2.toString());
        }
        if (this.f31790i + i11 + i10 <= this.f31791j && this.f31787f != null) {
            if (i11 > 0) {
                if (i13 > i11) {
                    byte[] bArr = this.f31782a;
                    System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                }
                this.f31790i += i11;
                this.f31784c -= i11;
                this.f31786e = 0;
            }
            InputStream inputStream = this.f31787f;
            byte[] bArr2 = this.f31782a;
            int i14 = this.f31784c;
            int i15 = inputStream.read(bArr2, i14, bArr2.length - i14);
            if (i15 == 0 || i15 < -1 || i15 > this.f31782a.length) {
                StringBuilder sb3 = new StringBuilder(102);
                sb3.append("InputStream#read(byte[]) returned invalid result: ");
                sb3.append(i15);
                sb3.append("\nThe InputStream implementation is buggy.");
                throw new IllegalStateException(sb3.toString());
            }
            if (i15 > 0) {
                this.f31784c += i15;
                if ((this.f31790i + i10) - this.f31794m > 0) {
                    throw InvalidProtocolBufferException.sizeLimitExceeded();
                }
                e();
                if (this.f31784c >= i10) {
                    return true;
                }
                return h(i10);
            }
        }
        return false;
    }

    public boolean isAtEnd() throws IOException {
        return this.f31786e == this.f31784c && !h(1);
    }

    public void popLimit(int i10) {
        this.f31791j = i10;
        e();
    }

    public int pushLimit(int i10) throws InvalidProtocolBufferException {
        if (i10 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int i11 = i10 + this.f31790i + this.f31786e;
        int i12 = this.f31791j;
        if (i11 > i12) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.f31791j = i11;
        e();
        return i12;
    }

    public boolean readBool() throws IOException {
        return readRawVarint64() != 0;
    }

    public d readBytes() throws IOException {
        int rawVarint32 = readRawVarint32();
        int i10 = this.f31784c;
        int i11 = this.f31786e;
        if (rawVarint32 > i10 - i11 || rawVarint32 <= 0) {
            return rawVarint32 == 0 ? d.EMPTY : new m(c(rawVarint32));
        }
        d cVar = (this.f31783b && this.f31789h) ? new c(this.f31782a, this.f31786e, rawVarint32) : d.copyFrom(this.f31782a, i11, rawVarint32);
        this.f31786e += rawVarint32;
        return cVar;
    }

    public double readDouble() throws IOException {
        return Double.longBitsToDouble(readRawLittleEndian64());
    }

    public int readEnum() throws IOException {
        return readRawVarint32();
    }

    public int readFixed32() throws IOException {
        return readRawLittleEndian32();
    }

    public long readFixed64() throws IOException {
        return readRawLittleEndian64();
    }

    public float readFloat() throws IOException {
        return Float.intBitsToFloat(readRawLittleEndian32());
    }

    public void readGroup(int i10, n.a aVar, f fVar) throws IOException {
        int i11 = this.f31792k;
        if (i11 >= this.f31793l) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        this.f31792k = i11 + 1;
        aVar.mergeFrom(this, fVar);
        checkLastTagWas(WireFormat.b(i10, 4));
        this.f31792k--;
    }

    public int readInt32() throws IOException {
        return readRawVarint32();
    }

    public long readInt64() throws IOException {
        return readRawVarint64();
    }

    public void readMessage(n.a aVar, f fVar) throws IOException {
        int rawVarint32 = readRawVarint32();
        if (this.f31792k >= this.f31793l) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        int iPushLimit = pushLimit(rawVarint32);
        this.f31792k++;
        aVar.mergeFrom(this, fVar);
        checkLastTagWas(0);
        this.f31792k--;
        popLimit(iPushLimit);
    }

    public byte readRawByte() throws IOException {
        if (this.f31786e == this.f31784c) {
            f(1);
        }
        byte[] bArr = this.f31782a;
        int i10 = this.f31786e;
        this.f31786e = i10 + 1;
        return bArr[i10];
    }

    public int readRawLittleEndian32() throws IOException {
        int i10 = this.f31786e;
        if (this.f31784c - i10 < 4) {
            f(4);
            i10 = this.f31786e;
        }
        byte[] bArr = this.f31782a;
        this.f31786e = i10 + 4;
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    public long readRawLittleEndian64() throws IOException {
        int i10 = this.f31786e;
        if (this.f31784c - i10 < 8) {
            f(8);
            i10 = this.f31786e;
        }
        byte[] bArr = this.f31782a;
        this.f31786e = i10 + 8;
        return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
    }

    public int readRawVarint32() throws IOException {
        int i10;
        int i11 = this.f31786e;
        int i12 = this.f31784c;
        if (i12 != i11) {
            byte[] bArr = this.f31782a;
            int i13 = i11 + 1;
            byte b10 = bArr[i11];
            if (b10 >= 0) {
                this.f31786e = i13;
                return b10;
            }
            if (i12 - i13 >= 9) {
                int i14 = i11 + 2;
                int i15 = (bArr[i13] << 7) ^ b10;
                long j10 = i15;
                if (j10 < 0) {
                    i10 = (int) ((-128) ^ j10);
                } else {
                    int i16 = i11 + 3;
                    int i17 = (bArr[i14] << Ascii.SO) ^ i15;
                    long j11 = i17;
                    if (j11 >= 0) {
                        i10 = (int) (16256 ^ j11);
                    } else {
                        int i18 = i11 + 4;
                        int i19 = i17 ^ (bArr[i16] << Ascii.NAK);
                        long j12 = i19;
                        if (j12 < 0) {
                            i10 = (int) ((-2080896) ^ j12);
                        } else {
                            i16 = i11 + 5;
                            byte b11 = bArr[i18];
                            int i20 = (int) (((long) (i19 ^ (b11 << Ascii.FS))) ^ 266354560);
                            if (b11 < 0) {
                                i18 = i11 + 6;
                                if (bArr[i16] < 0) {
                                    i16 = i11 + 7;
                                    if (bArr[i18] < 0) {
                                        i18 = i11 + 8;
                                        if (bArr[i16] < 0) {
                                            i16 = i11 + 9;
                                            if (bArr[i18] < 0) {
                                                int i21 = i11 + 10;
                                                if (bArr[i16] >= 0) {
                                                    i14 = i21;
                                                    i10 = i20;
                                                }
                                            }
                                        }
                                    }
                                }
                                i10 = i20;
                            }
                            i10 = i20;
                        }
                        i14 = i18;
                    }
                    i14 = i16;
                }
                this.f31786e = i14;
                return i10;
            }
        }
        return (int) d();
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b4, code lost:
    
        if (r2[r7] < 0) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long readRawVarint64() throws java.io.IOException {
        /*
            r10 = this;
            int r0 = r10.f31786e
            int r1 = r10.f31784c
            if (r1 != r0) goto L8
            goto Lb6
        L8:
            byte[] r2 = r10.f31782a
            int r3 = r0 + 1
            r4 = r2[r0]
            if (r4 < 0) goto L14
            r10.f31786e = r3
            long r0 = (long) r4
            return r0
        L14:
            int r1 = r1 - r3
            r5 = 9
            if (r1 >= r5) goto L1b
            goto Lb6
        L1b:
            int r1 = r0 + 2
            r3 = r2[r3]
            int r3 = r3 << 7
            r3 = r3 ^ r4
            long r3 = (long) r3
            r5 = 0
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 >= 0) goto L2e
            r5 = -128(0xffffffffffffff80, double:NaN)
        L2b:
            long r3 = r3 ^ r5
            goto Lbb
        L2e:
            int r7 = r0 + 3
            r1 = r2[r1]
            int r1 = r1 << 14
            long r8 = (long) r1
            long r3 = r3 ^ r8
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 < 0) goto L40
            r0 = 16256(0x3f80, double:8.0315E-320)
        L3c:
            long r3 = r3 ^ r0
        L3d:
            r1 = r7
            goto Lbb
        L40:
            int r1 = r0 + 4
            r7 = r2[r7]
            int r7 = r7 << 21
            long r7 = (long) r7
            long r3 = r3 ^ r7
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 >= 0) goto L50
            r5 = -2080896(0xffffffffffe03f80, double:NaN)
            goto L2b
        L50:
            int r7 = r0 + 5
            r1 = r2[r1]
            long r8 = (long) r1
            r1 = 28
            long r8 = r8 << r1
            long r3 = r3 ^ r8
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 < 0) goto L61
            r0 = 266354560(0xfe03f80, double:1.315966377E-315)
            goto L3c
        L61:
            int r1 = r0 + 6
            r7 = r2[r7]
            long r7 = (long) r7
            r9 = 35
            long r7 = r7 << r9
            long r3 = r3 ^ r7
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 >= 0) goto L74
            r5 = -34093383808(0xfffffff80fe03f80, double:NaN)
            goto L2b
        L74:
            int r7 = r0 + 7
            r1 = r2[r1]
            long r8 = (long) r1
            r1 = 42
            long r8 = r8 << r1
            long r3 = r3 ^ r8
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 < 0) goto L87
            r0 = 4363953127296(0x3f80fe03f80, double:2.1560793202584E-311)
            goto L3c
        L87:
            int r1 = r0 + 8
            r7 = r2[r7]
            long r7 = (long) r7
            r9 = 49
            long r7 = r7 << r9
            long r3 = r3 ^ r7
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 >= 0) goto L9a
            r5 = -558586000294016(0xfffe03f80fe03f80, double:NaN)
            goto L2b
        L9a:
            int r7 = r0 + 9
            r1 = r2[r1]
            long r8 = (long) r1
            r1 = 56
            long r8 = r8 << r1
            long r3 = r3 ^ r8
            r8 = 71499008037633920(0xfe03f80fe03f80, double:6.838959413692434E-304)
            long r3 = r3 ^ r8
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 >= 0) goto L3d
            int r1 = r0 + 10
            r0 = r2[r7]
            long r7 = (long) r0
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 >= 0) goto Lbb
        Lb6:
            long r0 = r10.d()
            return r0
        Lbb:
            r10.f31786e = r1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.protobuf.e.readRawVarint64():long");
    }

    public int readSFixed32() throws IOException {
        return readRawLittleEndian32();
    }

    public long readSFixed64() throws IOException {
        return readRawLittleEndian64();
    }

    public int readSInt32() throws IOException {
        return decodeZigZag32(readRawVarint32());
    }

    public long readSInt64() throws IOException {
        return decodeZigZag64(readRawVarint64());
    }

    public String readString() throws IOException {
        int rawVarint32 = readRawVarint32();
        int i10 = this.f31784c;
        int i11 = this.f31786e;
        if (rawVarint32 > i10 - i11 || rawVarint32 <= 0) {
            return rawVarint32 == 0 ? "" : new String(c(rawVarint32), "UTF-8");
        }
        String str = new String(this.f31782a, i11, rawVarint32, "UTF-8");
        this.f31786e += rawVarint32;
        return str;
    }

    public String readStringRequireUtf8() throws IOException {
        byte[] bArrC;
        int rawVarint32 = readRawVarint32();
        int i10 = this.f31786e;
        if (rawVarint32 <= this.f31784c - i10 && rawVarint32 > 0) {
            bArrC = this.f31782a;
            this.f31786e = i10 + rawVarint32;
        } else {
            if (rawVarint32 == 0) {
                return "";
            }
            bArrC = c(rawVarint32);
            i10 = 0;
        }
        if (u.isValidUtf8(bArrC, i10, i10 + rawVarint32)) {
            return new String(bArrC, i10, rawVarint32, "UTF-8");
        }
        throw InvalidProtocolBufferException.invalidUtf8();
    }

    public int readTag() throws IOException {
        if (isAtEnd()) {
            this.f31788g = 0;
            return 0;
        }
        int rawVarint32 = readRawVarint32();
        this.f31788g = rawVarint32;
        if (WireFormat.getTagFieldNumber(rawVarint32) != 0) {
            return this.f31788g;
        }
        throw InvalidProtocolBufferException.invalidTag();
    }

    public int readUInt32() throws IOException {
        return readRawVarint32();
    }

    public long readUInt64() throws IOException {
        return readRawVarint64();
    }

    public boolean skipField(int i10, CodedOutputStream codedOutputStream) throws IOException {
        int iA = WireFormat.a(i10);
        if (iA == 0) {
            long int64 = readInt64();
            codedOutputStream.writeRawVarint32(i10);
            codedOutputStream.writeUInt64NoTag(int64);
            return true;
        }
        if (iA == 1) {
            long rawLittleEndian64 = readRawLittleEndian64();
            codedOutputStream.writeRawVarint32(i10);
            codedOutputStream.writeFixed64NoTag(rawLittleEndian64);
            return true;
        }
        if (iA == 2) {
            d bytes = readBytes();
            codedOutputStream.writeRawVarint32(i10);
            codedOutputStream.writeBytesNoTag(bytes);
            return true;
        }
        if (iA == 3) {
            codedOutputStream.writeRawVarint32(i10);
            skipMessage(codedOutputStream);
            int iB = WireFormat.b(WireFormat.getTagFieldNumber(i10), 4);
            checkLastTagWas(iB);
            codedOutputStream.writeRawVarint32(iB);
            return true;
        }
        if (iA == 4) {
            return false;
        }
        if (iA != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int rawLittleEndian32 = readRawLittleEndian32();
        codedOutputStream.writeRawVarint32(i10);
        codedOutputStream.writeFixed32NoTag(rawLittleEndian32);
        return true;
    }

    public void skipMessage(CodedOutputStream codedOutputStream) throws IOException {
        int tag;
        do {
            tag = readTag();
            if (tag == 0) {
                return;
            }
        } while (skipField(tag, codedOutputStream));
    }

    public void skipRawBytes(int i10) throws IOException {
        int i11 = this.f31784c;
        int i12 = this.f31786e;
        if (i10 > i11 - i12 || i10 < 0) {
            g(i10);
        } else {
            this.f31786e = i12 + i10;
        }
    }

    public <T extends n> T readMessage(p pVar, f fVar) throws IOException {
        int rawVarint32 = readRawVarint32();
        if (this.f31792k < this.f31793l) {
            int iPushLimit = pushLimit(rawVarint32);
            this.f31792k++;
            T t10 = (T) pVar.parsePartialFrom(this, fVar);
            checkLastTagWas(0);
            this.f31792k--;
            popLimit(iPushLimit);
            return t10;
        }
        throw InvalidProtocolBufferException.recursionLimitExceeded();
    }

    public e(m mVar) {
        this.f31789h = false;
        this.f31791j = Integer.MAX_VALUE;
        this.f31793l = 64;
        this.f31794m = androidx.core.view.accessibility.b.TYPE_VIEW_TARGETED_BY_SCROLL;
        this.f31782a = mVar.bytes;
        int offsetIntoBytes = mVar.getOffsetIntoBytes();
        this.f31786e = offsetIntoBytes;
        this.f31784c = offsetIntoBytes + mVar.size();
        this.f31790i = -this.f31786e;
        this.f31787f = null;
        this.f31783b = true;
    }

    public static int readRawVarint32(int i10, InputStream inputStream) throws IOException {
        if ((i10 & 128) == 0) {
            return i10;
        }
        int i11 = i10 & 127;
        int i12 = 7;
        while (i12 < 32) {
            int i13 = inputStream.read();
            if (i13 == -1) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            i11 |= (i13 & 127) << i12;
            if ((i13 & 128) == 0) {
                return i11;
            }
            i12 += 7;
        }
        while (i12 < 64) {
            int i14 = inputStream.read();
            if (i14 == -1) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if ((i14 & 128) == 0) {
                return i11;
            }
            i12 += 7;
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }
}
