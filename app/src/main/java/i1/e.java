package i1;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class e extends b {
    public k0.a Sudnew;
    public SparseArray Sudtry;

    public e(int i10) {
        super(i10);
    }

    public final void Suddo(o0.g gVar) {
        this.f25586Sudif = gVar;
        this.Sudfor = gVar.Sudint();
        SparseArray sparseArray = new SparseArray();
        int size = gVar.Sudbyte.size();
        for (int i10 = 0; i10 < size; i10++) {
            sparseArray.put(i10, Long.valueOf(((o0.e) gVar.Sudbyte.get(i10)).Sudfor.get()));
        }
        this.Sudint = sparseArray;
        this.Sudnew = new k0.a();
        this.Sudtry = new SparseArray();
        int size2 = gVar.Sudbyte.size();
        for (int i11 = 0; i11 < size2; i11++) {
            this.Sudtry.put(i11, new k0.a());
        }
    }
}
