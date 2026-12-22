package yd;

import androidx.annotation.NonNull;
import com.google.common.base.Ascii;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import yd.d;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f47927a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static d f47928b = new d(new a(), 3);

    public static class a implements d.b {
        @Override // yd.d.b
        @NonNull
        public MessageDigest newObject() {
            try {
                return MessageDigest.getInstance("MD5");
            } catch (NoSuchAlgorithmException e10) {
                e10.printStackTrace();
                return null;
            }
        }
    }

    public static void a(byte b10, StringBuffer stringBuffer) {
        char[] cArr = f47927a;
        char c10 = cArr[(b10 & 240) >> 4];
        char c11 = cArr[b10 & Ascii.SI];
        stringBuffer.append(c10);
        stringBuffer.append(c11);
    }

    public static String b(byte[] bArr, int i10, int i11) {
        StringBuffer stringBuffer = new StringBuffer(i11 * 2);
        int i12 = i11 + i10;
        while (i10 < i12) {
            a(bArr[i10], stringBuffer);
            i10++;
        }
        return stringBuffer.toString();
    }

    public static String md5(File file) throws Throwable {
        FileInputStream fileInputStream;
        MessageDigest messageDigest = (MessageDigest) f47928b.get();
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(file);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            byte[] bArr = new byte[8192];
            while (true) {
                int i10 = fileInputStream.read(bArr);
                if (i10 == -1) {
                    byte[] bArrDigest = messageDigest.digest();
                    String strB = b(bArrDigest, 0, bArrDigest.length);
                    f.close(fileInputStream);
                    messageDigest.reset();
                    f47928b.put(messageDigest);
                    return strB;
                }
                messageDigest.update(bArr, 0, i10);
            }
        } catch (Throwable th3) {
            th = th3;
            fileInputStream2 = fileInputStream;
            f.close(fileInputStream2);
            messageDigest.reset();
            f47928b.put(messageDigest);
            throw th;
        }
    }

    public static String md5(String str) {
        MessageDigest messageDigest = (MessageDigest) f47928b.get();
        messageDigest.update(str.getBytes());
        byte[] bArrDigest = messageDigest.digest();
        char[] cArr = new char[bArrDigest.length * 2];
        int i10 = 0;
        for (byte b10 : bArrDigest) {
            int i11 = i10 + 1;
            char[] cArr2 = f47927a;
            cArr[i10] = cArr2[(b10 >>> 4) & 15];
            i10 += 2;
            cArr[i11] = cArr2[b10 & Ascii.SI];
        }
        String str2 = new String(cArr);
        messageDigest.reset();
        f47928b.put(messageDigest);
        return str2;
    }
}
