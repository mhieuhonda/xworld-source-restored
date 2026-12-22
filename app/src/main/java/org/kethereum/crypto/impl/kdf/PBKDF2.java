package org.kethereum.crypto.impl.kdf;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.kethereum.crypto.impl.hashing.DigestParams;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0019\n\u0000\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH&J.\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH&¨\u0006\u000b"}, d2 = {"Lorg/kethereum/crypto/impl/kdf/PBKDF2;", "", "derive", "", "pass", "salt", "iterations", "", "digestParams", "Lorg/kethereum/crypto/impl/hashing/DigestParams;", "", "crypto_api"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface PBKDF2 {

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ byte[] derive$default(PBKDF2 pbkdf2, byte[] bArr, byte[] bArr2, int i10, DigestParams digestParams, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: derive");
            }
            if ((i11 & 4) != 0) {
                i10 = 2048;
            }
            if ((i11 & 8) != 0) {
                digestParams = DigestParams.Sha512.INSTANCE;
            }
            return pbkdf2.derive(bArr, bArr2, i10, digestParams);
        }

        public static /* synthetic */ byte[] derive$default(PBKDF2 pbkdf2, char[] cArr, byte[] bArr, int i10, DigestParams digestParams, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: derive");
            }
            if ((i11 & 4) != 0) {
                i10 = 2048;
            }
            if ((i11 & 8) != 0) {
                digestParams = DigestParams.Sha512.INSTANCE;
            }
            return pbkdf2.derive(cArr, bArr, i10, digestParams);
        }
    }

    @NotNull
    byte[] derive(@NotNull byte[] pass, byte[] salt, int iterations, @NotNull DigestParams digestParams);

    @NotNull
    byte[] derive(@NotNull char[] pass, byte[] salt, int iterations, @NotNull DigestParams digestParams);
}
