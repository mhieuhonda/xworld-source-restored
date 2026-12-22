package pro.xworld.app.net.normal.utils;

import com.facebook.appevents.AppEventsConstants;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.l0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0002\b\t\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0004\u001a\u00020\u0002*\u00020\u0001\u001a\n\u0010\u0005\u001a\u00020\u0002*\u00020\u0002\u001a\n\u0010\u0006\u001a\u00020\u0002*\u00020\u0002\u001a\n\u0010\u0007\u001a\u00020\u0002*\u00020\u0002\u001a\n\u0010\b\u001a\u00020\u0002*\u00020\u0002\u001a\n\u0010\t\u001a\u00020\u0002*\u00020\u0001\u001a\n\u0010\n\u001a\u00020\u0001*\u00020\u0002¨\u0006\u000b"}, d2 = {"gzip", "", "", "unGzip", "aesEncrypt", "aesDecrypt", "md5", "encodeBase58", "decodeBase58", "toHexString", "decodeHex", "net_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSecretManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SecretManager.kt\npro/xworld/app/net/normal/utils/SecretManagerKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,62:1\n13812#2,2:63\n1#3:65\n*S KotlinDebug\n*F\n+ 1 SecretManager.kt\npro/xworld/app/net/normal/utils/SecretManagerKt\n*L\n40#1:63,2\n*E\n"})
public final class SecretManagerKt {
    @NotNull
    public static final String aesDecrypt(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return AesUtil.INSTANCE.getInstance().decryptAES(decodeHex(str));
    }

    @NotNull
    public static final String aesEncrypt(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return AesUtil.INSTANCE.getInstance().encryptAES(bArr);
    }

    @NotNull
    public static final String decodeBase58(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        byte[] bArrDecode = Base58.decode(str);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
        return new String(bArrDecode, Charsets.UTF_8);
    }

    @NotNull
    public static final byte[] decodeHex(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.length() % 2 != 0) {
            throw new IllegalStateException("Must have an even length");
        }
        Iterator it = SequencesKt___SequencesKt.map(l0.chunkedSequence(str, 2), new Function1() { // from class: pro.xworld.app.net.normal.utils.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Byte.valueOf(SecretManagerKt.decodeHex$lambda$1((String) obj));
            }
        }).iterator();
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            bArr[i10] = ((Number) it.next()).byteValue();
        }
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte decodeHex$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (byte) Integer.parseInt(it, CharsKt.checkRadix(16));
    }

    @NotNull
    public static final String encodeBase58(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Charset charsetForName = Charset.forName("UTF-8");
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
        byte[] bytes = str.getBytes(charsetForName);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strEncode = Base58.encode(bytes);
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
        return strEncode;
    }

    public static final byte[] gzip(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        ZipUtil zipUtil = ZipUtil.INSTANCE;
        Charset charsetForName = Charset.forName("UTF-8");
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
        byte[] bytes = str.getBytes(charsetForName);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return zipUtil.gzip(bytes);
    }

    @NotNull
    public static final String md5(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return Md5Util.INSTANCE.md5(str);
    }

    @NotNull
    public static final String toHexString(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bArr) {
            String hexString = Integer.toHexString(b10 & 255);
            if (hexString.length() == 1) {
                sb2.append(AppEventsConstants.EVENT_PARAM_VALUE_NO);
                sb2.append(hexString);
            } else {
                sb2.append(hexString);
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = string.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @NotNull
    public static final byte[] unGzip(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return ZipUtil.INSTANCE.unGzip(decodeHex(str));
    }
}
