package androidx.security.crypto;

import com.google.crypto.tink.KeyTemplate;
import com.google.crypto.tink.KeyTemplates;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes3.dex */
public enum EncryptedFile$FileEncryptionScheme {
    AES256_GCM_HKDF_4KB("AES256_GCM_HKDF_4KB");

    private final String mKeyTemplateName;

    EncryptedFile$FileEncryptionScheme(String str) {
        this.mKeyTemplateName = str;
    }

    public KeyTemplate getKeyTemplate() throws GeneralSecurityException {
        return KeyTemplates.get(this.mKeyTemplateName);
    }
}
