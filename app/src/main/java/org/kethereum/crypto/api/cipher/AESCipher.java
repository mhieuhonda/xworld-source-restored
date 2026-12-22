package org.kethereum.crypto.api.cipher;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface AESCipher {

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lorg/kethereum/crypto/api/cipher/AESCipher$Mode;", "", "id", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getId", "()Ljava/lang/String;", "CTR", "CDC", "crypto_api"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public enum Mode {
        CTR("CTR"),
        CDC("CDC");


        @NotNull
        private final String id;

        Mode(String str) {
            this.id = str;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lorg/kethereum/crypto/api/cipher/AESCipher$Operation;", "", "(Ljava/lang/String;I)V", "ENCRYPTION", "DESCRYPTION", "crypto_api"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public enum Operation {
        ENCRYPTION,
        DESCRYPTION
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lorg/kethereum/crypto/api/cipher/AESCipher$Padding;", "", "id", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getId", "()Ljava/lang/String;", "NO", "PKCS5", "crypto_api"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public enum Padding {
        NO("NoPadding"),
        PKCS5("PKCS5Padding");


        @NotNull
        private final String id;

        Padding(String str) {
            this.id = str;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }
    }

    @NotNull
    AESCipher init(@NotNull Mode mode, @NotNull Padding padding, @NotNull Operation operation, @NotNull byte[] bArr, @NotNull byte[] bArr2);

    @NotNull
    byte[] performOperation(@NotNull byte[] bArr);
}
