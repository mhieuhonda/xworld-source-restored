package org.komputing.khex;

import com.google.common.base.Ascii;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class HexKt {
    public static final int a(char c10) {
        if ('0' <= c10 && c10 <= '9') {
            return c10 - '0';
        }
        if ('A' <= c10 && c10 <= 'F') {
            return c10 - '7';
        }
        if ('a' <= c10 && c10 <= 'f') {
            return c10 - 'W';
        }
        throw new IllegalArgumentException('\'' + c10 + "' is not a valid hex character");
    }

    @NotNull
    public static final byte[] decode(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.length() % 2 != 0) {
            throw new IllegalArgumentException("hex-string must have an even number of digits (nibbles)");
        }
        if (z.startsWith$default(value, "0x", false, 2, null)) {
            value = value.substring(2);
            Intrinsics.checkNotNullExpressionValue(value, "(this as java.lang.String).substring(startIndex)");
        }
        byte[] bArr = new byte[value.length() / 2];
        for (int i10 = 0; i10 < value.length(); i10 += 2) {
            bArr[i10 / 2] = (byte) ((a(value.charAt(i10)) << 4) + a(value.charAt(i10 + 1)));
        }
        return bArr;
    }

    @NotNull
    public static final String encode(byte b10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("0123456789abcdef".charAt((b10 >> 4) & 15));
        sb2.append("0123456789abcdef".charAt(b10 & Ascii.SI));
        return sb2.toString();
    }

    public static /* synthetic */ String encode$default(byte[] bArr, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = "0x";
        }
        return encode(bArr, str);
    }

    @NotNull
    public static final String encode(@NotNull byte[] value, @NotNull String prefix) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return Intrinsics.stringPlus(prefix, kotlin.collections.z.joinToString$default(value, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) new Function1<Byte, CharSequence>() { // from class: org.komputing.khex.HexKt.encode.1
            @NotNull
            public final CharSequence invoke(byte b10) {
                return HexKt.encode(b10);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CharSequence invoke(Byte b10) {
                return invoke(b10.byteValue());
            }
        }, 30, (Object) null));
    }
}
