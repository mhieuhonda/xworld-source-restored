package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.Writer;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class p1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p1 f13491f = new p1(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f13493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f13494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f13496e;

    public p1() {
        this(0, new int[8], new Object[8], true);
    }

    public static int c(int[] iArr, int i10) {
        int i11 = 17;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 = (i11 * 31) + iArr[i12];
        }
        return i11;
    }

    public static int d(Object[] objArr, int i10) {
        int iHashCode = 17;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode = (iHashCode * 31) + objArr[i11].hashCode();
        }
        return iHashCode;
    }

    public static p1 getDefaultInstance() {
        return f13491f;
    }

    public static p1 j(p1 p1Var, p1 p1Var2) {
        int i10 = p1Var.f13492a + p1Var2.f13492a;
        int[] iArrCopyOf = Arrays.copyOf(p1Var.f13493b, i10);
        System.arraycopy(p1Var2.f13493b, 0, iArrCopyOf, p1Var.f13492a, p1Var2.f13492a);
        Object[] objArrCopyOf = Arrays.copyOf(p1Var.f13494c, i10);
        System.arraycopy(p1Var2.f13494c, 0, objArrCopyOf, p1Var.f13492a, p1Var2.f13492a);
        return new p1(i10, iArrCopyOf, objArrCopyOf, true);
    }

    public static p1 k() {
        return new p1();
    }

    public static boolean l(Object[] objArr, Object[] objArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (!objArr[i11].equals(objArr2[i11])) {
                return false;
            }
        }
        return true;
    }

    public static boolean o(int[] iArr, int[] iArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (iArr[i11] != iArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    public static void q(int i10, Object obj, Writer writer) throws IOException {
        int tagFieldNumber = WireFormat.getTagFieldNumber(i10);
        int tagWireType = WireFormat.getTagWireType(i10);
        if (tagWireType == 0) {
            writer.writeInt64(tagFieldNumber, ((Long) obj).longValue());
            return;
        }
        if (tagWireType == 1) {
            writer.writeFixed64(tagFieldNumber, ((Long) obj).longValue());
            return;
        }
        if (tagWireType == 2) {
            writer.writeBytes(tagFieldNumber, (ByteString) obj);
            return;
        }
        if (tagWireType != 3) {
            if (tagWireType != 5) {
                throw new RuntimeException(InvalidProtocolBufferException.invalidWireType());
            }
            writer.writeFixed32(tagFieldNumber, ((Integer) obj).intValue());
        } else if (writer.fieldOrder() == Writer.FieldOrder.ASCENDING) {
            writer.writeStartGroup(tagFieldNumber);
            ((p1) obj).writeTo(writer);
            writer.writeEndGroup(tagFieldNumber);
        } else {
            writer.writeEndGroup(tagFieldNumber);
            ((p1) obj).writeTo(writer);
            writer.writeStartGroup(tagFieldNumber);
        }
    }

    public void a() {
        if (!this.f13496e) {
            throw new UnsupportedOperationException();
        }
    }

    public final void b(int i10) {
        int[] iArr = this.f13493b;
        if (i10 > iArr.length) {
            int i11 = this.f13492a;
            int i12 = i11 + (i11 / 2);
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f13493b = Arrays.copyOf(iArr, i10);
            this.f13494c = Arrays.copyOf(this.f13494c, i10);
        }
    }

    public boolean e(int i10, i iVar) throws IOException {
        a();
        int tagFieldNumber = WireFormat.getTagFieldNumber(i10);
        int tagWireType = WireFormat.getTagWireType(i10);
        if (tagWireType == 0) {
            n(i10, Long.valueOf(iVar.readInt64()));
            return true;
        }
        if (tagWireType == 1) {
            n(i10, Long.valueOf(iVar.readFixed64()));
            return true;
        }
        if (tagWireType == 2) {
            n(i10, iVar.readBytes());
            return true;
        }
        if (tagWireType == 3) {
            p1 p1Var = new p1();
            p1Var.f(iVar);
            iVar.checkLastTagWas(WireFormat.a(tagFieldNumber, 4));
            n(i10, p1Var);
            return true;
        }
        if (tagWireType == 4) {
            return false;
        }
        if (tagWireType != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        n(i10, Integer.valueOf(iVar.readFixed32()));
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof p1)) {
            return false;
        }
        p1 p1Var = (p1) obj;
        int i10 = this.f13492a;
        return i10 == p1Var.f13492a && o(this.f13493b, p1Var.f13493b, i10) && l(this.f13494c, p1Var.f13494c, this.f13492a);
    }

    public final p1 f(i iVar) throws IOException {
        int tag;
        do {
            tag = iVar.readTag();
            if (tag == 0) {
                break;
            }
        } while (e(tag, iVar));
        return this;
    }

    public p1 g(p1 p1Var) {
        if (p1Var.equals(getDefaultInstance())) {
            return this;
        }
        a();
        int i10 = this.f13492a + p1Var.f13492a;
        b(i10);
        System.arraycopy(p1Var.f13493b, 0, this.f13493b, this.f13492a, p1Var.f13492a);
        System.arraycopy(p1Var.f13494c, 0, this.f13494c, this.f13492a, p1Var.f13492a);
        this.f13492a = i10;
        return this;
    }

    public int getSerializedSize() {
        int iComputeUInt64Size;
        int i10 = this.f13495d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f13492a; i12++) {
            int i13 = this.f13493b[i12];
            int tagFieldNumber = WireFormat.getTagFieldNumber(i13);
            int tagWireType = WireFormat.getTagWireType(i13);
            if (tagWireType == 0) {
                iComputeUInt64Size = CodedOutputStream.computeUInt64Size(tagFieldNumber, ((Long) this.f13494c[i12]).longValue());
            } else if (tagWireType == 1) {
                iComputeUInt64Size = CodedOutputStream.computeFixed64Size(tagFieldNumber, ((Long) this.f13494c[i12]).longValue());
            } else if (tagWireType == 2) {
                iComputeUInt64Size = CodedOutputStream.computeBytesSize(tagFieldNumber, (ByteString) this.f13494c[i12]);
            } else if (tagWireType == 3) {
                iComputeUInt64Size = (CodedOutputStream.computeTagSize(tagFieldNumber) * 2) + ((p1) this.f13494c[i12]).getSerializedSize();
            } else {
                if (tagWireType != 5) {
                    throw new IllegalStateException(InvalidProtocolBufferException.invalidWireType());
                }
                iComputeUInt64Size = CodedOutputStream.computeFixed32Size(tagFieldNumber, ((Integer) this.f13494c[i12]).intValue());
            }
            i11 += iComputeUInt64Size;
        }
        this.f13495d = i11;
        return i11;
    }

    public int getSerializedSizeAsMessageSet() {
        int i10 = this.f13495d;
        if (i10 != -1) {
            return i10;
        }
        int iComputeRawMessageSetExtensionSize = 0;
        for (int i11 = 0; i11 < this.f13492a; i11++) {
            iComputeRawMessageSetExtensionSize += CodedOutputStream.computeRawMessageSetExtensionSize(WireFormat.getTagFieldNumber(this.f13493b[i11]), (ByteString) this.f13494c[i11]);
        }
        this.f13495d = iComputeRawMessageSetExtensionSize;
        return iComputeRawMessageSetExtensionSize;
    }

    public p1 h(int i10, ByteString byteString) {
        a();
        if (i10 == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        n(WireFormat.a(i10, 2), byteString);
        return this;
    }

    public int hashCode() {
        int i10 = this.f13492a;
        return ((((527 + i10) * 31) + c(this.f13493b, i10)) * 31) + d(this.f13494c, this.f13492a);
    }

    public p1 i(int i10, int i11) {
        a();
        if (i10 == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        n(WireFormat.a(i10, 0), Long.valueOf(i11));
        return this;
    }

    public final void m(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < this.f13492a; i11++) {
            v0.d(sb2, i10, String.valueOf(WireFormat.getTagFieldNumber(this.f13493b[i11])), this.f13494c[i11]);
        }
    }

    public void makeImmutable() {
        if (this.f13496e) {
            this.f13496e = false;
        }
    }

    public void n(int i10, Object obj) {
        a();
        b(this.f13492a + 1);
        int[] iArr = this.f13493b;
        int i11 = this.f13492a;
        iArr[i11] = i10;
        this.f13494c[i11] = obj;
        this.f13492a = i11 + 1;
    }

    public void p(Writer writer) throws IOException {
        if (writer.fieldOrder() == Writer.FieldOrder.DESCENDING) {
            for (int i10 = this.f13492a - 1; i10 >= 0; i10--) {
                writer.writeMessageSetItem(WireFormat.getTagFieldNumber(this.f13493b[i10]), this.f13494c[i10]);
            }
            return;
        }
        for (int i11 = 0; i11 < this.f13492a; i11++) {
            writer.writeMessageSetItem(WireFormat.getTagFieldNumber(this.f13493b[i11]), this.f13494c[i11]);
        }
    }

    public void writeAsMessageSetTo(CodedOutputStream codedOutputStream) throws IOException {
        for (int i10 = 0; i10 < this.f13492a; i10++) {
            codedOutputStream.writeRawMessageSetExtension(WireFormat.getTagFieldNumber(this.f13493b[i10]), (ByteString) this.f13494c[i10]);
        }
    }

    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        for (int i10 = 0; i10 < this.f13492a; i10++) {
            int i11 = this.f13493b[i10];
            int tagFieldNumber = WireFormat.getTagFieldNumber(i11);
            int tagWireType = WireFormat.getTagWireType(i11);
            if (tagWireType == 0) {
                codedOutputStream.writeUInt64(tagFieldNumber, ((Long) this.f13494c[i10]).longValue());
            } else if (tagWireType == 1) {
                codedOutputStream.writeFixed64(tagFieldNumber, ((Long) this.f13494c[i10]).longValue());
            } else if (tagWireType == 2) {
                codedOutputStream.writeBytes(tagFieldNumber, (ByteString) this.f13494c[i10]);
            } else if (tagWireType == 3) {
                codedOutputStream.writeTag(tagFieldNumber, 3);
                ((p1) this.f13494c[i10]).writeTo(codedOutputStream);
                codedOutputStream.writeTag(tagFieldNumber, 4);
            } else {
                if (tagWireType != 5) {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
                codedOutputStream.writeFixed32(tagFieldNumber, ((Integer) this.f13494c[i10]).intValue());
            }
        }
    }

    public p1(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f13495d = -1;
        this.f13492a = i10;
        this.f13493b = iArr;
        this.f13494c = objArr;
        this.f13496e = z10;
    }

    public void writeTo(Writer writer) throws IOException {
        if (this.f13492a == 0) {
            return;
        }
        if (writer.fieldOrder() == Writer.FieldOrder.ASCENDING) {
            for (int i10 = 0; i10 < this.f13492a; i10++) {
                q(this.f13493b[i10], this.f13494c[i10], writer);
            }
            return;
        }
        for (int i11 = this.f13492a - 1; i11 >= 0; i11--) {
            q(this.f13493b[i11], this.f13494c[i11], writer);
        }
    }
}
