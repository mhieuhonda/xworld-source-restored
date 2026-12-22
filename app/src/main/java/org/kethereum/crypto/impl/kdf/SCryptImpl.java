package org.kethereum.crypto.impl.kdf;

import gl.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J:\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¨\u0006\f"}, d2 = {"Lorg/kethereum/crypto/impl/kdf/SCryptImpl;", "Lorg/kethereum/crypto/impl/kdf/SCrypt;", "()V", "derive", "", "password", "salt", "n", "", "r", "p", "dklen", "crypto_impl_spongycastle"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SCryptImpl implements SCrypt {
    @Override // org.kethereum.crypto.impl.kdf.SCrypt
    @NotNull
    public byte[] derive(@NotNull byte[] password, byte[] salt, int n10, int r10, int p10, int dklen) {
        Intrinsics.checkNotNullParameter(password, "password");
        byte[] bArrGenerate = c.generate(password, salt, n10, r10, p10, dklen);
        Intrinsics.checkNotNullExpressionValue(bArrGenerate, "generate(password, salt, n, r, p, dklen)");
        return bArrGenerate;
    }
}
