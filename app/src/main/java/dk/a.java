package dk;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.z;
import org.jetbrains.annotations.NotNull;
import org.komputing.khex.HexKt;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Regex f24255a = new Regex("(0[xX])?[0-9a-fA-F]*");

    @NotNull
    /* JADX INFO: renamed from: clean0xPrefix-jorw2Fc, reason: not valid java name */
    public static final String m4823clean0xPrefixjorw2Fc(@NotNull String clean0xPrefix) {
        Intrinsics.checkNotNullParameter(clean0xPrefix, "$this$clean0xPrefix");
        if (m4824has0xPrefixjorw2Fc(clean0xPrefix)) {
            clean0xPrefix = clean0xPrefix.substring(2);
            Intrinsics.checkNotNullExpressionValue(clean0xPrefix, "(this as java.lang.String).substring(startIndex)");
        }
        return ek.a.m4834constructorimpl(clean0xPrefix);
    }

    @NotNull
    public static final Regex getHEX_REGEX() {
        return f24255a;
    }

    /* JADX INFO: renamed from: has0xPrefix-jorw2Fc, reason: not valid java name */
    public static final boolean m4824has0xPrefixjorw2Fc(@NotNull String has0xPrefix) {
        Intrinsics.checkNotNullParameter(has0xPrefix, "$this$has0xPrefix");
        return z.startsWith$default(has0xPrefix, "0x", false, 2, null);
    }

    @NotNull
    /* JADX INFO: renamed from: hexToByteArray-jorw2Fc, reason: not valid java name */
    public static final byte[] m4825hexToByteArrayjorw2Fc(@NotNull String hexToByteArray) {
        Intrinsics.checkNotNullParameter(hexToByteArray, "$this$hexToByteArray");
        return HexKt.decode(hexToByteArray);
    }

    /* JADX INFO: renamed from: isValidHex-jorw2Fc, reason: not valid java name */
    public static final boolean m4826isValidHexjorw2Fc(@NotNull String isValidHex) {
        Intrinsics.checkNotNullParameter(isValidHex, "$this$isValidHex");
        return f24255a.matches(isValidHex);
    }

    @NotNull
    /* JADX INFO: renamed from: prepend0xPrefix-jorw2Fc, reason: not valid java name */
    public static final String m4827prepend0xPrefixjorw2Fc(@NotNull String prepend0xPrefix) {
        Intrinsics.checkNotNullParameter(prepend0xPrefix, "$this$prepend0xPrefix");
        if (!m4824has0xPrefixjorw2Fc(prepend0xPrefix)) {
            prepend0xPrefix = Intrinsics.stringPlus("0x", prepend0xPrefix);
        }
        return ek.a.m4834constructorimpl(prepend0xPrefix);
    }
}
