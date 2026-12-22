package fj;

import org.jetbrains.annotations.NotNull;
import org.kethereum.crypto.impl.hashing.DigestParams;

/* JADX INFO: loaded from: classes7.dex */
public interface a {
    @NotNull
    byte[] generate(@NotNull byte[] bArr);

    @NotNull
    a init(@NotNull byte[] bArr, @NotNull DigestParams digestParams);
}
