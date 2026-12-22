package org.bouncycastle.pqc.crypto.lms;

import androidx.core.view.a1;
import com.google.android.gms.common.ConnectionResult;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class LMOtsParameters {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Map f35911h;
    public static final int reserved = 0;
    public static final LMOtsParameters sha256_n24_w1;
    public static final LMOtsParameters sha256_n24_w2;
    public static final LMOtsParameters sha256_n24_w4;
    public static final LMOtsParameters sha256_n24_w8;
    public static final LMOtsParameters sha256_n32_w1;
    public static final LMOtsParameters sha256_n32_w2;
    public static final LMOtsParameters sha256_n32_w4;
    public static final LMOtsParameters sha256_n32_w8;
    public static final LMOtsParameters shake256_n24_w1;
    public static final LMOtsParameters shake256_n24_w2;
    public static final LMOtsParameters shake256_n24_w4;
    public static final LMOtsParameters shake256_n24_w8;
    public static final LMOtsParameters shake256_n32_w1;
    public static final LMOtsParameters shake256_n32_w2;
    public static final LMOtsParameters shake256_n32_w4;
    public static final LMOtsParameters shake256_n32_w8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f35915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f35916e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f35917f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final org.bouncycastle.asn1.u f35918g;

    static {
        org.bouncycastle.asn1.u uVar = of.b.id_sha256;
        sha256_n32_w1 = new LMOtsParameters(1, 32, 1, 265, 7, 8516, uVar);
        sha256_n32_w2 = new LMOtsParameters(2, 32, 2, 133, 6, 4292, uVar);
        sha256_n32_w4 = new LMOtsParameters(3, 32, 4, 67, 4, 2180, uVar);
        sha256_n32_w8 = new LMOtsParameters(4, 32, 8, 34, 0, 1124, uVar);
        sha256_n24_w1 = new LMOtsParameters(5, 24, 1, 200, 8, 5436, uVar);
        sha256_n24_w2 = new LMOtsParameters(6, 24, 2, 101, 6, 2940, uVar);
        sha256_n24_w4 = new LMOtsParameters(7, 24, 4, 51, 4, ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED, uVar);
        sha256_n24_w8 = new LMOtsParameters(8, 24, 8, 26, 0, a1.TYPE_GRAB, uVar);
        org.bouncycastle.asn1.u uVar2 = of.b.id_shake256_len;
        shake256_n32_w1 = new LMOtsParameters(9, 32, 1, 265, 7, 8516, uVar2);
        shake256_n32_w2 = new LMOtsParameters(10, 32, 2, 133, 6, 4292, uVar2);
        shake256_n32_w4 = new LMOtsParameters(11, 32, 4, 67, 4, 2180, uVar2);
        shake256_n32_w8 = new LMOtsParameters(12, 32, 8, 34, 0, 1124, uVar2);
        shake256_n24_w1 = new LMOtsParameters(13, 24, 1, 200, 8, 5436, uVar2);
        shake256_n24_w2 = new LMOtsParameters(14, 24, 2, 101, 6, 2940, uVar2);
        shake256_n24_w4 = new LMOtsParameters(15, 24, 4, 51, 4, ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED, uVar2);
        shake256_n24_w8 = new LMOtsParameters(16, 24, 8, 26, 0, a1.TYPE_GRAB, uVar2);
        f35911h = new HashMap<Object, LMOtsParameters>() { // from class: org.bouncycastle.pqc.crypto.lms.LMOtsParameters.1
            {
                LMOtsParameters lMOtsParameters = LMOtsParameters.sha256_n32_w1;
                put(Integer.valueOf(lMOtsParameters.f35912a), lMOtsParameters);
                LMOtsParameters lMOtsParameters2 = LMOtsParameters.sha256_n32_w2;
                put(Integer.valueOf(lMOtsParameters2.f35912a), lMOtsParameters2);
                LMOtsParameters lMOtsParameters3 = LMOtsParameters.sha256_n32_w4;
                put(Integer.valueOf(lMOtsParameters3.f35912a), lMOtsParameters3);
                LMOtsParameters lMOtsParameters4 = LMOtsParameters.sha256_n32_w8;
                put(Integer.valueOf(lMOtsParameters4.f35912a), lMOtsParameters4);
                LMOtsParameters lMOtsParameters5 = LMOtsParameters.sha256_n24_w1;
                put(Integer.valueOf(lMOtsParameters5.f35912a), lMOtsParameters5);
                LMOtsParameters lMOtsParameters6 = LMOtsParameters.sha256_n24_w2;
                put(Integer.valueOf(lMOtsParameters6.f35912a), lMOtsParameters6);
                LMOtsParameters lMOtsParameters7 = LMOtsParameters.sha256_n24_w4;
                put(Integer.valueOf(lMOtsParameters7.f35912a), lMOtsParameters7);
                LMOtsParameters lMOtsParameters8 = LMOtsParameters.sha256_n24_w8;
                put(Integer.valueOf(lMOtsParameters8.f35912a), lMOtsParameters8);
                LMOtsParameters lMOtsParameters9 = LMOtsParameters.shake256_n32_w1;
                put(Integer.valueOf(lMOtsParameters9.f35912a), lMOtsParameters9);
                LMOtsParameters lMOtsParameters10 = LMOtsParameters.shake256_n32_w2;
                put(Integer.valueOf(lMOtsParameters10.f35912a), lMOtsParameters10);
                LMOtsParameters lMOtsParameters11 = LMOtsParameters.shake256_n32_w4;
                put(Integer.valueOf(lMOtsParameters11.f35912a), lMOtsParameters11);
                LMOtsParameters lMOtsParameters12 = LMOtsParameters.shake256_n32_w8;
                put(Integer.valueOf(lMOtsParameters12.f35912a), lMOtsParameters12);
                LMOtsParameters lMOtsParameters13 = LMOtsParameters.shake256_n24_w1;
                put(Integer.valueOf(lMOtsParameters13.f35912a), lMOtsParameters13);
                LMOtsParameters lMOtsParameters14 = LMOtsParameters.shake256_n24_w2;
                put(Integer.valueOf(lMOtsParameters14.f35912a), lMOtsParameters14);
                LMOtsParameters lMOtsParameters15 = LMOtsParameters.shake256_n24_w4;
                put(Integer.valueOf(lMOtsParameters15.f35912a), lMOtsParameters15);
                LMOtsParameters lMOtsParameters16 = LMOtsParameters.shake256_n24_w8;
                put(Integer.valueOf(lMOtsParameters16.f35912a), lMOtsParameters16);
            }
        };
    }

    public LMOtsParameters(int i10, int i11, int i12, int i13, int i14, int i15, org.bouncycastle.asn1.u uVar) {
        this.f35912a = i10;
        this.f35913b = i11;
        this.f35914c = i12;
        this.f35915d = i13;
        this.f35916e = i14;
        this.f35917f = i15;
        this.f35918g = uVar;
    }

    public static LMOtsParameters getParametersForType(int i10) {
        return (LMOtsParameters) f35911h.get(Integer.valueOf(i10));
    }

    public org.bouncycastle.asn1.u getDigestOID() {
        return this.f35918g;
    }

    public int getLs() {
        return this.f35916e;
    }

    public int getN() {
        return this.f35913b;
    }

    public int getP() {
        return this.f35915d;
    }

    public int getSigLen() {
        return this.f35917f;
    }

    public int getType() {
        return this.f35912a;
    }

    public int getW() {
        return this.f35914c;
    }
}
