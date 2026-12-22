package pf;

import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import org.bouncycastle.asn1.u;

/* JADX INFO: loaded from: classes7.dex */
public interface d {
    public static final u id_pkix_ocsp;
    public static final u id_pkix_ocsp_archive_cutoff;
    public static final u id_pkix_ocsp_basic;
    public static final u id_pkix_ocsp_crl;
    public static final u id_pkix_ocsp_extended_revoke;
    public static final u id_pkix_ocsp_nocheck;
    public static final u id_pkix_ocsp_nonce;
    public static final u id_pkix_ocsp_pref_sig_algs;
    public static final u id_pkix_ocsp_response;
    public static final u id_pkix_ocsp_service_locator;

    static {
        u uVar = new u("1.3.6.1.5.5.7.48.1");
        id_pkix_ocsp = uVar;
        id_pkix_ocsp_basic = new u("1.3.6.1.5.5.7.48.1.1");
        id_pkix_ocsp_nonce = new u("1.3.6.1.5.5.7.48.1.2");
        id_pkix_ocsp_crl = new u("1.3.6.1.5.5.7.48.1.3");
        id_pkix_ocsp_response = new u("1.3.6.1.5.5.7.48.1.4");
        id_pkix_ocsp_nocheck = new u("1.3.6.1.5.5.7.48.1.5");
        id_pkix_ocsp_archive_cutoff = new u("1.3.6.1.5.5.7.48.1.6");
        id_pkix_ocsp_service_locator = new u("1.3.6.1.5.5.7.48.1.7");
        id_pkix_ocsp_pref_sig_algs = uVar.branch("8");
        id_pkix_ocsp_extended_revoke = uVar.branch(DbParams.GZIP_DATA_ENCRYPT);
    }
}
