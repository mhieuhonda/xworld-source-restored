package io.adjoe.foundation;

import android.content.Context;
import android.security.KeyPairGeneratorSpec;
import com.reown.android.internal.common.crypto.kmr.BouncyCastleKeyManagementRepository;
import java.io.File;
import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.Calendar;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.x500.X500Principal;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class z1 implements InterfaceC1108c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f27138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final KeyStore f27139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile SecretKey f27140c;

    public z1(Context appContext) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter("adjoe_log_rsa_wrapper", "rsaAlias");
        Intrinsics.checkNotNullParameter("adjoe_log_key.enc", "wrappedKeyFileName");
        this.f27138a = appContext;
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        Intrinsics.checkNotNullExpressionValue(keyStore, "apply(...)");
        this.f27139b = keyStore;
    }

    @Override // io.adjoe.foundation.InterfaceC1108c0
    public final SecretKey a() {
        SecretKey secretKeyGenerateKey;
        SecretKey secretKey = this.f27140c;
        if (secretKey != null) {
            return secretKey;
        }
        synchronized (this) {
            try {
                SecretKey secretKey2 = this.f27140c;
                if (secretKey2 != null) {
                    return secretKey2;
                }
                b();
                File file = new File(this.f27138a.getFilesDir(), "adjoe_log_key.enc");
                if (file.exists()) {
                    byte[] bytes = kotlin.io.i.readBytes(file);
                    KeyStore.Entry entry = this.f27139b.getEntry("adjoe_log_rsa_wrapper", null);
                    Intrinsics.checkNotNull(entry, "null cannot be cast to non-null type java.security.KeyStore.PrivateKeyEntry");
                    PrivateKey privateKey = ((KeyStore.PrivateKeyEntry) entry).getPrivateKey();
                    Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                    cipher.init(2, privateKey);
                    secretKeyGenerateKey = new SecretKeySpec(cipher.doFinal(bytes), BouncyCastleKeyManagementRepository.AES);
                } else {
                    KeyGenerator keyGenerator = KeyGenerator.getInstance(BouncyCastleKeyManagementRepository.AES);
                    keyGenerator.init(256);
                    secretKeyGenerateKey = keyGenerator.generateKey();
                    Intrinsics.checkNotNullExpressionValue(secretKeyGenerateKey, "generateKey(...)");
                    kotlin.io.i.writeBytes(file, a(secretKeyGenerateKey));
                }
                this.f27140c = secretKeyGenerateKey;
                return secretKeyGenerateKey;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b() throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        if (this.f27139b.containsAlias("adjoe_log_rsa_wrapper")) {
            return;
        }
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.add(1, 25);
        KeyPairGeneratorSpec keyPairGeneratorSpecBuild = new KeyPairGeneratorSpec.Builder(this.f27138a).setAlias("adjoe_log_rsa_wrapper").setSubject(new X500Principal("CN=adjoe_log_rsa_wrapper")).setSerialNumber(BigInteger.ONE).setStartDate(calendar.getTime()).setEndDate(calendar2.getTime()).setKeySize(2048).build();
        Intrinsics.checkNotNullExpressionValue(keyPairGeneratorSpecBuild, "build(...)");
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
        keyPairGenerator.initialize(keyPairGeneratorSpecBuild);
        keyPairGenerator.generateKeyPair();
    }

    public final byte[] a(SecretKey secretKey) throws BadPaddingException, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        PublicKey publicKey = this.f27139b.getCertificate("adjoe_log_rsa_wrapper").getPublicKey();
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(publicKey.getAlgorithm()).generatePublic(new X509EncodedKeySpec(publicKey.getEncoded()));
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(1, publicKeyGeneratePublic);
        byte[] bArrDoFinal = cipher.doFinal(secretKey.getEncoded());
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return bArrDoFinal;
    }
}
