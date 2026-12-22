package qk;

import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import org.spongycastle.asn1.n;

/* JADX INFO: loaded from: classes7.dex */
public interface a {
    public static final n as_sys_sec_alg_ideaCBC;
    public static final n blake2;
    public static final n cast5CBC;
    public static final n cryptlib;
    public static final n cryptlib_algorithm;
    public static final n cryptlib_algorithm_blowfish_CBC;
    public static final n cryptlib_algorithm_blowfish_CFB;
    public static final n cryptlib_algorithm_blowfish_ECB;
    public static final n cryptlib_algorithm_blowfish_OFB;
    public static final n entrust;
    public static final n entrustVersionExtension;
    public static final n id_blake2b160;
    public static final n id_blake2b256;
    public static final n id_blake2b384;
    public static final n id_blake2b512;
    public static final n netscape;
    public static final n netscapeBaseURL;
    public static final n netscapeCARevocationURL;
    public static final n netscapeCApolicyURL;
    public static final n netscapeCertComment;
    public static final n netscapeCertType;
    public static final n netscapeRenewalURL;
    public static final n netscapeRevocationURL;
    public static final n netscapeSSLServerName;
    public static final n novell;
    public static final n novellSecurityAttribs;
    public static final n verisign;
    public static final n verisignBitString_6_13;
    public static final n verisignCzagExtension;
    public static final n verisignDnbDunsNumber;
    public static final n verisignIssStrongCrypto;
    public static final n verisignOnSiteJurisdictionHash;
    public static final n verisignPrivate_6_9;

    static {
        n nVar = new n("2.16.840.1.113730.1");
        netscape = nVar;
        netscapeCertType = nVar.branch("1");
        netscapeBaseURL = nVar.branch("2");
        netscapeRevocationURL = nVar.branch(o5.a.GPS_MEASUREMENT_3D);
        netscapeCARevocationURL = nVar.branch("4");
        netscapeRenewalURL = nVar.branch("7");
        netscapeCApolicyURL = nVar.branch("8");
        netscapeSSLServerName = nVar.branch("12");
        netscapeCertComment = nVar.branch(DbParams.GZIP_TRANSPORT_ENCRYPT);
        n nVar2 = new n("2.16.840.1.113733.1");
        verisign = nVar2;
        verisignCzagExtension = nVar2.branch("6.3");
        verisignPrivate_6_9 = nVar2.branch("6.9");
        verisignOnSiteJurisdictionHash = nVar2.branch("6.11");
        verisignBitString_6_13 = nVar2.branch("6.13");
        verisignDnbDunsNumber = nVar2.branch("6.15");
        verisignIssStrongCrypto = nVar2.branch("8.1");
        n nVar3 = new n("2.16.840.1.113719");
        novell = nVar3;
        novellSecurityAttribs = nVar3.branch("1.9.4.1");
        n nVar4 = new n("1.2.840.113533.7");
        entrust = nVar4;
        entrustVersionExtension = nVar4.branch("65.0");
        cast5CBC = nVar4.branch("66.10");
        as_sys_sec_alg_ideaCBC = new n("1.3.6.1.4.1.188.7.1.1.2");
        n nVar5 = new n("1.3.6.1.4.1.3029");
        cryptlib = nVar5;
        n nVarBranch = nVar5.branch("1");
        cryptlib_algorithm = nVarBranch;
        cryptlib_algorithm_blowfish_ECB = nVarBranch.branch("1.1");
        cryptlib_algorithm_blowfish_CBC = nVarBranch.branch("1.2");
        cryptlib_algorithm_blowfish_CFB = nVarBranch.branch("1.3");
        cryptlib_algorithm_blowfish_OFB = nVarBranch.branch("1.4");
        n nVar6 = new n("1.3.6.1.4.1.1722.12.2");
        blake2 = nVar6;
        id_blake2b160 = nVar6.branch("1.5");
        id_blake2b256 = nVar6.branch("1.8");
        id_blake2b384 = nVar6.branch("1.12");
        id_blake2b512 = nVar6.branch("1.16");
    }
}
