package org.apache.commons.codec.binary;

import com.google.common.base.Ascii;
import j$.util.Objects;
import java.util.Arrays;
import org.apache.commons.codec.CodecPolicy;
import org.apache.commons.codec.DecoderException;
import org.apache.commons.codec.EncoderException;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b implements ge.b, ge.a {
    protected static final int MASK_8BITS = 255;
    public static final int MIME_CHUNK_SIZE = 76;
    protected static final byte PAD_DEFAULT = 61;
    public static final int PEM_CHUNK_SIZE = 64;

    @Deprecated
    protected final byte PAD;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CodecPolicy f34427d;
    protected final int lineLength;
    protected final byte pad;
    protected static final CodecPolicy DECODING_POLICY_DEFAULT = CodecPolicy.LENIENT;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f34423e = {Ascii.CR, 10};

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f34428a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f34429b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public byte[] f34430c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f34431d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f34432e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f34433f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f34434g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f34435h;

        public String toString() {
            return String.format("%s[buffer=%s, currentLinePos=%s, eof=%s, ibitWorkArea=%s, lbitWorkArea=%s, modulus=%s, pos=%s, readPos=%s]", getClass().getSimpleName(), Arrays.toString(this.f34430c), Integer.valueOf(this.f34434g), Boolean.valueOf(this.f34433f), Integer.valueOf(this.f34428a), Long.valueOf(this.f34429b), Integer.valueOf(this.f34435h), Integer.valueOf(this.f34431d), Integer.valueOf(this.f34432e));
        }
    }

    public b(int i10, int i11, int i12, int i13) {
        this(i10, i11, i12, i13, PAD_DEFAULT);
    }

    public static int b(int i10, int i11) {
        return Integer.compare(i10 - Integer.MIN_VALUE, i11 - Integer.MIN_VALUE);
    }

    public static int c(int i10) {
        if (i10 >= 0) {
            if (i10 > 2147483639) {
                return i10;
            }
            return 2147483639;
        }
        throw new OutOfMemoryError("Unable to allocate array size: " + (((long) i10) & 4294967295L));
    }

    public static byte[] g(a aVar, int i10) {
        int length = aVar.f34430c.length * 2;
        if (b(length, i10) < 0) {
            length = i10;
        }
        if (b(length, 2147483639) > 0) {
            length = c(i10);
        }
        byte[] bArr = new byte[length];
        byte[] bArr2 = aVar.f34430c;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        aVar.f34430c = bArr;
        return bArr;
    }

    public static byte[] getChunkSeparator() {
        return (byte[]) f34423e.clone();
    }

    public static boolean isWhiteSpace(byte b10) {
        return b10 == 9 || b10 == 10 || b10 == 13 || b10 == 32;
    }

    public int a(a aVar) {
        if (aVar.f34430c != null) {
            return aVar.f34431d - aVar.f34432e;
        }
        return 0;
    }

    public boolean containsAlphabetOrPad(byte[] bArr) {
        if (bArr == null) {
            return false;
        }
        for (byte b10 : bArr) {
            if (this.pad == b10 || isInAlphabet(b10)) {
                return true;
            }
        }
        return false;
    }

    public abstract void d(byte[] bArr, int i10, int i11, a aVar);

    @Override // ge.a
    public byte[] decode(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        a aVar = new a();
        d(bArr, 0, bArr.length, aVar);
        d(bArr, 0, -1, aVar);
        int i10 = aVar.f34431d;
        byte[] bArr2 = new byte[i10];
        f(bArr2, 0, i10, aVar);
        return bArr2;
    }

    public abstract void e(byte[] bArr, int i10, int i11, a aVar);

    @Override // ge.b
    public byte[] encode(byte[] bArr) {
        return (bArr == null || bArr.length == 0) ? bArr : encode(bArr, 0, bArr.length);
    }

    public String encodeAsString(byte[] bArr) {
        return d.newStringUtf8(encode(bArr));
    }

    public String encodeToString(byte[] bArr) {
        return d.newStringUtf8(encode(bArr));
    }

    public byte[] ensureBufferSize(int i10, a aVar) {
        byte[] bArr = aVar.f34430c;
        if (bArr == null) {
            aVar.f34430c = new byte[Math.max(i10, getDefaultBufferSize())];
            aVar.f34431d = 0;
            aVar.f34432e = 0;
        } else {
            int i11 = aVar.f34431d;
            if ((i11 + i10) - bArr.length > 0) {
                return g(aVar, i11 + i10);
            }
        }
        return aVar.f34430c;
    }

    public int f(byte[] bArr, int i10, int i11, a aVar) {
        if (aVar.f34430c == null) {
            return aVar.f34433f ? -1 : 0;
        }
        int iMin = Math.min(a(aVar), i11);
        System.arraycopy(aVar.f34430c, aVar.f34432e, bArr, i10, iMin);
        int i12 = aVar.f34432e + iMin;
        aVar.f34432e = i12;
        if (i12 >= aVar.f34431d) {
            aVar.f34430c = null;
        }
        return iMin;
    }

    public CodecPolicy getCodecPolicy() {
        return this.f34427d;
    }

    public int getDefaultBufferSize() {
        return 8192;
    }

    public long getEncodedLength(byte[] bArr) {
        int length = bArr.length;
        long j10 = ((long) (((length + r0) - 1) / this.f34424a)) * ((long) this.f34425b);
        int i10 = this.lineLength;
        return i10 > 0 ? j10 + ((((((long) i10) + j10) - 1) / ((long) i10)) * ((long) this.f34426c)) : j10;
    }

    public abstract boolean isInAlphabet(byte b10);

    public boolean isInAlphabet(byte[] bArr, boolean z10) {
        for (byte b10 : bArr) {
            if (!isInAlphabet(b10) && (!z10 || (b10 != this.pad && !isWhiteSpace(b10)))) {
                return false;
            }
        }
        return true;
    }

    public boolean isStrictDecoding() {
        return this.f34427d == CodecPolicy.STRICT;
    }

    public b(int i10, int i11, int i12, int i13, byte b10) {
        this(i10, i11, i12, i13, b10, DECODING_POLICY_DEFAULT);
    }

    public b(int i10, int i11, int i12, int i13, byte b10, CodecPolicy codecPolicy) {
        this.PAD = PAD_DEFAULT;
        this.f34424a = i10;
        this.f34425b = i11;
        this.lineLength = (i12 <= 0 || i13 <= 0) ? 0 : (i12 / i11) * i11;
        this.f34426c = i13;
        this.pad = b10;
        Objects.requireNonNull(codecPolicy, "codecPolicy");
        this.f34427d = codecPolicy;
    }

    public byte[] encode(byte[] bArr, int i10, int i11) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        a aVar = new a();
        e(bArr, i10, i11, aVar);
        e(bArr, i10, -1, aVar);
        int i12 = aVar.f34431d - aVar.f34432e;
        byte[] bArr2 = new byte[i12];
        f(bArr2, 0, i12, aVar);
        return bArr2;
    }

    public boolean isInAlphabet(String str) {
        return isInAlphabet(d.getBytesUtf8(str), true);
    }

    @Override // ge.a, ge.c
    public Object decode(Object obj) throws DecoderException {
        if (obj instanceof byte[]) {
            return decode((byte[]) obj);
        }
        if (obj instanceof String) {
            return decode((String) obj);
        }
        throw new DecoderException("Parameter supplied to Base-N decode is not a byte[] or a String");
    }

    @Override // ge.b, ge.d
    public Object encode(Object obj) throws EncoderException {
        if (obj instanceof byte[]) {
            return encode((byte[]) obj);
        }
        throw new EncoderException("Parameter supplied to Base-N encode is not a byte[]");
    }

    public byte[] decode(String str) {
        return decode(d.getBytesUtf8(str));
    }
}
