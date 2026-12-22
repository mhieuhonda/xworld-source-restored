package af;

import org.apache.http.message.r;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {
    public static boolean a(char c10) {
        return c10 >= 'A' && c10 <= 'Z';
    }

    public static String normalize(String str) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        int i10 = 0;
        while (length > 0 && !a(str.charAt(i10))) {
            i10++;
            length--;
        }
        if (length <= 0) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        sb2.append((CharSequence) str, 0, i10);
        while (length > 0) {
            char cCharAt = str.charAt(i10);
            if (a(cCharAt)) {
                sb2.append((char) (cCharAt + r.SP));
            } else {
                sb2.append(cCharAt);
            }
            i10++;
            length--;
        }
        return sb2.toString();
    }
}
