package io.adjoe.foundation;

import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import com.google.android.gms.stats.CodePackage;
import com.reown.android.internal.common.crypto.kmr.BouncyCastleKeyManagementRepository;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.InvocationTargetException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableEntryException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.adjoe.foundation.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1114f0 implements InterfaceC1108c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f27015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.i f27016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile SecretKey f27017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile Exception f27018d;

    public C1114f0(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter("adjoe_log_wrapping_key", "keyAlias");
        Intrinsics.checkNotNullParameter("adjoe_log_key_wrapped.bin", "wrappedKeyFileName");
        this.f27015a = appContext;
        this.f27016b = kotlin.j.lazy(C1112e0.f27012a);
    }

    @Override // io.adjoe.foundation.InterfaceC1108c0
    public final SecretKey a() {
        SecretKey secretKey = this.f27017c;
        if (secretKey != null) {
            return secretKey;
        }
        Exception exc = this.f27018d;
        if (exc != null) {
            throw new IllegalStateException("AndroidKeyStore log wrapping key is unavailable", exc);
        }
        synchronized (this) {
            SecretKey secretKey2 = this.f27017c;
            if (secretKey2 != null) {
                return secretKey2;
            }
            Exception exc2 = this.f27018d;
            if (exc2 != null) {
                throw new IllegalStateException("AndroidKeyStore log wrapping key is unavailable", exc2);
            }
            try {
                SecretKey secretKeyA = a(new File(this.f27015a.getNoBackupFilesDir(), "adjoe_log_key_wrapped.bin"));
                this.f27017c = secretKeyA;
                return secretKeyA;
            } catch (Exception e10) {
                this.f27018d = e10;
                throw new IllegalStateException("AndroidKeyStore log wrapping key is unavailable", e10);
            }
        }
    }

    public final SecretKeySpec b(File file) {
        if (!file.exists()) {
            return null;
        }
        try {
            byte[] bArrDecode = Base64.decode(kotlin.io.i.readBytes(file), 2);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
            return a(bArrDecode);
        } catch (Exception unused) {
            file.delete();
            try {
                Object value = this.f27016b.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ((KeyStore) value).deleteEntry("adjoe_log_wrapping_key");
            } catch (Exception unused2) {
            }
            return null;
        }
    }

    public final byte[] a(SecretKey secretKey) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, KeyStoreException, NoSuchProviderException, UnrecoverableEntryException, InvalidAlgorithmParameterException {
        SecretKey secretKeyGenerateKey;
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        Object value = this.f27016b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        KeyStore.Entry entry = ((KeyStore) value).getEntry("adjoe_log_wrapping_key", null);
        KeyStore.SecretKeyEntry secretKeyEntry = entry instanceof KeyStore.SecretKeyEntry ? (KeyStore.SecretKeyEntry) entry : null;
        if (secretKeyEntry != null) {
            secretKeyGenerateKey = secretKeyEntry.getSecretKey();
            Intrinsics.checkNotNullExpressionValue(secretKeyGenerateKey, "getSecretKey(...)");
        } else {
            KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder("adjoe_log_wrapping_key", 3).setBlockModes(CodePackage.GCM).setEncryptionPaddings("NoPadding").setKeySize(256).build();
            Intrinsics.checkNotNullExpressionValue(keyGenParameterSpecBuild, "build(...)");
            KeyGenerator keyGenerator = KeyGenerator.getInstance(BouncyCastleKeyManagementRepository.AES, "AndroidKeyStore");
            keyGenerator.init(keyGenParameterSpecBuild);
            secretKeyGenerateKey = keyGenerator.generateKey();
            Intrinsics.checkNotNullExpressionValue(secretKeyGenerateKey, "generateKey(...)");
        }
        cipher.init(1, secretKeyGenerateKey);
        byte[] iv = cipher.getIV();
        byte[] bArrDoFinal = cipher.doFinal(secretKey.getEncoded());
        byte[] bArr = new byte[iv.length + bArrDoFinal.length];
        System.arraycopy(iv, 0, bArr, 0, iv.length);
        System.arraycopy(bArrDoFinal, 0, bArr, iv.length, bArrDoFinal.length);
        return bArr;
    }

    public final SecretKeySpec a(byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, KeyStoreException, UnrecoverableEntryException, InvalidAlgorithmParameterException {
        if (bArr.length > 12) {
            byte[] bArrCopyOfRange = kotlin.collections.p.copyOfRange(bArr, 0, 12);
            byte[] bArrCopyOfRange2 = kotlin.collections.p.copyOfRange(bArr, 12, bArr.length);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            Object value = this.f27016b.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            KeyStore.Entry entry = ((KeyStore) value).getEntry("adjoe_log_wrapping_key", null);
            KeyStore.SecretKeyEntry secretKeyEntry = entry instanceof KeyStore.SecretKeyEntry ? (KeyStore.SecretKeyEntry) entry : null;
            SecretKey secretKey = secretKeyEntry != null ? secretKeyEntry.getSecretKey() : null;
            if (secretKey != null) {
                cipher.init(2, secretKey, new GCMParameterSpec(128, bArrCopyOfRange));
                return new SecretKeySpec(cipher.doFinal(bArrCopyOfRange2), BouncyCastleKeyManagementRepository.AES);
            }
            throw new IllegalStateException("wrapping key missing for alias adjoe_log_wrapping_key");
        }
        throw new IllegalArgumentException("");
    }

    public final SecretKey a(File file) throws BadPaddingException, IllegalAccessException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, IOException, KeyStoreException, NoSuchProviderException, UnrecoverableEntryException, InvalidAlgorithmParameterException, InvocationTargetException {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(new File(file.getParentFile(), file.getName() + ".lock"), "rw");
            try {
                FileChannel channel = randomAccessFile.getChannel();
                try {
                    FileLock fileLockLock = channel.lock();
                    try {
                        SecretKeySpec secretKeySpecB = b(file);
                        if (secretKeySpecB != null) {
                            kotlin.io.b.closeFinally(channel, null);
                            kotlin.io.b.closeFinally(randomAccessFile, null);
                            return secretKeySpecB;
                        }
                        KeyGenerator keyGenerator = KeyGenerator.getInstance(BouncyCastleKeyManagementRepository.AES);
                        keyGenerator.init(256);
                        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
                        Intrinsics.checkNotNullExpressionValue(secretKeyGenerateKey, "generateKey(...)");
                        byte[] bArrA = a(secretKeyGenerateKey);
                        File file2 = new File(file.getParentFile(), file.getName() + ".tmp");
                        byte[] bArrEncode = Base64.encode(bArrA, 2);
                        Intrinsics.checkNotNullExpressionValue(bArrEncode, "encode(...)");
                        kotlin.io.i.writeBytes(file2, bArrEncode);
                        if (!file2.renameTo(file)) {
                            file.delete();
                            file2.renameTo(file);
                        }
                        kotlin.io.b.closeFinally(channel, null);
                        kotlin.io.b.closeFinally(randomAccessFile, null);
                        return secretKeyGenerateKey;
                    } finally {
                        fileLockLock.release();
                    }
                } finally {
                }
            } finally {
            }
        } catch (Exception unused) {
            SecretKeySpec secretKeySpecB2 = b(file);
            if (secretKeySpecB2 != null) {
                return secretKeySpecB2;
            }
            KeyGenerator keyGenerator2 = KeyGenerator.getInstance(BouncyCastleKeyManagementRepository.AES);
            keyGenerator2.init(256);
            SecretKey secretKeyGenerateKey2 = keyGenerator2.generateKey();
            Intrinsics.checkNotNullExpressionValue(secretKeyGenerateKey2, "generateKey(...)");
            byte[] bArrA2 = a(secretKeyGenerateKey2);
            File file3 = new File(file.getParentFile(), file.getName() + ".tmp");
            byte[] bArrEncode2 = Base64.encode(bArrA2, 2);
            Intrinsics.checkNotNullExpressionValue(bArrEncode2, "encode(...)");
            kotlin.io.i.writeBytes(file3, bArrEncode2);
            if (!file3.renameTo(file)) {
                file.delete();
                file3.renameTo(file);
            }
            return secretKeyGenerateKey2;
        }
    }
}
