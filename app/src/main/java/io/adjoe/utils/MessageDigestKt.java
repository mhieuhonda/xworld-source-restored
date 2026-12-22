package io.adjoe.utils;

import java.math.BigInteger;
import java.security.MessageDigest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.bouncycastle.pqc.crypto.xmss.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\b\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0003\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0002\u001a\u0019\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "toMd5", "(Ljava/lang/String;)Ljava/lang/String;", "toSha1", "toSha256", "algo", "digest", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "foundation_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMessageDigest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageDigest.kt\nio/adjoe/utils/MessageDigestKt\n+ 2 Catching.kt\nio/adjoe/utils/CatchingKt\n*L\n1#1,24:1\n4#2,5:25\n*S KotlinDebug\n*F\n+ 1 MessageDigest.kt\nio/adjoe/utils/MessageDigestKt\n*L\n18#1:25,5\n*E\n"})
public final class MessageDigestKt {
    @NotNull
    public static final String digest(@NotNull String str, @NotNull String algo) {
        String string;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(algo, "algo");
        if (str.length() == 0) {
            return str;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(algo);
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            messageDigest.update(bytes);
            string = new BigInteger(1, messageDigest.digest()).toString(16);
        } catch (Exception unused) {
            string = null;
        }
        return string == null ? "" : string;
    }

    @NotNull
    public static final String toMd5(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return digest(str, "MD5");
    }

    @NotNull
    public static final String toSha1(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return digest(str, "SHA-1");
    }

    @NotNull
    public static final String toSha256(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return digest(str, n.SHA_256);
    }
}
