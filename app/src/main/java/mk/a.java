package mk;

import org.spongycastle.asn1.n;

/* JADX INFO: loaded from: classes7.dex */
public interface a {
    public static final n Ed25519;
    public static final n ellipticCurve;
    public static final n GNU = new n("1.3.6.1.4.1.11591.1");
    public static final n GnuPG = new n("1.3.6.1.4.1.11591.2");
    public static final n notation = new n("1.3.6.1.4.1.11591.2.1");
    public static final n pkaAddress = new n("1.3.6.1.4.1.11591.2.1.1");
    public static final n GnuRadar = new n("1.3.6.1.4.1.11591.3");
    public static final n digestAlgorithm = new n("1.3.6.1.4.1.11591.12");
    public static final n Tiger_192 = new n("1.3.6.1.4.1.11591.12.2");
    public static final n encryptionAlgorithm = new n("1.3.6.1.4.1.11591.13");
    public static final n Serpent = new n("1.3.6.1.4.1.11591.13.2");
    public static final n Serpent_128_ECB = new n("1.3.6.1.4.1.11591.13.2.1");
    public static final n Serpent_128_CBC = new n("1.3.6.1.4.1.11591.13.2.2");
    public static final n Serpent_128_OFB = new n("1.3.6.1.4.1.11591.13.2.3");
    public static final n Serpent_128_CFB = new n("1.3.6.1.4.1.11591.13.2.4");
    public static final n Serpent_192_ECB = new n("1.3.6.1.4.1.11591.13.2.21");
    public static final n Serpent_192_CBC = new n("1.3.6.1.4.1.11591.13.2.22");
    public static final n Serpent_192_OFB = new n("1.3.6.1.4.1.11591.13.2.23");
    public static final n Serpent_192_CFB = new n("1.3.6.1.4.1.11591.13.2.24");
    public static final n Serpent_256_ECB = new n("1.3.6.1.4.1.11591.13.2.41");
    public static final n Serpent_256_CBC = new n("1.3.6.1.4.1.11591.13.2.42");
    public static final n Serpent_256_OFB = new n("1.3.6.1.4.1.11591.13.2.43");
    public static final n Serpent_256_CFB = new n("1.3.6.1.4.1.11591.13.2.44");
    public static final n CRC = new n("1.3.6.1.4.1.11591.14");
    public static final n CRC32 = new n("1.3.6.1.4.1.11591.14.1");

    static {
        n nVar = new n("1.3.6.1.4.1.11591.15");
        ellipticCurve = nVar;
        Ed25519 = nVar.branch("1");
    }
}
