package jk;

import org.spongycastle.asn1.n;

/* JADX INFO: loaded from: classes7.dex */
public interface a {

    /* JADX INFO: renamed from: bc, reason: collision with root package name */
    public static final n f29763bc;
    public static final n bc_exch;
    public static final n bc_pbe;
    public static final n bc_pbe_sha1;
    public static final n bc_pbe_sha1_pkcs12;
    public static final n bc_pbe_sha1_pkcs12_aes128_cbc;
    public static final n bc_pbe_sha1_pkcs12_aes192_cbc;
    public static final n bc_pbe_sha1_pkcs12_aes256_cbc;
    public static final n bc_pbe_sha1_pkcs5;
    public static final n bc_pbe_sha224;
    public static final n bc_pbe_sha256;
    public static final n bc_pbe_sha256_pkcs12;
    public static final n bc_pbe_sha256_pkcs12_aes128_cbc;
    public static final n bc_pbe_sha256_pkcs12_aes192_cbc;
    public static final n bc_pbe_sha256_pkcs12_aes256_cbc;
    public static final n bc_pbe_sha256_pkcs5;
    public static final n bc_pbe_sha384;
    public static final n bc_pbe_sha512;
    public static final n bc_sig;
    public static final n newHope;
    public static final n sphincs256;
    public static final n sphincs256_with_BLAKE512;
    public static final n sphincs256_with_SHA3_512;
    public static final n sphincs256_with_SHA512;
    public static final n xmss;
    public static final n xmss_mt;
    public static final n xmss_mt_with_SHA256;
    public static final n xmss_mt_with_SHA512;
    public static final n xmss_mt_with_SHAKE128;
    public static final n xmss_mt_with_SHAKE256;
    public static final n xmss_with_SHA256;
    public static final n xmss_with_SHA512;
    public static final n xmss_with_SHAKE128;
    public static final n xmss_with_SHAKE256;

    static {
        n nVar = new n("1.3.6.1.4.1.22554");
        f29763bc = nVar;
        n nVarBranch = nVar.branch("1");
        bc_pbe = nVarBranch;
        n nVarBranch2 = nVarBranch.branch("1");
        bc_pbe_sha1 = nVarBranch2;
        n nVarBranch3 = nVarBranch.branch("2.1");
        bc_pbe_sha256 = nVarBranch3;
        bc_pbe_sha384 = nVarBranch.branch("2.2");
        bc_pbe_sha512 = nVarBranch.branch("2.3");
        bc_pbe_sha224 = nVarBranch.branch("2.4");
        bc_pbe_sha1_pkcs5 = nVarBranch2.branch("1");
        n nVarBranch4 = nVarBranch2.branch("2");
        bc_pbe_sha1_pkcs12 = nVarBranch4;
        bc_pbe_sha256_pkcs5 = nVarBranch3.branch("1");
        n nVarBranch5 = nVarBranch3.branch("2");
        bc_pbe_sha256_pkcs12 = nVarBranch5;
        bc_pbe_sha1_pkcs12_aes128_cbc = nVarBranch4.branch("1.2");
        bc_pbe_sha1_pkcs12_aes192_cbc = nVarBranch4.branch("1.22");
        bc_pbe_sha1_pkcs12_aes256_cbc = nVarBranch4.branch("1.42");
        bc_pbe_sha256_pkcs12_aes128_cbc = nVarBranch5.branch("1.2");
        bc_pbe_sha256_pkcs12_aes192_cbc = nVarBranch5.branch("1.22");
        bc_pbe_sha256_pkcs12_aes256_cbc = nVarBranch5.branch("1.42");
        n nVarBranch6 = nVar.branch("2");
        bc_sig = nVarBranch6;
        n nVarBranch7 = nVarBranch6.branch("1");
        sphincs256 = nVarBranch7;
        sphincs256_with_BLAKE512 = nVarBranch7.branch("1");
        sphincs256_with_SHA512 = nVarBranch7.branch("2");
        sphincs256_with_SHA3_512 = nVarBranch7.branch(o5.a.GPS_MEASUREMENT_3D);
        n nVarBranch8 = nVarBranch6.branch("2");
        xmss = nVarBranch8;
        xmss_with_SHA256 = nVarBranch8.branch("1");
        xmss_with_SHA512 = nVarBranch8.branch("2");
        xmss_with_SHAKE128 = nVarBranch8.branch(o5.a.GPS_MEASUREMENT_3D);
        xmss_with_SHAKE256 = nVarBranch8.branch("4");
        n nVarBranch9 = nVarBranch6.branch(o5.a.GPS_MEASUREMENT_3D);
        xmss_mt = nVarBranch9;
        xmss_mt_with_SHA256 = nVarBranch9.branch("1");
        xmss_mt_with_SHA512 = nVarBranch9.branch("2");
        xmss_mt_with_SHAKE128 = nVarBranch9.branch(o5.a.GPS_MEASUREMENT_3D);
        xmss_mt_with_SHAKE256 = nVarBranch9.branch("4");
        n nVarBranch10 = nVar.branch(o5.a.GPS_MEASUREMENT_3D);
        bc_exch = nVarBranch10;
        newHope = nVarBranch10.branch("1");
    }
}
