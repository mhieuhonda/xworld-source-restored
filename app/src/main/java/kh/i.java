package kh;

/* JADX INFO: loaded from: classes7.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h[] f30157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f30158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f30161e;

    public i() throws Exception {
        throw new Exception("Requires Parameter");
    }

    public void addPolyVecK(i iVar) {
        for (int i10 = 0; i10 < this.f30160d; i10++) {
            getVectorIndex(i10).addPoly(iVar.getVectorIndex(i10));
        }
    }

    public boolean checkNorm(int i10) {
        for (int i11 = 0; i11 < this.f30160d; i11++) {
            if (getVectorIndex(i11).checkNorm(i10)) {
                return true;
            }
        }
        return false;
    }

    public void conditionalAddQ() {
        for (int i10 = 0; i10 < this.f30160d; i10++) {
            getVectorIndex(i10).conditionalAddQ();
        }
    }

    public void decompose(i iVar) {
        for (int i10 = 0; i10 < this.f30160d; i10++) {
            getVectorIndex(i10).decompose(iVar.getVectorIndex(i10));
        }
    }

    public h getVectorIndex(int i10) {
        return this.f30157a[i10];
    }

    public void invNttToMont() {
        for (int i10 = 0; i10 < this.f30160d; i10++) {
            getVectorIndex(i10).invNttToMont();
        }
    }

    public int makeHint(i iVar, i iVar2) {
        int iPolyMakeHint = 0;
        for (int i10 = 0; i10 < this.f30160d; i10++) {
            iPolyMakeHint += getVectorIndex(i10).polyMakeHint(iVar.getVectorIndex(i10), iVar2.getVectorIndex(i10));
        }
        return iPolyMakeHint;
    }

    public byte[] packW1() {
        byte[] bArr = new byte[this.f30160d * this.f30158b.m()];
        for (int i10 = 0; i10 < this.f30160d; i10++) {
            System.arraycopy(getVectorIndex(i10).w1Pack(), 0, bArr, this.f30158b.m() * i10, this.f30158b.m());
        }
        return bArr;
    }

    public void pointwisePolyMontgomery(h hVar, i iVar) {
        for (int i10 = 0; i10 < this.f30160d; i10++) {
            getVectorIndex(i10).pointwiseMontgomery(hVar, iVar.getVectorIndex(i10));
        }
    }

    public void polyVecNtt() {
        for (int i10 = 0; i10 < this.f30160d; i10++) {
            this.f30157a[i10].polyNtt();
        }
    }

    public void power2Round(i iVar) {
        for (int i10 = 0; i10 < this.f30160d; i10++) {
            getVectorIndex(i10).power2Round(iVar.getVectorIndex(i10));
        }
    }

    public void reduce() {
        for (int i10 = 0; i10 < this.f30160d; i10++) {
            getVectorIndex(i10).reduce();
        }
    }

    public void setVectorIndex(int i10, h hVar) {
        this.f30157a[i10] = hVar;
    }

    public void shiftLeft() {
        for (int i10 = 0; i10 < this.f30160d; i10++) {
            getVectorIndex(i10).shiftLeft();
        }
    }

    public void subtract(i iVar) {
        for (int i10 = 0; i10 < this.f30160d; i10++) {
            getVectorIndex(i10).subtract(iVar.getVectorIndex(i10));
        }
    }

    public String toString() {
        String str = "[";
        for (int i10 = 0; i10 < this.f30160d; i10++) {
            str = str + i10 + " " + getVectorIndex(i10).toString();
            if (i10 != this.f30160d - 1) {
                str = str + ",\n";
            }
        }
        return str + "]";
    }

    public void uniformEta(byte[] bArr, short s10) {
        int i10 = 0;
        while (i10 < this.f30160d) {
            getVectorIndex(i10).uniformEta(bArr, s10);
            i10++;
            s10 = (short) (s10 + 1);
        }
    }

    public void useHint(i iVar, i iVar2) {
        for (int i10 = 0; i10 < this.f30160d; i10++) {
            getVectorIndex(i10).polyUseHint(iVar.getVectorIndex(i10), iVar2.getVectorIndex(i10));
        }
    }

    public i(a aVar) {
        this.f30158b = aVar;
        this.f30159c = aVar.j();
        this.f30160d = aVar.h();
        this.f30161e = aVar.i();
        this.f30157a = new h[this.f30160d];
        for (int i10 = 0; i10 < this.f30160d; i10++) {
            this.f30157a[i10] = new h(aVar);
        }
    }

    public String toString(String str) {
        return str + ": " + toString();
    }
}
