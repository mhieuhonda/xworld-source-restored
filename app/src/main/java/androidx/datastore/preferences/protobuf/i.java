package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.t0;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile int f13378f = 100;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f13382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f13383e;

    public static final class b extends i {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final byte[] f13384g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f13385h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f13386i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f13387j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f13388k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f13389l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f13390m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f13391n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f13392o;

        @Override // androidx.datastore.preferences.protobuf.i
        public void checkLastTagWas(int i10) throws InvalidProtocolBufferException {
            if (this.f13390m != i10) {
                throw InvalidProtocolBufferException.invalidEndTag();
            }
        }

        public long e() throws IOException {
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

        @Override // androidx.datastore.preferences.protobuf.i
        public void enableAliasing(boolean z10) {
            this.f13391n = z10;
        }

        public final void f() {
            int i10 = this.f13386i + this.f13387j;
            this.f13386i = i10;
            int i11 = i10 - this.f13389l;
            int i12 = this.f13392o;
            if (i11 <= i12) {
                this.f13387j = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f13387j = i13;
            this.f13386i = i10 - i13;
        }

        public final void g() throws InvalidProtocolBufferException {
            if (this.f13386i - this.f13388k >= 10) {
                h();
            } else {
                i();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int getBytesUntilLimit() {
            int i10 = this.f13392o;
            if (i10 == Integer.MAX_VALUE) {
                return -1;
            }
            return i10 - getTotalBytesRead();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int getLastTag() {
            return this.f13390m;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int getTotalBytesRead() {
            return this.f13388k - this.f13389l;
        }

        public final void h() throws InvalidProtocolBufferException {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.f13384g;
                int i11 = this.f13388k;
                this.f13388k = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        public final void i() throws InvalidProtocolBufferException {
            for (int i10 = 0; i10 < 10; i10++) {
                if (readRawByte() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public boolean isAtEnd() throws IOException {
            return this.f13388k == this.f13386i;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public void popLimit(int i10) {
            this.f13392o = i10;
            f();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int pushLimit(int i10) throws InvalidProtocolBufferException {
            if (i10 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int totalBytesRead = i10 + getTotalBytesRead();
            if (totalBytesRead < 0) {
                throw InvalidProtocolBufferException.parseFailure();
            }
            int i11 = this.f13392o;
            if (totalBytesRead > i11) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f13392o = totalBytesRead;
            f();
            return i11;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public boolean readBool() throws IOException {
            return readRawVarint64() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public byte[] readByteArray() throws IOException {
            return readRawBytes(readRawVarint32());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public ByteBuffer readByteBuffer() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                int i10 = this.f13386i;
                int i11 = this.f13388k;
                if (rawVarint32 <= i10 - i11) {
                    ByteBuffer byteBufferWrap = (this.f13385h || !this.f13391n) ? ByteBuffer.wrap(Arrays.copyOfRange(this.f13384g, i11, i11 + rawVarint32)) : ByteBuffer.wrap(this.f13384g, i11, rawVarint32).slice();
                    this.f13388k += rawVarint32;
                    return byteBufferWrap;
                }
            }
            if (rawVarint32 == 0) {
                return y.EMPTY_BYTE_BUFFER;
            }
            if (rawVarint32 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public ByteString readBytes() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                int i10 = this.f13386i;
                int i11 = this.f13388k;
                if (rawVarint32 <= i10 - i11) {
                    ByteString byteStringWrap = (this.f13385h && this.f13391n) ? ByteString.wrap(this.f13384g, i11, rawVarint32) : ByteString.copyFrom(this.f13384g, i11, rawVarint32);
                    this.f13388k += rawVarint32;
                    return byteStringWrap;
                }
            }
            return rawVarint32 == 0 ? ByteString.EMPTY : ByteString.wrap(readRawBytes(rawVarint32));
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readEnum() throws IOException {
            return readRawVarint32();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long readFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public void readGroup(int i10, t0.a aVar, o oVar) throws IOException {
            checkRecursionLimit();
            this.f13379a++;
            aVar.mergeFrom(this, oVar);
            checkLastTagWas(WireFormat.a(i10, 4));
            this.f13379a--;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long readInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public void readMessage(t0.a aVar, o oVar) throws IOException {
            int rawVarint32 = readRawVarint32();
            checkRecursionLimit();
            int iPushLimit = pushLimit(rawVarint32);
            this.f13379a++;
            aVar.mergeFrom(this, oVar);
            checkLastTagWas(0);
            this.f13379a--;
            if (getBytesUntilLimit() != 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            popLimit(iPushLimit);
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public byte readRawByte() throws IOException {
            int i10 = this.f13388k;
            if (i10 == this.f13386i) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.f13384g;
            this.f13388k = i10 + 1;
            return bArr[i10];
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public byte[] readRawBytes(int i10) throws IOException {
            if (i10 > 0) {
                int i11 = this.f13386i;
                int i12 = this.f13388k;
                if (i10 <= i11 - i12) {
                    int i13 = i10 + i12;
                    this.f13388k = i13;
                    return Arrays.copyOfRange(this.f13384g, i12, i13);
                }
            }
            if (i10 > 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i10 == 0) {
                return y.EMPTY_BYTE_ARRAY;
            }
            throw InvalidProtocolBufferException.negativeSize();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readRawLittleEndian32() throws IOException {
            int i10 = this.f13388k;
            if (this.f13386i - i10 < 4) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.f13384g;
            this.f13388k = i10 + 4;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long readRawLittleEndian64() throws IOException {
            int i10 = this.f13388k;
            if (this.f13386i - i10 < 8) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.f13384g;
            this.f13388k = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readRawVarint32() throws IOException {
            int i10;
            int i11 = this.f13388k;
            int i12 = this.f13386i;
            if (i12 != i11) {
                byte[] bArr = this.f13384g;
                int i13 = i11 + 1;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f13388k = i13;
                    return b10;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i11 + 2;
                    int i15 = (bArr[i13] << 7) ^ b10;
                    if (i15 < 0) {
                        i10 = i15 ^ (-128);
                    } else {
                        int i16 = i11 + 3;
                        int i17 = (bArr[i14] << Ascii.SO) ^ i15;
                        if (i17 >= 0) {
                            i10 = i17 ^ 16256;
                        } else {
                            int i18 = i11 + 4;
                            int i19 = i17 ^ (bArr[i16] << Ascii.NAK);
                            if (i19 < 0) {
                                i10 = (-2080896) ^ i19;
                            } else {
                                i16 = i11 + 5;
                                byte b11 = bArr[i18];
                                int i20 = (i19 ^ (b11 << Ascii.FS)) ^ 266354560;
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
                    this.f13388k = i14;
                    return i10;
                }
            }
            return (int) e();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long readRawVarint64() throws IOException {
            long j10;
            long j11;
            long j12;
            long j13;
            int i10 = this.f13388k;
            int i11 = this.f13386i;
            if (i11 != i10) {
                byte[] bArr = this.f13384g;
                int i12 = i10 + 1;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f13388k = i12;
                    return b10;
                }
                if (i11 - i12 >= 9) {
                    int i13 = i10 + 2;
                    int i14 = (bArr[i12] << 7) ^ b10;
                    if (i14 < 0) {
                        j10 = i14 ^ (-128);
                    } else {
                        int i15 = i10 + 3;
                        int i16 = (bArr[i13] << Ascii.SO) ^ i14;
                        if (i16 >= 0) {
                            j10 = i16 ^ 16256;
                            i13 = i15;
                        } else {
                            int i17 = i10 + 4;
                            int i18 = i16 ^ (bArr[i15] << Ascii.NAK);
                            if (i18 < 0) {
                                j13 = (-2080896) ^ i18;
                            } else {
                                long j14 = i18;
                                i13 = i10 + 5;
                                long j15 = j14 ^ (((long) bArr[i17]) << 28);
                                if (j15 >= 0) {
                                    j12 = 266354560;
                                } else {
                                    i17 = i10 + 6;
                                    long j16 = j15 ^ (((long) bArr[i13]) << 35);
                                    if (j16 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        i13 = i10 + 7;
                                        j15 = j16 ^ (((long) bArr[i17]) << 42);
                                        if (j15 >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            i17 = i10 + 8;
                                            j16 = j15 ^ (((long) bArr[i13]) << 49);
                                            if (j16 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                i13 = i10 + 9;
                                                long j17 = (j16 ^ (((long) bArr[i17]) << 56)) ^ 71499008037633920L;
                                                if (j17 < 0) {
                                                    int i19 = i10 + 10;
                                                    if (bArr[i13] >= 0) {
                                                        i13 = i19;
                                                    }
                                                }
                                                j10 = j17;
                                            }
                                        }
                                    }
                                    j13 = j11 ^ j16;
                                }
                                j10 = j12 ^ j15;
                            }
                            i13 = i17;
                            j10 = j13;
                        }
                    }
                    this.f13388k = i13;
                    return j10;
                }
            }
            return e();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readSFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long readSFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readSInt32() throws IOException {
            return i.decodeZigZag32(readRawVarint32());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long readSInt64() throws IOException {
            return i.decodeZigZag64(readRawVarint64());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public String readString() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                int i10 = this.f13386i;
                int i11 = this.f13388k;
                if (rawVarint32 <= i10 - i11) {
                    String str = new String(this.f13384g, i11, rawVarint32, y.f13595b);
                    this.f13388k += rawVarint32;
                    return str;
                }
            }
            if (rawVarint32 == 0) {
                return "";
            }
            if (rawVarint32 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public String readStringRequireUtf8() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                int i10 = this.f13386i;
                int i11 = this.f13388k;
                if (rawVarint32 <= i10 - i11) {
                    String strH = Utf8.h(this.f13384g, i11, rawVarint32);
                    this.f13388k += rawVarint32;
                    return strH;
                }
            }
            if (rawVarint32 == 0) {
                return "";
            }
            if (rawVarint32 <= 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readTag() throws IOException {
            if (isAtEnd()) {
                this.f13390m = 0;
                return 0;
            }
            int rawVarint32 = readRawVarint32();
            this.f13390m = rawVarint32;
            if (WireFormat.getTagFieldNumber(rawVarint32) != 0) {
                return this.f13390m;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readUInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long readUInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        @Deprecated
        public void readUnknownGroup(int i10, t0.a aVar) throws IOException {
            readGroup(i10, aVar, o.getEmptyRegistry());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public void resetSizeCounter() {
            this.f13389l = this.f13388k;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public boolean skipField(int i10) throws IOException {
            int tagWireType = WireFormat.getTagWireType(i10);
            if (tagWireType == 0) {
                g();
                return true;
            }
            if (tagWireType == 1) {
                skipRawBytes(8);
                return true;
            }
            if (tagWireType == 2) {
                skipRawBytes(readRawVarint32());
                return true;
            }
            if (tagWireType == 3) {
                skipMessage();
                checkLastTagWas(WireFormat.a(WireFormat.getTagFieldNumber(i10), 4));
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            skipRawBytes(4);
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public void skipRawBytes(int i10) throws IOException {
            if (i10 >= 0) {
                int i11 = this.f13386i;
                int i12 = this.f13388k;
                if (i10 <= i11 - i12) {
                    this.f13388k = i12 + i10;
                    return;
                }
            }
            if (i10 >= 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            throw InvalidProtocolBufferException.negativeSize();
        }

        public b(byte[] bArr, int i10, int i11, boolean z10) {
            super();
            this.f13392o = Integer.MAX_VALUE;
            this.f13384g = bArr;
            this.f13386i = i11 + i10;
            this.f13388k = i10;
            this.f13389l = i10;
            this.f13385h = z10;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public <T extends t0> T readGroup(int i10, c1 c1Var, o oVar) throws IOException {
            checkRecursionLimit();
            this.f13379a++;
            T t10 = (T) c1Var.parsePartialFrom(this, oVar);
            checkLastTagWas(WireFormat.a(i10, 4));
            this.f13379a--;
            return t10;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public boolean skipField(int i10, CodedOutputStream codedOutputStream) throws IOException {
            int tagWireType = WireFormat.getTagWireType(i10);
            if (tagWireType == 0) {
                long int64 = readInt64();
                codedOutputStream.writeUInt32NoTag(i10);
                codedOutputStream.writeUInt64NoTag(int64);
                return true;
            }
            if (tagWireType == 1) {
                long rawLittleEndian64 = readRawLittleEndian64();
                codedOutputStream.writeUInt32NoTag(i10);
                codedOutputStream.writeFixed64NoTag(rawLittleEndian64);
                return true;
            }
            if (tagWireType == 2) {
                ByteString bytes = readBytes();
                codedOutputStream.writeUInt32NoTag(i10);
                codedOutputStream.writeBytesNoTag(bytes);
                return true;
            }
            if (tagWireType == 3) {
                codedOutputStream.writeUInt32NoTag(i10);
                skipMessage(codedOutputStream);
                int iA = WireFormat.a(WireFormat.getTagFieldNumber(i10), 4);
                checkLastTagWas(iA);
                codedOutputStream.writeUInt32NoTag(iA);
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType == 5) {
                int rawLittleEndian32 = readRawLittleEndian32();
                codedOutputStream.writeUInt32NoTag(i10);
                codedOutputStream.writeFixed32NoTag(rawLittleEndian32);
                return true;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public <T extends t0> T readMessage(c1 c1Var, o oVar) throws IOException {
            int rawVarint32 = readRawVarint32();
            checkRecursionLimit();
            int iPushLimit = pushLimit(rawVarint32);
            this.f13379a++;
            T t10 = (T) c1Var.parsePartialFrom(this, oVar);
            checkLastTagWas(0);
            this.f13379a--;
            if (getBytesUntilLimit() == 0) {
                popLimit(iPushLimit);
                return t10;
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    public static final class c extends i {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Iterable f13393g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Iterator f13394h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public ByteBuffer f13395i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final boolean f13396j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f13397k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f13398l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f13399m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f13400n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f13401o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f13402p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f13403q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public long f13404r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public long f13405s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public long f13406t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public long f13407u;

        private void i() {
            int i10 = this.f13398l + this.f13399m;
            this.f13398l = i10;
            int i11 = i10 - this.f13403q;
            int i12 = this.f13400n;
            if (i11 <= i12) {
                this.f13399m = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f13399m = i13;
            this.f13398l = i10 - i13;
        }

        private void k() throws InvalidProtocolBufferException {
            for (int i10 = 0; i10 < 10; i10++) {
                if (readRawByte() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public void checkLastTagWas(int i10) throws InvalidProtocolBufferException {
            if (this.f13401o != i10) {
                throw InvalidProtocolBufferException.invalidEndTag();
            }
        }

        public final long e() {
            return this.f13407u - this.f13404r;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public void enableAliasing(boolean z10) {
            this.f13397k = z10;
        }

        public final void f() throws InvalidProtocolBufferException {
            if (!this.f13394h.hasNext()) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            m();
        }

        public final void g(byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException {
            if (i11 < 0 || i11 > j()) {
                if (i11 > 0) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                if (i11 != 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                return;
            }
            int i12 = i11;
            while (i12 > 0) {
                if (e() == 0) {
                    f();
                }
                int iMin = Math.min(i12, (int) e());
                long j10 = iMin;
                r1.p(this.f13404r, bArr, (i11 - i12) + i10, j10);
                i12 -= iMin;
                this.f13404r += j10;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int getBytesUntilLimit() {
            int i10 = this.f13400n;
            if (i10 == Integer.MAX_VALUE) {
                return -1;
            }
            return i10 - getTotalBytesRead();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int getLastTag() {
            return this.f13401o;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int getTotalBytesRead() {
            return (int) ((((long) (this.f13402p - this.f13403q)) + this.f13404r) - this.f13405s);
        }

        public long h() throws IOException {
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

        @Override // androidx.datastore.preferences.protobuf.i
        public boolean isAtEnd() throws IOException {
            return (((long) this.f13402p) + this.f13404r) - this.f13405s == ((long) this.f13398l);
        }

        public final int j() {
            return (int) ((((long) (this.f13398l - this.f13402p)) - this.f13404r) + this.f13405s);
        }

        public final ByteBuffer l(int i10, int i11) {
            int iPosition = this.f13395i.position();
            int iLimit = this.f13395i.limit();
            ByteBuffer byteBuffer = this.f13395i;
            try {
                try {
                    byteBuffer.position(i10);
                    byteBuffer.limit(i11);
                    return this.f13395i.slice();
                } catch (IllegalArgumentException unused) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
            } finally {
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
            }
        }

        public final void m() {
            ByteBuffer byteBuffer = (ByteBuffer) this.f13394h.next();
            this.f13395i = byteBuffer;
            this.f13402p += (int) (this.f13404r - this.f13405s);
            long jPosition = byteBuffer.position();
            this.f13404r = jPosition;
            this.f13405s = jPosition;
            this.f13407u = this.f13395i.limit();
            long jK = r1.k(this.f13395i);
            this.f13406t = jK;
            this.f13404r += jK;
            this.f13405s += jK;
            this.f13407u += jK;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public void popLimit(int i10) {
            this.f13400n = i10;
            i();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int pushLimit(int i10) throws InvalidProtocolBufferException {
            if (i10 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int totalBytesRead = i10 + getTotalBytesRead();
            int i11 = this.f13400n;
            if (totalBytesRead > i11) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f13400n = totalBytesRead;
            i();
            return i11;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public boolean readBool() throws IOException {
            return readRawVarint64() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public byte[] readByteArray() throws IOException {
            return readRawBytes(readRawVarint32());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public ByteBuffer readByteBuffer() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                long j10 = rawVarint32;
                if (j10 <= e()) {
                    if (this.f13396j || !this.f13397k) {
                        byte[] bArr = new byte[rawVarint32];
                        r1.p(this.f13404r, bArr, 0L, j10);
                        this.f13404r += j10;
                        return ByteBuffer.wrap(bArr);
                    }
                    long j11 = this.f13404r + j10;
                    this.f13404r = j11;
                    long j12 = this.f13406t;
                    return l((int) ((j11 - j12) - j10), (int) (j11 - j12));
                }
            }
            if (rawVarint32 > 0 && rawVarint32 <= j()) {
                byte[] bArr2 = new byte[rawVarint32];
                g(bArr2, 0, rawVarint32);
                return ByteBuffer.wrap(bArr2);
            }
            if (rawVarint32 == 0) {
                return y.EMPTY_BYTE_BUFFER;
            }
            if (rawVarint32 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public ByteString readBytes() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                long j10 = rawVarint32;
                long j11 = this.f13407u;
                long j12 = this.f13404r;
                if (j10 <= j11 - j12) {
                    if (this.f13396j && this.f13397k) {
                        int i10 = (int) (j12 - this.f13406t);
                        ByteString byteStringWrap = ByteString.wrap(l(i10, rawVarint32 + i10));
                        this.f13404r += j10;
                        return byteStringWrap;
                    }
                    byte[] bArr = new byte[rawVarint32];
                    r1.p(j12, bArr, 0L, j10);
                    this.f13404r += j10;
                    return ByteString.wrap(bArr);
                }
            }
            if (rawVarint32 <= 0 || rawVarint32 > j()) {
                if (rawVarint32 == 0) {
                    return ByteString.EMPTY;
                }
                if (rawVarint32 < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (!this.f13396j || !this.f13397k) {
                byte[] bArr2 = new byte[rawVarint32];
                g(bArr2, 0, rawVarint32);
                return ByteString.wrap(bArr2);
            }
            ArrayList arrayList = new ArrayList();
            while (rawVarint32 > 0) {
                if (e() == 0) {
                    f();
                }
                int iMin = Math.min(rawVarint32, (int) e());
                int i11 = (int) (this.f13404r - this.f13406t);
                arrayList.add(ByteString.wrap(l(i11, i11 + iMin)));
                rawVarint32 -= iMin;
                this.f13404r += (long) iMin;
            }
            return ByteString.copyFrom(arrayList);
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readEnum() throws IOException {
            return readRawVarint32();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long readFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public void readGroup(int i10, t0.a aVar, o oVar) throws IOException {
            checkRecursionLimit();
            this.f13379a++;
            aVar.mergeFrom(this, oVar);
            checkLastTagWas(WireFormat.a(i10, 4));
            this.f13379a--;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long readInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public void readMessage(t0.a aVar, o oVar) throws IOException {
            int rawVarint32 = readRawVarint32();
            checkRecursionLimit();
            int iPushLimit = pushLimit(rawVarint32);
            this.f13379a++;
            aVar.mergeFrom(this, oVar);
            checkLastTagWas(0);
            this.f13379a--;
            if (getBytesUntilLimit() != 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            popLimit(iPushLimit);
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public byte readRawByte() throws IOException {
            if (e() == 0) {
                f();
            }
            long j10 = this.f13404r;
            this.f13404r = 1 + j10;
            return r1.x(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public byte[] readRawBytes(int i10) throws IOException {
            if (i10 >= 0) {
                long j10 = i10;
                if (j10 <= e()) {
                    byte[] bArr = new byte[i10];
                    r1.p(this.f13404r, bArr, 0L, j10);
                    this.f13404r += j10;
                    return bArr;
                }
            }
            if (i10 >= 0 && i10 <= j()) {
                byte[] bArr2 = new byte[i10];
                g(bArr2, 0, i10);
                return bArr2;
            }
            if (i10 > 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i10 == 0) {
                return y.EMPTY_BYTE_ARRAY;
            }
            throw InvalidProtocolBufferException.negativeSize();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readRawLittleEndian32() throws IOException {
            if (e() < 4) {
                return (readRawByte() & 255) | ((readRawByte() & 255) << 8) | ((readRawByte() & 255) << 16) | ((readRawByte() & 255) << 24);
            }
            long j10 = this.f13404r;
            this.f13404r = 4 + j10;
            return ((r1.x(j10 + 3) & 255) << 24) | (r1.x(j10) & 255) | ((r1.x(1 + j10) & 255) << 8) | ((r1.x(2 + j10) & 255) << 16);
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long readRawLittleEndian64() throws IOException {
            char c10;
            long rawByte;
            byte rawByte2;
            if (e() >= 8) {
                long j10 = this.f13404r;
                this.f13404r = 8 + j10;
                c10 = '8';
                rawByte = (((long) r1.x(j10)) & 255) | ((((long) r1.x(1 + j10)) & 255) << 8) | ((((long) r1.x(2 + j10)) & 255) << 16) | ((((long) r1.x(3 + j10)) & 255) << 24) | ((((long) r1.x(4 + j10)) & 255) << 32) | ((((long) r1.x(5 + j10)) & 255) << 40) | ((((long) r1.x(6 + j10)) & 255) << 48);
                rawByte2 = r1.x(j10 + 7);
            } else {
                c10 = '8';
                rawByte = (((long) readRawByte()) & 255) | ((((long) readRawByte()) & 255) << 8) | ((((long) readRawByte()) & 255) << 16) | ((((long) readRawByte()) & 255) << 24) | ((((long) readRawByte()) & 255) << 32) | ((((long) readRawByte()) & 255) << 40) | ((((long) readRawByte()) & 255) << 48);
                rawByte2 = readRawByte();
            }
            return rawByte | ((((long) rawByte2) & 255) << c10);
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readRawVarint32() throws IOException {
            int i10;
            long j10 = this.f13404r;
            if (this.f13407u != j10) {
                long j11 = j10 + 1;
                byte bX = r1.x(j10);
                if (bX >= 0) {
                    this.f13404r++;
                    return bX;
                }
                if (this.f13407u - this.f13404r >= 10) {
                    long j12 = 2 + j10;
                    int iX = (r1.x(j11) << 7) ^ bX;
                    if (iX < 0) {
                        i10 = iX ^ (-128);
                    } else {
                        long j13 = 3 + j10;
                        int iX2 = (r1.x(j12) << Ascii.SO) ^ iX;
                        if (iX2 >= 0) {
                            i10 = iX2 ^ 16256;
                        } else {
                            long j14 = 4 + j10;
                            int iX3 = iX2 ^ (r1.x(j13) << Ascii.NAK);
                            if (iX3 < 0) {
                                i10 = (-2080896) ^ iX3;
                            } else {
                                j13 = 5 + j10;
                                byte bX2 = r1.x(j14);
                                int i11 = (iX3 ^ (bX2 << Ascii.FS)) ^ 266354560;
                                if (bX2 < 0) {
                                    j14 = 6 + j10;
                                    if (r1.x(j13) < 0) {
                                        j13 = 7 + j10;
                                        if (r1.x(j14) < 0) {
                                            j14 = 8 + j10;
                                            if (r1.x(j13) < 0) {
                                                j13 = 9 + j10;
                                                if (r1.x(j14) < 0) {
                                                    long j15 = j10 + 10;
                                                    if (r1.x(j13) >= 0) {
                                                        i10 = i11;
                                                        j12 = j15;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i10 = i11;
                                }
                                i10 = i11;
                            }
                            j12 = j14;
                        }
                        j12 = j13;
                    }
                    this.f13404r = j12;
                    return i10;
                }
            }
            return (int) h();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long readRawVarint64() throws IOException {
            long j10;
            long j11;
            long j12;
            long j13 = this.f13404r;
            if (this.f13407u != j13) {
                long j14 = j13 + 1;
                byte bX = r1.x(j13);
                if (bX >= 0) {
                    this.f13404r++;
                    return bX;
                }
                if (this.f13407u - this.f13404r >= 10) {
                    long j15 = 2 + j13;
                    int iX = (r1.x(j14) << 7) ^ bX;
                    if (iX < 0) {
                        j10 = iX ^ (-128);
                    } else {
                        long j16 = 3 + j13;
                        int iX2 = (r1.x(j15) << Ascii.SO) ^ iX;
                        if (iX2 >= 0) {
                            j10 = iX2 ^ 16256;
                            j15 = j16;
                        } else {
                            long j17 = 4 + j13;
                            int iX3 = iX2 ^ (r1.x(j16) << Ascii.NAK);
                            if (iX3 < 0) {
                                j10 = (-2080896) ^ iX3;
                                j15 = j17;
                            } else {
                                long j18 = 5 + j13;
                                long jX = (((long) r1.x(j17)) << 28) ^ ((long) iX3);
                                if (jX >= 0) {
                                    j12 = 266354560;
                                } else {
                                    long j19 = 6 + j13;
                                    long jX2 = jX ^ (((long) r1.x(j18)) << 35);
                                    if (jX2 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        j18 = 7 + j13;
                                        jX = jX2 ^ (((long) r1.x(j19)) << 42);
                                        if (jX >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            j19 = 8 + j13;
                                            jX2 = jX ^ (((long) r1.x(j18)) << 49);
                                            if (jX2 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                j18 = 9 + j13;
                                                long jX3 = (jX2 ^ (((long) r1.x(j19)) << 56)) ^ 71499008037633920L;
                                                if (jX3 < 0) {
                                                    long j20 = j13 + 10;
                                                    if (r1.x(j18) >= 0) {
                                                        j15 = j20;
                                                        j10 = jX3;
                                                    }
                                                } else {
                                                    j10 = jX3;
                                                    j15 = j18;
                                                }
                                            }
                                        }
                                    }
                                    j10 = j11 ^ jX2;
                                    j15 = j19;
                                }
                                j10 = j12 ^ jX;
                                j15 = j18;
                            }
                        }
                    }
                    this.f13404r = j15;
                    return j10;
                }
            }
            return h();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readSFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long readSFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readSInt32() throws IOException {
            return i.decodeZigZag32(readRawVarint32());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long readSInt64() throws IOException {
            return i.decodeZigZag64(readRawVarint64());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public String readString() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                long j10 = rawVarint32;
                long j11 = this.f13407u;
                long j12 = this.f13404r;
                if (j10 <= j11 - j12) {
                    byte[] bArr = new byte[rawVarint32];
                    r1.p(j12, bArr, 0L, j10);
                    String str = new String(bArr, y.f13595b);
                    this.f13404r += j10;
                    return str;
                }
            }
            if (rawVarint32 > 0 && rawVarint32 <= j()) {
                byte[] bArr2 = new byte[rawVarint32];
                g(bArr2, 0, rawVarint32);
                return new String(bArr2, y.f13595b);
            }
            if (rawVarint32 == 0) {
                return "";
            }
            if (rawVarint32 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public String readStringRequireUtf8() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                long j10 = rawVarint32;
                long j11 = this.f13407u;
                long j12 = this.f13404r;
                if (j10 <= j11 - j12) {
                    String strG = Utf8.g(this.f13395i, (int) (j12 - this.f13405s), rawVarint32);
                    this.f13404r += j10;
                    return strG;
                }
            }
            if (rawVarint32 >= 0 && rawVarint32 <= j()) {
                byte[] bArr = new byte[rawVarint32];
                g(bArr, 0, rawVarint32);
                return Utf8.h(bArr, 0, rawVarint32);
            }
            if (rawVarint32 == 0) {
                return "";
            }
            if (rawVarint32 <= 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readTag() throws IOException {
            if (isAtEnd()) {
                this.f13401o = 0;
                return 0;
            }
            int rawVarint32 = readRawVarint32();
            this.f13401o = rawVarint32;
            if (WireFormat.getTagFieldNumber(rawVarint32) != 0) {
                return this.f13401o;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readUInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long readUInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        @Deprecated
        public void readUnknownGroup(int i10, t0.a aVar) throws IOException {
            readGroup(i10, aVar, o.getEmptyRegistry());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public void resetSizeCounter() {
            this.f13403q = (int) ((((long) this.f13402p) + this.f13404r) - this.f13405s);
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public boolean skipField(int i10) throws IOException {
            int tagWireType = WireFormat.getTagWireType(i10);
            if (tagWireType == 0) {
                k();
                return true;
            }
            if (tagWireType == 1) {
                skipRawBytes(8);
                return true;
            }
            if (tagWireType == 2) {
                skipRawBytes(readRawVarint32());
                return true;
            }
            if (tagWireType == 3) {
                skipMessage();
                checkLastTagWas(WireFormat.a(WireFormat.getTagFieldNumber(i10), 4));
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            skipRawBytes(4);
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public void skipRawBytes(int i10) throws IOException {
            if (i10 < 0 || i10 > (((long) (this.f13398l - this.f13402p)) - this.f13404r) + this.f13405s) {
                if (i10 >= 0) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                throw InvalidProtocolBufferException.negativeSize();
            }
            while (i10 > 0) {
                if (e() == 0) {
                    f();
                }
                int iMin = Math.min(i10, (int) e());
                i10 -= iMin;
                this.f13404r += (long) iMin;
            }
        }

        public c(Iterable iterable, int i10, boolean z10) {
            super();
            this.f13400n = Integer.MAX_VALUE;
            this.f13398l = i10;
            this.f13393g = iterable;
            this.f13394h = iterable.iterator();
            this.f13396j = z10;
            this.f13402p = 0;
            this.f13403q = 0;
            if (i10 != 0) {
                m();
                return;
            }
            this.f13395i = y.EMPTY_BYTE_BUFFER;
            this.f13404r = 0L;
            this.f13405s = 0L;
            this.f13407u = 0L;
            this.f13406t = 0L;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public <T extends t0> T readGroup(int i10, c1 c1Var, o oVar) throws IOException {
            checkRecursionLimit();
            this.f13379a++;
            T t10 = (T) c1Var.parsePartialFrom(this, oVar);
            checkLastTagWas(WireFormat.a(i10, 4));
            this.f13379a--;
            return t10;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public boolean skipField(int i10, CodedOutputStream codedOutputStream) throws IOException {
            int tagWireType = WireFormat.getTagWireType(i10);
            if (tagWireType == 0) {
                long int64 = readInt64();
                codedOutputStream.writeUInt32NoTag(i10);
                codedOutputStream.writeUInt64NoTag(int64);
                return true;
            }
            if (tagWireType == 1) {
                long rawLittleEndian64 = readRawLittleEndian64();
                codedOutputStream.writeUInt32NoTag(i10);
                codedOutputStream.writeFixed64NoTag(rawLittleEndian64);
                return true;
            }
            if (tagWireType == 2) {
                ByteString bytes = readBytes();
                codedOutputStream.writeUInt32NoTag(i10);
                codedOutputStream.writeBytesNoTag(bytes);
                return true;
            }
            if (tagWireType == 3) {
                codedOutputStream.writeUInt32NoTag(i10);
                skipMessage(codedOutputStream);
                int iA = WireFormat.a(WireFormat.getTagFieldNumber(i10), 4);
                checkLastTagWas(iA);
                codedOutputStream.writeUInt32NoTag(iA);
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType == 5) {
                int rawLittleEndian32 = readRawLittleEndian32();
                codedOutputStream.writeUInt32NoTag(i10);
                codedOutputStream.writeFixed32NoTag(rawLittleEndian32);
                return true;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public <T extends t0> T readMessage(c1 c1Var, o oVar) throws IOException {
            int rawVarint32 = readRawVarint32();
            checkRecursionLimit();
            int iPushLimit = pushLimit(rawVarint32);
            this.f13379a++;
            T t10 = (T) c1Var.parsePartialFrom(this, oVar);
            checkLastTagWas(0);
            this.f13379a--;
            if (getBytesUntilLimit() == 0) {
                popLimit(iPushLimit);
                return t10;
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    public static final class d extends i {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final InputStream f13408g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final byte[] f13409h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f13410i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f13411j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f13412k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f13413l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f13414m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f13415n;

        public static int e(InputStream inputStream) throws InvalidProtocolBufferException {
            try {
                return inputStream.available();
            } catch (InvalidProtocolBufferException e10) {
                e10.setThrownFromInputStream();
                throw e10;
            }
        }

        public static int f(InputStream inputStream, byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException {
            try {
                return inputStream.read(bArr, i10, i11);
            } catch (InvalidProtocolBufferException e10) {
                e10.setThrownFromInputStream();
                throw e10;
            }
        }

        private void l() {
            int i10 = this.f13410i + this.f13411j;
            this.f13410i = i10;
            int i11 = this.f13414m + i10;
            int i12 = this.f13415n;
            if (i11 <= i12) {
                this.f13411j = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f13411j = i13;
            this.f13410i = i10 - i13;
        }

        public static long n(InputStream inputStream, long j10) throws InvalidProtocolBufferException {
            try {
                return inputStream.skip(j10);
            } catch (InvalidProtocolBufferException e10) {
                e10.setThrownFromInputStream();
                throw e10;
            }
        }

        private void p() throws InvalidProtocolBufferException {
            if (this.f13410i - this.f13412k >= 10) {
                q();
            } else {
                r();
            }
        }

        private void q() throws InvalidProtocolBufferException {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.f13409h;
                int i11 = this.f13412k;
                this.f13412k = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void r() throws InvalidProtocolBufferException {
            for (int i10 = 0; i10 < 10; i10++) {
                if (readRawByte() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public void checkLastTagWas(int i10) throws InvalidProtocolBufferException {
            if (this.f13413l != i10) {
                throw InvalidProtocolBufferException.invalidEndTag();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public void enableAliasing(boolean z10) {
        }

        public final ByteString g(int i10) throws IOException {
            byte[] bArrI = i(i10);
            if (bArrI != null) {
                return ByteString.copyFrom(bArrI);
            }
            int i11 = this.f13412k;
            int i12 = this.f13410i;
            int length = i12 - i11;
            this.f13414m += i12;
            this.f13412k = 0;
            this.f13410i = 0;
            List<byte[]> listJ = j(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f13409h, i11, bArr, 0, length);
            for (byte[] bArr2 : listJ) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return ByteString.wrap(bArr);
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int getBytesUntilLimit() {
            int i10 = this.f13415n;
            if (i10 == Integer.MAX_VALUE) {
                return -1;
            }
            return i10 - (this.f13414m + this.f13412k);
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int getLastTag() {
            return this.f13413l;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int getTotalBytesRead() {
            return this.f13414m + this.f13412k;
        }

        public final byte[] h(int i10, boolean z10) throws IOException {
            byte[] bArrI = i(i10);
            if (bArrI != null) {
                return z10 ? (byte[]) bArrI.clone() : bArrI;
            }
            int i11 = this.f13412k;
            int i12 = this.f13410i;
            int length = i12 - i11;
            this.f13414m += i12;
            this.f13412k = 0;
            this.f13410i = 0;
            List<byte[]> listJ = j(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f13409h, i11, bArr, 0, length);
            for (byte[] bArr2 : listJ) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        public final byte[] i(int i10) throws IOException {
            if (i10 == 0) {
                return y.EMPTY_BYTE_ARRAY;
            }
            if (i10 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int i11 = this.f13414m;
            int i12 = this.f13412k;
            int i13 = i11 + i12 + i10;
            if (i13 - this.f13381c > 0) {
                throw InvalidProtocolBufferException.sizeLimitExceeded();
            }
            int i14 = this.f13415n;
            if (i13 > i14) {
                skipRawBytes((i14 - i11) - i12);
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            int i15 = this.f13410i - i12;
            int i16 = i10 - i15;
            if (i16 >= 4096 && i16 > e(this.f13408g)) {
                return null;
            }
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f13409h, this.f13412k, bArr, 0, i15);
            this.f13414m += this.f13410i;
            this.f13412k = 0;
            this.f13410i = 0;
            while (i15 < i10) {
                int iF = f(this.f13408g, bArr, i15, i10 - i15);
                if (iF == -1) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                this.f13414m += iF;
                i15 += iF;
            }
            return bArr;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public boolean isAtEnd() throws IOException {
            return this.f13412k == this.f13410i && !s(1);
        }

        public final List j(int i10) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i10 > 0) {
                int iMin = Math.min(i10, 4096);
                byte[] bArr = new byte[iMin];
                int i11 = 0;
                while (i11 < iMin) {
                    int i12 = this.f13408g.read(bArr, i11, iMin - i11);
                    if (i12 == -1) {
                        throw InvalidProtocolBufferException.truncatedMessage();
                    }
                    this.f13414m += i12;
                    i11 += i12;
                }
                i10 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        public long k() throws IOException {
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

        public final void m(int i10) throws InvalidProtocolBufferException {
            if (s(i10)) {
                return;
            }
            if (i10 <= (this.f13381c - this.f13414m) - this.f13412k) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            throw InvalidProtocolBufferException.sizeLimitExceeded();
        }

        public final void o(int i10) throws IOException {
            if (i10 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int i11 = this.f13414m;
            int i12 = this.f13412k;
            int i13 = i11 + i12 + i10;
            int i14 = this.f13415n;
            if (i13 > i14) {
                skipRawBytes((i14 - i11) - i12);
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f13414m = i11 + i12;
            int i15 = this.f13410i - i12;
            this.f13410i = 0;
            this.f13412k = 0;
            while (i15 < i10) {
                try {
                    long j10 = i10 - i15;
                    long jN = n(this.f13408g, j10);
                    if (jN < 0 || jN > j10) {
                        throw new IllegalStateException(this.f13408g.getClass() + "#skip returned invalid result: " + jN + "\nThe InputStream implementation is buggy.");
                    }
                    if (jN == 0) {
                        break;
                    } else {
                        i15 += (int) jN;
                    }
                } finally {
                    this.f13414m += i15;
                    l();
                }
            }
            if (i15 >= i10) {
                return;
            }
            int i16 = this.f13410i;
            int i17 = i16 - this.f13412k;
            this.f13412k = i16;
            m(1);
            while (true) {
                int i18 = i10 - i17;
                int i19 = this.f13410i;
                if (i18 <= i19) {
                    this.f13412k = i18;
                    return;
                } else {
                    i17 += i19;
                    this.f13412k = i19;
                    m(1);
                }
            }
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public void popLimit(int i10) {
            this.f13415n = i10;
            l();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int pushLimit(int i10) throws InvalidProtocolBufferException {
            if (i10 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int i11 = i10 + this.f13414m + this.f13412k;
            if (i11 < 0) {
                throw InvalidProtocolBufferException.parseFailure();
            }
            int i12 = this.f13415n;
            if (i11 > i12) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f13415n = i11;
            l();
            return i12;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public boolean readBool() throws IOException {
            return readRawVarint64() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public byte[] readByteArray() throws IOException {
            int rawVarint32 = readRawVarint32();
            int i10 = this.f13410i;
            int i11 = this.f13412k;
            if (rawVarint32 > i10 - i11 || rawVarint32 <= 0) {
                if (rawVarint32 >= 0) {
                    return h(rawVarint32, false);
                }
                throw InvalidProtocolBufferException.negativeSize();
            }
            byte[] bArrCopyOfRange = Arrays.copyOfRange(this.f13409h, i11, i11 + rawVarint32);
            this.f13412k += rawVarint32;
            return bArrCopyOfRange;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public ByteBuffer readByteBuffer() throws IOException {
            int rawVarint32 = readRawVarint32();
            int i10 = this.f13410i;
            int i11 = this.f13412k;
            if (rawVarint32 <= i10 - i11 && rawVarint32 > 0) {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(Arrays.copyOfRange(this.f13409h, i11, i11 + rawVarint32));
                this.f13412k += rawVarint32;
                return byteBufferWrap;
            }
            if (rawVarint32 == 0) {
                return y.EMPTY_BYTE_BUFFER;
            }
            if (rawVarint32 >= 0) {
                return ByteBuffer.wrap(h(rawVarint32, true));
            }
            throw InvalidProtocolBufferException.negativeSize();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public ByteString readBytes() throws IOException {
            int rawVarint32 = readRawVarint32();
            int i10 = this.f13410i;
            int i11 = this.f13412k;
            if (rawVarint32 <= i10 - i11 && rawVarint32 > 0) {
                ByteString byteStringCopyFrom = ByteString.copyFrom(this.f13409h, i11, rawVarint32);
                this.f13412k += rawVarint32;
                return byteStringCopyFrom;
            }
            if (rawVarint32 == 0) {
                return ByteString.EMPTY;
            }
            if (rawVarint32 >= 0) {
                return g(rawVarint32);
            }
            throw InvalidProtocolBufferException.negativeSize();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readEnum() throws IOException {
            return readRawVarint32();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long readFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public void readGroup(int i10, t0.a aVar, o oVar) throws IOException {
            checkRecursionLimit();
            this.f13379a++;
            aVar.mergeFrom(this, oVar);
            checkLastTagWas(WireFormat.a(i10, 4));
            this.f13379a--;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long readInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public void readMessage(t0.a aVar, o oVar) throws IOException {
            int rawVarint32 = readRawVarint32();
            checkRecursionLimit();
            int iPushLimit = pushLimit(rawVarint32);
            this.f13379a++;
            aVar.mergeFrom(this, oVar);
            checkLastTagWas(0);
            this.f13379a--;
            if (getBytesUntilLimit() != 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            popLimit(iPushLimit);
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public byte readRawByte() throws IOException {
            if (this.f13412k == this.f13410i) {
                m(1);
            }
            byte[] bArr = this.f13409h;
            int i10 = this.f13412k;
            this.f13412k = i10 + 1;
            return bArr[i10];
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public byte[] readRawBytes(int i10) throws IOException {
            int i11 = this.f13412k;
            if (i10 > this.f13410i - i11 || i10 <= 0) {
                return h(i10, false);
            }
            int i12 = i10 + i11;
            this.f13412k = i12;
            return Arrays.copyOfRange(this.f13409h, i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readRawLittleEndian32() throws IOException {
            int i10 = this.f13412k;
            if (this.f13410i - i10 < 4) {
                m(4);
                i10 = this.f13412k;
            }
            byte[] bArr = this.f13409h;
            this.f13412k = i10 + 4;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long readRawLittleEndian64() throws IOException {
            int i10 = this.f13412k;
            if (this.f13410i - i10 < 8) {
                m(8);
                i10 = this.f13412k;
            }
            byte[] bArr = this.f13409h;
            this.f13412k = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readRawVarint32() throws IOException {
            int i10;
            int i11 = this.f13412k;
            int i12 = this.f13410i;
            if (i12 != i11) {
                byte[] bArr = this.f13409h;
                int i13 = i11 + 1;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f13412k = i13;
                    return b10;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i11 + 2;
                    int i15 = (bArr[i13] << 7) ^ b10;
                    if (i15 < 0) {
                        i10 = i15 ^ (-128);
                    } else {
                        int i16 = i11 + 3;
                        int i17 = (bArr[i14] << Ascii.SO) ^ i15;
                        if (i17 >= 0) {
                            i10 = i17 ^ 16256;
                        } else {
                            int i18 = i11 + 4;
                            int i19 = i17 ^ (bArr[i16] << Ascii.NAK);
                            if (i19 < 0) {
                                i10 = (-2080896) ^ i19;
                            } else {
                                i16 = i11 + 5;
                                byte b11 = bArr[i18];
                                int i20 = (i19 ^ (b11 << Ascii.FS)) ^ 266354560;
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
                    this.f13412k = i14;
                    return i10;
                }
            }
            return (int) k();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long readRawVarint64() throws IOException {
            long j10;
            long j11;
            long j12;
            long j13;
            int i10 = this.f13412k;
            int i11 = this.f13410i;
            if (i11 != i10) {
                byte[] bArr = this.f13409h;
                int i12 = i10 + 1;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f13412k = i12;
                    return b10;
                }
                if (i11 - i12 >= 9) {
                    int i13 = i10 + 2;
                    int i14 = (bArr[i12] << 7) ^ b10;
                    if (i14 < 0) {
                        j10 = i14 ^ (-128);
                    } else {
                        int i15 = i10 + 3;
                        int i16 = (bArr[i13] << Ascii.SO) ^ i14;
                        if (i16 >= 0) {
                            j10 = i16 ^ 16256;
                            i13 = i15;
                        } else {
                            int i17 = i10 + 4;
                            int i18 = i16 ^ (bArr[i15] << Ascii.NAK);
                            if (i18 < 0) {
                                j13 = (-2080896) ^ i18;
                            } else {
                                long j14 = i18;
                                i13 = i10 + 5;
                                long j15 = j14 ^ (((long) bArr[i17]) << 28);
                                if (j15 >= 0) {
                                    j12 = 266354560;
                                } else {
                                    i17 = i10 + 6;
                                    long j16 = j15 ^ (((long) bArr[i13]) << 35);
                                    if (j16 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        i13 = i10 + 7;
                                        j15 = j16 ^ (((long) bArr[i17]) << 42);
                                        if (j15 >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            i17 = i10 + 8;
                                            j16 = j15 ^ (((long) bArr[i13]) << 49);
                                            if (j16 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                i13 = i10 + 9;
                                                long j17 = (j16 ^ (((long) bArr[i17]) << 56)) ^ 71499008037633920L;
                                                if (j17 < 0) {
                                                    int i19 = i10 + 10;
                                                    if (bArr[i13] >= 0) {
                                                        i13 = i19;
                                                    }
                                                }
                                                j10 = j17;
                                            }
                                        }
                                    }
                                    j13 = j11 ^ j16;
                                }
                                j10 = j12 ^ j15;
                            }
                            i13 = i17;
                            j10 = j13;
                        }
                    }
                    this.f13412k = i13;
                    return j10;
                }
            }
            return k();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readSFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long readSFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readSInt32() throws IOException {
            return i.decodeZigZag32(readRawVarint32());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long readSInt64() throws IOException {
            return i.decodeZigZag64(readRawVarint64());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public String readString() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                int i10 = this.f13410i;
                int i11 = this.f13412k;
                if (rawVarint32 <= i10 - i11) {
                    String str = new String(this.f13409h, i11, rawVarint32, y.f13595b);
                    this.f13412k += rawVarint32;
                    return str;
                }
            }
            if (rawVarint32 == 0) {
                return "";
            }
            if (rawVarint32 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (rawVarint32 > this.f13410i) {
                return new String(h(rawVarint32, false), y.f13595b);
            }
            m(rawVarint32);
            String str2 = new String(this.f13409h, this.f13412k, rawVarint32, y.f13595b);
            this.f13412k += rawVarint32;
            return str2;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public String readStringRequireUtf8() throws IOException {
            byte[] bArrH;
            int rawVarint32 = readRawVarint32();
            int i10 = this.f13412k;
            int i11 = this.f13410i;
            if (rawVarint32 <= i11 - i10 && rawVarint32 > 0) {
                bArrH = this.f13409h;
                this.f13412k = i10 + rawVarint32;
            } else {
                if (rawVarint32 == 0) {
                    return "";
                }
                if (rawVarint32 < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                i10 = 0;
                if (rawVarint32 <= i11) {
                    m(rawVarint32);
                    bArrH = this.f13409h;
                    this.f13412k = rawVarint32;
                } else {
                    bArrH = h(rawVarint32, false);
                }
            }
            return Utf8.h(bArrH, i10, rawVarint32);
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readTag() throws IOException {
            if (isAtEnd()) {
                this.f13413l = 0;
                return 0;
            }
            int rawVarint32 = readRawVarint32();
            this.f13413l = rawVarint32;
            if (WireFormat.getTagFieldNumber(rawVarint32) != 0) {
                return this.f13413l;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readUInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long readUInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        @Deprecated
        public void readUnknownGroup(int i10, t0.a aVar) throws IOException {
            readGroup(i10, aVar, o.getEmptyRegistry());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public void resetSizeCounter() {
            this.f13414m = -this.f13412k;
        }

        public final boolean s(int i10) throws InvalidProtocolBufferException {
            int i11 = this.f13412k;
            int i12 = i11 + i10;
            int i13 = this.f13410i;
            if (i12 <= i13) {
                throw new IllegalStateException("refillBuffer() called when " + i10 + " bytes were already available in buffer");
            }
            int i14 = this.f13381c;
            int i15 = this.f13414m;
            if (i10 > (i14 - i15) - i11 || i15 + i11 + i10 > this.f13415n) {
                return false;
            }
            if (i11 > 0) {
                if (i13 > i11) {
                    byte[] bArr = this.f13409h;
                    System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                }
                this.f13414m += i11;
                this.f13410i -= i11;
                this.f13412k = 0;
            }
            InputStream inputStream = this.f13408g;
            byte[] bArr2 = this.f13409h;
            int i16 = this.f13410i;
            int iF = f(inputStream, bArr2, i16, Math.min(bArr2.length - i16, (this.f13381c - this.f13414m) - i16));
            if (iF == 0 || iF < -1 || iF > this.f13409h.length) {
                throw new IllegalStateException(this.f13408g.getClass() + "#read(byte[]) returned invalid result: " + iF + "\nThe InputStream implementation is buggy.");
            }
            if (iF <= 0) {
                return false;
            }
            this.f13410i += iF;
            l();
            if (this.f13410i >= i10) {
                return true;
            }
            return s(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public boolean skipField(int i10) throws IOException {
            int tagWireType = WireFormat.getTagWireType(i10);
            if (tagWireType == 0) {
                p();
                return true;
            }
            if (tagWireType == 1) {
                skipRawBytes(8);
                return true;
            }
            if (tagWireType == 2) {
                skipRawBytes(readRawVarint32());
                return true;
            }
            if (tagWireType == 3) {
                skipMessage();
                checkLastTagWas(WireFormat.a(WireFormat.getTagFieldNumber(i10), 4));
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            skipRawBytes(4);
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public void skipRawBytes(int i10) throws IOException {
            int i11 = this.f13410i;
            int i12 = this.f13412k;
            if (i10 > i11 - i12 || i10 < 0) {
                o(i10);
            } else {
                this.f13412k = i12 + i10;
            }
        }

        public d(InputStream inputStream, int i10) {
            super();
            this.f13415n = Integer.MAX_VALUE;
            y.b(inputStream, "input");
            this.f13408g = inputStream;
            this.f13409h = new byte[i10];
            this.f13410i = 0;
            this.f13412k = 0;
            this.f13414m = 0;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public <T extends t0> T readGroup(int i10, c1 c1Var, o oVar) throws IOException {
            checkRecursionLimit();
            this.f13379a++;
            T t10 = (T) c1Var.parsePartialFrom(this, oVar);
            checkLastTagWas(WireFormat.a(i10, 4));
            this.f13379a--;
            return t10;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public boolean skipField(int i10, CodedOutputStream codedOutputStream) throws IOException {
            int tagWireType = WireFormat.getTagWireType(i10);
            if (tagWireType == 0) {
                long int64 = readInt64();
                codedOutputStream.writeUInt32NoTag(i10);
                codedOutputStream.writeUInt64NoTag(int64);
                return true;
            }
            if (tagWireType == 1) {
                long rawLittleEndian64 = readRawLittleEndian64();
                codedOutputStream.writeUInt32NoTag(i10);
                codedOutputStream.writeFixed64NoTag(rawLittleEndian64);
                return true;
            }
            if (tagWireType == 2) {
                ByteString bytes = readBytes();
                codedOutputStream.writeUInt32NoTag(i10);
                codedOutputStream.writeBytesNoTag(bytes);
                return true;
            }
            if (tagWireType == 3) {
                codedOutputStream.writeUInt32NoTag(i10);
                skipMessage(codedOutputStream);
                int iA = WireFormat.a(WireFormat.getTagFieldNumber(i10), 4);
                checkLastTagWas(iA);
                codedOutputStream.writeUInt32NoTag(iA);
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType == 5) {
                int rawLittleEndian32 = readRawLittleEndian32();
                codedOutputStream.writeUInt32NoTag(i10);
                codedOutputStream.writeFixed32NoTag(rawLittleEndian32);
                return true;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public <T extends t0> T readMessage(c1 c1Var, o oVar) throws IOException {
            int rawVarint32 = readRawVarint32();
            checkRecursionLimit();
            int iPushLimit = pushLimit(rawVarint32);
            this.f13379a++;
            T t10 = (T) c1Var.parsePartialFrom(this, oVar);
            checkLastTagWas(0);
            this.f13379a--;
            if (getBytesUntilLimit() == 0) {
                popLimit(iPushLimit);
                return t10;
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    public static final class e extends i {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final ByteBuffer f13416g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f13417h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f13418i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public long f13419j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public long f13420k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public long f13421l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f13422m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f13423n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f13424o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f13425p;

        public static boolean f() {
            return r1.K();
        }

        private void h() {
            long j10 = this.f13419j + ((long) this.f13422m);
            this.f13419j = j10;
            int i10 = (int) (j10 - this.f13421l);
            int i11 = this.f13425p;
            if (i10 <= i11) {
                this.f13422m = 0;
                return;
            }
            int i12 = i10 - i11;
            this.f13422m = i12;
            this.f13419j = j10 - ((long) i12);
        }

        private int i() {
            return (int) (this.f13419j - this.f13420k);
        }

        private void j() throws InvalidProtocolBufferException {
            if (i() >= 10) {
                k();
            } else {
                l();
            }
        }

        private void k() throws InvalidProtocolBufferException {
            for (int i10 = 0; i10 < 10; i10++) {
                long j10 = this.f13420k;
                this.f13420k = 1 + j10;
                if (r1.x(j10) >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void l() throws InvalidProtocolBufferException {
            for (int i10 = 0; i10 < 10; i10++) {
                if (readRawByte() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public void checkLastTagWas(int i10) throws InvalidProtocolBufferException {
            if (this.f13423n != i10) {
                throw InvalidProtocolBufferException.invalidEndTag();
            }
        }

        public final int e(long j10) {
            return (int) (j10 - this.f13418i);
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public void enableAliasing(boolean z10) {
            this.f13424o = z10;
        }

        public long g() throws IOException {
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

        @Override // androidx.datastore.preferences.protobuf.i
        public int getBytesUntilLimit() {
            int i10 = this.f13425p;
            if (i10 == Integer.MAX_VALUE) {
                return -1;
            }
            return i10 - getTotalBytesRead();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int getLastTag() {
            return this.f13423n;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int getTotalBytesRead() {
            return (int) (this.f13420k - this.f13421l);
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public boolean isAtEnd() throws IOException {
            return this.f13420k == this.f13419j;
        }

        public final ByteBuffer m(long j10, long j11) {
            int iPosition = this.f13416g.position();
            int iLimit = this.f13416g.limit();
            ByteBuffer byteBuffer = this.f13416g;
            try {
                try {
                    byteBuffer.position(e(j10));
                    byteBuffer.limit(e(j11));
                    return this.f13416g.slice();
                } catch (IllegalArgumentException e10) {
                    InvalidProtocolBufferException invalidProtocolBufferExceptionTruncatedMessage = InvalidProtocolBufferException.truncatedMessage();
                    invalidProtocolBufferExceptionTruncatedMessage.initCause(e10);
                    throw invalidProtocolBufferExceptionTruncatedMessage;
                }
            } finally {
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public void popLimit(int i10) {
            this.f13425p = i10;
            h();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int pushLimit(int i10) throws InvalidProtocolBufferException {
            if (i10 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int totalBytesRead = i10 + getTotalBytesRead();
            int i11 = this.f13425p;
            if (totalBytesRead > i11) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f13425p = totalBytesRead;
            h();
            return i11;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public boolean readBool() throws IOException {
            return readRawVarint64() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public byte[] readByteArray() throws IOException {
            return readRawBytes(readRawVarint32());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public ByteBuffer readByteBuffer() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 <= 0 || rawVarint32 > i()) {
                if (rawVarint32 == 0) {
                    return y.EMPTY_BYTE_BUFFER;
                }
                if (rawVarint32 < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (this.f13417h || !this.f13424o) {
                byte[] bArr = new byte[rawVarint32];
                long j10 = rawVarint32;
                r1.p(this.f13420k, bArr, 0L, j10);
                this.f13420k += j10;
                return ByteBuffer.wrap(bArr);
            }
            long j11 = this.f13420k;
            long j12 = rawVarint32;
            ByteBuffer byteBufferM = m(j11, j11 + j12);
            this.f13420k += j12;
            return byteBufferM;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public ByteString readBytes() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 <= 0 || rawVarint32 > i()) {
                if (rawVarint32 == 0) {
                    return ByteString.EMPTY;
                }
                if (rawVarint32 < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (this.f13417h && this.f13424o) {
                long j10 = this.f13420k;
                long j11 = rawVarint32;
                ByteBuffer byteBufferM = m(j10, j10 + j11);
                this.f13420k += j11;
                return ByteString.wrap(byteBufferM);
            }
            byte[] bArr = new byte[rawVarint32];
            long j12 = rawVarint32;
            r1.p(this.f13420k, bArr, 0L, j12);
            this.f13420k += j12;
            return ByteString.wrap(bArr);
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readEnum() throws IOException {
            return readRawVarint32();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long readFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public void readGroup(int i10, t0.a aVar, o oVar) throws IOException {
            checkRecursionLimit();
            this.f13379a++;
            aVar.mergeFrom(this, oVar);
            checkLastTagWas(WireFormat.a(i10, 4));
            this.f13379a--;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long readInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public void readMessage(t0.a aVar, o oVar) throws IOException {
            int rawVarint32 = readRawVarint32();
            checkRecursionLimit();
            int iPushLimit = pushLimit(rawVarint32);
            this.f13379a++;
            aVar.mergeFrom(this, oVar);
            checkLastTagWas(0);
            this.f13379a--;
            if (getBytesUntilLimit() != 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            popLimit(iPushLimit);
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public byte readRawByte() throws IOException {
            long j10 = this.f13420k;
            if (j10 == this.f13419j) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f13420k = 1 + j10;
            return r1.x(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public byte[] readRawBytes(int i10) throws IOException {
            if (i10 < 0 || i10 > i()) {
                if (i10 > 0) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                if (i10 == 0) {
                    return y.EMPTY_BYTE_ARRAY;
                }
                throw InvalidProtocolBufferException.negativeSize();
            }
            byte[] bArr = new byte[i10];
            long j10 = this.f13420k;
            long j11 = i10;
            m(j10, j10 + j11).get(bArr);
            this.f13420k += j11;
            return bArr;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readRawLittleEndian32() throws IOException {
            long j10 = this.f13420k;
            if (this.f13419j - j10 < 4) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f13420k = 4 + j10;
            return ((r1.x(j10 + 3) & 255) << 24) | (r1.x(j10) & 255) | ((r1.x(1 + j10) & 255) << 8) | ((r1.x(2 + j10) & 255) << 16);
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long readRawLittleEndian64() throws IOException {
            long j10 = this.f13420k;
            if (this.f13419j - j10 < 8) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f13420k = 8 + j10;
            return ((((long) r1.x(j10 + 7)) & 255) << 56) | (((long) r1.x(j10)) & 255) | ((((long) r1.x(1 + j10)) & 255) << 8) | ((((long) r1.x(2 + j10)) & 255) << 16) | ((((long) r1.x(3 + j10)) & 255) << 24) | ((((long) r1.x(4 + j10)) & 255) << 32) | ((((long) r1.x(5 + j10)) & 255) << 40) | ((((long) r1.x(6 + j10)) & 255) << 48);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x008c, code lost:
        
            if (androidx.datastore.preferences.protobuf.r1.x(r3) < 0) goto L34;
         */
        @Override // androidx.datastore.preferences.protobuf.i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int readRawVarint32() throws java.io.IOException {
            /*
                r9 = this;
                long r0 = r9.f13420k
                long r2 = r9.f13419j
                int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r2 != 0) goto La
                goto L8e
            La:
                r2 = 1
                long r2 = r2 + r0
                byte r4 = androidx.datastore.preferences.protobuf.r1.x(r0)
                if (r4 < 0) goto L16
                r9.f13420k = r2
                return r4
            L16:
                long r5 = r9.f13419j
                long r5 = r5 - r2
                r7 = 9
                int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r5 >= 0) goto L21
                goto L8e
            L21:
                r5 = 2
                long r5 = r5 + r0
                byte r2 = androidx.datastore.preferences.protobuf.r1.x(r2)
                int r2 = r2 << 7
                r2 = r2 ^ r4
                if (r2 >= 0) goto L31
                r0 = r2 ^ (-128(0xffffffffffffff80, float:NaN))
                goto L98
            L31:
                r3 = 3
                long r3 = r3 + r0
                byte r5 = androidx.datastore.preferences.protobuf.r1.x(r5)
                int r5 = r5 << 14
                r2 = r2 ^ r5
                if (r2 < 0) goto L41
                r0 = r2 ^ 16256(0x3f80, float:2.278E-41)
            L3f:
                r5 = r3
                goto L98
            L41:
                r5 = 4
                long r5 = r5 + r0
                byte r3 = androidx.datastore.preferences.protobuf.r1.x(r3)
                int r3 = r3 << 21
                r2 = r2 ^ r3
                if (r2 >= 0) goto L52
                r0 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L98
            L52:
                r3 = 5
                long r3 = r3 + r0
                byte r5 = androidx.datastore.preferences.protobuf.r1.x(r5)
                int r6 = r5 << 28
                r2 = r2 ^ r6
                r6 = 266354560(0xfe03f80, float:2.2112565E-29)
                r2 = r2 ^ r6
                if (r5 >= 0) goto L96
                r5 = 6
                long r5 = r5 + r0
                byte r3 = androidx.datastore.preferences.protobuf.r1.x(r3)
                if (r3 >= 0) goto L94
                r3 = 7
                long r3 = r3 + r0
                byte r5 = androidx.datastore.preferences.protobuf.r1.x(r5)
                if (r5 >= 0) goto L96
                r5 = 8
                long r5 = r5 + r0
                byte r3 = androidx.datastore.preferences.protobuf.r1.x(r3)
                if (r3 >= 0) goto L94
                long r3 = r0 + r7
                byte r5 = androidx.datastore.preferences.protobuf.r1.x(r5)
                if (r5 >= 0) goto L96
                r5 = 10
                long r5 = r5 + r0
                byte r0 = androidx.datastore.preferences.protobuf.r1.x(r3)
                if (r0 >= 0) goto L94
            L8e:
                long r0 = r9.g()
                int r0 = (int) r0
                return r0
            L94:
                r0 = r2
                goto L98
            L96:
                r0 = r2
                goto L3f
            L98:
                r9.f13420k = r5
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.i.e.readRawVarint32():int");
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long readRawVarint64() throws IOException {
            long j10;
            long j11;
            long j12;
            int i10;
            long j13 = this.f13420k;
            if (this.f13419j != j13) {
                long j14 = 1 + j13;
                byte bX = r1.x(j13);
                if (bX >= 0) {
                    this.f13420k = j14;
                    return bX;
                }
                if (this.f13419j - j14 >= 9) {
                    long j15 = 2 + j13;
                    int iX = (r1.x(j14) << 7) ^ bX;
                    if (iX >= 0) {
                        long j16 = 3 + j13;
                        int iX2 = iX ^ (r1.x(j15) << Ascii.SO);
                        if (iX2 >= 0) {
                            j10 = iX2 ^ 16256;
                            j15 = j16;
                        } else {
                            j15 = 4 + j13;
                            int iX3 = iX2 ^ (r1.x(j16) << Ascii.NAK);
                            if (iX3 < 0) {
                                i10 = (-2080896) ^ iX3;
                            } else {
                                long j17 = 5 + j13;
                                long jX = ((long) iX3) ^ (((long) r1.x(j15)) << 28);
                                if (jX >= 0) {
                                    j12 = 266354560;
                                } else {
                                    long j18 = 6 + j13;
                                    long jX2 = jX ^ (((long) r1.x(j17)) << 35);
                                    if (jX2 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        j17 = 7 + j13;
                                        jX = jX2 ^ (((long) r1.x(j18)) << 42);
                                        if (jX >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            j18 = 8 + j13;
                                            jX2 = jX ^ (((long) r1.x(j17)) << 49);
                                            if (jX2 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                long j19 = 9 + j13;
                                                long jX3 = (jX2 ^ (((long) r1.x(j18)) << 56)) ^ 71499008037633920L;
                                                if (jX3 < 0) {
                                                    long j20 = j13 + 10;
                                                    if (r1.x(j19) >= 0) {
                                                        j15 = j20;
                                                        j10 = jX3;
                                                    }
                                                } else {
                                                    j10 = jX3;
                                                    j15 = j19;
                                                }
                                            }
                                        }
                                    }
                                    j10 = j11 ^ jX2;
                                    j15 = j18;
                                }
                                j10 = j12 ^ jX;
                                j15 = j17;
                            }
                        }
                        this.f13420k = j15;
                        return j10;
                    }
                    i10 = iX ^ (-128);
                    j10 = i10;
                    this.f13420k = j15;
                    return j10;
                }
            }
            return g();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readSFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long readSFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readSInt32() throws IOException {
            return i.decodeZigZag32(readRawVarint32());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long readSInt64() throws IOException {
            return i.decodeZigZag64(readRawVarint64());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public String readString() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 <= 0 || rawVarint32 > i()) {
                if (rawVarint32 == 0) {
                    return "";
                }
                if (rawVarint32 < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = new byte[rawVarint32];
            long j10 = rawVarint32;
            r1.p(this.f13420k, bArr, 0L, j10);
            String str = new String(bArr, y.f13595b);
            this.f13420k += j10;
            return str;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public String readStringRequireUtf8() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0 && rawVarint32 <= i()) {
                String strG = Utf8.g(this.f13416g, e(this.f13420k), rawVarint32);
                this.f13420k += (long) rawVarint32;
                return strG;
            }
            if (rawVarint32 == 0) {
                return "";
            }
            if (rawVarint32 <= 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readTag() throws IOException {
            if (isAtEnd()) {
                this.f13423n = 0;
                return 0;
            }
            int rawVarint32 = readRawVarint32();
            this.f13423n = rawVarint32;
            if (WireFormat.getTagFieldNumber(rawVarint32) != 0) {
                return this.f13423n;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public int readUInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public long readUInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        @Deprecated
        public void readUnknownGroup(int i10, t0.a aVar) throws IOException {
            readGroup(i10, aVar, o.getEmptyRegistry());
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public void resetSizeCounter() {
            this.f13421l = this.f13420k;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public boolean skipField(int i10) throws IOException {
            int tagWireType = WireFormat.getTagWireType(i10);
            if (tagWireType == 0) {
                j();
                return true;
            }
            if (tagWireType == 1) {
                skipRawBytes(8);
                return true;
            }
            if (tagWireType == 2) {
                skipRawBytes(readRawVarint32());
                return true;
            }
            if (tagWireType == 3) {
                skipMessage();
                checkLastTagWas(WireFormat.a(WireFormat.getTagFieldNumber(i10), 4));
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            skipRawBytes(4);
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public void skipRawBytes(int i10) throws IOException {
            if (i10 >= 0 && i10 <= i()) {
                this.f13420k += (long) i10;
            } else {
                if (i10 >= 0) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                throw InvalidProtocolBufferException.negativeSize();
            }
        }

        public e(ByteBuffer byteBuffer, boolean z10) {
            super();
            this.f13425p = Integer.MAX_VALUE;
            this.f13416g = byteBuffer;
            long jK = r1.k(byteBuffer);
            this.f13418i = jK;
            this.f13419j = ((long) byteBuffer.limit()) + jK;
            long jPosition = jK + ((long) byteBuffer.position());
            this.f13420k = jPosition;
            this.f13421l = jPosition;
            this.f13417h = z10;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public <T extends t0> T readGroup(int i10, c1 c1Var, o oVar) throws IOException {
            checkRecursionLimit();
            this.f13379a++;
            T t10 = (T) c1Var.parsePartialFrom(this, oVar);
            checkLastTagWas(WireFormat.a(i10, 4));
            this.f13379a--;
            return t10;
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public boolean skipField(int i10, CodedOutputStream codedOutputStream) throws IOException {
            int tagWireType = WireFormat.getTagWireType(i10);
            if (tagWireType == 0) {
                long int64 = readInt64();
                codedOutputStream.writeUInt32NoTag(i10);
                codedOutputStream.writeUInt64NoTag(int64);
                return true;
            }
            if (tagWireType == 1) {
                long rawLittleEndian64 = readRawLittleEndian64();
                codedOutputStream.writeUInt32NoTag(i10);
                codedOutputStream.writeFixed64NoTag(rawLittleEndian64);
                return true;
            }
            if (tagWireType == 2) {
                ByteString bytes = readBytes();
                codedOutputStream.writeUInt32NoTag(i10);
                codedOutputStream.writeBytesNoTag(bytes);
                return true;
            }
            if (tagWireType == 3) {
                codedOutputStream.writeUInt32NoTag(i10);
                skipMessage(codedOutputStream);
                int iA = WireFormat.a(WireFormat.getTagFieldNumber(i10), 4);
                checkLastTagWas(iA);
                codedOutputStream.writeUInt32NoTag(iA);
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType == 5) {
                int rawLittleEndian32 = readRawLittleEndian32();
                codedOutputStream.writeUInt32NoTag(i10);
                codedOutputStream.writeFixed32NoTag(rawLittleEndian32);
                return true;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }

        @Override // androidx.datastore.preferences.protobuf.i
        public <T extends t0> T readMessage(c1 c1Var, o oVar) throws IOException {
            int rawVarint32 = readRawVarint32();
            checkRecursionLimit();
            int iPushLimit = pushLimit(rawVarint32);
            this.f13379a++;
            T t10 = (T) c1Var.parsePartialFrom(this, oVar);
            checkLastTagWas(0);
            this.f13379a--;
            if (getBytesUntilLimit() == 0) {
                popLimit(iPushLimit);
                return t10;
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    public static i a(Iterable iterable, boolean z10) {
        Iterator it = iterable.iterator();
        int i10 = 0;
        int iRemaining = 0;
        while (it.hasNext()) {
            ByteBuffer byteBuffer = (ByteBuffer) it.next();
            iRemaining += byteBuffer.remaining();
            i10 = byteBuffer.hasArray() ? i10 | 1 : byteBuffer.isDirect() ? i10 | 2 : i10 | 4;
        }
        return i10 == 2 ? new c(iterable, iRemaining, z10) : newInstance(new d0(iterable));
    }

    public static i b(ByteBuffer byteBuffer, boolean z10) {
        if (byteBuffer.hasArray()) {
            return c(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), z10);
        }
        if (byteBuffer.isDirect() && e.f()) {
            return new e(byteBuffer, z10);
        }
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.duplicate().get(bArr);
        return c(bArr, 0, iRemaining, true);
    }

    public static i c(byte[] bArr, int i10, int i11, boolean z10) {
        b bVar = new b(bArr, i10, i11, z10);
        try {
            bVar.pushLimit(i11);
            return bVar;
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

    public static i newInstance(InputStream inputStream) {
        return newInstance(inputStream, 4096);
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

    public abstract void checkLastTagWas(int i10) throws InvalidProtocolBufferException;

    public void checkRecursionLimit() throws InvalidProtocolBufferException {
        if (this.f13379a >= this.f13380b) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
    }

    public final boolean d() {
        return this.f13383e;
    }

    public abstract void enableAliasing(boolean z10);

    public abstract int getBytesUntilLimit();

    public abstract int getLastTag();

    public abstract int getTotalBytesRead();

    public abstract boolean isAtEnd() throws IOException;

    public abstract void popLimit(int i10);

    public abstract int pushLimit(int i10) throws InvalidProtocolBufferException;

    public abstract boolean readBool() throws IOException;

    public abstract byte[] readByteArray() throws IOException;

    public abstract ByteBuffer readByteBuffer() throws IOException;

    public abstract ByteString readBytes() throws IOException;

    public abstract double readDouble() throws IOException;

    public abstract int readEnum() throws IOException;

    public abstract int readFixed32() throws IOException;

    public abstract long readFixed64() throws IOException;

    public abstract float readFloat() throws IOException;

    public abstract <T extends t0> T readGroup(int i10, c1 c1Var, o oVar) throws IOException;

    public abstract void readGroup(int i10, t0.a aVar, o oVar) throws IOException;

    public abstract int readInt32() throws IOException;

    public abstract long readInt64() throws IOException;

    public abstract <T extends t0> T readMessage(c1 c1Var, o oVar) throws IOException;

    public abstract void readMessage(t0.a aVar, o oVar) throws IOException;

    public abstract byte readRawByte() throws IOException;

    public abstract byte[] readRawBytes(int i10) throws IOException;

    public abstract int readRawLittleEndian32() throws IOException;

    public abstract long readRawLittleEndian64() throws IOException;

    public abstract int readRawVarint32() throws IOException;

    public abstract long readRawVarint64() throws IOException;

    public abstract int readSFixed32() throws IOException;

    public abstract long readSFixed64() throws IOException;

    public abstract int readSInt32() throws IOException;

    public abstract long readSInt64() throws IOException;

    public abstract String readString() throws IOException;

    public abstract String readStringRequireUtf8() throws IOException;

    public abstract int readTag() throws IOException;

    public abstract int readUInt32() throws IOException;

    public abstract long readUInt64() throws IOException;

    @Deprecated
    public abstract void readUnknownGroup(int i10, t0.a aVar) throws IOException;

    public abstract void resetSizeCounter();

    public final int setRecursionLimit(int i10) {
        if (i10 >= 0) {
            int i11 = this.f13380b;
            this.f13380b = i10;
            return i11;
        }
        throw new IllegalArgumentException("Recursion limit cannot be negative: " + i10);
    }

    public final int setSizeLimit(int i10) {
        if (i10 >= 0) {
            int i11 = this.f13381c;
            this.f13381c = i10;
            return i11;
        }
        throw new IllegalArgumentException("Size limit cannot be negative: " + i10);
    }

    public abstract boolean skipField(int i10) throws IOException;

    @Deprecated
    public abstract boolean skipField(int i10, CodedOutputStream codedOutputStream) throws IOException;

    public void skipMessage() throws IOException {
        int tag;
        do {
            tag = readTag();
            if (tag == 0) {
                return;
            }
            checkRecursionLimit();
            this.f13379a++;
            this.f13379a--;
        } while (skipField(tag));
    }

    public abstract void skipRawBytes(int i10) throws IOException;

    public i() {
        this.f13380b = f13378f;
        this.f13381c = Integer.MAX_VALUE;
        this.f13383e = false;
    }

    public static i newInstance(InputStream inputStream, int i10) {
        if (i10 > 0) {
            return inputStream == null ? newInstance(y.EMPTY_BYTE_ARRAY) : new d(inputStream, i10);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    public static i newInstance(Iterable<ByteBuffer> iterable) {
        if (!e.f()) {
            return newInstance(new d0(iterable));
        }
        return a(iterable, false);
    }

    public void skipMessage(CodedOutputStream codedOutputStream) throws IOException {
        int tag;
        do {
            tag = readTag();
            if (tag == 0) {
                return;
            }
            checkRecursionLimit();
            this.f13379a++;
            this.f13379a--;
        } while (skipField(tag, codedOutputStream));
    }

    public static i newInstance(byte[] bArr) {
        return newInstance(bArr, 0, bArr.length);
    }

    public static i newInstance(byte[] bArr, int i10, int i11) {
        return c(bArr, i10, i11, false);
    }

    public static i newInstance(ByteBuffer byteBuffer) {
        return b(byteBuffer, false);
    }
}
