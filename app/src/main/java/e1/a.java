package e1;

import android.os.SystemClock;
import i1.d;
import i1.f;
import k0.e;
import o0.g;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements k0.b {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final d f24288Suddo;

    public a(d dVar) {
        this.f24288Suddo = dVar;
        dVar.f25587Suddo = this;
    }

    @Override // k0.b
    public abstract /* synthetic */ void Suddo(e eVar);

    public final void Suddo(e eVar, g gVar, int i10) {
        b bVar;
        d dVar = this.f24288Suddo;
        i1.a aVar = dVar.Sudfor;
        c cVar = aVar.Sudfor;
        int i11 = eVar.f29824Sudif;
        cVar.getClass();
        i1.e eVar2 = new i1.e(i11);
        synchronized (aVar) {
            try {
                if (aVar.f25583Suddo == null) {
                    aVar.f25583Suddo = eVar2;
                } else {
                    aVar.f25584Sudif.put(eVar.f29824Sudif, eVar2);
                }
                if (gVar != null) {
                    eVar2.Suddo(gVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        f fVar = dVar.f25588Sudif;
        if (fVar == null || (bVar = fVar.f25589Suddo) == null) {
            return;
        }
        bVar.Suddo(gVar);
    }

    public final void Sudif(e eVar, int i10, long j10) {
        d dVar = this.f24288Suddo;
        i1.a aVar = dVar.Sudfor;
        if (eVar.Sudtry == null) {
            eVar.Sudtry = (g) k0.f.Suddo().Sudfor.f33980Sudif.f33992Suddo.get(eVar.f29824Sudif);
        }
        i1.b bVar = (i1.b) aVar.Suddo(eVar);
        if (bVar == null) {
            return;
        }
        bVar.Sudint.put(i10, Long.valueOf(((Long) bVar.Sudint.get(i10)).longValue() + j10));
        bVar.Sudfor += j10;
        f fVar = dVar.f25588Sudif;
        if (fVar != null) {
            i1.e eVar2 = (i1.e) bVar;
            k0.a aVar2 = (k0.a) eVar2.Sudtry.get(i10);
            synchronized (aVar2) {
                if (aVar2.f29816Suddo == 0) {
                    aVar2.f29816Suddo = SystemClock.uptimeMillis();
                }
            }
            eVar2.Sudnew.Suddo(j10);
            if (fVar.f25589Suddo != null) {
                ((Long) bVar.Sudint.get(i10)).getClass();
                fVar.f25589Suddo.Suddo(bVar.Sudfor);
            }
        }
    }

    public final void Suddo(e eVar, g gVar) {
        b bVar;
        d dVar = this.f24288Suddo;
        i1.a aVar = dVar.Sudfor;
        c cVar = aVar.Sudfor;
        int i10 = eVar.f29824Sudif;
        cVar.getClass();
        i1.e eVar2 = new i1.e(i10);
        synchronized (aVar) {
            try {
                if (aVar.f25583Suddo == null) {
                    aVar.f25583Suddo = eVar2;
                } else {
                    aVar.f25584Sudif.put(eVar.f29824Sudif, eVar2);
                }
                if (gVar != null) {
                    eVar2.Suddo(gVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        f fVar = dVar.f25588Sudif;
        if (fVar == null || (bVar = fVar.f25589Suddo) == null) {
            return;
        }
        bVar.Suddo(gVar);
    }

    public final void Sudif(e eVar, int i10, Exception exc) {
        d dVar = this.f24288Suddo;
        synchronized (dVar) {
            try {
                i1.a aVar = dVar.Sudfor;
                if (eVar.Sudtry == null) {
                    o0.c cVar = k0.f.Suddo().Sudfor;
                    eVar.Sudtry = (g) cVar.f33980Sudif.f33992Suddo.get(eVar.f29824Sudif);
                }
                i1.b bVar = (i1.b) aVar.Suddo(eVar, eVar.Sudtry);
                f fVar = dVar.f25588Sudif;
                if (fVar != null) {
                    fVar.Suddo(eVar, i10, exc, bVar);
                } else if (dVar.f25587Suddo != null) {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void Suddo(e eVar, int i10, long j10) {
        d dVar = this.f24288Suddo;
        i1.a aVar = dVar.Sudfor;
        if (eVar.Sudtry == null) {
            o0.c cVar = k0.f.Suddo().Sudfor;
            eVar.Sudtry = (g) cVar.f33980Sudif.f33992Suddo.get(eVar.f29824Sudif);
        }
        i1.b bVar = (i1.b) aVar.Suddo(eVar);
        if (bVar == null) {
            return;
        }
        f fVar = dVar.f25588Sudif;
        if (fVar != null) {
            i1.e eVar2 = (i1.e) bVar;
            synchronized (((k0.a) eVar2.Sudtry.get(i10))) {
                SystemClock.uptimeMillis();
            }
            if (fVar.f25589Suddo != null) {
                return;
            }
            return;
        }
        if (dVar.f25587Suddo != null) {
        }
    }
}
