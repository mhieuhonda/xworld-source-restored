package kh;

/* JADX INFO: loaded from: classes7.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j[] f30169c;

    public k(a aVar) {
        int iH = aVar.h();
        this.f30167a = iH;
        this.f30168b = aVar.i();
        this.f30169c = new j[iH];
        for (int i10 = 0; i10 < this.f30167a; i10++) {
            this.f30169c[i10] = new j(aVar);
        }
    }

    public final String a() {
        StringBuilder sb2;
        String string = "[";
        for (int i10 = 0; i10 < this.f30167a; i10++) {
            String str = (string + "Outer Matrix " + i10 + " [") + this.f30169c[i10].toString();
            if (i10 == this.f30167a - 1) {
                sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("]\n");
            } else {
                sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("],\n");
            }
            string = sb2.toString();
        }
        return string + "]\n";
    }

    public void expandMatrix(byte[] bArr) {
        for (int i10 = 0; i10 < this.f30167a; i10++) {
            for (int i11 = 0; i11 < this.f30168b; i11++) {
                this.f30169c[i10].getVectorIndex(i11).uniformBlocks(bArr, (short) ((i10 << 8) + i11));
            }
        }
    }

    public void pointwiseMontgomery(i iVar, j jVar) {
        for (int i10 = 0; i10 < this.f30167a; i10++) {
            iVar.getVectorIndex(i10).pointwiseAccountMontgomery(this.f30169c[i10], jVar);
        }
    }

    public String toString(String str) {
        return str.concat(": \n" + a());
    }
}
