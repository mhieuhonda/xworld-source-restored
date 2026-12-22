package h;

import H.Sudnew;
import com.reown.android.internal.common.crypto.kmr.BouncyCastleKeyManagementRepository;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public static final HashMap f25391Suddo = new HashMap();

    public static String Suddo(String str, String str2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (str2 == null || "".equals(str2)) {
            return str2;
        }
        b bVar = (b) f25391Suddo.get(str);
        byte[] bArrDoFinal = null;
        bArrDoFinal = null;
        byte[] bArr = bVar == null ? null : bVar.f25389Suddo;
        if (bArr == null || bArr.length == 0) {
            String string = g.a.Suddo().f24922Suddo.getString("key_aes_key_prefix_" + str, null);
            if (string == null || "".equals(string)) {
                bArr = null;
            } else {
                byte[] bArrSuddo = a.Suddo(string);
                for (int i10 = 0; i10 < bArrSuddo.length; i10++) {
                    bArrSuddo[i10] = (byte) (bArrSuddo[i10] ^ 2);
                }
                bArr = bArrSuddo;
            }
            if (bArr != null && bArr.length > 0) {
                b bVar2 = new b();
                bVar2.f25389Suddo = bArr;
                f25391Suddo.put(str, bVar2);
            }
        }
        if (bArr == null || bArr.length == 0) {
            throw new Sudnew();
        }
        byte[] bytes = str2.getBytes(StandardCharsets.UTF_8);
        if (bytes != null && bytes.length != 0) {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(c.f25390Suddo);
            Cipher cipher = Cipher.getInstance("AES/CFB/PKCS5Padding");
            cipher.init(1, bArr.length != 0 ? new SecretKeySpec(bArr, BouncyCastleKeyManagementRepository.AES) : null, ivParameterSpec);
            bArrDoFinal = cipher.doFinal(bytes);
        }
        return a.Suddo(bArrDoFinal);
    }
}
