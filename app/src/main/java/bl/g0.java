package bl;

/* JADX INFO: loaded from: classes7.dex */
public interface g0 {
    public static final org.spongycastle.asn1.n crlAccessMethod;
    public static final org.spongycastle.asn1.n id_ad;
    public static final org.spongycastle.asn1.n id_ad_caIssuers;
    public static final org.spongycastle.asn1.n id_ad_ocsp;
    public static final org.spongycastle.asn1.n id_ce;
    public static final org.spongycastle.asn1.n id_pe;
    public static final org.spongycastle.asn1.n id_pkix;
    public static final org.spongycastle.asn1.n ocspAccessMethod;
    public static final org.spongycastle.asn1.n commonName = new org.spongycastle.asn1.n("2.5.4.3").intern();
    public static final org.spongycastle.asn1.n countryName = new org.spongycastle.asn1.n("2.5.4.6").intern();
    public static final org.spongycastle.asn1.n localityName = new org.spongycastle.asn1.n("2.5.4.7").intern();
    public static final org.spongycastle.asn1.n stateOrProvinceName = new org.spongycastle.asn1.n("2.5.4.8").intern();
    public static final org.spongycastle.asn1.n organization = new org.spongycastle.asn1.n("2.5.4.10").intern();
    public static final org.spongycastle.asn1.n organizationalUnitName = new org.spongycastle.asn1.n("2.5.4.11").intern();
    public static final org.spongycastle.asn1.n id_at_telephoneNumber = new org.spongycastle.asn1.n("2.5.4.20").intern();
    public static final org.spongycastle.asn1.n id_at_name = new org.spongycastle.asn1.n("2.5.4.41").intern();
    public static final org.spongycastle.asn1.n id_at_organizationIdentifier = new org.spongycastle.asn1.n("2.5.4.97").intern();
    public static final org.spongycastle.asn1.n id_SHA1 = new org.spongycastle.asn1.n("1.3.14.3.2.26").intern();
    public static final org.spongycastle.asn1.n ripemd160 = new org.spongycastle.asn1.n("1.3.36.3.2.1").intern();
    public static final org.spongycastle.asn1.n ripemd160WithRSAEncryption = new org.spongycastle.asn1.n("1.3.36.3.3.1.2").intern();
    public static final org.spongycastle.asn1.n id_ea_rsa = new org.spongycastle.asn1.n("2.5.8.1.1").intern();

    static {
        org.spongycastle.asn1.n nVar = new org.spongycastle.asn1.n("1.3.6.1.5.5.7");
        id_pkix = nVar;
        id_pe = nVar.branch("1");
        id_ce = new org.spongycastle.asn1.n("2.5.29");
        org.spongycastle.asn1.n nVarBranch = nVar.branch("48");
        id_ad = nVarBranch;
        org.spongycastle.asn1.n nVarIntern = nVarBranch.branch("2").intern();
        id_ad_caIssuers = nVarIntern;
        org.spongycastle.asn1.n nVarIntern2 = nVarBranch.branch("1").intern();
        id_ad_ocsp = nVarIntern2;
        ocspAccessMethod = nVarIntern2;
        crlAccessMethod = nVarIntern;
    }
}
