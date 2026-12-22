package io.opencensus.trace;

import io.opencensus.internal.Utils;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public final class TraceOptions {
    private static final int BASE16_SIZE = 2;
    public static final TraceOptions DEFAULT = fromByte((byte) 0);
    private static final byte DEFAULT_OPTIONS = 0;
    private static final byte IS_SAMPLED = 1;
    public static final int SIZE = 1;
    private final byte options;

    public static final class Builder {
        private byte options;

        public TraceOptions build() {
            return TraceOptions.fromByte(this.options);
        }

        @Deprecated
        public Builder setIsSampled() {
            return setIsSampled(true);
        }

        private Builder(byte b10) {
            this.options = b10;
        }

        public Builder setIsSampled(boolean z10) {
            if (z10) {
                this.options = (byte) (this.options | 1);
                return this;
            }
            this.options = (byte) (this.options & (-2));
            return this;
        }
    }

    private TraceOptions(byte b10) {
        this.options = b10;
    }

    public static Builder builder() {
        return new Builder((byte) 0);
    }

    public static TraceOptions fromByte(byte b10) {
        return new TraceOptions(b10);
    }

    @Deprecated
    public static TraceOptions fromBytes(byte[] bArr) {
        Utils.checkNotNull(bArr, "buffer");
        Utils.checkArgument(bArr.length == 1, "Invalid size: expected %s, got %s", 1, Integer.valueOf(bArr.length));
        return fromByte(bArr[0]);
    }

    public static TraceOptions fromLowerBase16(CharSequence charSequence, int i10) {
        return new TraceOptions(BigendianEncoding.byteFromBase16String(charSequence, i10));
    }

    private boolean hasOption(int i10) {
        return (i10 & this.options) != 0;
    }

    public void copyBytesTo(byte[] bArr, int i10) {
        Utils.checkIndex(i10, bArr.length);
        bArr[i10] = this.options;
    }

    public void copyLowerBase16To(char[] cArr, int i10) {
        BigendianEncoding.byteToBase16String(this.options, cArr, i10);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof TraceOptions) && this.options == ((TraceOptions) obj).options;
    }

    public byte getByte() {
        return this.options;
    }

    @Deprecated
    public byte[] getBytes() {
        return new byte[]{this.options};
    }

    public byte getOptions() {
        return this.options;
    }

    public int hashCode() {
        return Arrays.hashCode(new byte[]{this.options});
    }

    public boolean isSampled() {
        return hasOption(1);
    }

    public String toLowerBase16() {
        char[] cArr = new char[2];
        copyLowerBase16To(cArr, 0);
        return new String(cArr);
    }

    public String toString() {
        return "TraceOptions{sampled=" + isSampled() + "}";
    }

    public static Builder builder(TraceOptions traceOptions) {
        return new Builder(traceOptions.options);
    }

    @Deprecated
    public static TraceOptions fromBytes(byte[] bArr, int i10) {
        Utils.checkIndex(i10, bArr.length);
        return fromByte(bArr[i10]);
    }
}
