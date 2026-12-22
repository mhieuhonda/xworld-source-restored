package mg;

import org.bouncycastle.asn1.u;

/* JADX INFO: loaded from: classes7.dex */
public interface a {
    public static final u Ed25519;
    public static final u ellipticCurve;
    public static final u GNU = new u("1.3.6.1.4.1.11591.1");
    public static final u GnuPG = new u("1.3.6.1.4.1.11591.2");
    public static final u notation = new u("1.3.6.1.4.1.11591.2.1");
    public static final u pkaAddress = new u("1.3.6.1.4.1.11591.2.1.1");
    public static final u GnuRadar = new u("1.3.6.1.4.1.11591.3");
    public static final u digestAlgorithm = new u("1.3.6.1.4.1.11591.12");
    public static final u Tiger_192 = new u("1.3.6.1.4.1.11591.12.2");
    public static final u encryptionAlgorithm = new u("1.3.6.1.4.1.11591.13");
    public static final u Serpent = new u("1.3.6.1.4.1.11591.13.2");
    public static final u Serpent_128_ECB = new u("1.3.6.1.4.1.11591.13.2.1");
    public static final u Serpent_128_CBC = new u("1.3.6.1.4.1.11591.13.2.2");
    public static final u Serpent_128_OFB = new u("1.3.6.1.4.1.11591.13.2.3");
    public static final u Serpent_128_CFB = new u("1.3.6.1.4.1.11591.13.2.4");
    public static final u Serpent_192_ECB = new u("1.3.6.1.4.1.11591.13.2.21");
    public static final u Serpent_192_CBC = new u("1.3.6.1.4.1.11591.13.2.22");
    public static final u Serpent_192_OFB = new u("1.3.6.1.4.1.11591.13.2.23");
    public static final u Serpent_192_CFB = new u("1.3.6.1.4.1.11591.13.2.24");
    public static final u Serpent_256_ECB = new u("1.3.6.1.4.1.11591.13.2.41");
    public static final u Serpent_256_CBC = new u("1.3.6.1.4.1.11591.13.2.42");
    public static final u Serpent_256_OFB = new u("1.3.6.1.4.1.11591.13.2.43");
    public static final u Serpent_256_CFB = new u("1.3.6.1.4.1.11591.13.2.44");
    public static final u CRC = new u("1.3.6.1.4.1.11591.14");
    public static final u CRC32 = new u("1.3.6.1.4.1.11591.14.1");

    static {
        u uVar = new u("1.3.6.1.4.1.11591.15");
        ellipticCurve = uVar;
        Ed25519 = uVar.branch("1");
    }
}
