package org.kethereum.crypto.impl.hashing;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u0082\u0001\u0002\f\r¨\u0006\u000e"}, d2 = {"Lorg/kethereum/crypto/impl/hashing/DigestParams;", "", "", "keySize", "<init>", "(I)V", "a", "I", "getKeySize", "()I", "Sha256", "Sha512", "Lorg/kethereum/crypto/impl/hashing/DigestParams$Sha256;", "Lorg/kethereum/crypto/impl/hashing/DigestParams$Sha512;", "crypto_api"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class DigestParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final int keySize;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lorg/kethereum/crypto/impl/hashing/DigestParams$Sha256;", "Lorg/kethereum/crypto/impl/hashing/DigestParams;", "()V", "crypto_api"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Sha256 extends DigestParams {

        @NotNull
        public static final Sha256 INSTANCE = new Sha256();

        private Sha256() {
            super(256, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lorg/kethereum/crypto/impl/hashing/DigestParams$Sha512;", "Lorg/kethereum/crypto/impl/hashing/DigestParams;", "()V", "crypto_api"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Sha512 extends DigestParams {

        @NotNull
        public static final Sha512 INSTANCE = new Sha512();

        private Sha512() {
            super(512, null);
        }
    }

    public /* synthetic */ DigestParams(int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10);
    }

    public final int getKeySize() {
        return this.keySize;
    }

    public DigestParams(int i10) {
        this.keySize = i10;
    }
}
