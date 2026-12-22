package org.kethereum.crypto.impl.kdf;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J:\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H&¨\u0006\u000b"}, d2 = {"Lorg/kethereum/crypto/impl/kdf/SCrypt;", "", "derive", "", "password", "salt", "n", "", "r", "p", "dklen", "crypto_api"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface SCrypt {
    @NotNull
    byte[] derive(@NotNull byte[] password, byte[] salt, int n10, int r10, int p10, int dklen);
}
