package ah;

import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: loaded from: classes7.dex */
public class f implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PublicKey f381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PrivateKey f382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PublicKey f383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f384d;

    public f(KeyPair keyPair, PublicKey publicKey) {
        this(keyPair.getPublic(), keyPair.getPrivate(), publicKey, null);
    }

    public PrivateKey getEphemeralPrivateKey() {
        return this.f382b;
    }

    public PublicKey getEphemeralPublicKey() {
        return this.f381a;
    }

    public PublicKey getOtherPartyEphemeralKey() {
        return this.f383c;
    }

    public byte[] getUserKeyingMaterial() {
        return org.bouncycastle.util.a.clone(this.f384d);
    }

    public f(KeyPair keyPair, PublicKey publicKey, byte[] bArr) {
        this(keyPair.getPublic(), keyPair.getPrivate(), publicKey, bArr);
    }

    public f(PrivateKey privateKey, PublicKey publicKey) {
        this(null, privateKey, publicKey, null);
    }

    public f(PrivateKey privateKey, PublicKey publicKey, byte[] bArr) {
        this(null, privateKey, publicKey, bArr);
    }

    public f(PublicKey publicKey, PrivateKey privateKey, PublicKey publicKey2) {
        this(publicKey, privateKey, publicKey2, null);
    }

    public f(PublicKey publicKey, PrivateKey privateKey, PublicKey publicKey2, byte[] bArr) {
        this.f381a = publicKey;
        this.f382b = privateKey;
        this.f383c = publicKey2;
        this.f384d = org.bouncycastle.util.a.clone(bArr);
    }
}
