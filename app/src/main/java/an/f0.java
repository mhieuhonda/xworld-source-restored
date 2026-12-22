package an;

import an.g0;
import android.security.keystore.KeyGenParameterSpec;
import com.reown.android.internal.common.crypto.kmr.BouncyCastleKeyManagementRepository;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class f0 {
    static {
        g0.a aVar = g0.Companion;
    }

    public static Cipher a(g0 g0Var, boolean z10, String keyAlias, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, UnrecoverableKeyException, IOException, InvalidKeyException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(keyAlias, "keyAlias");
        SecretKey secretKeyE = e(g0Var, keyAlias);
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
        if (z10) {
            cipher.init(1, secretKeyE);
        } else {
            cipher.init(2, secretKeyE, new IvParameterSpec(bArr));
        }
        Intrinsics.checkNotNull(cipher);
        return cipher;
    }

    public static boolean b(g0 g0Var, int i10) {
        return i10 == 7 || i10 == 9;
    }

    public static String c(g0 g0Var) {
        int iCheckBiometric = g0Var.checkBiometric();
        return iCheckBiometric == 1 ? "" : String.valueOf(iCheckBiometric);
    }

    public static boolean d(g0 g0Var) {
        return g0Var.checkBiometric() != 1;
    }

    public static SecretKey e(g0 g0Var, String str) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        Key key = keyStore.getKey(str, null);
        if (key != null) {
            return (SecretKey) key;
        }
        KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder(str, 3);
        builder.setBlockModes("CBC");
        builder.setUserAuthenticationRequired(false);
        builder.setEncryptionPaddings("PKCS7Padding");
        KeyGenerator keyGenerator = KeyGenerator.getInstance(BouncyCastleKeyManagementRepository.AES, "AndroidKeyStore");
        keyGenerator.init(builder.build());
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        Intrinsics.checkNotNullExpressionValue(secretKeyGenerateKey, "generateKey(...)");
        return secretKeyGenerateKey;
    }

    public static /* synthetic */ Cipher j(g0 g0Var, boolean z10, String str, byte[] bArr, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadCipher");
        }
        if ((i10 & 4) != 0) {
            bArr = null;
        }
        return g0Var.loadCipher(z10, str, bArr);
    }
}
