package pl;

import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: loaded from: classes7.dex */
public class a implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PublicKey f37600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PrivateKey f37601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PublicKey f37602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f37603d;

    public a(PublicKey publicKey, PrivateKey privateKey, PublicKey publicKey2, byte[] bArr) {
        this.f37600a = publicKey;
        this.f37601b = privateKey;
        this.f37602c = publicKey2;
        this.f37603d = org.spongycastle.util.a.clone(bArr);
    }

    public PrivateKey getEphemeralPrivateKey() {
        return this.f37601b;
    }

    public PublicKey getEphemeralPublicKey() {
        return this.f37600a;
    }

    public PublicKey getOtherPartyEphemeralKey() {
        return this.f37602c;
    }

    public byte[] getUserKeyingMaterial() {
        return org.spongycastle.util.a.clone(this.f37603d);
    }

    public a(PublicKey publicKey, PrivateKey privateKey, PublicKey publicKey2) {
        this(publicKey, privateKey, publicKey2, null);
    }

    public a(KeyPair keyPair, PublicKey publicKey, byte[] bArr) {
        this(keyPair.getPublic(), keyPair.getPrivate(), publicKey, bArr);
    }

    public a(PrivateKey privateKey, PublicKey publicKey, byte[] bArr) {
        this(null, privateKey, publicKey, bArr);
    }

    public a(KeyPair keyPair, PublicKey publicKey) {
        this(keyPair.getPublic(), keyPair.getPrivate(), publicKey, null);
    }

    public a(PrivateKey privateKey, PublicKey publicKey) {
        this(null, privateKey, publicKey, null);
    }
}
