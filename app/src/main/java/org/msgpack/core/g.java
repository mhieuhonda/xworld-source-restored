package org.msgpack.core;

import com.google.common.base.Ascii;
import fk.z;
import j$.time.Instant;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import org.msgpack.core.c;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes7.dex */
public class g implements Closeable, Flushable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f36439h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f36442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public org.msgpack.core.buffer.g f36443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f36444e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f36445f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CharsetEncoder f36446g;
    protected org.msgpack.core.buffer.i out;

    static {
        boolean z10 = false;
        try {
            Class<?> cls = Class.forName("android.os.Build$VERSION");
            int i10 = cls.getField("SDK_INT").getInt(cls.getConstructor(null).newInstance(null));
            if (i10 >= 14 && i10 < 21) {
                z10 = true;
            }
        } catch (ClassNotFoundException unused) {
        } catch (IllegalAccessException e10) {
            e10.printStackTrace();
        } catch (InstantiationException e11) {
            e11.printStackTrace();
        } catch (NoSuchFieldException e12) {
            e12.printStackTrace();
        } catch (NoSuchMethodException e13) {
            e13.printStackTrace();
        } catch (InvocationTargetException e14) {
            e14.printStackTrace();
        }
        f36439h = z10;
    }

    public g(org.msgpack.core.buffer.i iVar, c.b bVar) {
        this.out = (org.msgpack.core.buffer.i) i.checkNotNull(iVar, "MessageBufferOutput is null");
        this.f36440a = bVar.getSmallStringOptimizationThreshold();
        this.f36441b = bVar.getBufferFlushThreshold();
        this.f36442c = bVar.isStr8FormatSupport();
    }

    public final int a(int i10, String str) {
        f();
        org.msgpack.core.buffer.g gVar = this.f36443d;
        ByteBuffer byteBufferSliceAsByteBuffer = gVar.sliceAsByteBuffer(i10, gVar.size() - i10);
        int iPosition = byteBufferSliceAsByteBuffer.position();
        CoderResult coderResultEncode = this.f36446g.encode(CharBuffer.wrap(str), byteBufferSliceAsByteBuffer, true);
        if (coderResultEncode.isError()) {
            try {
                coderResultEncode.throwException();
            } catch (CharacterCodingException e10) {
                throw new MessageStringCodingException(e10);
            }
        }
        if (coderResultEncode.isUnderflow() && !coderResultEncode.isOverflow() && this.f36446g.flush(byteBufferSliceAsByteBuffer).isUnderflow()) {
            return byteBufferSliceAsByteBuffer.position() - iPosition;
        }
        return -1;
    }

    public g addPayload(byte[] bArr) throws IOException {
        return addPayload(bArr, 0, bArr.length);
    }

    public final void b(int i10) throws IOException {
        org.msgpack.core.buffer.g gVar = this.f36443d;
        if (gVar == null) {
            this.f36443d = this.out.next(i10);
        } else if (this.f36444e + i10 >= gVar.size()) {
            d();
            this.f36443d = this.out.next(i10);
        }
    }

    public void clear() {
        this.f36444e = 0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
        } finally {
            this.out.close();
        }
    }

    public final void d() throws IOException {
        this.out.writeBuffer(this.f36444e);
        this.f36443d = null;
        this.f36445f += (long) this.f36444e;
        this.f36444e = 0;
    }

    public final void e(String str) throws IOException {
        byte[] bytes = str.getBytes(c.UTF8);
        packRawStringHeader(bytes.length);
        addPayload(bytes);
    }

    public final void f() {
        if (this.f36446g == null) {
            CharsetEncoder charsetEncoderNewEncoder = c.UTF8.newEncoder();
            CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
            this.f36446g = charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        }
        this.f36446g.reset();
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        if (this.f36444e > 0) {
            d();
        }
        this.out.flush();
    }

    public final void g(byte b10) throws IOException {
        b(1);
        org.msgpack.core.buffer.g gVar = this.f36443d;
        int i10 = this.f36444e;
        this.f36444e = i10 + 1;
        gVar.putByte(i10, b10);
    }

    public long getTotalWrittenBytes() {
        return this.f36445f + ((long) this.f36444e);
    }

    public final void h(byte b10, byte b11) throws IOException {
        b(2);
        org.msgpack.core.buffer.g gVar = this.f36443d;
        int i10 = this.f36444e;
        this.f36444e = i10 + 1;
        gVar.putByte(i10, b10);
        org.msgpack.core.buffer.g gVar2 = this.f36443d;
        int i11 = this.f36444e;
        this.f36444e = i11 + 1;
        gVar2.putByte(i11, b11);
    }

    public final void i(byte b10, double d10) throws IOException {
        b(9);
        org.msgpack.core.buffer.g gVar = this.f36443d;
        int i10 = this.f36444e;
        this.f36444e = i10 + 1;
        gVar.putByte(i10, b10);
        this.f36443d.putDouble(this.f36444e, d10);
        this.f36444e += 8;
    }

    public final void j(byte b10, float f10) throws IOException {
        b(5);
        org.msgpack.core.buffer.g gVar = this.f36443d;
        int i10 = this.f36444e;
        this.f36444e = i10 + 1;
        gVar.putByte(i10, b10);
        this.f36443d.putFloat(this.f36444e, f10);
        this.f36444e += 4;
    }

    public final void k(byte b10, int i10) throws IOException {
        b(5);
        org.msgpack.core.buffer.g gVar = this.f36443d;
        int i11 = this.f36444e;
        this.f36444e = i11 + 1;
        gVar.putByte(i11, b10);
        this.f36443d.putInt(this.f36444e, i10);
        this.f36444e += 4;
    }

    public final void l(byte b10, long j10) throws IOException {
        b(9);
        org.msgpack.core.buffer.g gVar = this.f36443d;
        int i10 = this.f36444e;
        this.f36444e = i10 + 1;
        gVar.putByte(i10, b10);
        this.f36443d.putLong(this.f36444e, j10);
        this.f36444e += 8;
    }

    public final void m(byte b10, short s10) throws IOException {
        b(3);
        org.msgpack.core.buffer.g gVar = this.f36443d;
        int i10 = this.f36444e;
        this.f36444e = i10 + 1;
        gVar.putByte(i10, b10);
        this.f36443d.putShort(this.f36444e, s10);
        this.f36444e += 2;
    }

    public final void n(int i10) throws IOException {
        b(6);
        org.msgpack.core.buffer.g gVar = this.f36443d;
        int i11 = this.f36444e;
        this.f36444e = i11 + 1;
        gVar.putByte(i11, c.a.FIXEXT4);
        org.msgpack.core.buffer.g gVar2 = this.f36443d;
        int i12 = this.f36444e;
        this.f36444e = i12 + 1;
        gVar2.putByte(i12, (byte) -1);
        this.f36443d.putInt(this.f36444e, i10);
        this.f36444e += 4;
    }

    public final void o(long j10) throws IOException {
        b(10);
        org.msgpack.core.buffer.g gVar = this.f36443d;
        int i10 = this.f36444e;
        this.f36444e = i10 + 1;
        gVar.putByte(i10, c.a.FIXEXT8);
        org.msgpack.core.buffer.g gVar2 = this.f36443d;
        int i11 = this.f36444e;
        this.f36444e = i11 + 1;
        gVar2.putByte(i11, (byte) -1);
        this.f36443d.putLong(this.f36444e, j10);
        this.f36444e += 8;
    }

    public final void p(long j10, int i10) throws IOException {
        b(15);
        org.msgpack.core.buffer.g gVar = this.f36443d;
        int i11 = this.f36444e;
        this.f36444e = i11 + 1;
        gVar.putByte(i11, c.a.EXT8);
        org.msgpack.core.buffer.g gVar2 = this.f36443d;
        int i12 = this.f36444e;
        this.f36444e = i12 + 1;
        gVar2.putByte(i12, Ascii.FF);
        org.msgpack.core.buffer.g gVar3 = this.f36443d;
        int i13 = this.f36444e;
        this.f36444e = i13 + 1;
        gVar3.putByte(i13, (byte) -1);
        this.f36443d.putInt(this.f36444e, i10);
        int i14 = this.f36444e + 4;
        this.f36444e = i14;
        this.f36443d.putLong(i14, j10);
        this.f36444e += 8;
    }

    public g packArrayHeader(int i10) throws IOException {
        if (i10 < 0) {
            throw new IllegalArgumentException("array size must be >= 0");
        }
        if (i10 < 16) {
            g((byte) (i10 | (-112)));
            return this;
        }
        if (i10 < 65536) {
            m(c.a.ARRAY16, (short) i10);
            return this;
        }
        k(c.a.ARRAY32, i10);
        return this;
    }

    public g packBigInteger(BigInteger bigInteger) throws IOException {
        if (bigInteger.bitLength() <= 63) {
            packLong(bigInteger.longValue());
            return this;
        }
        if (bigInteger.bitLength() != 64 || bigInteger.signum() != 1) {
            throw new IllegalArgumentException("MessagePack cannot serialize BigInteger larger than 2^64-1");
        }
        l(c.a.UINT64, bigInteger.longValue());
        return this;
    }

    public g packBinaryHeader(int i10) throws IOException {
        if (i10 < 256) {
            h(c.a.BIN8, (byte) i10);
            return this;
        }
        if (i10 < 65536) {
            m(c.a.BIN16, (short) i10);
            return this;
        }
        k(c.a.BIN32, i10);
        return this;
    }

    public g packBoolean(boolean z10) throws IOException {
        g(z10 ? c.a.TRUE : c.a.FALSE);
        return this;
    }

    public g packByte(byte b10) throws IOException {
        if (b10 < -32) {
            h(c.a.INT8, b10);
            return this;
        }
        g(b10);
        return this;
    }

    public g packDouble(double d10) throws IOException {
        i(c.a.FLOAT64, d10);
        return this;
    }

    public g packExtensionTypeHeader(byte b10, int i10) throws IOException {
        if (i10 >= 256) {
            if (i10 < 65536) {
                m(c.a.EXT16, (short) i10);
                g(b10);
                return this;
            }
            k(c.a.EXT32, i10);
            g(b10);
            return this;
        }
        if (i10 <= 0 || ((i10 - 1) & i10) != 0) {
            h(c.a.EXT8, (byte) i10);
            g(b10);
            return this;
        }
        if (i10 == 1) {
            h(c.a.FIXEXT1, b10);
            return this;
        }
        if (i10 == 2) {
            h(c.a.FIXEXT2, b10);
            return this;
        }
        if (i10 == 4) {
            h(c.a.FIXEXT4, b10);
            return this;
        }
        if (i10 == 8) {
            h(c.a.FIXEXT8, b10);
            return this;
        }
        if (i10 == 16) {
            h(c.a.FIXEXT16, b10);
            return this;
        }
        h(c.a.EXT8, (byte) i10);
        g(b10);
        return this;
    }

    public g packFloat(float f10) throws IOException {
        j(c.a.FLOAT32, f10);
        return this;
    }

    public g packInt(int i10) throws IOException {
        if (i10 < -32) {
            if (i10 < -32768) {
                k(c.a.INT32, i10);
                return this;
            }
            if (i10 < -128) {
                m(c.a.INT16, (short) i10);
                return this;
            }
            h(c.a.INT8, (byte) i10);
            return this;
        }
        if (i10 < 128) {
            g((byte) i10);
            return this;
        }
        if (i10 < 256) {
            h(c.a.UINT8, (byte) i10);
            return this;
        }
        if (i10 < 65536) {
            m(c.a.UINT16, (short) i10);
            return this;
        }
        k(c.a.UINT32, i10);
        return this;
    }

    public g packLong(long j10) throws IOException {
        if (j10 < -32) {
            if (j10 < -32768) {
                if (j10 < -2147483648L) {
                    l(c.a.INT64, j10);
                    return this;
                }
                k(c.a.INT32, (int) j10);
                return this;
            }
            if (j10 < -128) {
                m(c.a.INT16, (short) j10);
                return this;
            }
            h(c.a.INT8, (byte) j10);
            return this;
        }
        if (j10 < 128) {
            g((byte) j10);
            return this;
        }
        if (j10 < 65536) {
            if (j10 < 256) {
                h(c.a.UINT8, (byte) j10);
                return this;
            }
            m(c.a.UINT16, (short) j10);
            return this;
        }
        if (j10 < IjkMediaMeta.AV_CH_WIDE_RIGHT) {
            k(c.a.UINT32, (int) j10);
            return this;
        }
        l(c.a.UINT64, j10);
        return this;
    }

    public g packMapHeader(int i10) throws IOException {
        if (i10 < 0) {
            throw new IllegalArgumentException("map size must be >= 0");
        }
        if (i10 < 16) {
            g((byte) (i10 | (-128)));
            return this;
        }
        if (i10 < 65536) {
            m(c.a.MAP16, (short) i10);
            return this;
        }
        k(c.a.MAP32, i10);
        return this;
    }

    public g packNil() throws IOException {
        g(c.a.NIL);
        return this;
    }

    public g packRawStringHeader(int i10) throws IOException {
        if (i10 < 32) {
            g((byte) (i10 | (-96)));
            return this;
        }
        if (this.f36442c && i10 < 256) {
            h(c.a.STR8, (byte) i10);
            return this;
        }
        if (i10 < 65536) {
            m(c.a.STR16, (short) i10);
            return this;
        }
        k(c.a.STR32, i10);
        return this;
    }

    public g packShort(short s10) throws IOException {
        if (s10 < -32) {
            if (s10 < -128) {
                m(c.a.INT16, s10);
                return this;
            }
            h(c.a.INT8, (byte) s10);
            return this;
        }
        if (s10 < 128) {
            g((byte) s10);
            return this;
        }
        if (s10 < 256) {
            h(c.a.UINT8, (byte) s10);
            return this;
        }
        m(c.a.UINT16, s10);
        return this;
    }

    public g packString(String str) throws IOException {
        if (str.length() <= 0) {
            packRawStringHeader(0);
            return this;
        }
        if (f36439h || str.length() < this.f36440a) {
            e(str);
            return this;
        }
        if (str.length() < 256) {
            b((str.length() * 6) + 3);
            int iA = a(this.f36444e + 2, str);
            if (iA >= 0) {
                if (this.f36442c && iA < 256) {
                    org.msgpack.core.buffer.g gVar = this.f36443d;
                    int i10 = this.f36444e;
                    this.f36444e = i10 + 1;
                    gVar.putByte(i10, c.a.STR8);
                    org.msgpack.core.buffer.g gVar2 = this.f36443d;
                    int i11 = this.f36444e;
                    this.f36444e = i11 + 1;
                    gVar2.putByte(i11, (byte) iA);
                    this.f36444e += iA;
                    return this;
                }
                if (iA >= 65536) {
                    throw new IllegalArgumentException("Unexpected UTF-8 encoder state");
                }
                org.msgpack.core.buffer.g gVar3 = this.f36443d;
                int i12 = this.f36444e;
                gVar3.putMessageBuffer(i12 + 3, gVar3, i12 + 2, iA);
                org.msgpack.core.buffer.g gVar4 = this.f36443d;
                int i13 = this.f36444e;
                this.f36444e = i13 + 1;
                gVar4.putByte(i13, c.a.STR16);
                this.f36443d.putShort(this.f36444e, (short) iA);
                this.f36444e = this.f36444e + 2 + iA;
                return this;
            }
        } else if (str.length() < 65536) {
            b((str.length() * 6) + 5);
            int iA2 = a(this.f36444e + 3, str);
            if (iA2 >= 0) {
                if (iA2 < 65536) {
                    org.msgpack.core.buffer.g gVar5 = this.f36443d;
                    int i14 = this.f36444e;
                    this.f36444e = i14 + 1;
                    gVar5.putByte(i14, c.a.STR16);
                    this.f36443d.putShort(this.f36444e, (short) iA2);
                    this.f36444e = this.f36444e + 2 + iA2;
                    return this;
                }
                if (iA2 >= IjkMediaMeta.AV_CH_WIDE_RIGHT) {
                    throw new IllegalArgumentException("Unexpected UTF-8 encoder state");
                }
                org.msgpack.core.buffer.g gVar6 = this.f36443d;
                int i15 = this.f36444e;
                gVar6.putMessageBuffer(i15 + 5, gVar6, i15 + 3, iA2);
                org.msgpack.core.buffer.g gVar7 = this.f36443d;
                int i16 = this.f36444e;
                this.f36444e = i16 + 1;
                gVar7.putByte(i16, c.a.STR32);
                this.f36443d.putInt(this.f36444e, iA2);
                this.f36444e = this.f36444e + 4 + iA2;
                return this;
            }
        }
        e(str);
        return this;
    }

    public g packTimestamp(Instant instant) throws IOException {
        return packTimestamp(instant.getEpochSecond(), instant.getNano());
    }

    public g packValue(z zVar) throws IOException {
        zVar.writeTo(this);
        return this;
    }

    public org.msgpack.core.buffer.i reset(org.msgpack.core.buffer.i iVar) throws IOException {
        org.msgpack.core.buffer.i iVar2 = (org.msgpack.core.buffer.i) i.checkNotNull(iVar, "MessageBufferOutput is null");
        flush();
        org.msgpack.core.buffer.i iVar3 = this.out;
        this.out = iVar2;
        this.f36445f = 0L;
        return iVar3;
    }

    public g writePayload(byte[] bArr) throws IOException {
        return writePayload(bArr, 0, bArr.length);
    }

    public g addPayload(byte[] bArr, int i10, int i11) throws IOException {
        org.msgpack.core.buffer.g gVar = this.f36443d;
        if (gVar != null) {
            int size = gVar.size();
            int i12 = this.f36444e;
            if (size - i12 >= i11 && i11 <= this.f36441b) {
                this.f36443d.putBytes(i12, bArr, i10, i11);
                this.f36444e += i11;
                return this;
            }
        }
        flush();
        this.out.add(bArr, i10, i11);
        this.f36445f += (long) i11;
        return this;
    }

    public g packTimestamp(long j10) throws IOException {
        return packTimestamp(Instant.ofEpochMilli(j10));
    }

    public g writePayload(byte[] bArr, int i10, int i11) throws IOException {
        org.msgpack.core.buffer.g gVar = this.f36443d;
        if (gVar != null) {
            int size = gVar.size();
            int i12 = this.f36444e;
            if (size - i12 >= i11 && i11 <= this.f36441b) {
                this.f36443d.putBytes(i12, bArr, i10, i11);
                this.f36444e += i11;
                return this;
            }
        }
        flush();
        this.out.write(bArr, i10, i11);
        this.f36445f += (long) i11;
        return this;
    }

    public g packTimestamp(long j10, int i10) throws IOException, ArithmeticException {
        long j11 = i10;
        long jA = e.a(j10, d.a(j11, 1000000000L));
        long jA2 = f.a(j11, 1000000000L);
        if ((jA >>> 34) != 0) {
            p(jA, (int) jA2);
            return this;
        }
        long j12 = (jA2 << 34) | jA;
        if (((-4294967296L) & j12) == 0) {
            n((int) jA);
            return this;
        }
        o(j12);
        return this;
    }
}
