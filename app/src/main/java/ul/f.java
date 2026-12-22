package ul;

/* JADX INFO: loaded from: classes7.dex */
public interface f {
    public static final org.spongycastle.asn1.n gmss;
    public static final org.spongycastle.asn1.n gmssWithSha1;
    public static final org.spongycastle.asn1.n gmssWithSha224;
    public static final org.spongycastle.asn1.n gmssWithSha256;
    public static final org.spongycastle.asn1.n gmssWithSha384;
    public static final org.spongycastle.asn1.n gmssWithSha512;
    public static final org.spongycastle.asn1.n mcEliece;
    public static final org.spongycastle.asn1.n mcElieceCca2;
    public static final org.spongycastle.asn1.n mcElieceFujisaki;
    public static final org.spongycastle.asn1.n mcElieceKobara_Imai;
    public static final org.spongycastle.asn1.n mcEliecePointcheval;
    public static final org.spongycastle.asn1.n newHope;
    public static final org.spongycastle.asn1.n rainbow;
    public static final org.spongycastle.asn1.n rainbowWithSha1;
    public static final org.spongycastle.asn1.n rainbowWithSha224;
    public static final org.spongycastle.asn1.n rainbowWithSha256;
    public static final org.spongycastle.asn1.n rainbowWithSha384;
    public static final org.spongycastle.asn1.n rainbowWithSha512;
    public static final org.spongycastle.asn1.n sphincs256;
    public static final org.spongycastle.asn1.n sphincs256_with_BLAKE512;
    public static final org.spongycastle.asn1.n sphincs256_with_SHA3_512;
    public static final org.spongycastle.asn1.n sphincs256_with_SHA512;
    public static final org.spongycastle.asn1.n xmss;
    public static final org.spongycastle.asn1.n xmss_mt;
    public static final org.spongycastle.asn1.n xmss_mt_with_SHA256;
    public static final org.spongycastle.asn1.n xmss_mt_with_SHA512;
    public static final org.spongycastle.asn1.n xmss_mt_with_SHAKE128;
    public static final org.spongycastle.asn1.n xmss_mt_with_SHAKE256;
    public static final org.spongycastle.asn1.n xmss_with_SHA256;
    public static final org.spongycastle.asn1.n xmss_with_SHA512;
    public static final org.spongycastle.asn1.n xmss_with_SHAKE128;
    public static final org.spongycastle.asn1.n xmss_with_SHAKE256;

    static {
        org.spongycastle.asn1.n nVar = new org.spongycastle.asn1.n("1.3.6.1.4.1.8301.3.1.3.5.3.2");
        rainbow = nVar;
        rainbowWithSha1 = nVar.branch("1");
        rainbowWithSha224 = nVar.branch("2");
        rainbowWithSha256 = nVar.branch(o5.a.GPS_MEASUREMENT_3D);
        rainbowWithSha384 = nVar.branch("4");
        rainbowWithSha512 = nVar.branch("5");
        org.spongycastle.asn1.n nVar2 = new org.spongycastle.asn1.n("1.3.6.1.4.1.8301.3.1.3.3");
        gmss = nVar2;
        gmssWithSha1 = nVar2.branch("1");
        gmssWithSha224 = nVar2.branch("2");
        gmssWithSha256 = nVar2.branch(o5.a.GPS_MEASUREMENT_3D);
        gmssWithSha384 = nVar2.branch("4");
        gmssWithSha512 = nVar2.branch("5");
        mcEliece = new org.spongycastle.asn1.n(cm.b.OID);
        mcElieceCca2 = new org.spongycastle.asn1.n(cm.a.OID);
        mcElieceFujisaki = new org.spongycastle.asn1.n("1.3.6.1.4.1.8301.3.1.3.4.2.1");
        mcEliecePointcheval = new org.spongycastle.asn1.n("1.3.6.1.4.1.8301.3.1.3.4.2.2");
        mcElieceKobara_Imai = new org.spongycastle.asn1.n("1.3.6.1.4.1.8301.3.1.3.4.2.3");
        sphincs256 = jk.a.sphincs256;
        sphincs256_with_BLAKE512 = jk.a.sphincs256_with_BLAKE512;
        sphincs256_with_SHA512 = jk.a.sphincs256_with_SHA512;
        sphincs256_with_SHA3_512 = jk.a.sphincs256_with_SHA3_512;
        newHope = jk.a.newHope;
        xmss = jk.a.xmss;
        xmss_with_SHA256 = jk.a.xmss_with_SHA256;
        xmss_with_SHA512 = jk.a.xmss_with_SHA512;
        xmss_with_SHAKE128 = jk.a.xmss_with_SHAKE128;
        xmss_with_SHAKE256 = jk.a.xmss_with_SHAKE256;
        xmss_mt = jk.a.xmss_mt;
        xmss_mt_with_SHA256 = jk.a.xmss_mt_with_SHA256;
        xmss_mt_with_SHA512 = jk.a.xmss_mt_with_SHA512;
        xmss_mt_with_SHAKE128 = jk.a.xmss_mt_with_SHAKE128;
        xmss_mt_with_SHAKE256 = jk.a.xmss_mt_with_SHAKE256;
    }
}
