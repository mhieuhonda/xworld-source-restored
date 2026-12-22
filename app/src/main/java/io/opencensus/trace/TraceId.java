package io.opencensus.trace;

import io.opencensus.internal.Utils;
import java.util.Random;

/* JADX INFO: loaded from: classes6.dex */
public final class TraceId implements Comparable<TraceId> {
    private static final int BASE16_SIZE = 32;
    public static final TraceId INVALID = new TraceId(0, 0);
    private static final long INVALID_ID = 0;
    public static final int SIZE = 16;
    private final long idHi;
    private final long idLo;

    private TraceId(long j10, long j11) {
        this.idHi = j10;
        this.idLo = j11;
    }

    public static TraceId fromBytes(byte[] bArr) {
        Utils.checkNotNull(bArr, "src");
        Utils.checkArgument(bArr.length == 16, "Invalid size: expected %s, got %s", 16, Integer.valueOf(bArr.length));
        return fromBytes(bArr, 0);
    }

    public static TraceId fromLowerBase16(CharSequence charSequence) {
        Utils.checkNotNull(charSequence, "src");
        Utils.checkArgument(charSequence.length() == 32, "Invalid size: expected %s, got %s", 32, Integer.valueOf(charSequence.length()));
        return fromLowerBase16(charSequence, 0);
    }

    public static TraceId generateRandomId(Random random) {
        long jNextLong;
        long jNextLong2;
        do {
            jNextLong = random.nextLong();
            jNextLong2 = random.nextLong();
            if (jNextLong != 0) {
                break;
            }
        } while (jNextLong2 == 0);
        return new TraceId(jNextLong, jNextLong2);
    }

    public void copyBytesTo(byte[] bArr, int i10) {
        BigendianEncoding.longToByteArray(this.idHi, bArr, i10);
        BigendianEncoding.longToByteArray(this.idLo, bArr, i10 + 8);
    }

    public void copyLowerBase16To(char[] cArr, int i10) {
        BigendianEncoding.longToBase16String(this.idHi, cArr, i10);
        BigendianEncoding.longToBase16String(this.idLo, cArr, i10 + 16);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TraceId)) {
            return false;
        }
        TraceId traceId = (TraceId) obj;
        return this.idHi == traceId.idHi && this.idLo == traceId.idLo;
    }

    public byte[] getBytes() {
        byte[] bArr = new byte[16];
        BigendianEncoding.longToByteArray(this.idHi, bArr, 0);
        BigendianEncoding.longToByteArray(this.idLo, bArr, 8);
        return bArr;
    }

    public long getLowerLong() {
        long j10 = this.idHi;
        return j10 < 0 ? -j10 : j10;
    }

    public int hashCode() {
        long j10 = this.idHi;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) + 31) * 31;
        long j11 = this.idLo;
        return i10 + ((int) ((j11 >>> 32) ^ j11));
    }

    public boolean isValid() {
        return (this.idHi == 0 && this.idLo == 0) ? false : true;
    }

    public String toLowerBase16() {
        char[] cArr = new char[32];
        copyLowerBase16To(cArr, 0);
        return new String(cArr);
    }

    public String toString() {
        return "TraceId{traceId=" + toLowerBase16() + "}";
    }

    @Override // java.lang.Comparable
    public int compareTo(TraceId traceId) {
        long j10 = this.idHi;
        long j11 = traceId.idHi;
        if (j10 != j11) {
            return j10 < j11 ? -1 : 1;
        }
        long j12 = this.idLo;
        long j13 = traceId.idLo;
        if (j12 == j13) {
            return 0;
        }
        return j12 < j13 ? -1 : 1;
    }

    public static TraceId fromBytes(byte[] bArr, int i10) {
        Utils.checkNotNull(bArr, "src");
        return new TraceId(BigendianEncoding.longFromByteArray(bArr, i10), BigendianEncoding.longFromByteArray(bArr, i10 + 8));
    }

    public static TraceId fromLowerBase16(CharSequence charSequence, int i10) {
        Utils.checkNotNull(charSequence, "src");
        return new TraceId(BigendianEncoding.longFromBase16String(charSequence, i10), BigendianEncoding.longFromBase16String(charSequence, i10 + 16));
    }
}
