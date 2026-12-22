package org.kethereum.crypto.impl.kdf;

import gl.b;
import il.c0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.kethereum.crypto.impl.hashing.DigestParams;
import org.spongycastle.crypto.digests.k;
import org.spongycastle.crypto.h;
import org.spongycastle.crypto.l;
import org.spongycastle.crypto.p;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\r2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\u000eJ\u0011\u0010\u0010\u001a\u00020\u000f*\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lorg/kethereum/crypto/impl/kdf/PBKDF2Impl;", "Lorg/kethereum/crypto/impl/kdf/PBKDF2;", "<init>", "()V", "", "pass", "salt", "", "iterations", "Lorg/kethereum/crypto/impl/hashing/DigestParams;", "digestParams", "derive", "([B[BILorg/kethereum/crypto/impl/hashing/DigestParams;)[B", "", "([C[BILorg/kethereum/crypto/impl/hashing/DigestParams;)[B", "Lorg/spongycastle/crypto/l;", "toDigest", "(Lorg/kethereum/crypto/impl/hashing/DigestParams;)Lorg/spongycastle/crypto/l;", "crypto_impl_spongycastle"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PBKDF2Impl implements PBKDF2 {
    @Override // org.kethereum.crypto.impl.kdf.PBKDF2
    @NotNull
    public byte[] derive(@NotNull byte[] pass, byte[] salt, int iterations, @NotNull DigestParams digestParams) {
        Intrinsics.checkNotNullParameter(pass, "pass");
        Intrinsics.checkNotNullParameter(digestParams, "digestParams");
        b bVar = new b(toDigest(digestParams));
        bVar.init(pass, salt, iterations);
        h hVarGenerateDerivedParameters = bVar.generateDerivedParameters(digestParams.getKeySize());
        if (hVarGenerateDerivedParameters == null) {
            throw new NullPointerException("null cannot be cast to non-null type org.spongycastle.crypto.params.KeyParameter");
        }
        byte[] key = ((c0) hVarGenerateDerivedParameters).getKey();
        Intrinsics.checkNotNullExpressionValue(key, "gen.generateDerivedParam…ize) as KeyParameter).key");
        return key;
    }

    @NotNull
    public final l toDigest(@NotNull DigestParams digestParams) {
        Intrinsics.checkNotNullParameter(digestParams, "<this>");
        if (Intrinsics.areEqual(digestParams, DigestParams.Sha256.INSTANCE)) {
            return new org.spongycastle.crypto.digests.h();
        }
        if (Intrinsics.areEqual(digestParams, DigestParams.Sha512.INSTANCE)) {
            return new k();
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // org.kethereum.crypto.impl.kdf.PBKDF2
    @NotNull
    public byte[] derive(@NotNull char[] pass, byte[] salt, int iterations, @NotNull DigestParams digestParams) {
        Intrinsics.checkNotNullParameter(pass, "pass");
        Intrinsics.checkNotNullParameter(digestParams, "digestParams");
        byte[] bArrPKCS5PasswordToUTF8Bytes = p.PKCS5PasswordToUTF8Bytes(pass);
        Intrinsics.checkNotNullExpressionValue(bArrPKCS5PasswordToUTF8Bytes, "PKCS5PasswordToUTF8Bytes(pass)");
        return derive(bArrPKCS5PasswordToUTF8Bytes, salt, iterations, digestParams);
    }
}
