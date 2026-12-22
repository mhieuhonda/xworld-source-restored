package an;

import android.hardware.biometrics.BiometricPrompt;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class o {
    public static /* synthetic */ BiometricPrompt.CryptoObject a(Cipher cipher) {
        return new BiometricPrompt.CryptoObject(cipher);
    }
}
