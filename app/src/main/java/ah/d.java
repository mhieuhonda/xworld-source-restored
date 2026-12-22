package ah;

import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: loaded from: classes7.dex */
public class d implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PublicKey f373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PrivateKey f374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PublicKey f375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f376d;

    public d(KeyPair keyPair, PublicKey publicKey) {
        this(keyPair.getPublic(), keyPair.getPrivate(), publicKey, null);
    }

    public PrivateKey getEphemeralPrivateKey() {
        return this.f374b;
    }

    public PublicKey getEphemeralPublicKey() {
        return this.f373a;
    }

    public PublicKey getOtherPartyEphemeralKey() {
        return this.f375c;
    }

    public byte[] getUserKeyingMaterial() {
        return org.bouncycastle.util.a.clone(this.f376d);
    }

    public d(KeyPair keyPair, PublicKey publicKey, byte[] bArr) {
        this(keyPair.getPublic(), keyPair.getPrivate(), publicKey, bArr);
    }

    public d(PrivateKey privateKey, PublicKey publicKey) {
        this(null, privateKey, publicKey, null);
    }

    public d(PrivateKey privateKey, PublicKey publicKey, byte[] bArr) {
        this(null, privateKey, publicKey, bArr);
    }

    public d(PublicKey publicKey, PrivateKey privateKey, PublicKey publicKey2) {
        this(publicKey, privateKey, publicKey2, null);
    }

    public d(PublicKey publicKey, PrivateKey privateKey, PublicKey publicKey2, byte[] bArr) {
        if (privateKey == null) {
            throw new IllegalArgumentException("ephemeral private key cannot be null");
        }
        if (publicKey2 == null) {
            throw new IllegalArgumentException("other party ephemeral key cannot be null");
        }
        this.f373a = publicKey;
        this.f374b = privateKey;
        this.f375c = publicKey2;
        this.f376d = org.bouncycastle.util.a.clone(bArr);
    }
}
