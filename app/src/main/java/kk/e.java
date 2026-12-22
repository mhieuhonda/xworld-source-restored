package kk;

import org.spongycastle.asn1.d1;
import org.spongycastle.asn1.g;
import org.spongycastle.asn1.m;
import org.spongycastle.asn1.n;
import org.spongycastle.asn1.r;
import org.spongycastle.asn1.s;
import org.spongycastle.asn1.y;

/* JADX INFO: loaded from: classes7.dex */
public class e extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f30194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n f30195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public n f30196c;

    public e(n nVar, n nVar2) {
        this.f30194a = nVar;
        this.f30195b = nVar2;
        this.f30196c = null;
    }

    public static e getInstance(y yVar, boolean z10) {
        return getInstance(s.getInstance(yVar, z10));
    }

    public n getDigestParamSet() {
        return this.f30195b;
    }

    public n getEncryptionParamSet() {
        return this.f30196c;
    }

    public n getPublicKeyParamSet() {
        return this.f30194a;
    }

    @Override // org.spongycastle.asn1.m, org.spongycastle.asn1.f
    public r toASN1Primitive() {
        g gVar = new g();
        gVar.add(this.f30194a);
        gVar.add(this.f30195b);
        n nVar = this.f30196c;
        if (nVar != null) {
            gVar.add(nVar);
        }
        return new d1(gVar);
    }

    public static e getInstance(Object obj) {
        if (obj instanceof e) {
            return (e) obj;
        }
        if (obj != null) {
            return new e(s.getInstance(obj));
        }
        return null;
    }

    public e(n nVar, n nVar2, n nVar3) {
        this.f30194a = nVar;
        this.f30195b = nVar2;
        this.f30196c = nVar3;
    }

    public e(s sVar) {
        this.f30194a = (n) sVar.getObjectAt(0);
        this.f30195b = (n) sVar.getObjectAt(1);
        if (sVar.size() > 2) {
            this.f30196c = (n) sVar.getObjectAt(2);
        }
    }
}
