package org.kethereum.crypto.impl.hashing;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.spongycastle.jcajce.provider.digest.b;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lorg/kethereum/crypto/impl/hashing/KeccakDigest256Impl;", "Lorg/kethereum/crypto/impl/hashing/KeccakDigest256;", "<init>", "()V", "", "data", "", "update", "([B)V", "digest", "()[B", "Lorg/spongycastle/jcajce/provider/digest/b;", "a", "Lorg/spongycastle/jcajce/provider/digest/b;", "internalDigest", "crypto_impl_spongycastle"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class KeccakDigest256Impl implements KeccakDigest256 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final b internalDigest = new b();

    @Override // org.kethereum.crypto.impl.hashing.KeccakDigest256
    @NotNull
    public byte[] digest() {
        byte[] bArrDigest = this.internalDigest.digest();
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "internalDigest.digest()");
        return bArrDigest;
    }

    @Override // org.kethereum.crypto.impl.hashing.KeccakDigest256
    public void update(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.internalDigest.update(data);
    }
}
