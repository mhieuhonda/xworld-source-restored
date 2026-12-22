package io.opencensus.trace;

import io.opencensus.internal.Utils;
import java.util.Random;

/* JADX INFO: loaded from: classes6.dex */
public final class SpanId implements Comparable<SpanId> {
    private static final int BASE16_SIZE = 16;
    public static final SpanId INVALID = new SpanId(0);
    private static final long INVALID_ID = 0;
    public static final int SIZE = 8;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final long f28176id;

    private SpanId(long j10) {
        this.f28176id = j10;
    }

    public static SpanId fromBytes(byte[] bArr) {
        Utils.checkNotNull(bArr, "src");
        Utils.checkArgument(bArr.length == 8, "Invalid size: expected %s, got %s", 8, Integer.valueOf(bArr.length));
        return fromBytes(bArr, 0);
    }

    public static SpanId fromLowerBase16(CharSequence charSequence) {
        Utils.checkNotNull(charSequence, "src");
        Utils.checkArgument(charSequence.length() == 16, "Invalid size: expected %s, got %s", 16, Integer.valueOf(charSequence.length()));
        return fromLowerBase16(charSequence, 0);
    }

    public static SpanId generateRandomId(Random random) {
        long jNextLong;
        do {
            jNextLong = random.nextLong();
        } while (jNextLong == 0);
        return new SpanId(jNextLong);
    }

    public void copyBytesTo(byte[] bArr, int i10) {
        BigendianEncoding.longToByteArray(this.f28176id, bArr, i10);
    }

    public void copyLowerBase16To(char[] cArr, int i10) {
        BigendianEncoding.longToBase16String(this.f28176id, cArr, i10);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof SpanId) && this.f28176id == ((SpanId) obj).f28176id;
    }

    public byte[] getBytes() {
        byte[] bArr = new byte[8];
        BigendianEncoding.longToByteArray(this.f28176id, bArr, 0);
        return bArr;
    }

    public int hashCode() {
        long j10 = this.f28176id;
        return (int) (j10 ^ (j10 >>> 32));
    }

    public boolean isValid() {
        return this.f28176id != 0;
    }

    public String toLowerBase16() {
        char[] cArr = new char[16];
        copyLowerBase16To(cArr, 0);
        return new String(cArr);
    }

    public String toString() {
        return "SpanId{spanId=" + toLowerBase16() + "}";
    }

    @Override // java.lang.Comparable
    public int compareTo(SpanId spanId) {
        long j10 = this.f28176id;
        long j11 = spanId.f28176id;
        if (j10 < j11) {
            return -1;
        }
        return j10 == j11 ? 0 : 1;
    }

    public static SpanId fromBytes(byte[] bArr, int i10) {
        Utils.checkNotNull(bArr, "src");
        return new SpanId(BigendianEncoding.longFromByteArray(bArr, i10));
    }

    public static SpanId fromLowerBase16(CharSequence charSequence, int i10) {
        Utils.checkNotNull(charSequence, "src");
        return new SpanId(BigendianEncoding.longFromBase16String(charSequence, i10));
    }
}
