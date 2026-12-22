package wf;

/* JADX INFO: loaded from: classes7.dex */
public interface n0 {
    public static final org.bouncycastle.asn1.u crlAccessMethod;
    public static final org.bouncycastle.asn1.u id_PasswordBasedMac;
    public static final org.bouncycastle.asn1.u id_ad;
    public static final org.bouncycastle.asn1.u id_ad_caIssuers;
    public static final org.bouncycastle.asn1.u id_ad_ocsp;
    public static final org.bouncycastle.asn1.u id_ce;
    public static final org.bouncycastle.asn1.u id_ecdsa_with_shake128;
    public static final org.bouncycastle.asn1.u id_ecdsa_with_shake256;
    public static final org.bouncycastle.asn1.u id_pe;
    public static final org.bouncycastle.asn1.u id_pkix;
    public static final org.bouncycastle.asn1.u id_rsassa_pss_shake128;
    public static final org.bouncycastle.asn1.u id_rsassa_pss_shake256;
    public static final org.bouncycastle.asn1.u ocspAccessMethod;
    public static final org.bouncycastle.asn1.u commonName = new org.bouncycastle.asn1.u("2.5.4.3").intern();
    public static final org.bouncycastle.asn1.u countryName = new org.bouncycastle.asn1.u("2.5.4.6").intern();
    public static final org.bouncycastle.asn1.u localityName = new org.bouncycastle.asn1.u("2.5.4.7").intern();
    public static final org.bouncycastle.asn1.u stateOrProvinceName = new org.bouncycastle.asn1.u("2.5.4.8").intern();
    public static final org.bouncycastle.asn1.u organization = new org.bouncycastle.asn1.u("2.5.4.10").intern();
    public static final org.bouncycastle.asn1.u organizationalUnitName = new org.bouncycastle.asn1.u("2.5.4.11").intern();
    public static final org.bouncycastle.asn1.u id_at_telephoneNumber = new org.bouncycastle.asn1.u("2.5.4.20").intern();
    public static final org.bouncycastle.asn1.u id_at_name = new org.bouncycastle.asn1.u("2.5.4.41").intern();
    public static final org.bouncycastle.asn1.u id_at_organizationIdentifier = new org.bouncycastle.asn1.u("2.5.4.97").intern();
    public static final org.bouncycastle.asn1.u id_SHA1 = new org.bouncycastle.asn1.u("1.3.14.3.2.26").intern();
    public static final org.bouncycastle.asn1.u ripemd160 = new org.bouncycastle.asn1.u("1.3.36.3.2.1").intern();
    public static final org.bouncycastle.asn1.u ripemd160WithRSAEncryption = new org.bouncycastle.asn1.u("1.3.36.3.3.1.2").intern();
    public static final org.bouncycastle.asn1.u id_ea_rsa = new org.bouncycastle.asn1.u("2.5.8.1.1").intern();

    static {
        org.bouncycastle.asn1.u uVar = new org.bouncycastle.asn1.u("1.3.6.1.5.5.7");
        id_pkix = uVar;
        id_rsassa_pss_shake128 = uVar.branch("6.30");
        id_rsassa_pss_shake256 = uVar.branch("6.31");
        id_ecdsa_with_shake128 = uVar.branch("6.32");
        id_ecdsa_with_shake256 = uVar.branch("6.33");
        id_pe = uVar.branch("1");
        id_ce = new org.bouncycastle.asn1.u("2.5.29");
        org.bouncycastle.asn1.u uVarBranch = uVar.branch("48");
        id_ad = uVarBranch;
        org.bouncycastle.asn1.u uVarIntern = uVarBranch.branch("2").intern();
        id_ad_caIssuers = uVarIntern;
        org.bouncycastle.asn1.u uVarIntern2 = uVarBranch.branch("1").intern();
        id_ad_ocsp = uVarIntern2;
        ocspAccessMethod = uVarIntern2;
        crlAccessMethod = uVarIntern;
        id_PasswordBasedMac = new org.bouncycastle.asn1.u("1.2.840.113533.7.66.13");
    }
}
