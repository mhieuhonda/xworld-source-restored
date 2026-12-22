package yk;

import org.spongycastle.asn1.n;

/* JADX INFO: loaded from: classes7.dex */
public interface f {
    public static final n UaOid;
    public static final n dstu4145be;
    public static final n dstu4145le;
    public static final n dstu7564digest_256;
    public static final n dstu7564digest_384;
    public static final n dstu7564digest_512;
    public static final n dstu7564mac_256;
    public static final n dstu7564mac_384;
    public static final n dstu7564mac_512;
    public static final n dstu7624cbc_128;
    public static final n dstu7624cbc_256;
    public static final n dstu7624cbc_512;
    public static final n dstu7624ccm_128;
    public static final n dstu7624ccm_256;
    public static final n dstu7624ccm_512;
    public static final n dstu7624cfb_128;
    public static final n dstu7624cfb_256;
    public static final n dstu7624cfb_512;
    public static final n dstu7624cmac_128;
    public static final n dstu7624cmac_256;
    public static final n dstu7624cmac_512;
    public static final n dstu7624ctr_128;
    public static final n dstu7624ctr_256;
    public static final n dstu7624ctr_512;
    public static final n dstu7624ecb_128;
    public static final n dstu7624ecb_256;
    public static final n dstu7624ecb_512;
    public static final n dstu7624gmac_128;
    public static final n dstu7624gmac_256;
    public static final n dstu7624gmac_512;
    public static final n dstu7624kw_128;
    public static final n dstu7624kw_256;
    public static final n dstu7624kw_512;
    public static final n dstu7624ofb_128;
    public static final n dstu7624ofb_256;
    public static final n dstu7624ofb_512;
    public static final n dstu7624xts_128;
    public static final n dstu7624xts_256;
    public static final n dstu7624xts_512;

    static {
        n nVar = new n("1.2.804.2.1.1.1");
        UaOid = nVar;
        dstu4145le = nVar.branch("1.3.1.1");
        dstu4145be = nVar.branch("1.3.1.1.1.1");
        dstu7564digest_256 = nVar.branch("1.2.2.1");
        dstu7564digest_384 = nVar.branch("1.2.2.2");
        dstu7564digest_512 = nVar.branch("1.2.2.3");
        dstu7564mac_256 = nVar.branch("1.2.2.4");
        dstu7564mac_384 = nVar.branch("1.2.2.5");
        dstu7564mac_512 = nVar.branch("1.2.2.6");
        dstu7624ecb_128 = nVar.branch("1.1.3.1.1");
        dstu7624ecb_256 = nVar.branch("1.1.3.1.2");
        dstu7624ecb_512 = nVar.branch("1.1.3.1.3");
        dstu7624ctr_128 = nVar.branch("1.1.3.2.1");
        dstu7624ctr_256 = nVar.branch("1.1.3.2.2");
        dstu7624ctr_512 = nVar.branch("1.1.3.2.3");
        dstu7624cfb_128 = nVar.branch("1.1.3.3.1");
        dstu7624cfb_256 = nVar.branch("1.1.3.3.2");
        dstu7624cfb_512 = nVar.branch("1.1.3.3.3");
        dstu7624cmac_128 = nVar.branch("1.1.3.4.1");
        dstu7624cmac_256 = nVar.branch("1.1.3.4.2");
        dstu7624cmac_512 = nVar.branch("1.1.3.4.3");
        dstu7624cbc_128 = nVar.branch("1.1.3.5.1");
        dstu7624cbc_256 = nVar.branch("1.1.3.5.2");
        dstu7624cbc_512 = nVar.branch("1.1.3.5.3");
        dstu7624ofb_128 = nVar.branch("1.1.3.6.1");
        dstu7624ofb_256 = nVar.branch("1.1.3.6.2");
        dstu7624ofb_512 = nVar.branch("1.1.3.6.3");
        dstu7624gmac_128 = nVar.branch("1.1.3.7.1");
        dstu7624gmac_256 = nVar.branch("1.1.3.7.2");
        dstu7624gmac_512 = nVar.branch("1.1.3.7.3");
        dstu7624ccm_128 = nVar.branch("1.1.3.8.1");
        dstu7624ccm_256 = nVar.branch("1.1.3.8.2");
        dstu7624ccm_512 = nVar.branch("1.1.3.8.3");
        dstu7624xts_128 = nVar.branch("1.1.3.9.1");
        dstu7624xts_256 = nVar.branch("1.1.3.9.2");
        dstu7624xts_512 = nVar.branch("1.1.3.9.3");
        dstu7624kw_128 = nVar.branch("1.1.3.10.1");
        dstu7624kw_256 = nVar.branch("1.1.3.10.2");
        dstu7624kw_512 = nVar.branch("1.1.3.10.3");
    }
}
