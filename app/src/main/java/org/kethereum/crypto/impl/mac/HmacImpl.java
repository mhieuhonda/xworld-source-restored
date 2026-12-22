package org.kethereum.crypto.impl.mac;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.kethereum.crypto.impl.hashing.DigestParams;
import v8.a;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011¨\u0006\u0013"}, d2 = {"Lorg/kethereum/crypto/impl/mac/HmacImpl;", "Lfj/a;", "<init>", "()V", "", a.DID_METHOD_KEY, "Lorg/kethereum/crypto/impl/hashing/DigestParams;", "digestParams", "init", "([BLorg/kethereum/crypto/impl/hashing/DigestParams;)Lfj/a;", "data", "generate", "([B)[B", "", "a", "(Lorg/kethereum/crypto/impl/hashing/DigestParams;)Ljava/lang/String;", "Ljavax/crypto/Mac;", "Ljavax/crypto/Mac;", "mac", "crypto_impl_java_provider"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class HmacImpl implements fj.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public Mac mac;

    public final String a(DigestParams digestParams) {
        if (Intrinsics.areEqual(digestParams, DigestParams.Sha512.INSTANCE)) {
            return "HmacSHA512";
        }
        if (Intrinsics.areEqual(digestParams, DigestParams.Sha256.INSTANCE)) {
            return "HmacSHA256";
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // fj.a
    @NotNull
    public byte[] generate(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Mac mac = this.mac;
        if (mac == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mac");
            mac = null;
        }
        byte[] bArrDoFinal = mac.doFinal(data);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "mac.doFinal(data)");
        return bArrDoFinal;
    }

    @Override // fj.a
    @NotNull
    public fj.a init(@NotNull byte[] key, @NotNull DigestParams digestParams) throws NoSuchAlgorithmException, InvalidKeyException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(digestParams, "digestParams");
        String strA = a(digestParams);
        Mac mac = Mac.getInstance(strA);
        Intrinsics.checkNotNullExpressionValue(mac, "getInstance(version)");
        this.mac = mac;
        SecretKeySpec secretKeySpec = new SecretKeySpec(key, strA);
        Mac mac2 = this.mac;
        if (mac2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mac");
            mac2 = null;
        }
        mac2.init(secretKeySpec);
        return this;
    }
}
