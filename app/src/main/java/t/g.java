package t;

import android.text.TextUtils;
import java.net.URLEncoder;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static String Suddo(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt <= ' ' || cCharAt >= 127) {
                sb2.append(URLEncoder.encode(cCharAt + ""));
            } else {
                sb2.append(cCharAt);
            }
        }
        return sb2.toString();
    }
}
