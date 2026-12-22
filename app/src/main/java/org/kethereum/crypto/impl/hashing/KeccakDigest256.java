package org.kethereum.crypto.impl.hashing;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007"}, d2 = {"Lorg/kethereum/crypto/impl/hashing/KeccakDigest256;", "", "digest", "", "update", "", "data", "crypto_api"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface KeccakDigest256 {
    @NotNull
    byte[] digest();

    void update(@NotNull byte[] data);
}
