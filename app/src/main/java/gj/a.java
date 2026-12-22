package gj;

import com.facebook.appevents.AppEventsConstants;
import java.math.BigInteger;
import kotlin.collections.p;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {
    @NotNull
    /* JADX INFO: renamed from: hexToBigInteger-jorw2Fc, reason: not valid java name */
    public static final BigInteger m4852hexToBigIntegerjorw2Fc(@NotNull String hexToBigInteger) {
        Intrinsics.checkNotNullParameter(hexToBigInteger, "$this$hexToBigInteger");
        return new BigInteger(dk.a.m4823clean0xPrefixjorw2Fc(hexToBigInteger), 16);
    }

    @NotNull
    /* JADX INFO: renamed from: maybeHexToBigInteger-jorw2Fc, reason: not valid java name */
    public static final BigInteger m4853maybeHexToBigIntegerjorw2Fc(@NotNull String maybeHexToBigInteger) {
        Intrinsics.checkNotNullParameter(maybeHexToBigInteger, "$this$maybeHexToBigInteger");
        return dk.a.m4824has0xPrefixjorw2Fc(maybeHexToBigInteger) ? new BigInteger(dk.a.m4823clean0xPrefixjorw2Fc(maybeHexToBigInteger), 16) : new BigInteger(maybeHexToBigInteger);
    }

    @NotNull
    public static final BigInteger toBigInteger(@NotNull byte[] bArr, int i10, int i11) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return new BigInteger(1, p.copyOfRange(bArr, i10, i11 + i10));
    }

    @NotNull
    public static final byte[] toBytesPadded(@NotNull BigInteger bigInteger, int i10) {
        Intrinsics.checkNotNullParameter(bigInteger, "<this>");
        byte[] bArr = new byte[i10];
        byte[] bytes = bigInteger.toByteArray();
        int i11 = bytes[0] == 0 ? 1 : 0;
        if (bytes.length - i11 > i10) {
            throw new RuntimeException(Intrinsics.stringPlus("Input is too large to put in byte array of size ", Integer.valueOf(i10)));
        }
        int length = (i10 - bytes.length) + i11;
        Intrinsics.checkNotNullExpressionValue(bytes, "bytes");
        return p.copyInto$default(bytes, bArr, length, i11, 0, 8, (Object) null);
    }

    @NotNull
    public static final String toHexString(@NotNull BigInteger bigInteger) {
        Intrinsics.checkNotNullParameter(bigInteger, "<this>");
        return Intrinsics.stringPlus("0x", bigInteger.toString(16));
    }

    @NotNull
    public static final String toHexStringNoPrefix(@NotNull BigInteger bigInteger) {
        Intrinsics.checkNotNullParameter(bigInteger, "<this>");
        String string = bigInteger.toString(16);
        Intrinsics.checkNotNullExpressionValue(string, "toString(16)");
        return string;
    }

    @NotNull
    public static final String toHexStringZeroPadded(@NotNull BigInteger bigInteger, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(bigInteger, "<this>");
        String hexStringNoPrefix = toHexStringNoPrefix(bigInteger);
        int length = hexStringNoPrefix.length();
        if (length <= i10) {
            if (bigInteger.signum() < 0) {
                throw new UnsupportedOperationException("Value cannot be negative");
            }
            if (length < i10) {
                hexStringNoPrefix = Intrinsics.stringPlus(z.repeat(AppEventsConstants.EVENT_PARAM_VALUE_NO, i10 - length), hexStringNoPrefix);
            }
            return z10 ? Intrinsics.stringPlus("0x", hexStringNoPrefix) : hexStringNoPrefix;
        }
        throw new UnsupportedOperationException("Value " + hexStringNoPrefix + " is larger then length " + i10);
    }

    public static /* synthetic */ String toHexStringZeroPadded$default(BigInteger bigInteger, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = true;
        }
        return toHexStringZeroPadded(bigInteger, i10, z10);
    }

    @NotNull
    public static final BigInteger toBigInteger(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return new BigInteger(1, bArr);
    }
}
