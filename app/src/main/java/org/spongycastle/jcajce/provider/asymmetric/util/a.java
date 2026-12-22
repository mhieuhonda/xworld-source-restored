package org.spongycastle.jcajce.provider.asymmetric.util;

import com.reown.android.internal.common.crypto.kmr.BouncyCastleKeyManagementRepository;
import il.b0;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import javax.crypto.KeyAgreementSpi;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.SecretKeySpec;
import org.spongycastle.asn1.n;
import org.spongycastle.crypto.j;
import org.spongycastle.util.Strings;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a extends KeyAgreementSpi {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map f36865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map f36866d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Map f36867e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Hashtable f36868f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Hashtable f36869g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f36871b;
    protected byte[] ukmParameters;

    static {
        HashMap map = new HashMap();
        f36865c = map;
        HashMap map2 = new HashMap();
        f36866d = map2;
        HashMap map3 = new HashMap();
        f36867e = map3;
        Hashtable hashtable = new Hashtable();
        f36868f = hashtable;
        Hashtable hashtable2 = new Hashtable();
        f36869g = hashtable2;
        Integer numValueOf = org.spongycastle.util.f.valueOf(64);
        Integer numValueOf2 = org.spongycastle.util.f.valueOf(128);
        Integer numValueOf3 = org.spongycastle.util.f.valueOf(192);
        Integer numValueOf4 = org.spongycastle.util.f.valueOf(256);
        map2.put("DES", numValueOf);
        map2.put("DESEDE", numValueOf3);
        map2.put("BLOWFISH", numValueOf2);
        map2.put(BouncyCastleKeyManagementRepository.AES, numValueOf4);
        map2.put(rk.b.id_aes128_ECB.getId(), numValueOf2);
        map2.put(rk.b.id_aes192_ECB.getId(), numValueOf3);
        map2.put(rk.b.id_aes256_ECB.getId(), numValueOf4);
        map2.put(rk.b.id_aes128_CBC.getId(), numValueOf2);
        map2.put(rk.b.id_aes192_CBC.getId(), numValueOf3);
        n nVar = rk.b.id_aes256_CBC;
        map2.put(nVar.getId(), numValueOf4);
        map2.put(rk.b.id_aes128_CFB.getId(), numValueOf2);
        map2.put(rk.b.id_aes192_CFB.getId(), numValueOf3);
        map2.put(rk.b.id_aes256_CFB.getId(), numValueOf4);
        map2.put(rk.b.id_aes128_OFB.getId(), numValueOf2);
        map2.put(rk.b.id_aes192_OFB.getId(), numValueOf3);
        map2.put(rk.b.id_aes256_OFB.getId(), numValueOf4);
        n nVar2 = rk.b.id_aes128_wrap;
        map2.put(nVar2.getId(), numValueOf2);
        map2.put(rk.b.id_aes192_wrap.getId(), numValueOf3);
        map2.put(rk.b.id_aes256_wrap.getId(), numValueOf4);
        n nVar3 = rk.b.id_aes128_CCM;
        map2.put(nVar3.getId(), numValueOf2);
        map2.put(rk.b.id_aes192_CCM.getId(), numValueOf3);
        map2.put(rk.b.id_aes256_CCM.getId(), numValueOf4);
        map2.put(rk.b.id_aes128_GCM.getId(), numValueOf2);
        map2.put(rk.b.id_aes192_GCM.getId(), numValueOf3);
        map2.put(rk.b.id_aes256_GCM.getId(), numValueOf4);
        n nVar4 = sk.a.id_camellia128_wrap;
        map2.put(nVar4.getId(), numValueOf2);
        n nVar5 = sk.a.id_camellia192_wrap;
        map2.put(nVar5.getId(), numValueOf3);
        n nVar6 = sk.a.id_camellia256_wrap;
        map2.put(nVar6.getId(), numValueOf4);
        n nVar7 = pk.a.id_npki_app_cmsSeed_wrap;
        map2.put(nVar7.getId(), numValueOf2);
        n nVar8 = uk.c.id_alg_CMS3DESwrap;
        map2.put(nVar8.getId(), numValueOf3);
        n nVar9 = uk.c.des_EDE3_CBC;
        map2.put(nVar9.getId(), numValueOf3);
        n nVar10 = tk.b.desCBC;
        map2.put(nVar10.getId(), numValueOf);
        n nVar11 = kk.a.gostR28147_gcfb;
        map2.put(nVar11.getId(), numValueOf4);
        map2.put(kk.a.id_Gost28147_89_None_KeyWrap.getId(), numValueOf4);
        map2.put(kk.a.id_Gost28147_89_CryptoPro_KeyWrap.getId(), numValueOf4);
        n nVar12 = uk.c.id_hmacWithSHA1;
        map2.put(nVar12.getId(), org.spongycastle.util.f.valueOf(160));
        n nVar13 = uk.c.id_hmacWithSHA256;
        map2.put(nVar13.getId(), numValueOf4);
        n nVar14 = uk.c.id_hmacWithSHA384;
        map2.put(nVar14.getId(), org.spongycastle.util.f.valueOf(lh.b.KyberPolyBytes));
        n nVar15 = uk.c.id_hmacWithSHA512;
        map2.put(nVar15.getId(), org.spongycastle.util.f.valueOf(512));
        map.put("DESEDE", nVar9);
        map.put(BouncyCastleKeyManagementRepository.AES, nVar);
        n nVar16 = sk.a.id_camellia256_cbc;
        map.put("CAMELLIA", nVar16);
        n nVar17 = pk.a.id_seedCBC;
        map.put("SEED", nVar17);
        map.put("DES", nVar10);
        map3.put(qk.a.cast5CBC.getId(), "CAST5");
        map3.put(qk.a.as_sys_sec_alg_ideaCBC.getId(), "IDEA");
        map3.put(qk.a.cryptlib_algorithm_blowfish_ECB.getId(), "Blowfish");
        map3.put(qk.a.cryptlib_algorithm_blowfish_CBC.getId(), "Blowfish");
        map3.put(qk.a.cryptlib_algorithm_blowfish_CFB.getId(), "Blowfish");
        map3.put(qk.a.cryptlib_algorithm_blowfish_OFB.getId(), "Blowfish");
        map3.put(tk.b.desECB.getId(), "DES");
        map3.put(nVar10.getId(), "DES");
        map3.put(tk.b.desCFB.getId(), "DES");
        map3.put(tk.b.desOFB.getId(), "DES");
        map3.put(tk.b.desEDE.getId(), "DESede");
        map3.put(nVar9.getId(), "DESede");
        map3.put(nVar8.getId(), "DESede");
        map3.put(uk.c.id_alg_CMSRC2wrap.getId(), "RC2");
        map3.put(nVar12.getId(), "HmacSHA1");
        map3.put(uk.c.id_hmacWithSHA224.getId(), "HmacSHA224");
        map3.put(nVar13.getId(), "HmacSHA256");
        map3.put(nVar14.getId(), "HmacSHA384");
        map3.put(nVar15.getId(), "HmacSHA512");
        map3.put(sk.a.id_camellia128_cbc.getId(), "Camellia");
        map3.put(sk.a.id_camellia192_cbc.getId(), "Camellia");
        map3.put(nVar16.getId(), "Camellia");
        map3.put(nVar4.getId(), "Camellia");
        map3.put(nVar5.getId(), "Camellia");
        map3.put(nVar6.getId(), "Camellia");
        map3.put(nVar7.getId(), "SEED");
        map3.put(nVar17.getId(), "SEED");
        map3.put(pk.a.id_seedMAC.getId(), "SEED");
        map3.put(nVar11.getId(), "GOST28147");
        map3.put(nVar2.getId(), BouncyCastleKeyManagementRepository.AES);
        map3.put(nVar3.getId(), BouncyCastleKeyManagementRepository.AES);
        map3.put(nVar3.getId(), BouncyCastleKeyManagementRepository.AES);
        hashtable.put("DESEDE", nVar9);
        hashtable.put(BouncyCastleKeyManagementRepository.AES, nVar);
        hashtable.put("DES", nVar10);
        hashtable2.put("DES", "DES");
        hashtable2.put("DESEDE", "DES");
        hashtable2.put(nVar10.getId(), "DES");
        hashtable2.put(nVar9.getId(), "DES");
        hashtable2.put(nVar8.getId(), "DES");
    }

    public a(String str, j jVar) {
        this.f36870a = str;
        this.f36871b = jVar;
    }

    public static String getAlgorithm(String str) {
        if (str.indexOf(91) > 0) {
            return str.substring(0, str.indexOf(91));
        }
        if (str.startsWith(rk.b.aes.getId())) {
            return BouncyCastleKeyManagementRepository.AES;
        }
        if (str.startsWith(mk.a.Serpent.getId())) {
            return "Serpent";
        }
        String str2 = (String) f36867e.get(Strings.toUpperCase(str));
        return str2 != null ? str2 : str;
    }

    public static int getKeySize(String str) {
        if (str.indexOf(91) > 0) {
            return Integer.parseInt(str.substring(str.indexOf(91) + 1, str.indexOf(93)));
        }
        String upperCase = Strings.toUpperCase(str);
        Map map = f36866d;
        if (map.containsKey(upperCase)) {
            return ((Integer) map.get(upperCase)).intValue();
        }
        return -1;
    }

    public static byte[] trimZeroes(byte[] bArr) {
        if (bArr[0] != 0) {
            return bArr;
        }
        int i10 = 0;
        while (i10 < bArr.length && bArr[i10] == 0) {
            i10++;
        }
        int length = bArr.length - i10;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, i10, bArr2, 0, length);
        return bArr2;
    }

    public abstract byte[] calcSecret();

    @Override // javax.crypto.KeyAgreementSpi
    public byte[] engineGenerateSecret() throws IllegalStateException {
        if (this.f36871b == null) {
            return calcSecret();
        }
        throw new UnsupportedOperationException("KDF can only be used when algorithm is known");
    }

    @Override // javax.crypto.KeyAgreementSpi
    public int engineGenerateSecret(byte[] bArr, int i10) throws IllegalStateException, ShortBufferException {
        byte[] bArrEngineGenerateSecret = engineGenerateSecret();
        if (bArr.length - i10 >= bArrEngineGenerateSecret.length) {
            System.arraycopy(bArrEngineGenerateSecret, 0, bArr, i10, bArrEngineGenerateSecret.length);
            return bArrEngineGenerateSecret.length;
        }
        throw new ShortBufferException(this.f36870a + " key agreement: need " + bArrEngineGenerateSecret.length + " bytes");
    }

    @Override // javax.crypto.KeyAgreementSpi
    public SecretKey engineGenerateSecret(String str) throws NoSuchAlgorithmException {
        byte[] bArrCalcSecret = calcSecret();
        String upperCase = Strings.toUpperCase(str);
        Hashtable hashtable = f36868f;
        String id2 = hashtable.containsKey(upperCase) ? ((n) hashtable.get(upperCase)).getId() : str;
        int keySize = getKeySize(id2);
        j jVar = this.f36871b;
        if (jVar != null) {
            if (keySize >= 0) {
                int i10 = keySize / 8;
                byte[] bArr = new byte[i10];
                if (jVar instanceof dl.b) {
                    try {
                        this.f36871b.init(new dl.a(new n(id2), keySize, bArrCalcSecret, this.ukmParameters));
                    } catch (IllegalArgumentException unused) {
                        throw new NoSuchAlgorithmException("no OID for algorithm: " + id2);
                    }
                } else {
                    this.f36871b.init(new b0(bArrCalcSecret, this.ukmParameters));
                }
                this.f36871b.generateBytes(bArr, 0, i10);
                bArrCalcSecret = bArr;
            } else {
                throw new NoSuchAlgorithmException("unknown algorithm encountered: " + id2);
            }
        } else if (keySize > 0) {
            int i11 = keySize / 8;
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArrCalcSecret, 0, bArr2, 0, i11);
            bArrCalcSecret = bArr2;
        }
        String algorithm = getAlgorithm(str);
        if (f36869g.containsKey(algorithm)) {
            il.b.setOddParity(bArrCalcSecret);
        }
        return new SecretKeySpec(bArrCalcSecret, algorithm);
    }
}
