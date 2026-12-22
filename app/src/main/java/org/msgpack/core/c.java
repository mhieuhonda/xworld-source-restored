package org.msgpack.core;

import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;
import java.nio.charset.CodingErrorAction;
import org.msgpack.core.buffer.j;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c {
    public static final Charset UTF8 = Charset.forName("UTF-8");
    public static final b DEFAULT_PACKER_CONFIG = new b();
    public static final C0514c DEFAULT_UNPACKER_CONFIG = new C0514c();

    public static final class a {
        public static final byte ARRAY16 = -36;
        public static final byte ARRAY32 = -35;
        public static final byte BIN16 = -59;
        public static final byte BIN32 = -58;
        public static final byte BIN8 = -60;
        public static final byte EXT16 = -56;
        public static final byte EXT32 = -55;
        public static final byte EXT8 = -57;
        public static final byte EXT_TIMESTAMP = -1;
        public static final byte FALSE = -62;
        public static final byte FIXARRAY_PREFIX = -112;
        public static final byte FIXEXT1 = -44;
        public static final byte FIXEXT16 = -40;
        public static final byte FIXEXT2 = -43;
        public static final byte FIXEXT4 = -42;
        public static final byte FIXEXT8 = -41;
        public static final byte FIXMAP_PREFIX = -128;
        public static final byte FIXSTR_PREFIX = -96;
        public static final byte FLOAT32 = -54;
        public static final byte FLOAT64 = -53;
        public static final byte INT16 = -47;
        public static final byte INT32 = -46;
        public static final byte INT64 = -45;
        public static final byte INT8 = -48;
        public static final byte MAP16 = -34;
        public static final byte MAP32 = -33;
        public static final byte NEGFIXINT_PREFIX = -32;
        public static final byte NEVER_USED = -63;
        public static final byte NIL = -64;
        public static final byte POSFIXINT_MASK = -128;
        public static final byte STR16 = -38;
        public static final byte STR32 = -37;
        public static final byte STR8 = -39;
        public static final byte TRUE = -61;
        public static final byte UINT16 = -51;
        public static final byte UINT32 = -50;
        public static final byte UINT64 = -49;
        public static final byte UINT8 = -52;

        public static final boolean isFixInt(byte b10) {
            int i10 = b10 & 255;
            return i10 <= 127 || i10 >= 224;
        }

        public static final boolean isFixStr(byte b10) {
            return (b10 & NEGFIXINT_PREFIX) == -96;
        }

        public static final boolean isFixedArray(byte b10) {
            return (b10 & (-16)) == -112;
        }

        public static final boolean isFixedMap(byte b10) {
            return (b10 & (-16)) == -128;
        }

        public static final boolean isFixedRaw(byte b10) {
            return (b10 & NEGFIXINT_PREFIX) == -96;
        }

        public static final boolean isNegFixInt(byte b10) {
            return (b10 & NEGFIXINT_PREFIX) == -32;
        }

        public static final boolean isPosFixInt(byte b10) {
            return (b10 & (-128)) == 0;
        }
    }

    public static class b implements Cloneable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f36428a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f36429b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f36430c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f36431d;

        public b() {
            this.f36428a = 512;
            this.f36429b = 8192;
            this.f36430c = 8192;
            this.f36431d = true;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f36428a == bVar.f36428a && this.f36429b == bVar.f36429b && this.f36430c == bVar.f36430c && this.f36431d == bVar.f36431d;
        }

        public int getBufferFlushThreshold() {
            return this.f36429b;
        }

        public int getBufferSize() {
            return this.f36430c;
        }

        public int getSmallStringOptimizationThreshold() {
            return this.f36428a;
        }

        public int hashCode() {
            return (((((this.f36428a * 31) + this.f36429b) * 31) + this.f36430c) * 31) + (this.f36431d ? 1 : 0);
        }

        public boolean isStr8FormatSupport() {
            return this.f36431d;
        }

        public org.msgpack.core.b newBufferPacker() {
            return new org.msgpack.core.b(this);
        }

        public g newPacker(org.msgpack.core.buffer.i iVar) {
            return new g(iVar, this);
        }

        public b withBufferFlushThreshold(int i10) {
            b bVarClone = clone();
            bVarClone.f36429b = i10;
            return bVarClone;
        }

        public b withBufferSize(int i10) {
            b bVarClone = clone();
            bVarClone.f36430c = i10;
            return bVarClone;
        }

        public b withSmallStringOptimizationThreshold(int i10) {
            b bVarClone = clone();
            bVarClone.f36428a = i10;
            return bVarClone;
        }

        public b withStr8FormatSupport(boolean z10) {
            b bVarClone = clone();
            bVarClone.f36431d = z10;
            return bVarClone;
        }

        public b clone() {
            return new b(this);
        }

        public g newPacker(OutputStream outputStream) {
            return newPacker(new j(outputStream, this.f36430c));
        }

        public g newPacker(WritableByteChannel writableByteChannel) {
            return newPacker(new org.msgpack.core.buffer.e(writableByteChannel, this.f36430c));
        }

        public b(b bVar) {
            this.f36428a = 512;
            this.f36429b = 8192;
            this.f36430c = 8192;
            this.f36431d = true;
            this.f36428a = bVar.f36428a;
            this.f36429b = bVar.f36429b;
            this.f36430c = bVar.f36430c;
            this.f36431d = bVar.f36431d;
        }
    }

    /* JADX INFO: renamed from: org.msgpack.core.c$c, reason: collision with other inner class name */
    public static class C0514c implements Cloneable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f36432a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f36433b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CodingErrorAction f36434c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public CodingErrorAction f36435d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f36436e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f36437f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f36438g;

        public C0514c() {
            this.f36432a = true;
            this.f36433b = true;
            CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
            this.f36434c = codingErrorAction;
            this.f36435d = codingErrorAction;
            this.f36436e = Integer.MAX_VALUE;
            this.f36437f = 8192;
            this.f36438g = 8192;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C0514c)) {
                return false;
            }
            C0514c c0514c = (C0514c) obj;
            return this.f36432a == c0514c.f36432a && this.f36433b == c0514c.f36433b && this.f36434c == c0514c.f36434c && this.f36435d == c0514c.f36435d && this.f36436e == c0514c.f36436e && this.f36438g == c0514c.f36438g && this.f36437f == c0514c.f36437f;
        }

        public CodingErrorAction getActionOnMalformedString() {
            return this.f36434c;
        }

        public CodingErrorAction getActionOnUnmappableString() {
            return this.f36435d;
        }

        public boolean getAllowReadingBinaryAsString() {
            return this.f36433b;
        }

        public boolean getAllowReadingStringAsBinary() {
            return this.f36432a;
        }

        public int getBufferSize() {
            return this.f36437f;
        }

        public int getStringDecoderBufferSize() {
            return this.f36438g;
        }

        public int getStringSizeLimit() {
            return this.f36436e;
        }

        public int hashCode() {
            int i10 = (((this.f36432a ? 1 : 0) * 31) + (this.f36433b ? 1 : 0)) * 31;
            CodingErrorAction codingErrorAction = this.f36434c;
            int iHashCode = (i10 + (codingErrorAction != null ? codingErrorAction.hashCode() : 0)) * 31;
            CodingErrorAction codingErrorAction2 = this.f36435d;
            return ((((((iHashCode + (codingErrorAction2 != null ? codingErrorAction2.hashCode() : 0)) * 31) + this.f36436e) * 31) + this.f36437f) * 31) + this.f36438g;
        }

        public h newUnpacker(org.msgpack.core.buffer.h hVar) {
            return new h(hVar, this);
        }

        public C0514c withActionOnMalformedString(CodingErrorAction codingErrorAction) {
            C0514c c0514cClone = clone();
            c0514cClone.f36434c = codingErrorAction;
            return c0514cClone;
        }

        public C0514c withActionOnUnmappableString(CodingErrorAction codingErrorAction) {
            C0514c c0514cClone = clone();
            c0514cClone.f36435d = codingErrorAction;
            return c0514cClone;
        }

        public C0514c withAllowReadingBinaryAsString(boolean z10) {
            C0514c c0514cClone = clone();
            c0514cClone.f36433b = z10;
            return c0514cClone;
        }

        public C0514c withAllowReadingStringAsBinary(boolean z10) {
            C0514c c0514cClone = clone();
            c0514cClone.f36432a = z10;
            return c0514cClone;
        }

        public C0514c withBufferSize(int i10) {
            C0514c c0514cClone = clone();
            c0514cClone.f36437f = i10;
            return c0514cClone;
        }

        public C0514c withStringDecoderBufferSize(int i10) {
            C0514c c0514cClone = clone();
            c0514cClone.f36438g = i10;
            return c0514cClone;
        }

        public C0514c withStringSizeLimit(int i10) {
            C0514c c0514cClone = clone();
            c0514cClone.f36436e = i10;
            return c0514cClone;
        }

        public C0514c clone() {
            return new C0514c(this);
        }

        public h newUnpacker(InputStream inputStream) {
            return newUnpacker(new org.msgpack.core.buffer.f(inputStream, this.f36437f));
        }

        public h newUnpacker(ReadableByteChannel readableByteChannel) {
            return newUnpacker(new org.msgpack.core.buffer.d(readableByteChannel, this.f36437f));
        }

        public h newUnpacker(byte[] bArr) {
            return newUnpacker(new org.msgpack.core.buffer.a(bArr));
        }

        public h newUnpacker(byte[] bArr, int i10, int i11) {
            return newUnpacker(new org.msgpack.core.buffer.a(bArr, i10, i11));
        }

        public h newUnpacker(ByteBuffer byteBuffer) {
            return newUnpacker(new org.msgpack.core.buffer.c(byteBuffer));
        }

        public C0514c(C0514c c0514c) {
            this.f36432a = true;
            this.f36433b = true;
            CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
            this.f36434c = codingErrorAction;
            this.f36435d = codingErrorAction;
            this.f36436e = Integer.MAX_VALUE;
            this.f36437f = 8192;
            this.f36438g = 8192;
            this.f36432a = c0514c.f36432a;
            this.f36433b = c0514c.f36433b;
            this.f36434c = c0514c.f36434c;
            this.f36435d = c0514c.f36435d;
            this.f36436e = c0514c.f36436e;
            this.f36437f = c0514c.f36437f;
        }
    }

    public static org.msgpack.core.b newDefaultBufferPacker() {
        return DEFAULT_PACKER_CONFIG.newBufferPacker();
    }

    public static g newDefaultPacker(org.msgpack.core.buffer.i iVar) {
        return DEFAULT_PACKER_CONFIG.newPacker(iVar);
    }

    public static h newDefaultUnpacker(org.msgpack.core.buffer.h hVar) {
        return DEFAULT_UNPACKER_CONFIG.newUnpacker(hVar);
    }

    public static g newDefaultPacker(OutputStream outputStream) {
        return DEFAULT_PACKER_CONFIG.newPacker(outputStream);
    }

    public static h newDefaultUnpacker(InputStream inputStream) {
        return DEFAULT_UNPACKER_CONFIG.newUnpacker(inputStream);
    }

    public static g newDefaultPacker(WritableByteChannel writableByteChannel) {
        return DEFAULT_PACKER_CONFIG.newPacker(writableByteChannel);
    }

    public static h newDefaultUnpacker(ReadableByteChannel readableByteChannel) {
        return DEFAULT_UNPACKER_CONFIG.newUnpacker(readableByteChannel);
    }

    public static h newDefaultUnpacker(byte[] bArr) {
        return DEFAULT_UNPACKER_CONFIG.newUnpacker(bArr);
    }

    public static h newDefaultUnpacker(byte[] bArr, int i10, int i11) {
        return DEFAULT_UNPACKER_CONFIG.newUnpacker(bArr, i10, i11);
    }

    public static h newDefaultUnpacker(ByteBuffer byteBuffer) {
        return DEFAULT_UNPACKER_CONFIG.newUnpacker(byteBuffer);
    }
}
