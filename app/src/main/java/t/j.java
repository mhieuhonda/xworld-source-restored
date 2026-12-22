package t;

import com.google.common.base.Ascii;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public static final char[] f45810Suddo = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public static final char[] f45811Sudif = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String Suddo(String str) {
        try {
            return Suddo(MessageDigest.getInstance("md5").digest(str.getBytes()), false);
        } catch (NoSuchAlgorithmException unused) {
            return str;
        }
    }

    public static String Suddo(byte[] bArr, boolean z10) {
        if (bArr == null) {
            return "";
        }
        char[] cArr = z10 ? f45810Suddo : f45811Sudif;
        int length = bArr.length;
        if (length <= 0) {
            return "";
        }
        char[] cArr2 = new char[length << 1];
        int i10 = 0;
        for (byte b10 : bArr) {
            int i11 = i10 + 1;
            cArr2[i10] = cArr[(b10 >> 4) & 15];
            i10 += 2;
            cArr2[i11] = cArr[b10 & Ascii.SI];
        }
        return new String(cArr2);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x003d A[Catch: IOException -> 0x002a, TRY_ENTER, TRY_LEAVE, TryCatch #0 {IOException -> 0x002a, blocks: (B:10:0x0026, B:28:0x003d), top: B:43:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String Suddo(java.io.File r4) throws java.lang.Throwable {
        /*
            r0 = 0
            if (r4 != 0) goto L4
            goto L44
        L4:
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L34 java.security.NoSuchAlgorithmException -> L36
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L34 java.security.NoSuchAlgorithmException -> L36
            java.lang.String r4 = "MD5"
            java.security.MessageDigest r4 = java.security.MessageDigest.getInstance(r4)     // Catch: java.lang.Throwable -> L2c java.io.IOException -> L2e java.security.NoSuchAlgorithmException -> L30
            java.security.DigestInputStream r2 = new java.security.DigestInputStream     // Catch: java.lang.Throwable -> L2c java.io.IOException -> L2e java.security.NoSuchAlgorithmException -> L30
            r2.<init>(r1, r4)     // Catch: java.lang.Throwable -> L2c java.io.IOException -> L2e java.security.NoSuchAlgorithmException -> L30
            r4 = 262144(0x40000, float:3.67342E-40)
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> L2c java.io.IOException -> L2e java.security.NoSuchAlgorithmException -> L30
        L18:
            int r3 = r2.read(r4)     // Catch: java.lang.Throwable -> L2c java.io.IOException -> L2e java.security.NoSuchAlgorithmException -> L30
            if (r3 > 0) goto L18
            java.security.MessageDigest r4 = r2.getMessageDigest()     // Catch: java.lang.Throwable -> L2c java.io.IOException -> L2e java.security.NoSuchAlgorithmException -> L30
            byte[] r0 = r4.digest()     // Catch: java.lang.Throwable -> L2c java.io.IOException -> L2e java.security.NoSuchAlgorithmException -> L30
            r1.close()     // Catch: java.io.IOException -> L2a
            goto L44
        L2a:
            r4 = move-exception
            goto L41
        L2c:
            r4 = move-exception
            goto L4d
        L2e:
            r4 = move-exception
            goto L38
        L30:
            r4 = move-exception
            goto L38
        L32:
            r4 = move-exception
            goto L4c
        L34:
            r4 = move-exception
            goto L37
        L36:
            r4 = move-exception
        L37:
            r1 = r0
        L38:
            r4.printStackTrace()     // Catch: java.lang.Throwable -> L4a
            if (r1 == 0) goto L44
            r1.close()     // Catch: java.io.IOException -> L2a
            goto L44
        L41:
            r4.printStackTrace()
        L44:
            r4 = 1
            java.lang.String r4 = Suddo(r0, r4)
            return r4
        L4a:
            r4 = move-exception
            r0 = r1
        L4c:
            r1 = r0
        L4d:
            if (r1 == 0) goto L57
            r1.close()     // Catch: java.io.IOException -> L53
            goto L57
        L53:
            r0 = move-exception
            r0.printStackTrace()
        L57:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: t.j.Suddo(java.io.File):java.lang.String");
    }
}
