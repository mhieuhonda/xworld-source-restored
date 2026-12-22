package org.kethereum.crypto.impl.cipher;

import com.reown.android.internal.common.crypto.kmr.BouncyCastleKeyManagementRepository;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.kethereum.crypto.api.cipher.AESCipher;
import v8.a;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\r\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0016¨\u0006\u0018"}, d2 = {"Lorg/kethereum/crypto/impl/cipher/AESCipherImpl;", "Lorg/kethereum/crypto/api/cipher/AESCipher;", "<init>", "()V", "Lorg/kethereum/crypto/api/cipher/AESCipher$Mode;", "mode", "Lorg/kethereum/crypto/api/cipher/AESCipher$Padding;", "padding", "Lorg/kethereum/crypto/api/cipher/AESCipher$Operation;", "operation", "", a.DID_METHOD_KEY, "iv", "init", "(Lorg/kethereum/crypto/api/cipher/AESCipher$Mode;Lorg/kethereum/crypto/api/cipher/AESCipher$Padding;Lorg/kethereum/crypto/api/cipher/AESCipher$Operation;[B[B)Lorg/kethereum/crypto/api/cipher/AESCipher;", "data", "performOperation", "([B)[B", "", "a", "(Lorg/kethereum/crypto/api/cipher/AESCipher$Operation;)I", "Ljavax/crypto/Cipher;", "Ljavax/crypto/Cipher;", "cipher", "crypto_impl_java_provider"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AESCipherImpl implements AESCipher {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public Cipher cipher;

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AESCipher.Operation.values().length];
            iArr[AESCipher.Operation.ENCRYPTION.ordinal()] = 1;
            iArr[AESCipher.Operation.DESCRYPTION.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final int a(AESCipher.Operation operation) {
        int i10 = WhenMappings.$EnumSwitchMapping$0[operation.ordinal()];
        if (i10 == 1) {
            return 1;
        }
        if (i10 == 2) {
            return 2;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // org.kethereum.crypto.api.cipher.AESCipher
    @NotNull
    public AESCipher init(@NotNull AESCipher.Mode mode, @NotNull AESCipher.Padding padding, @NotNull AESCipher.Operation operation, @NotNull byte[] key, @NotNull byte[] iv) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(padding, "padding");
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(iv, "iv");
        Cipher cipher = Cipher.getInstance("AES/" + mode.getId() + '/' + padding.getId());
        Intrinsics.checkNotNullExpressionValue(cipher, "getInstance(\"AES/${mode.id}/${padding.id}\")");
        this.cipher = cipher;
        IvParameterSpec ivParameterSpec = new IvParameterSpec(iv);
        SecretKeySpec secretKeySpec = new SecretKeySpec(key, BouncyCastleKeyManagementRepository.AES);
        Cipher cipher2 = this.cipher;
        if (cipher2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cipher");
            cipher2 = null;
        }
        cipher2.init(a(operation), secretKeySpec, ivParameterSpec);
        return this;
    }

    @Override // org.kethereum.crypto.api.cipher.AESCipher
    @NotNull
    public byte[] performOperation(@NotNull byte[] data) throws BadPaddingException, IllegalBlockSizeException {
        Intrinsics.checkNotNullParameter(data, "data");
        Cipher cipher = this.cipher;
        if (cipher == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cipher");
            cipher = null;
        }
        byte[] bArrDoFinal = cipher.doFinal(data);
        Intrinsics.checkNotNull(bArrDoFinal);
        return bArrDoFinal;
    }
}
