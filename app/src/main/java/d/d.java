package d;

import android.app.Application;
import android.text.TextUtils;
import java.nio.charset.StandardCharsets;
import t.k;
import tech.sud.base.utils.Utils;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static String Suddo(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        byte[] bArrSuddo = h.a.Suddo(str);
        if (bArrSuddo != null && bArrSuddo.length != 0) {
            byte[] bArr = new byte[bArrSuddo.length];
            for (int i10 = 0; i10 < bArrSuddo.length; i10++) {
                bArr[i10] = (byte) (bArrSuddo[i10] ^ (i10 & 255));
            }
            bArrSuddo = bArr;
        }
        return (bArrSuddo == null || bArrSuddo.length == 0) ? str : new String(bArrSuddo, StandardCharsets.UTF_8);
    }

    public static String Sudif(String str) {
        StringBuilder sb2 = new StringBuilder("https://mgp.sud.tech/");
        String str2 = c.Sudbyte;
        if (str2 != null) {
            sb2.append(str2);
        }
        sb2.append("?platform=2");
        Application app2 = Utils.getApp();
        if (app2 != null) {
            sb2.append("&netType=");
            sb2.append(k.Suddo(app2));
        }
        if (!TextUtils.isEmpty(str)) {
            sb2.append("&requestId=");
            sb2.append(str);
        }
        return sb2.toString();
    }
}
