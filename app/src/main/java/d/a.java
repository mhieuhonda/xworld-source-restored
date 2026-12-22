package d;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import t.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static String Suddo(String str, String str2) {
        byte[] bArrDoFinal;
        try {
            Mac mac = Mac.getInstance("HmacSHA1");
            Charset charset = StandardCharsets.UTF_8;
            mac.init(new SecretKeySpec(str.getBytes(charset), "HmacSHA1"));
            bArrDoFinal = mac.doFinal(str2.getBytes(charset));
        } catch (Exception e10) {
            e10.printStackTrace();
            bArrDoFinal = null;
        }
        return j.Suddo(bArrDoFinal, false);
    }
}
