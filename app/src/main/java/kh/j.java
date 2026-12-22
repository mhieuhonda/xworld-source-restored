package kh;

/* JADX INFO: loaded from: classes7.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h[] f30162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f30163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f30166e;

    public j() throws Exception {
        throw new Exception("Requires Parameter");
    }

    public void addPolyVecL(j jVar) {
        for (int i10 = 0; i10 < this.f30165d; i10++) {
            getVectorIndex(i10).addPoly(jVar.getVectorIndex(i10));
        }
    }

    public boolean checkNorm(int i10) {
        for (int i11 = 0; i11 < this.f30165d; i11++) {
            if (getVectorIndex(i11).checkNorm(i10)) {
                return true;
            }
        }
        return false;
    }

    public void copyPolyVecL(j jVar) {
        for (int i10 = 0; i10 < this.f30165d; i10++) {
            for (int i11 = 0; i11 < 256; i11++) {
                jVar.getVectorIndex(i10).setCoeffIndex(i11, getVectorIndex(i10).getCoeffIndex(i11));
            }
        }
    }

    public void expandMatrix(byte[] bArr, int i10) {
        for (int i11 = 0; i11 < this.f30165d; i11++) {
            this.f30162a[i11].uniformBlocks(bArr, (short) ((i10 << 8) + i11));
        }
    }

    public h getVectorIndex(int i10) {
        return this.f30162a[i10];
    }

    public void invNttToMont() {
        for (int i10 = 0; i10 < this.f30165d; i10++) {
            getVectorIndex(i10).invNttToMont();
        }
    }

    public void pointwisePolyMontgomery(h hVar, j jVar) {
        for (int i10 = 0; i10 < this.f30165d; i10++) {
            getVectorIndex(i10).pointwiseMontgomery(hVar, jVar.getVectorIndex(i10));
        }
    }

    public void polyVecNtt() {
        for (int i10 = 0; i10 < this.f30165d; i10++) {
            this.f30162a[i10].polyNtt();
        }
    }

    public void reduce() {
        for (int i10 = 0; i10 < this.f30165d; i10++) {
            getVectorIndex(i10).reduce();
        }
    }

    public String toString() {
        String str = "\n[";
        for (int i10 = 0; i10 < this.f30165d; i10++) {
            str = str + "Inner Matrix " + i10 + " " + getVectorIndex(i10).toString();
            if (i10 != this.f30165d - 1) {
                str = str + ",\n";
            }
        }
        return str + "]";
    }

    public void uniformEta(byte[] bArr, short s10) {
        int i10 = 0;
        while (i10 < this.f30165d) {
            getVectorIndex(i10).uniformEta(bArr, s10);
            i10++;
            s10 = (short) (s10 + 1);
        }
    }

    public void uniformGamma1(byte[] bArr, short s10) {
        for (int i10 = 0; i10 < this.f30165d; i10++) {
            getVectorIndex(i10).uniformGamma1(bArr, (short) ((this.f30165d * s10) + i10));
        }
    }

    public j(a aVar) {
        this.f30163b = aVar;
        this.f30164c = aVar.j();
        this.f30165d = aVar.i();
        this.f30166e = aVar.h();
        this.f30162a = new h[this.f30165d];
        for (int i10 = 0; i10 < this.f30165d; i10++) {
            this.f30162a[i10] = new h(aVar);
        }
    }

    public String toString(String str) {
        return str + ": " + toString();
    }
}
