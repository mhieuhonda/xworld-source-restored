package i1;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public volatile g f25583Suddo;
    public final e1.c Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final SparseArray f25584Sudif = new SparseArray();

    public a(e1.c cVar) {
        this.Sudfor = cVar;
    }

    public final g Suddo(k0.e eVar) {
        g gVar;
        int i10 = eVar.f29824Sudif;
        synchronized (this) {
            try {
                gVar = (this.f25583Suddo == null || ((b) this.f25583Suddo).f25585Suddo != i10) ? null : this.f25583Suddo;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return gVar == null ? (g) this.f25584Sudif.get(i10) : gVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final g Suddo(k0.e eVar, o0.g gVar) {
        e eVar2;
        int i10 = eVar.f29824Sudif;
        synchronized (this) {
            try {
                if (this.f25583Suddo != null && ((b) this.f25583Suddo).f25585Suddo == i10) {
                    g gVar2 = this.f25583Suddo;
                    this.f25583Suddo = null;
                    eVar2 = gVar2;
                } else {
                    g gVar3 = (g) this.f25584Sudif.get(i10);
                    this.f25584Sudif.remove(i10);
                    eVar2 = gVar3;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (eVar2 == 0) {
            this.Sudfor.getClass();
            eVar2 = new e(i10);
            if (gVar != null) {
                eVar2.Suddo(gVar);
            }
        }
        return eVar2;
    }
}
