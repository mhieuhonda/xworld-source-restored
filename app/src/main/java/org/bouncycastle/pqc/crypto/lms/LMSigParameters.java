package org.bouncycastle.pqc.crypto.lms;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class LMSigParameters {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Map f35919e;
    public static final LMSigParameters lms_sha256_n24_h10;
    public static final LMSigParameters lms_sha256_n24_h15;
    public static final LMSigParameters lms_sha256_n24_h20;
    public static final LMSigParameters lms_sha256_n24_h25;
    public static final LMSigParameters lms_sha256_n24_h5;
    public static final LMSigParameters lms_sha256_n32_h10;
    public static final LMSigParameters lms_sha256_n32_h15;
    public static final LMSigParameters lms_sha256_n32_h20;
    public static final LMSigParameters lms_sha256_n32_h25;
    public static final LMSigParameters lms_sha256_n32_h5;
    public static final LMSigParameters lms_shake256_n24_h10;
    public static final LMSigParameters lms_shake256_n24_h15;
    public static final LMSigParameters lms_shake256_n24_h20;
    public static final LMSigParameters lms_shake256_n24_h25;
    public static final LMSigParameters lms_shake256_n24_h5;
    public static final LMSigParameters lms_shake256_n32_h10;
    public static final LMSigParameters lms_shake256_n32_h15;
    public static final LMSigParameters lms_shake256_n32_h20;
    public static final LMSigParameters lms_shake256_n32_h25;
    public static final LMSigParameters lms_shake256_n32_h5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final org.bouncycastle.asn1.u f35923d;

    static {
        org.bouncycastle.asn1.u uVar = of.b.id_sha256;
        lms_sha256_n32_h5 = new LMSigParameters(5, 32, 5, uVar);
        lms_sha256_n32_h10 = new LMSigParameters(6, 32, 10, uVar);
        lms_sha256_n32_h15 = new LMSigParameters(7, 32, 15, uVar);
        lms_sha256_n32_h20 = new LMSigParameters(8, 32, 20, uVar);
        lms_sha256_n32_h25 = new LMSigParameters(9, 32, 25, uVar);
        lms_sha256_n24_h5 = new LMSigParameters(10, 24, 5, uVar);
        lms_sha256_n24_h10 = new LMSigParameters(11, 24, 10, uVar);
        lms_sha256_n24_h15 = new LMSigParameters(12, 24, 15, uVar);
        lms_sha256_n24_h20 = new LMSigParameters(13, 24, 20, uVar);
        lms_sha256_n24_h25 = new LMSigParameters(14, 24, 25, uVar);
        org.bouncycastle.asn1.u uVar2 = of.b.id_shake256_len;
        lms_shake256_n32_h5 = new LMSigParameters(15, 32, 5, uVar2);
        lms_shake256_n32_h10 = new LMSigParameters(16, 32, 10, uVar2);
        lms_shake256_n32_h15 = new LMSigParameters(17, 32, 15, uVar2);
        lms_shake256_n32_h20 = new LMSigParameters(18, 32, 20, uVar2);
        lms_shake256_n32_h25 = new LMSigParameters(19, 32, 25, uVar2);
        lms_shake256_n24_h5 = new LMSigParameters(20, 24, 5, uVar2);
        lms_shake256_n24_h10 = new LMSigParameters(21, 24, 10, uVar2);
        lms_shake256_n24_h15 = new LMSigParameters(22, 24, 15, uVar2);
        lms_shake256_n24_h20 = new LMSigParameters(23, 24, 20, uVar2);
        lms_shake256_n24_h25 = new LMSigParameters(24, 24, 25, uVar2);
        f35919e = new HashMap<Object, LMSigParameters>() { // from class: org.bouncycastle.pqc.crypto.lms.LMSigParameters.1
            {
                LMSigParameters lMSigParameters = LMSigParameters.lms_sha256_n32_h5;
                put(Integer.valueOf(lMSigParameters.f35920a), lMSigParameters);
                LMSigParameters lMSigParameters2 = LMSigParameters.lms_sha256_n32_h10;
                put(Integer.valueOf(lMSigParameters2.f35920a), lMSigParameters2);
                LMSigParameters lMSigParameters3 = LMSigParameters.lms_sha256_n32_h15;
                put(Integer.valueOf(lMSigParameters3.f35920a), lMSigParameters3);
                LMSigParameters lMSigParameters4 = LMSigParameters.lms_sha256_n32_h20;
                put(Integer.valueOf(lMSigParameters4.f35920a), lMSigParameters4);
                LMSigParameters lMSigParameters5 = LMSigParameters.lms_sha256_n32_h25;
                put(Integer.valueOf(lMSigParameters5.f35920a), lMSigParameters5);
                LMSigParameters lMSigParameters6 = LMSigParameters.lms_sha256_n24_h5;
                put(Integer.valueOf(lMSigParameters6.f35920a), lMSigParameters6);
                LMSigParameters lMSigParameters7 = LMSigParameters.lms_sha256_n24_h10;
                put(Integer.valueOf(lMSigParameters7.f35920a), lMSigParameters7);
                LMSigParameters lMSigParameters8 = LMSigParameters.lms_sha256_n24_h15;
                put(Integer.valueOf(lMSigParameters8.f35920a), lMSigParameters8);
                LMSigParameters lMSigParameters9 = LMSigParameters.lms_sha256_n24_h20;
                put(Integer.valueOf(lMSigParameters9.f35920a), lMSigParameters9);
                LMSigParameters lMSigParameters10 = LMSigParameters.lms_sha256_n24_h25;
                put(Integer.valueOf(lMSigParameters10.f35920a), lMSigParameters10);
                LMSigParameters lMSigParameters11 = LMSigParameters.lms_shake256_n32_h5;
                put(Integer.valueOf(lMSigParameters11.f35920a), lMSigParameters11);
                LMSigParameters lMSigParameters12 = LMSigParameters.lms_shake256_n32_h10;
                put(Integer.valueOf(lMSigParameters12.f35920a), lMSigParameters12);
                LMSigParameters lMSigParameters13 = LMSigParameters.lms_shake256_n32_h15;
                put(Integer.valueOf(lMSigParameters13.f35920a), lMSigParameters13);
                LMSigParameters lMSigParameters14 = LMSigParameters.lms_shake256_n32_h20;
                put(Integer.valueOf(lMSigParameters14.f35920a), lMSigParameters14);
                LMSigParameters lMSigParameters15 = LMSigParameters.lms_shake256_n32_h25;
                put(Integer.valueOf(lMSigParameters15.f35920a), lMSigParameters15);
                LMSigParameters lMSigParameters16 = LMSigParameters.lms_shake256_n24_h5;
                put(Integer.valueOf(lMSigParameters16.f35920a), lMSigParameters16);
                LMSigParameters lMSigParameters17 = LMSigParameters.lms_shake256_n24_h10;
                put(Integer.valueOf(lMSigParameters17.f35920a), lMSigParameters17);
                LMSigParameters lMSigParameters18 = LMSigParameters.lms_shake256_n24_h15;
                put(Integer.valueOf(lMSigParameters18.f35920a), lMSigParameters18);
                LMSigParameters lMSigParameters19 = LMSigParameters.lms_shake256_n24_h20;
                put(Integer.valueOf(lMSigParameters19.f35920a), lMSigParameters19);
                LMSigParameters lMSigParameters20 = LMSigParameters.lms_shake256_n24_h25;
                put(Integer.valueOf(lMSigParameters20.f35920a), lMSigParameters20);
            }
        };
    }

    public LMSigParameters(int i10, int i11, int i12, org.bouncycastle.asn1.u uVar) {
        this.f35920a = i10;
        this.f35921b = i11;
        this.f35922c = i12;
        this.f35923d = uVar;
    }

    public static LMSigParameters b(int i10) {
        return (LMSigParameters) f35919e.get(Integer.valueOf(i10));
    }

    public org.bouncycastle.asn1.u getDigestOID() {
        return this.f35923d;
    }

    public int getH() {
        return this.f35922c;
    }

    public int getM() {
        return this.f35921b;
    }

    public int getType() {
        return this.f35920a;
    }
}
