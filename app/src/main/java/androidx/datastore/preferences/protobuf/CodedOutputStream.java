package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.Utf8;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class CodedOutputStream extends h {
    public static final int DEFAULT_BUFFER_SIZE = 4096;

    @Deprecated
    public static final int LITTLE_ENDIAN_32_SIZE = 4;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Logger f13248c = Logger.getLogger(CodedOutputStream.class.getName());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f13249d = r1.J();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f13250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f13251b;

    public static class OutOfSpaceException extends IOException {
        private static final String MESSAGE = "CodedOutputStream was writing to a flat byte array and ran out of space.";
        private static final long serialVersionUID = -6947486886997889499L;

        public OutOfSpaceException() {
            super(MESSAGE);
        }

        public OutOfSpaceException(String str) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str);
        }

        public OutOfSpaceException(Throwable th2) {
            super(MESSAGE, th2);
        }

        public OutOfSpaceException(String str, Throwable th2) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str, th2);
        }
    }

    public static abstract class b extends CodedOutputStream {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f13252e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f13253f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f13254g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f13255h;

        public b(int i10) {
            super();
            if (i10 < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i10, 20)];
            this.f13252e = bArr;
            this.f13253f = bArr.length;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final int getTotalBytesWritten() {
            return this.f13255h;
        }

        public final void o(byte b10) {
            byte[] bArr = this.f13252e;
            int i10 = this.f13254g;
            this.f13254g = i10 + 1;
            bArr[i10] = b10;
            this.f13255h++;
        }

        public final void p(int i10) {
            byte[] bArr = this.f13252e;
            int i11 = this.f13254g;
            int i12 = i11 + 1;
            this.f13254g = i12;
            bArr[i11] = (byte) (i10 & 255);
            int i13 = i11 + 2;
            this.f13254g = i13;
            bArr[i12] = (byte) ((i10 >> 8) & 255);
            int i14 = i11 + 3;
            this.f13254g = i14;
            bArr[i13] = (byte) ((i10 >> 16) & 255);
            this.f13254g = i11 + 4;
            bArr[i14] = (byte) ((i10 >> 24) & 255);
            this.f13255h += 4;
        }

        public final void q(long j10) {
            byte[] bArr = this.f13252e;
            int i10 = this.f13254g;
            int i11 = i10 + 1;
            this.f13254g = i11;
            bArr[i10] = (byte) (j10 & 255);
            int i12 = i10 + 2;
            this.f13254g = i12;
            bArr[i11] = (byte) ((j10 >> 8) & 255);
            int i13 = i10 + 3;
            this.f13254g = i13;
            bArr[i12] = (byte) ((j10 >> 16) & 255);
            int i14 = i10 + 4;
            this.f13254g = i14;
            bArr[i13] = (byte) (255 & (j10 >> 24));
            int i15 = i10 + 5;
            this.f13254g = i15;
            bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
            int i16 = i10 + 6;
            this.f13254g = i16;
            bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
            int i17 = i10 + 7;
            this.f13254g = i17;
            bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
            this.f13254g = i10 + 8;
            bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
            this.f13255h += 8;
        }

        public final void r(int i10) {
            if (i10 >= 0) {
                t(i10);
            } else {
                u(i10);
            }
        }

        public final void s(int i10, int i11) {
            t(WireFormat.a(i10, i11));
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final int spaceLeft() {
            throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
        }

        public final void t(int i10) {
            if (!CodedOutputStream.f13249d) {
                while ((i10 & (-128)) != 0) {
                    byte[] bArr = this.f13252e;
                    int i11 = this.f13254g;
                    this.f13254g = i11 + 1;
                    bArr[i11] = (byte) ((i10 | 128) & 255);
                    this.f13255h++;
                    i10 >>>= 7;
                }
                byte[] bArr2 = this.f13252e;
                int i12 = this.f13254g;
                this.f13254g = i12 + 1;
                bArr2[i12] = (byte) i10;
                this.f13255h++;
                return;
            }
            long j10 = this.f13254g;
            while ((i10 & (-128)) != 0) {
                byte[] bArr3 = this.f13252e;
                int i13 = this.f13254g;
                this.f13254g = i13 + 1;
                r1.R(bArr3, i13, (byte) ((i10 | 128) & 255));
                i10 >>>= 7;
            }
            byte[] bArr4 = this.f13252e;
            int i14 = this.f13254g;
            this.f13254g = i14 + 1;
            r1.R(bArr4, i14, (byte) i10);
            this.f13255h += (int) (((long) this.f13254g) - j10);
        }

        public final void u(long j10) {
            if (!CodedOutputStream.f13249d) {
                while ((j10 & (-128)) != 0) {
                    byte[] bArr = this.f13252e;
                    int i10 = this.f13254g;
                    this.f13254g = i10 + 1;
                    bArr[i10] = (byte) ((((int) j10) | 128) & 255);
                    this.f13255h++;
                    j10 >>>= 7;
                }
                byte[] bArr2 = this.f13252e;
                int i11 = this.f13254g;
                this.f13254g = i11 + 1;
                bArr2[i11] = (byte) j10;
                this.f13255h++;
                return;
            }
            long j11 = this.f13254g;
            while ((j10 & (-128)) != 0) {
                byte[] bArr3 = this.f13252e;
                int i12 = this.f13254g;
                this.f13254g = i12 + 1;
                r1.R(bArr3, i12, (byte) ((((int) j10) | 128) & 255));
                j10 >>>= 7;
            }
            byte[] bArr4 = this.f13252e;
            int i13 = this.f13254g;
            this.f13254g = i13 + 1;
            r1.R(bArr4, i13, (byte) j10);
            this.f13255h += (int) (((long) this.f13254g) - j11);
        }
    }

    public static class c extends CodedOutputStream {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f13256e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f13257f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f13258g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f13259h;

        public c(byte[] bArr, int i10, int i11) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i12 = i10 + i11;
            if ((i10 | i11 | (bArr.length - i12)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
            }
            this.f13256e = bArr;
            this.f13257f = i10;
            this.f13259h = i10;
            this.f13258g = i12;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void flush() {
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final int getTotalBytesWritten() {
            return this.f13259h - this.f13257f;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void n(int i10, t0 t0Var, i1 i1Var) throws IOException {
            writeTag(i10, 2);
            writeUInt32NoTag(((androidx.datastore.preferences.protobuf.a) t0Var).b(i1Var));
            i1Var.writeTo(t0Var, this.f13250a);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final int spaceLeft() {
            return this.f13258g - this.f13259h;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.h
        public final void write(byte b10) throws IOException {
            try {
                byte[] bArr = this.f13256e;
                int i10 = this.f13259h;
                this.f13259h = i10 + 1;
                bArr[i10] = b10;
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f13259h), Integer.valueOf(this.f13258g), 1), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeBool(int i10, boolean z10) throws IOException {
            writeTag(i10, 0);
            write(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeByteArray(int i10, byte[] bArr) throws IOException {
            writeByteArray(i10, bArr, 0, bArr.length);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeByteArrayNoTag(byte[] bArr, int i10, int i11) throws IOException {
            writeUInt32NoTag(i11);
            write(bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeByteBuffer(int i10, ByteBuffer byteBuffer) throws IOException {
            writeTag(i10, 2);
            writeUInt32NoTag(byteBuffer.capacity());
            writeRawBytes(byteBuffer);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeBytes(int i10, ByteString byteString) throws IOException {
            writeTag(i10, 2);
            writeBytesNoTag(byteString);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeBytesNoTag(ByteString byteString) throws IOException {
            writeUInt32NoTag(byteString.size());
            byteString.writeTo(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeFixed32(int i10, int i11) throws IOException {
            writeTag(i10, 5);
            writeFixed32NoTag(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeFixed32NoTag(int i10) throws IOException {
            try {
                byte[] bArr = this.f13256e;
                int i11 = this.f13259h;
                int i12 = i11 + 1;
                this.f13259h = i12;
                bArr[i11] = (byte) (i10 & 255);
                int i13 = i11 + 2;
                this.f13259h = i13;
                bArr[i12] = (byte) ((i10 >> 8) & 255);
                int i14 = i11 + 3;
                this.f13259h = i14;
                bArr[i13] = (byte) ((i10 >> 16) & 255);
                this.f13259h = i11 + 4;
                bArr[i14] = (byte) ((i10 >> 24) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f13259h), Integer.valueOf(this.f13258g), 1), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeFixed64(int i10, long j10) throws IOException {
            writeTag(i10, 1);
            writeFixed64NoTag(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeFixed64NoTag(long j10) throws IOException {
            try {
                byte[] bArr = this.f13256e;
                int i10 = this.f13259h;
                int i11 = i10 + 1;
                this.f13259h = i11;
                bArr[i10] = (byte) (((int) j10) & 255);
                int i12 = i10 + 2;
                this.f13259h = i12;
                bArr[i11] = (byte) (((int) (j10 >> 8)) & 255);
                int i13 = i10 + 3;
                this.f13259h = i13;
                bArr[i12] = (byte) (((int) (j10 >> 16)) & 255);
                int i14 = i10 + 4;
                this.f13259h = i14;
                bArr[i13] = (byte) (((int) (j10 >> 24)) & 255);
                int i15 = i10 + 5;
                this.f13259h = i15;
                bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
                int i16 = i10 + 6;
                this.f13259h = i16;
                bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
                int i17 = i10 + 7;
                this.f13259h = i17;
                bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
                this.f13259h = i10 + 8;
                bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f13259h), Integer.valueOf(this.f13258g), 1), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeInt32(int i10, int i11) throws IOException {
            writeTag(i10, 0);
            writeInt32NoTag(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeInt32NoTag(int i10) throws IOException {
            if (i10 >= 0) {
                writeUInt32NoTag(i10);
            } else {
                writeUInt64NoTag(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.h
        public final void writeLazy(byte[] bArr, int i10, int i11) throws IOException {
            write(bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeMessage(int i10, t0 t0Var) throws IOException {
            writeTag(i10, 2);
            writeMessageNoTag(t0Var);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeMessageNoTag(t0 t0Var) throws IOException {
            writeUInt32NoTag(t0Var.getSerializedSize());
            t0Var.writeTo(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeMessageSetExtension(int i10, t0 t0Var) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i10);
            writeMessage(3, t0Var);
            writeTag(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeRawBytes(ByteBuffer byteBuffer) throws IOException {
            if (byteBuffer.hasArray()) {
                write(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            e0.a(byteBufferDuplicate);
            write(byteBufferDuplicate);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeRawMessageSetExtension(int i10, ByteString byteString) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i10);
            writeBytes(3, byteString);
            writeTag(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeString(int i10, String str) throws IOException {
            writeTag(i10, 2);
            writeStringNoTag(str);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeStringNoTag(String str) throws IOException {
            int i10 = this.f13259h;
            try {
                int iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(str.length() * 3);
                int iComputeUInt32SizeNoTag2 = CodedOutputStream.computeUInt32SizeNoTag(str.length());
                if (iComputeUInt32SizeNoTag2 != iComputeUInt32SizeNoTag) {
                    writeUInt32NoTag(Utf8.k(str));
                    this.f13259h = Utf8.i(str, this.f13256e, this.f13259h, spaceLeft());
                    return;
                }
                int i11 = i10 + iComputeUInt32SizeNoTag2;
                this.f13259h = i11;
                int i12 = Utf8.i(str, this.f13256e, i11, spaceLeft());
                this.f13259h = i10;
                writeUInt32NoTag((i12 - i10) - iComputeUInt32SizeNoTag2);
                this.f13259h = i12;
            } catch (Utf8.UnpairedSurrogateException e10) {
                this.f13259h = i10;
                h(str, e10);
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(e11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeTag(int i10, int i11) throws IOException {
            writeUInt32NoTag(WireFormat.a(i10, i11));
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeUInt32(int i10, int i11) throws IOException {
            writeTag(i10, 0);
            writeUInt32NoTag(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeUInt32NoTag(int i10) throws IOException {
            while ((i10 & (-128)) != 0) {
                try {
                    byte[] bArr = this.f13256e;
                    int i11 = this.f13259h;
                    this.f13259h = i11 + 1;
                    bArr[i11] = (byte) ((i10 | 128) & 255);
                    i10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f13259h), Integer.valueOf(this.f13258g), 1), e10);
                }
            }
            byte[] bArr2 = this.f13256e;
            int i12 = this.f13259h;
            this.f13259h = i12 + 1;
            bArr2[i12] = (byte) i10;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeUInt64(int i10, long j10) throws IOException {
            writeTag(i10, 0);
            writeUInt64NoTag(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeUInt64NoTag(long j10) throws IOException {
            if (CodedOutputStream.f13249d && spaceLeft() >= 10) {
                while ((j10 & (-128)) != 0) {
                    byte[] bArr = this.f13256e;
                    int i10 = this.f13259h;
                    this.f13259h = i10 + 1;
                    r1.R(bArr, i10, (byte) ((((int) j10) | 128) & 255));
                    j10 >>>= 7;
                }
                byte[] bArr2 = this.f13256e;
                int i11 = this.f13259h;
                this.f13259h = i11 + 1;
                r1.R(bArr2, i11, (byte) j10);
                return;
            }
            while ((j10 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f13256e;
                    int i12 = this.f13259h;
                    this.f13259h = i12 + 1;
                    bArr3[i12] = (byte) ((((int) j10) | 128) & 255);
                    j10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f13259h), Integer.valueOf(this.f13258g), 1), e10);
                }
            }
            byte[] bArr4 = this.f13256e;
            int i13 = this.f13259h;
            this.f13259h = i13 + 1;
            bArr4[i13] = (byte) j10;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void writeByteArray(int i10, byte[] bArr, int i11, int i12) throws IOException {
            writeTag(i10, 2);
            writeByteArrayNoTag(bArr, i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.h
        public final void writeLazy(ByteBuffer byteBuffer) throws IOException {
            write(byteBuffer);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.h
        public final void write(byte[] bArr, int i10, int i11) throws IOException {
            try {
                System.arraycopy(bArr, i10, this.f13256e, this.f13259h, i11);
                this.f13259h += i11;
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f13259h), Integer.valueOf(this.f13258g), Integer.valueOf(i11)), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.h
        public final void write(ByteBuffer byteBuffer) throws IOException {
            int iRemaining = byteBuffer.remaining();
            try {
                byteBuffer.get(this.f13256e, this.f13259h, iRemaining);
                this.f13259h += iRemaining;
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f13259h), Integer.valueOf(this.f13258g), Integer.valueOf(iRemaining)), e10);
            }
        }
    }

    public static final class d extends c {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final ByteBuffer f13260i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f13261j;

        public d(ByteBuffer byteBuffer) {
            super(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
            this.f13260i = byteBuffer;
            this.f13261j = byteBuffer.position();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream.c, androidx.datastore.preferences.protobuf.CodedOutputStream
        public void flush() {
            e0.d(this.f13260i, this.f13261j + getTotalBytesWritten());
        }
    }

    public static final class e extends b {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final OutputStream f13262i;

        public e(OutputStream outputStream, int i10) {
            super(i10);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.f13262i = outputStream;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void flush() throws IOException {
            if (this.f13254g > 0) {
                v();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void n(int i10, t0 t0Var, i1 i1Var) throws IOException {
            writeTag(i10, 2);
            x(t0Var, i1Var);
        }

        public final void v() throws IOException {
            this.f13262i.write(this.f13252e, 0, this.f13254g);
            this.f13254g = 0;
        }

        public final void w(int i10) throws IOException {
            if (this.f13253f - this.f13254g < i10) {
                v();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.h
        public void write(byte b10) throws IOException {
            if (this.f13254g == this.f13253f) {
                v();
            }
            o(b10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeBool(int i10, boolean z10) throws IOException {
            w(11);
            s(i10, 0);
            o(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeByteArray(int i10, byte[] bArr) throws IOException {
            writeByteArray(i10, bArr, 0, bArr.length);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeByteArrayNoTag(byte[] bArr, int i10, int i11) throws IOException {
            writeUInt32NoTag(i11);
            write(bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeByteBuffer(int i10, ByteBuffer byteBuffer) throws IOException {
            writeTag(i10, 2);
            writeUInt32NoTag(byteBuffer.capacity());
            writeRawBytes(byteBuffer);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeBytes(int i10, ByteString byteString) throws IOException {
            writeTag(i10, 2);
            writeBytesNoTag(byteString);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeBytesNoTag(ByteString byteString) throws IOException {
            writeUInt32NoTag(byteString.size());
            byteString.writeTo(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeFixed32(int i10, int i11) throws IOException {
            w(14);
            s(i10, 5);
            p(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeFixed32NoTag(int i10) throws IOException {
            w(4);
            p(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeFixed64(int i10, long j10) throws IOException {
            w(18);
            s(i10, 1);
            q(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeFixed64NoTag(long j10) throws IOException {
            w(8);
            q(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeInt32(int i10, int i11) throws IOException {
            w(20);
            s(i10, 0);
            r(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeInt32NoTag(int i10) throws IOException {
            if (i10 >= 0) {
                writeUInt32NoTag(i10);
            } else {
                writeUInt64NoTag(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.h
        public void writeLazy(byte[] bArr, int i10, int i11) throws IOException {
            write(bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeMessage(int i10, t0 t0Var) throws IOException {
            writeTag(i10, 2);
            writeMessageNoTag(t0Var);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeMessageNoTag(t0 t0Var) throws IOException {
            writeUInt32NoTag(t0Var.getSerializedSize());
            t0Var.writeTo(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeMessageSetExtension(int i10, t0 t0Var) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i10);
            writeMessage(3, t0Var);
            writeTag(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeRawBytes(ByteBuffer byteBuffer) throws IOException {
            if (byteBuffer.hasArray()) {
                write(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            e0.a(byteBufferDuplicate);
            write(byteBufferDuplicate);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeRawMessageSetExtension(int i10, ByteString byteString) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i10);
            writeBytes(3, byteString);
            writeTag(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeString(int i10, String str) throws IOException {
            writeTag(i10, 2);
            writeStringNoTag(str);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeStringNoTag(String str) throws IOException {
            int iK;
            try {
                int length = str.length() * 3;
                int iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(length);
                int i10 = iComputeUInt32SizeNoTag + length;
                int i11 = this.f13253f;
                if (i10 > i11) {
                    byte[] bArr = new byte[length];
                    int i12 = Utf8.i(str, bArr, 0, length);
                    writeUInt32NoTag(i12);
                    writeLazy(bArr, 0, i12);
                    return;
                }
                if (i10 > i11 - this.f13254g) {
                    v();
                }
                int iComputeUInt32SizeNoTag2 = CodedOutputStream.computeUInt32SizeNoTag(str.length());
                int i13 = this.f13254g;
                try {
                    if (iComputeUInt32SizeNoTag2 == iComputeUInt32SizeNoTag) {
                        int i14 = i13 + iComputeUInt32SizeNoTag2;
                        this.f13254g = i14;
                        int i15 = Utf8.i(str, this.f13252e, i14, this.f13253f - i14);
                        this.f13254g = i13;
                        iK = (i15 - i13) - iComputeUInt32SizeNoTag2;
                        t(iK);
                        this.f13254g = i15;
                    } else {
                        iK = Utf8.k(str);
                        t(iK);
                        this.f13254g = Utf8.i(str, this.f13252e, this.f13254g, iK);
                    }
                    this.f13255h += iK;
                } catch (Utf8.UnpairedSurrogateException e10) {
                    this.f13255h -= this.f13254g - i13;
                    this.f13254g = i13;
                    throw e10;
                } catch (ArrayIndexOutOfBoundsException e11) {
                    throw new OutOfSpaceException(e11);
                }
            } catch (Utf8.UnpairedSurrogateException e12) {
                h(str, e12);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeTag(int i10, int i11) throws IOException {
            writeUInt32NoTag(WireFormat.a(i10, i11));
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeUInt32(int i10, int i11) throws IOException {
            w(20);
            s(i10, 0);
            t(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeUInt32NoTag(int i10) throws IOException {
            w(5);
            t(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeUInt64(int i10, long j10) throws IOException {
            w(20);
            s(i10, 0);
            u(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeUInt64NoTag(long j10) throws IOException {
            w(10);
            u(j10);
        }

        public void x(t0 t0Var, i1 i1Var) throws IOException {
            writeUInt32NoTag(((androidx.datastore.preferences.protobuf.a) t0Var).b(i1Var));
            i1Var.writeTo(t0Var, this.f13250a);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeByteArray(int i10, byte[] bArr, int i11, int i12) throws IOException {
            writeTag(i10, 2);
            writeByteArrayNoTag(bArr, i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.h
        public void writeLazy(ByteBuffer byteBuffer) throws IOException {
            write(byteBuffer);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.h
        public void write(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = this.f13253f;
            int i13 = this.f13254g;
            if (i12 - i13 >= i11) {
                System.arraycopy(bArr, i10, this.f13252e, i13, i11);
                this.f13254g += i11;
                this.f13255h += i11;
                return;
            }
            int i14 = i12 - i13;
            System.arraycopy(bArr, i10, this.f13252e, i13, i14);
            int i15 = i10 + i14;
            int i16 = i11 - i14;
            this.f13254g = this.f13253f;
            this.f13255h += i14;
            v();
            if (i16 <= this.f13253f) {
                System.arraycopy(bArr, i15, this.f13252e, 0, i16);
                this.f13254g = i16;
            } else {
                this.f13262i.write(bArr, i15, i16);
            }
            this.f13255h += i16;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.h
        public void write(ByteBuffer byteBuffer) throws IOException {
            int iRemaining = byteBuffer.remaining();
            int i10 = this.f13253f;
            int i11 = this.f13254g;
            if (i10 - i11 >= iRemaining) {
                byteBuffer.get(this.f13252e, i11, iRemaining);
                this.f13254g += iRemaining;
                this.f13255h += iRemaining;
                return;
            }
            int i12 = i10 - i11;
            byteBuffer.get(this.f13252e, i11, i12);
            int i13 = iRemaining - i12;
            this.f13254g = this.f13253f;
            this.f13255h += i12;
            v();
            while (true) {
                int i14 = this.f13253f;
                if (i13 > i14) {
                    byteBuffer.get(this.f13252e, 0, i14);
                    this.f13262i.write(this.f13252e, 0, this.f13253f);
                    int i15 = this.f13253f;
                    i13 -= i15;
                    this.f13255h += i15;
                } else {
                    byteBuffer.get(this.f13252e, 0, i13);
                    this.f13254g = i13;
                    this.f13255h += i13;
                    return;
                }
            }
        }
    }

    public static final class f extends CodedOutputStream {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ByteBuffer f13263e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final ByteBuffer f13264f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f13265g;

        public f(ByteBuffer byteBuffer) {
            super();
            this.f13263e = byteBuffer;
            this.f13264f = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
            this.f13265g = byteBuffer.position();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void flush() {
            e0.d(this.f13263e, this.f13264f.position());
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public int getTotalBytesWritten() {
            return this.f13264f.position() - this.f13265g;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void n(int i10, t0 t0Var, i1 i1Var) throws IOException {
            writeTag(i10, 2);
            p(t0Var, i1Var);
        }

        public final void o(String str) throws OutOfSpaceException {
            try {
                Utf8.j(str, this.f13264f);
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(e10);
            }
        }

        public void p(t0 t0Var, i1 i1Var) throws IOException {
            writeUInt32NoTag(((androidx.datastore.preferences.protobuf.a) t0Var).b(i1Var));
            i1Var.writeTo(t0Var, this.f13250a);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public int spaceLeft() {
            return this.f13264f.remaining();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.h
        public void write(byte b10) throws IOException {
            try {
                this.f13264f.put(b10);
            } catch (BufferOverflowException e10) {
                throw new OutOfSpaceException(e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeBool(int i10, boolean z10) throws IOException {
            writeTag(i10, 0);
            write(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeByteArray(int i10, byte[] bArr) throws IOException {
            writeByteArray(i10, bArr, 0, bArr.length);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeByteArrayNoTag(byte[] bArr, int i10, int i11) throws IOException {
            writeUInt32NoTag(i11);
            write(bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeByteBuffer(int i10, ByteBuffer byteBuffer) throws IOException {
            writeTag(i10, 2);
            writeUInt32NoTag(byteBuffer.capacity());
            writeRawBytes(byteBuffer);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeBytes(int i10, ByteString byteString) throws IOException {
            writeTag(i10, 2);
            writeBytesNoTag(byteString);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeBytesNoTag(ByteString byteString) throws IOException {
            writeUInt32NoTag(byteString.size());
            byteString.writeTo(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeFixed32(int i10, int i11) throws IOException {
            writeTag(i10, 5);
            writeFixed32NoTag(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeFixed32NoTag(int i10) throws IOException {
            try {
                this.f13264f.putInt(i10);
            } catch (BufferOverflowException e10) {
                throw new OutOfSpaceException(e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeFixed64(int i10, long j10) throws IOException {
            writeTag(i10, 1);
            writeFixed64NoTag(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeFixed64NoTag(long j10) throws IOException {
            try {
                this.f13264f.putLong(j10);
            } catch (BufferOverflowException e10) {
                throw new OutOfSpaceException(e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeInt32(int i10, int i11) throws IOException {
            writeTag(i10, 0);
            writeInt32NoTag(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeInt32NoTag(int i10) throws IOException {
            if (i10 >= 0) {
                writeUInt32NoTag(i10);
            } else {
                writeUInt64NoTag(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.h
        public void writeLazy(byte[] bArr, int i10, int i11) throws IOException {
            write(bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeMessage(int i10, t0 t0Var) throws IOException {
            writeTag(i10, 2);
            writeMessageNoTag(t0Var);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeMessageNoTag(t0 t0Var) throws IOException {
            writeUInt32NoTag(t0Var.getSerializedSize());
            t0Var.writeTo(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeMessageSetExtension(int i10, t0 t0Var) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i10);
            writeMessage(3, t0Var);
            writeTag(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeRawBytes(ByteBuffer byteBuffer) throws IOException {
            if (byteBuffer.hasArray()) {
                write(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            e0.a(byteBufferDuplicate);
            write(byteBufferDuplicate);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeRawMessageSetExtension(int i10, ByteString byteString) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i10);
            writeBytes(3, byteString);
            writeTag(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeString(int i10, String str) throws IOException {
            writeTag(i10, 2);
            writeStringNoTag(str);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeStringNoTag(String str) throws IOException {
            int iPosition = this.f13264f.position();
            try {
                int iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(str.length() * 3);
                int iComputeUInt32SizeNoTag2 = CodedOutputStream.computeUInt32SizeNoTag(str.length());
                if (iComputeUInt32SizeNoTag2 != iComputeUInt32SizeNoTag) {
                    writeUInt32NoTag(Utf8.k(str));
                    o(str);
                    return;
                }
                int iPosition2 = this.f13264f.position() + iComputeUInt32SizeNoTag2;
                e0.d(this.f13264f, iPosition2);
                o(str);
                int iPosition3 = this.f13264f.position();
                e0.d(this.f13264f, iPosition);
                writeUInt32NoTag(iPosition3 - iPosition2);
                e0.d(this.f13264f, iPosition3);
            } catch (Utf8.UnpairedSurrogateException e10) {
                e0.d(this.f13264f, iPosition);
                h(str, e10);
            } catch (IllegalArgumentException e11) {
                throw new OutOfSpaceException(e11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeTag(int i10, int i11) throws IOException {
            writeUInt32NoTag(WireFormat.a(i10, i11));
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeUInt32(int i10, int i11) throws IOException {
            writeTag(i10, 0);
            writeUInt32NoTag(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeUInt32NoTag(int i10) throws IOException {
            while ((i10 & (-128)) != 0) {
                try {
                    this.f13264f.put((byte) ((i10 | 128) & 255));
                    i10 >>>= 7;
                } catch (BufferOverflowException e10) {
                    throw new OutOfSpaceException(e10);
                }
            }
            this.f13264f.put((byte) i10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeUInt64(int i10, long j10) throws IOException {
            writeTag(i10, 0);
            writeUInt64NoTag(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeUInt64NoTag(long j10) throws IOException {
            while (((-128) & j10) != 0) {
                try {
                    this.f13264f.put((byte) ((((int) j10) | 128) & 255));
                    j10 >>>= 7;
                } catch (BufferOverflowException e10) {
                    throw new OutOfSpaceException(e10);
                }
            }
            this.f13264f.put((byte) j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeByteArray(int i10, byte[] bArr, int i11, int i12) throws IOException {
            writeTag(i10, 2);
            writeByteArrayNoTag(bArr, i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.h
        public void writeLazy(ByteBuffer byteBuffer) throws IOException {
            write(byteBuffer);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.h
        public void write(byte[] bArr, int i10, int i11) throws IOException {
            try {
                this.f13264f.put(bArr, i10, i11);
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(e10);
            } catch (BufferOverflowException e11) {
                throw new OutOfSpaceException(e11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.h
        public void write(ByteBuffer byteBuffer) throws IOException {
            try {
                this.f13264f.put(byteBuffer);
            } catch (BufferOverflowException e10) {
                throw new OutOfSpaceException(e10);
            }
        }
    }

    public static final class g extends CodedOutputStream {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ByteBuffer f13266e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final ByteBuffer f13267f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f13268g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f13269h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f13270i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f13271j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public long f13272k;

        public g(ByteBuffer byteBuffer) {
            super();
            this.f13266e = byteBuffer;
            this.f13267f = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
            long jK = r1.k(byteBuffer);
            this.f13268g = jK;
            long jPosition = ((long) byteBuffer.position()) + jK;
            this.f13269h = jPosition;
            long jLimit = jK + ((long) byteBuffer.limit());
            this.f13270i = jLimit;
            this.f13271j = jLimit - 10;
            this.f13272k = jPosition;
        }

        public static boolean p() {
            return r1.K();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void flush() {
            e0.d(this.f13266e, o(this.f13272k));
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public int getTotalBytesWritten() {
            return (int) (this.f13272k - this.f13269h);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void n(int i10, t0 t0Var, i1 i1Var) throws IOException {
            writeTag(i10, 2);
            r(t0Var, i1Var);
        }

        public final int o(long j10) {
            return (int) (j10 - this.f13268g);
        }

        public final void q(long j10) {
            e0.d(this.f13267f, o(j10));
        }

        public void r(t0 t0Var, i1 i1Var) throws IOException {
            writeUInt32NoTag(((androidx.datastore.preferences.protobuf.a) t0Var).b(i1Var));
            i1Var.writeTo(t0Var, this.f13250a);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public int spaceLeft() {
            return (int) (this.f13270i - this.f13272k);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.h
        public void write(byte b10) throws IOException {
            long j10 = this.f13272k;
            if (j10 >= this.f13270i) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.f13272k), Long.valueOf(this.f13270i), 1));
            }
            this.f13272k = 1 + j10;
            r1.Q(j10, b10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeBool(int i10, boolean z10) throws IOException {
            writeTag(i10, 0);
            write(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeByteArray(int i10, byte[] bArr) throws IOException {
            writeByteArray(i10, bArr, 0, bArr.length);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeByteArrayNoTag(byte[] bArr, int i10, int i11) throws IOException {
            writeUInt32NoTag(i11);
            write(bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeByteBuffer(int i10, ByteBuffer byteBuffer) throws IOException {
            writeTag(i10, 2);
            writeUInt32NoTag(byteBuffer.capacity());
            writeRawBytes(byteBuffer);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeBytes(int i10, ByteString byteString) throws IOException {
            writeTag(i10, 2);
            writeBytesNoTag(byteString);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeBytesNoTag(ByteString byteString) throws IOException {
            writeUInt32NoTag(byteString.size());
            byteString.writeTo(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeFixed32(int i10, int i11) throws IOException {
            writeTag(i10, 5);
            writeFixed32NoTag(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeFixed32NoTag(int i10) throws IOException {
            this.f13267f.putInt(o(this.f13272k), i10);
            this.f13272k += 4;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeFixed64(int i10, long j10) throws IOException {
            writeTag(i10, 1);
            writeFixed64NoTag(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeFixed64NoTag(long j10) throws IOException {
            this.f13267f.putLong(o(this.f13272k), j10);
            this.f13272k += 8;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeInt32(int i10, int i11) throws IOException {
            writeTag(i10, 0);
            writeInt32NoTag(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeInt32NoTag(int i10) throws IOException {
            if (i10 >= 0) {
                writeUInt32NoTag(i10);
            } else {
                writeUInt64NoTag(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.h
        public void writeLazy(byte[] bArr, int i10, int i11) throws IOException {
            write(bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeMessage(int i10, t0 t0Var) throws IOException {
            writeTag(i10, 2);
            writeMessageNoTag(t0Var);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeMessageNoTag(t0 t0Var) throws IOException {
            writeUInt32NoTag(t0Var.getSerializedSize());
            t0Var.writeTo(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeMessageSetExtension(int i10, t0 t0Var) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i10);
            writeMessage(3, t0Var);
            writeTag(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeRawBytes(ByteBuffer byteBuffer) throws IOException {
            if (byteBuffer.hasArray()) {
                write(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            e0.a(byteBufferDuplicate);
            write(byteBufferDuplicate);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeRawMessageSetExtension(int i10, ByteString byteString) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i10);
            writeBytes(3, byteString);
            writeTag(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeString(int i10, String str) throws IOException {
            writeTag(i10, 2);
            writeStringNoTag(str);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeStringNoTag(String str) throws IOException {
            long j10 = this.f13272k;
            try {
                int iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(str.length() * 3);
                int iComputeUInt32SizeNoTag2 = CodedOutputStream.computeUInt32SizeNoTag(str.length());
                if (iComputeUInt32SizeNoTag2 != iComputeUInt32SizeNoTag) {
                    int iK = Utf8.k(str);
                    writeUInt32NoTag(iK);
                    q(this.f13272k);
                    Utf8.j(str, this.f13267f);
                    this.f13272k += (long) iK;
                    return;
                }
                int iO = o(this.f13272k) + iComputeUInt32SizeNoTag2;
                e0.d(this.f13267f, iO);
                Utf8.j(str, this.f13267f);
                int iPosition = this.f13267f.position() - iO;
                writeUInt32NoTag(iPosition);
                this.f13272k += (long) iPosition;
            } catch (Utf8.UnpairedSurrogateException e10) {
                this.f13272k = j10;
                q(j10);
                h(str, e10);
            } catch (IllegalArgumentException e11) {
                throw new OutOfSpaceException(e11);
            } catch (IndexOutOfBoundsException e12) {
                throw new OutOfSpaceException(e12);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeTag(int i10, int i11) throws IOException {
            writeUInt32NoTag(WireFormat.a(i10, i11));
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeUInt32(int i10, int i11) throws IOException {
            writeTag(i10, 0);
            writeUInt32NoTag(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeUInt32NoTag(int i10) throws IOException {
            if (this.f13272k <= this.f13271j) {
                while ((i10 & (-128)) != 0) {
                    long j10 = this.f13272k;
                    this.f13272k = j10 + 1;
                    r1.Q(j10, (byte) ((i10 | 128) & 255));
                    i10 >>>= 7;
                }
                long j11 = this.f13272k;
                this.f13272k = 1 + j11;
                r1.Q(j11, (byte) i10);
                return;
            }
            while (true) {
                long j12 = this.f13272k;
                if (j12 >= this.f13270i) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.f13272k), Long.valueOf(this.f13270i), 1));
                }
                if ((i10 & (-128)) == 0) {
                    this.f13272k = 1 + j12;
                    r1.Q(j12, (byte) i10);
                    return;
                } else {
                    this.f13272k = j12 + 1;
                    r1.Q(j12, (byte) ((i10 | 128) & 255));
                    i10 >>>= 7;
                }
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeUInt64(int i10, long j10) throws IOException {
            writeTag(i10, 0);
            writeUInt64NoTag(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeUInt64NoTag(long j10) throws IOException {
            if (this.f13272k <= this.f13271j) {
                while ((j10 & (-128)) != 0) {
                    long j11 = this.f13272k;
                    this.f13272k = j11 + 1;
                    r1.Q(j11, (byte) ((((int) j10) | 128) & 255));
                    j10 >>>= 7;
                }
                long j12 = this.f13272k;
                this.f13272k = 1 + j12;
                r1.Q(j12, (byte) j10);
                return;
            }
            while (true) {
                long j13 = this.f13272k;
                if (j13 >= this.f13270i) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.f13272k), Long.valueOf(this.f13270i), 1));
                }
                if ((j10 & (-128)) == 0) {
                    this.f13272k = 1 + j13;
                    r1.Q(j13, (byte) j10);
                    return;
                } else {
                    this.f13272k = j13 + 1;
                    r1.Q(j13, (byte) ((((int) j10) | 128) & 255));
                    j10 >>>= 7;
                }
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void writeByteArray(int i10, byte[] bArr, int i11, int i12) throws IOException {
            writeTag(i10, 2);
            writeByteArrayNoTag(bArr, i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.h
        public void writeLazy(ByteBuffer byteBuffer) throws IOException {
            write(byteBuffer);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.h
        public void write(byte[] bArr, int i10, int i11) throws IOException {
            if (bArr != null && i10 >= 0 && i11 >= 0 && bArr.length - i11 >= i10) {
                long j10 = i11;
                long j11 = this.f13270i - j10;
                long j12 = this.f13272k;
                if (j11 >= j12) {
                    r1.q(bArr, i10, j12, j10);
                    this.f13272k += j10;
                    return;
                }
            }
            if (bArr == null) {
                throw new NullPointerException("value");
            }
            throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.f13272k), Long.valueOf(this.f13270i), Integer.valueOf(i11)));
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.h
        public void write(ByteBuffer byteBuffer) throws IOException {
            try {
                int iRemaining = byteBuffer.remaining();
                q(this.f13272k);
                this.f13267f.put(byteBuffer);
                this.f13272k += (long) iRemaining;
            } catch (BufferOverflowException e10) {
                throw new OutOfSpaceException(e10);
            }
        }
    }

    public static int b(int i10, t0 t0Var, i1 i1Var) {
        return (computeTagSize(i10) * 2) + c(t0Var, i1Var);
    }

    public static int c(t0 t0Var, i1 i1Var) {
        return ((androidx.datastore.preferences.protobuf.a) t0Var).b(i1Var);
    }

    public static int computeBoolSize(int i10, boolean z10) {
        return computeTagSize(i10) + computeBoolSizeNoTag(z10);
    }

    public static int computeBoolSizeNoTag(boolean z10) {
        return 1;
    }

    public static int computeByteArraySize(int i10, byte[] bArr) {
        return computeTagSize(i10) + computeByteArraySizeNoTag(bArr);
    }

    public static int computeByteArraySizeNoTag(byte[] bArr) {
        return d(bArr.length);
    }

    public static int computeByteBufferSize(int i10, ByteBuffer byteBuffer) {
        return computeTagSize(i10) + computeByteBufferSizeNoTag(byteBuffer);
    }

    public static int computeByteBufferSizeNoTag(ByteBuffer byteBuffer) {
        return d(byteBuffer.capacity());
    }

    public static int computeBytesSize(int i10, ByteString byteString) {
        return computeTagSize(i10) + computeBytesSizeNoTag(byteString);
    }

    public static int computeBytesSizeNoTag(ByteString byteString) {
        return d(byteString.size());
    }

    public static int computeDoubleSize(int i10, double d10) {
        return computeTagSize(i10) + computeDoubleSizeNoTag(d10);
    }

    public static int computeDoubleSizeNoTag(double d10) {
        return 8;
    }

    public static int computeEnumSize(int i10, int i11) {
        return computeTagSize(i10) + computeEnumSizeNoTag(i11);
    }

    public static int computeEnumSizeNoTag(int i10) {
        return computeInt32SizeNoTag(i10);
    }

    public static int computeFixed32Size(int i10, int i11) {
        return computeTagSize(i10) + computeFixed32SizeNoTag(i11);
    }

    public static int computeFixed32SizeNoTag(int i10) {
        return 4;
    }

    public static int computeFixed64Size(int i10, long j10) {
        return computeTagSize(i10) + computeFixed64SizeNoTag(j10);
    }

    public static int computeFixed64SizeNoTag(long j10) {
        return 8;
    }

    public static int computeFloatSize(int i10, float f10) {
        return computeTagSize(i10) + computeFloatSizeNoTag(f10);
    }

    public static int computeFloatSizeNoTag(float f10) {
        return 4;
    }

    @Deprecated
    public static int computeGroupSize(int i10, t0 t0Var) {
        return (computeTagSize(i10) * 2) + t0Var.getSerializedSize();
    }

    @Deprecated
    public static int computeGroupSizeNoTag(t0 t0Var) {
        return t0Var.getSerializedSize();
    }

    public static int computeInt32Size(int i10, int i11) {
        return computeTagSize(i10) + computeInt32SizeNoTag(i11);
    }

    public static int computeInt32SizeNoTag(int i10) {
        return computeUInt64SizeNoTag(i10);
    }

    public static int computeInt64Size(int i10, long j10) {
        return computeTagSize(i10) + computeInt64SizeNoTag(j10);
    }

    public static int computeInt64SizeNoTag(long j10) {
        return computeUInt64SizeNoTag(j10);
    }

    public static int computeLazyFieldMessageSetExtensionSize(int i10, g0 g0Var) {
        return (computeTagSize(1) * 2) + computeUInt32Size(2, i10) + computeLazyFieldSize(3, g0Var);
    }

    public static int computeLazyFieldSize(int i10, g0 g0Var) {
        return computeTagSize(i10) + computeLazyFieldSizeNoTag(g0Var);
    }

    public static int computeLazyFieldSizeNoTag(g0 g0Var) {
        return d(g0Var.getSerializedSize());
    }

    public static int computeMessageSetExtensionSize(int i10, t0 t0Var) {
        return (computeTagSize(1) * 2) + computeUInt32Size(2, i10) + computeMessageSize(3, t0Var);
    }

    public static int computeMessageSize(int i10, t0 t0Var) {
        return computeTagSize(i10) + computeMessageSizeNoTag(t0Var);
    }

    public static int computeMessageSizeNoTag(t0 t0Var) {
        return d(t0Var.getSerializedSize());
    }

    public static int computeRawMessageSetExtensionSize(int i10, ByteString byteString) {
        return (computeTagSize(1) * 2) + computeUInt32Size(2, i10) + computeBytesSize(3, byteString);
    }

    @Deprecated
    public static int computeRawVarint32Size(int i10) {
        return computeUInt32SizeNoTag(i10);
    }

    @Deprecated
    public static int computeRawVarint64Size(long j10) {
        return computeUInt64SizeNoTag(j10);
    }

    public static int computeSFixed32Size(int i10, int i11) {
        return computeTagSize(i10) + computeSFixed32SizeNoTag(i11);
    }

    public static int computeSFixed32SizeNoTag(int i10) {
        return 4;
    }

    public static int computeSFixed64Size(int i10, long j10) {
        return computeTagSize(i10) + computeSFixed64SizeNoTag(j10);
    }

    public static int computeSFixed64SizeNoTag(long j10) {
        return 8;
    }

    public static int computeSInt32Size(int i10, int i11) {
        return computeTagSize(i10) + computeSInt32SizeNoTag(i11);
    }

    public static int computeSInt32SizeNoTag(int i10) {
        return computeUInt32SizeNoTag(encodeZigZag32(i10));
    }

    public static int computeSInt64Size(int i10, long j10) {
        return computeTagSize(i10) + computeSInt64SizeNoTag(j10);
    }

    public static int computeSInt64SizeNoTag(long j10) {
        return computeUInt64SizeNoTag(encodeZigZag64(j10));
    }

    public static int computeStringSize(int i10, String str) {
        return computeTagSize(i10) + computeStringSizeNoTag(str);
    }

    public static int computeStringSizeNoTag(String str) {
        int length;
        try {
            length = Utf8.k(str);
        } catch (Utf8.UnpairedSurrogateException unused) {
            length = str.getBytes(y.f13595b).length;
        }
        return d(length);
    }

    public static int computeTagSize(int i10) {
        return computeUInt32SizeNoTag(WireFormat.a(i10, 0));
    }

    public static int computeUInt32Size(int i10, int i11) {
        return computeTagSize(i10) + computeUInt32SizeNoTag(i11);
    }

    public static int computeUInt32SizeNoTag(int i10) {
        return (352 - (Integer.numberOfLeadingZeros(i10) * 9)) >>> 6;
    }

    public static int computeUInt64Size(int i10, long j10) {
        return computeTagSize(i10) + computeUInt64SizeNoTag(j10);
    }

    public static int computeUInt64SizeNoTag(long j10) {
        return (640 - (Long.numberOfLeadingZeros(j10) * 9)) >>> 6;
    }

    public static int d(int i10) {
        return computeUInt32SizeNoTag(i10) + i10;
    }

    public static int e(int i10, t0 t0Var, i1 i1Var) {
        return computeTagSize(i10) + f(t0Var, i1Var);
    }

    public static int encodeZigZag32(int i10) {
        return (i10 >> 31) ^ (i10 << 1);
    }

    public static long encodeZigZag64(long j10) {
        return (j10 >> 63) ^ (j10 << 1);
    }

    public static int f(t0 t0Var, i1 i1Var) {
        return d(((androidx.datastore.preferences.protobuf.a) t0Var).b(i1Var));
    }

    public static int g(int i10) {
        if (i10 > 4096) {
            return 4096;
        }
        return i10;
    }

    public static CodedOutputStream j(ByteBuffer byteBuffer) {
        return new f(byteBuffer);
    }

    public static CodedOutputStream k(ByteBuffer byteBuffer) {
        return new g(byteBuffer);
    }

    public static CodedOutputStream newInstance(OutputStream outputStream) {
        return newInstance(outputStream, 4096);
    }

    public final void checkNoSpaceLeft() {
        if (spaceLeft() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public abstract void flush() throws IOException;

    public abstract int getTotalBytesWritten();

    public final void h(String str, Utf8.UnpairedSurrogateException unpairedSurrogateException) throws IOException {
        f13248c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) unpairedSurrogateException);
        byte[] bytes = str.getBytes(y.f13595b);
        try {
            writeUInt32NoTag(bytes.length);
            writeLazy(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e10) {
            throw new OutOfSpaceException(e10);
        }
    }

    public boolean i() {
        return this.f13251b;
    }

    public final void l(int i10, t0 t0Var, i1 i1Var) throws IOException {
        writeTag(i10, 3);
        m(t0Var, i1Var);
        writeTag(i10, 4);
    }

    public final void m(t0 t0Var, i1 i1Var) throws IOException {
        i1Var.writeTo(t0Var, this.f13250a);
    }

    public abstract void n(int i10, t0 t0Var, i1 i1Var);

    public abstract int spaceLeft();

    public void useDeterministicSerialization() {
        this.f13251b = true;
    }

    @Override // androidx.datastore.preferences.protobuf.h
    public abstract void write(byte b10) throws IOException;

    @Override // androidx.datastore.preferences.protobuf.h
    public abstract void write(ByteBuffer byteBuffer) throws IOException;

    @Override // androidx.datastore.preferences.protobuf.h
    public abstract void write(byte[] bArr, int i10, int i11) throws IOException;

    public abstract void writeBool(int i10, boolean z10) throws IOException;

    public final void writeBoolNoTag(boolean z10) throws IOException {
        write(z10 ? (byte) 1 : (byte) 0);
    }

    public abstract void writeByteArray(int i10, byte[] bArr) throws IOException;

    public abstract void writeByteArray(int i10, byte[] bArr, int i11, int i12) throws IOException;

    public final void writeByteArrayNoTag(byte[] bArr) throws IOException {
        writeByteArrayNoTag(bArr, 0, bArr.length);
    }

    public abstract void writeByteArrayNoTag(byte[] bArr, int i10, int i11);

    public abstract void writeByteBuffer(int i10, ByteBuffer byteBuffer) throws IOException;

    public abstract void writeBytes(int i10, ByteString byteString) throws IOException;

    public abstract void writeBytesNoTag(ByteString byteString) throws IOException;

    public final void writeDouble(int i10, double d10) throws IOException {
        writeFixed64(i10, Double.doubleToRawLongBits(d10));
    }

    public final void writeDoubleNoTag(double d10) throws IOException {
        writeFixed64NoTag(Double.doubleToRawLongBits(d10));
    }

    public final void writeEnum(int i10, int i11) throws IOException {
        writeInt32(i10, i11);
    }

    public final void writeEnumNoTag(int i10) throws IOException {
        writeInt32NoTag(i10);
    }

    public abstract void writeFixed32(int i10, int i11) throws IOException;

    public abstract void writeFixed32NoTag(int i10) throws IOException;

    public abstract void writeFixed64(int i10, long j10) throws IOException;

    public abstract void writeFixed64NoTag(long j10) throws IOException;

    public final void writeFloat(int i10, float f10) throws IOException {
        writeFixed32(i10, Float.floatToRawIntBits(f10));
    }

    public final void writeFloatNoTag(float f10) throws IOException {
        writeFixed32NoTag(Float.floatToRawIntBits(f10));
    }

    @Deprecated
    public final void writeGroup(int i10, t0 t0Var) throws IOException {
        writeTag(i10, 3);
        writeGroupNoTag(t0Var);
        writeTag(i10, 4);
    }

    @Deprecated
    public final void writeGroupNoTag(t0 t0Var) throws IOException {
        t0Var.writeTo(this);
    }

    public abstract void writeInt32(int i10, int i11) throws IOException;

    public abstract void writeInt32NoTag(int i10) throws IOException;

    public final void writeInt64(int i10, long j10) throws IOException {
        writeUInt64(i10, j10);
    }

    public final void writeInt64NoTag(long j10) throws IOException {
        writeUInt64NoTag(j10);
    }

    @Override // androidx.datastore.preferences.protobuf.h
    public abstract void writeLazy(ByteBuffer byteBuffer) throws IOException;

    @Override // androidx.datastore.preferences.protobuf.h
    public abstract void writeLazy(byte[] bArr, int i10, int i11) throws IOException;

    public abstract void writeMessage(int i10, t0 t0Var) throws IOException;

    public abstract void writeMessageNoTag(t0 t0Var) throws IOException;

    public abstract void writeMessageSetExtension(int i10, t0 t0Var) throws IOException;

    public final void writeRawByte(byte b10) throws IOException {
        write(b10);
    }

    public abstract void writeRawBytes(ByteBuffer byteBuffer) throws IOException;

    public final void writeRawBytes(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Deprecated
    public final void writeRawLittleEndian32(int i10) throws IOException {
        writeFixed32NoTag(i10);
    }

    @Deprecated
    public final void writeRawLittleEndian64(long j10) throws IOException {
        writeFixed64NoTag(j10);
    }

    public abstract void writeRawMessageSetExtension(int i10, ByteString byteString) throws IOException;

    @Deprecated
    public final void writeRawVarint32(int i10) throws IOException {
        writeUInt32NoTag(i10);
    }

    @Deprecated
    public final void writeRawVarint64(long j10) throws IOException {
        writeUInt64NoTag(j10);
    }

    public final void writeSFixed32(int i10, int i11) throws IOException {
        writeFixed32(i10, i11);
    }

    public final void writeSFixed32NoTag(int i10) throws IOException {
        writeFixed32NoTag(i10);
    }

    public final void writeSFixed64(int i10, long j10) throws IOException {
        writeFixed64(i10, j10);
    }

    public final void writeSFixed64NoTag(long j10) throws IOException {
        writeFixed64NoTag(j10);
    }

    public final void writeSInt32(int i10, int i11) throws IOException {
        writeUInt32(i10, encodeZigZag32(i11));
    }

    public final void writeSInt32NoTag(int i10) throws IOException {
        writeUInt32NoTag(encodeZigZag32(i10));
    }

    public final void writeSInt64(int i10, long j10) throws IOException {
        writeUInt64(i10, encodeZigZag64(j10));
    }

    public final void writeSInt64NoTag(long j10) throws IOException {
        writeUInt64NoTag(encodeZigZag64(j10));
    }

    public abstract void writeString(int i10, String str) throws IOException;

    public abstract void writeStringNoTag(String str) throws IOException;

    public abstract void writeTag(int i10, int i11) throws IOException;

    public abstract void writeUInt32(int i10, int i11) throws IOException;

    public abstract void writeUInt32NoTag(int i10) throws IOException;

    public abstract void writeUInt64(int i10, long j10) throws IOException;

    public abstract void writeUInt64NoTag(long j10) throws IOException;

    public CodedOutputStream() {
    }

    public static CodedOutputStream newInstance(OutputStream outputStream, int i10) {
        return new e(outputStream, i10);
    }

    public final void writeRawByte(int i10) throws IOException {
        write((byte) i10);
    }

    public final void writeRawBytes(byte[] bArr, int i10, int i11) throws IOException {
        write(bArr, i10, i11);
    }

    public static CodedOutputStream newInstance(byte[] bArr) {
        return newInstance(bArr, 0, bArr.length);
    }

    public final void writeRawBytes(ByteString byteString) throws IOException {
        byteString.writeTo(this);
    }

    public static CodedOutputStream newInstance(byte[] bArr, int i10, int i11) {
        return new c(bArr, i10, i11);
    }

    public static CodedOutputStream newInstance(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            return new d(byteBuffer);
        }
        if (byteBuffer.isDirect() && !byteBuffer.isReadOnly()) {
            if (g.p()) {
                return k(byteBuffer);
            }
            return j(byteBuffer);
        }
        throw new IllegalArgumentException("ByteBuffer is read-only");
    }

    @Deprecated
    public static CodedOutputStream newInstance(ByteBuffer byteBuffer, int i10) {
        return newInstance(byteBuffer);
    }
}
