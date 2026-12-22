package mf;

import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.g;
import org.bouncycastle.asn1.j0;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.u;
import org.bouncycastle.asn1.w1;
import org.bouncycastle.asn1.y;

/* JADX INFO: loaded from: classes7.dex */
public class e extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u f33174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public u f33175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u f33176c;

    public e(u uVar, u uVar2) {
        this.f33174a = uVar;
        this.f33175b = uVar2;
        this.f33176c = null;
    }

    public static e getInstance(Object obj) {
        if (obj instanceof e) {
            return (e) obj;
        }
        if (obj != null) {
            return new e(b0.getInstance(obj));
        }
        return null;
    }

    public u getDigestParamSet() {
        return this.f33175b;
    }

    public u getEncryptionParamSet() {
        return this.f33176c;
    }

    public u getPublicKeyParamSet() {
        return this.f33174a;
    }

    @Override // org.bouncycastle.asn1.s, org.bouncycastle.asn1.f
    public y toASN1Primitive() {
        g gVar = new g(3);
        gVar.add(this.f33174a);
        u uVar = this.f33175b;
        if (uVar != null) {
            gVar.add(uVar);
        }
        u uVar2 = this.f33176c;
        if (uVar2 != null) {
            gVar.add(uVar2);
        }
        return new w1(gVar);
    }

    public e(u uVar, u uVar2, u uVar3) {
        this.f33174a = uVar;
        this.f33175b = uVar2;
        this.f33176c = uVar3;
    }

    public static e getInstance(j0 j0Var, boolean z10) {
        return getInstance(b0.getInstance(j0Var, z10));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public e(org.bouncycastle.asn1.b0 r4) {
        /*
            r3 = this;
            r3.<init>()
            r0 = 0
            org.bouncycastle.asn1.f r0 = r4.getObjectAt(r0)
            org.bouncycastle.asn1.u r0 = org.bouncycastle.asn1.u.getInstance(r0)
            r3.f33174a = r0
            org.bouncycastle.asn1.u r1 = ug.a.id_tc26_gost_3410_12_256_paramSetA
            boolean r0 = r0.equals(r1)
            r1 = 1
            if (r0 == 0) goto L28
            int r0 = r4.size()
            if (r0 <= r1) goto L54
        L1d:
            org.bouncycastle.asn1.f r0 = r4.getObjectAt(r1)
            org.bouncycastle.asn1.u r0 = org.bouncycastle.asn1.u.getInstance(r0)
            r3.f33175b = r0
            goto L54
        L28:
            org.bouncycastle.asn1.u r0 = r3.f33174a
            org.bouncycastle.asn1.u r2 = ug.a.id_tc26_gost_3410_12_256_paramSetB
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L4e
            org.bouncycastle.asn1.u r0 = r3.f33174a
            org.bouncycastle.asn1.u r2 = ug.a.id_tc26_gost_3410_12_256_paramSetC
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L4e
            org.bouncycastle.asn1.u r0 = r3.f33174a
            org.bouncycastle.asn1.u r2 = ug.a.id_tc26_gost_3410_12_256_paramSetD
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L47
            goto L4e
        L47:
            int r0 = r4.size()
            if (r0 <= r1) goto L54
            goto L1d
        L4e:
            int r0 = r4.size()
            if (r0 > r1) goto L64
        L54:
            int r0 = r4.size()
            r1 = 2
            if (r0 <= r1) goto L63
            org.bouncycastle.asn1.f r4 = r4.getObjectAt(r1)
            org.bouncycastle.asn1.u r4 = (org.bouncycastle.asn1.u) r4
            r3.f33176c = r4
        L63:
            return
        L64:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "digestParamSet expected to be absent"
            r4.<init>(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: mf.e.<init>(org.bouncycastle.asn1.b0):void");
    }
}
