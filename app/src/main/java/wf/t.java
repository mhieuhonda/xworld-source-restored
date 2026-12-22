package wf;

import com.facebook.appevents.AppEventsConstants;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;

/* JADX INFO: loaded from: classes7.dex */
public class t extends org.bouncycastle.asn1.s {
    public static final t anyExtendedKeyUsage;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final org.bouncycastle.asn1.u f47497b;
    public static final t id_kp_OCSPSigning;
    public static final t id_kp_capwapAC;
    public static final t id_kp_capwapWTP;
    public static final t id_kp_clientAuth;
    public static final t id_kp_cmKGA;
    public static final t id_kp_cmcCA;
    public static final t id_kp_cmcRA;
    public static final t id_kp_codeSigning;
    public static final t id_kp_dvcs;
    public static final t id_kp_eapOverLAN;
    public static final t id_kp_eapOverPPP;
    public static final t id_kp_emailProtection;
    public static final t id_kp_ipsecEndSystem;
    public static final t id_kp_ipsecIKE;
    public static final t id_kp_ipsecTunnel;
    public static final t id_kp_ipsecUser;
    public static final t id_kp_macAddress;
    public static final t id_kp_msSGC;
    public static final t id_kp_nsSGC;
    public static final t id_kp_sbgpCertAAServerAuth;
    public static final t id_kp_scvpClient;
    public static final t id_kp_scvpServer;
    public static final t id_kp_scvp_responder;
    public static final t id_kp_serverAuth;
    public static final t id_kp_smartcardlogon;
    public static final t id_kp_timeStamping;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public org.bouncycastle.asn1.u f47498a;

    static {
        org.bouncycastle.asn1.u uVar = new org.bouncycastle.asn1.u("1.3.6.1.5.5.7.3");
        f47497b = uVar;
        anyExtendedKeyUsage = new t(n.extendedKeyUsage.branch(AppEventsConstants.EVENT_PARAM_VALUE_NO));
        id_kp_serverAuth = new t(uVar.branch("1"));
        id_kp_clientAuth = new t(uVar.branch("2"));
        id_kp_codeSigning = new t(uVar.branch(o5.a.GPS_MEASUREMENT_3D));
        id_kp_emailProtection = new t(uVar.branch("4"));
        id_kp_ipsecEndSystem = new t(uVar.branch("5"));
        id_kp_ipsecTunnel = new t(uVar.branch("6"));
        id_kp_ipsecUser = new t(uVar.branch("7"));
        id_kp_timeStamping = new t(uVar.branch("8"));
        id_kp_OCSPSigning = new t(uVar.branch(DbParams.GZIP_DATA_ENCRYPT));
        id_kp_dvcs = new t(uVar.branch("10"));
        id_kp_sbgpCertAAServerAuth = new t(uVar.branch("11"));
        id_kp_scvp_responder = new t(uVar.branch("12"));
        id_kp_eapOverPPP = new t(uVar.branch(DbParams.GZIP_TRANSPORT_ENCRYPT));
        id_kp_eapOverLAN = new t(uVar.branch("14"));
        id_kp_scvpServer = new t(uVar.branch("15"));
        id_kp_scvpClient = new t(uVar.branch("16"));
        id_kp_ipsecIKE = new t(uVar.branch("17"));
        id_kp_capwapAC = new t(uVar.branch("18"));
        id_kp_capwapWTP = new t(uVar.branch("19"));
        id_kp_cmcCA = new t(uVar.branch("27"));
        id_kp_cmcRA = new t(uVar.branch("28"));
        id_kp_cmKGA = new t(uVar.branch("32"));
        id_kp_smartcardlogon = new t(new org.bouncycastle.asn1.u("1.3.6.1.4.1.311.20.2.2"));
        id_kp_macAddress = new t(new org.bouncycastle.asn1.u("1.3.6.1.1.1.1.22"));
        id_kp_msSGC = new t(new org.bouncycastle.asn1.u("1.3.6.1.4.1.311.10.3.3"));
        id_kp_nsSGC = new t(new org.bouncycastle.asn1.u("2.16.840.1.113730.4.1"));
    }

    public t(org.bouncycastle.asn1.u uVar) {
        this.f47498a = uVar;
    }

    public static t getInstance(Object obj) {
        if (obj instanceof t) {
            return (t) obj;
        }
        if (obj != null) {
            return new t(org.bouncycastle.asn1.u.getInstance(obj));
        }
        return null;
    }

    public String getId() {
        return this.f47498a.getId();
    }

    @Override // org.bouncycastle.asn1.s, org.bouncycastle.asn1.f
    public org.bouncycastle.asn1.y toASN1Primitive() {
        return this.f47498a;
    }

    public org.bouncycastle.asn1.u toOID() {
        return this.f47498a;
    }

    public String toString() {
        return this.f47498a.toString();
    }
}
