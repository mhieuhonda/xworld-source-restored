package pro.xworld.app.net.normal.utils;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0005J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002¨\u0006\u000e"}, d2 = {"Lpro/xworld/app/net/normal/utils/Md5Util;", "", "<init>", "()V", "md5", "", FirebaseAnalytics.Param.CONTENT, "getMD5Str", "str", "getFileMD5", bf.a.PATH_ATTR, "bytesToHexString", "src", "", "net_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMd5Util.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Md5Util.kt\npro/xworld/app/net/normal/utils/Md5Util\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,105:1\n1#2:106\n13812#3,2:107\n*S KotlinDebug\n*F\n+ 1 Md5Util.kt\npro/xworld/app/net/normal/utils/Md5Util\n*L\n88#1:107,2\n*E\n"})
public final class Md5Util {

    @NotNull
    public static final Md5Util INSTANCE = new Md5Util();

    private Md5Util() {
    }

    private final String bytesToHexString(byte[] src) {
        StringBuilder sb2 = new StringBuilder("");
        if (src != null && src.length == 0) {
            return null;
        }
        if (src != null) {
            for (byte b10 : src) {
                String hexString = Integer.toHexString(b10 & 255);
                if (hexString.length() == 1) {
                    sb2.append(0);
                }
                sb2.append(hexString);
            }
        }
        return sb2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getFileMD5(java.lang.String r7) throws java.lang.Throwable {
        /*
            r6 = this;
            r0 = 0
            if (r7 == 0) goto L52
            int r1 = r7.length()
            if (r1 != 0) goto La
            goto L52
        La:
            r1 = 1024(0x400, float:1.435E-42)
            byte[] r1 = new byte[r1]
            java.lang.String r2 = "MD5"
            java.security.MessageDigest r2 = java.security.MessageDigest.getInstance(r2)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L41
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L41
            r3.<init>(r7)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L41
            java.io.FileInputStream r7 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L41
            r7.<init>(r3)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L41
        L1e:
            int r3 = r7.read(r1)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
            r4 = -1
            if (r3 == r4) goto L2e
            r4 = 0
            r2.update(r1, r4, r3)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
            goto L1e
        L2a:
            r0 = move-exception
            goto L4c
        L2c:
            r1 = move-exception
            goto L43
        L2e:
            r7.close()
            if (r2 == 0) goto L37
            byte[] r0 = r2.digest()
        L37:
            java.lang.String r7 = r6.bytesToHexString(r0)
            return r7
        L3c:
            r7 = move-exception
            r5 = r0
            r0 = r7
            r7 = r5
            goto L4c
        L41:
            r1 = move-exception
            r7 = r0
        L43:
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L2a
            if (r7 == 0) goto L4b
            r7.close()
        L4b:
            return r0
        L4c:
            if (r7 == 0) goto L51
            r7.close()
        L51:
            throw r0
        L52:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: pro.xworld.app.net.normal.utils.Md5Util.getFileMD5(java.lang.String):java.lang.String");
    }

    public final String getMD5Str(@NotNull String str) {
        byte[] bArrDigest;
        Intrinsics.checkNotNullParameter(str, "str");
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            Charset charsetForName = Charset.forName("utf-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
            byte[] bytes = str.getBytes(charsetForName);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            bArrDigest = messageDigest.digest(bytes);
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
            bArrDigest = null;
        } catch (NoSuchAlgorithmException e11) {
            e11.printStackTrace();
            bArrDigest = null;
        }
        return new BigInteger(1, bArrDigest).toString(16);
    }

    @NotNull
    public final String md5(String content) {
        if (content != null && content.length() != 0) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                byte[] bytes = (content + "xbnet-00oTP3JHIv3ia8p7").getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                byte[] bArrDigest = messageDigest.digest(bytes);
                Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                return SecretManagerKt.toHexString(bArrDigest);
            } catch (NoSuchAlgorithmException e10) {
                e10.printStackTrace();
            }
        }
        return "";
    }
}
