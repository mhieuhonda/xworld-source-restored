package ul;

import org.spongycastle.asn1.d1;
import org.spongycastle.asn1.r;
import org.spongycastle.asn1.s;
import org.spongycastle.asn1.z0;

/* JADX INFO: loaded from: classes7.dex */
public class i extends org.spongycastle.asn1.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public org.spongycastle.asn1.k f46783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public org.spongycastle.asn1.n f46784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public org.spongycastle.asn1.k f46785c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[][] f46786d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[][] f46787e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f46788g;

    public i(s sVar) {
        if (sVar.getObjectAt(0) instanceof org.spongycastle.asn1.k) {
            this.f46783a = org.spongycastle.asn1.k.getInstance(sVar.getObjectAt(0));
        } else {
            this.f46784b = org.spongycastle.asn1.n.getInstance(sVar.getObjectAt(0));
        }
        this.f46785c = org.spongycastle.asn1.k.getInstance(sVar.getObjectAt(1));
        s sVar2 = s.getInstance(sVar.getObjectAt(2));
        this.f46786d = new byte[sVar2.size()][];
        for (int i10 = 0; i10 < sVar2.size(); i10++) {
            this.f46786d[i10] = org.spongycastle.asn1.o.getInstance(sVar2.getObjectAt(i10)).getOctets();
        }
        s sVar3 = (s) sVar.getObjectAt(3);
        this.f46787e = new byte[sVar3.size()][];
        for (int i11 = 0; i11 < sVar3.size(); i11++) {
            this.f46787e[i11] = org.spongycastle.asn1.o.getInstance(sVar3.getObjectAt(i11)).getOctets();
        }
        this.f46788g = org.spongycastle.asn1.o.getInstance(((s) sVar.getObjectAt(4)).getObjectAt(0)).getOctets();
    }

    public static i getInstance(Object obj) {
        if (obj instanceof i) {
            return (i) obj;
        }
        if (obj != null) {
            return new i(s.getInstance(obj));
        }
        return null;
    }

    public short[][] getCoeffQuadratic() {
        return zl.b.convertArray(this.f46786d);
    }

    public short[] getCoeffScalar() {
        return zl.b.convertArray(this.f46788g);
    }

    public short[][] getCoeffSingular() {
        return zl.b.convertArray(this.f46787e);
    }

    public int getDocLength() {
        return this.f46785c.getValue().intValue();
    }

    public org.spongycastle.asn1.k getVersion() {
        return this.f46783a;
    }

    @Override // org.spongycastle.asn1.m, org.spongycastle.asn1.f
    public r toASN1Primitive() {
        org.spongycastle.asn1.g gVar = new org.spongycastle.asn1.g();
        org.spongycastle.asn1.k kVar = this.f46783a;
        if (kVar != null) {
            gVar.add(kVar);
        } else {
            gVar.add(this.f46784b);
        }
        gVar.add(this.f46785c);
        org.spongycastle.asn1.g gVar2 = new org.spongycastle.asn1.g();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            byte[][] bArr = this.f46786d;
            if (i11 >= bArr.length) {
                break;
            }
            gVar2.add(new z0(bArr[i11]));
            i11++;
        }
        gVar.add(new d1(gVar2));
        org.spongycastle.asn1.g gVar3 = new org.spongycastle.asn1.g();
        while (true) {
            byte[][] bArr2 = this.f46787e;
            if (i10 >= bArr2.length) {
                gVar.add(new d1(gVar3));
                org.spongycastle.asn1.g gVar4 = new org.spongycastle.asn1.g();
                gVar4.add(new z0(this.f46788g));
                gVar.add(new d1(gVar4));
                return new d1(gVar);
            }
            gVar3.add(new z0(bArr2[i10]));
            i10++;
        }
    }

    public i(int i10, short[][] sArr, short[][] sArr2, short[] sArr3) {
        this.f46783a = new org.spongycastle.asn1.k(0L);
        this.f46785c = new org.spongycastle.asn1.k(i10);
        this.f46786d = zl.b.convertArray(sArr);
        this.f46787e = zl.b.convertArray(sArr2);
        this.f46788g = zl.b.convertArray(sArr3);
    }
}
