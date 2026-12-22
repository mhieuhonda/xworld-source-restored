package h;

import android.util.Base64;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static byte[] Suddo(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return Base64.decode(str, 2);
    }

    public static String Suddo(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        return Base64.encodeToString(bArr, 2);
    }
}
