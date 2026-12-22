package o0;

import android.util.SparseArray;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public final class k implements d {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final SparseArray f33992Suddo;
    public final f Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final HashMap f33993Sudif;
    public final SparseArray Sudint;
    public final ArrayList Sudnew;
    public final ArrayList Sudtry;

    public k() {
        SparseArray sparseArray = new SparseArray();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        this.Sudint = new SparseArray();
        this.f33992Suddo = sparseArray;
        this.Sudtry = arrayList;
        this.f33993Sudif = map;
        this.Sudfor = new f();
        int size = sparseArray.size();
        this.Sudnew = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            this.Sudnew.add(Integer.valueOf(((g) sparseArray.valueAt(i10)).f33986Suddo));
        }
        Collections.sort(this.Sudnew);
    }

    @Override // o0.d
    public final void Suddo() {
    }

    @Override // o0.d
    public final boolean Sudif(int i10) {
        boolean zRemove;
        synchronized (this.Sudtry) {
            zRemove = this.Sudtry.remove(Integer.valueOf(i10));
        }
        return zRemove;
    }

    @Override // o0.d
    public final g get(int i10) {
        return (g) this.f33992Suddo.get(i10);
    }

    @Override // o0.d
    public final synchronized void remove(int i10) {
        try {
            this.f33992Suddo.remove(i10);
            if (this.Sudint.get(i10) == null) {
                this.Sudnew.remove(Integer.valueOf(i10));
            }
            f fVar = this.Sudfor;
            String str = (String) fVar.f33984Sudif.get(i10);
            if (str != null) {
                fVar.f33983Suddo.remove(str);
                fVar.f33984Sudif.remove(i10);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // o0.d
    public final void Suddo(g gVar, int i10, long j10) {
        g gVar2 = (g) this.f33992Suddo.get(gVar.f33986Suddo);
        if (gVar != gVar2) {
            throw new IOException("Info not on store!");
        }
        ((e) gVar2.Sudbyte.get(i10)).Sudfor.addAndGet(j10);
    }

    public final synchronized int Sudif() {
        int iNextInt;
        Random random = new Random();
        while (true) {
            iNextInt = random.nextInt(Integer.MAX_VALUE) + 1;
            if (!this.Sudnew.contains(Integer.valueOf(iNextInt)) && !k0.f.Suddo().f29827Suddo.Suddo(iNextInt)) {
                this.Sudnew.add(Integer.valueOf(iNextInt));
            }
        }
        return iNextInt;
    }

    @Override // o0.d
    public final void Suddo(int i10, int i11) {
        if (i11 == 1) {
            remove(i10);
        }
    }

    @Override // o0.d
    public final boolean Suddo(int i10) {
        if (this.Sudtry.contains(Integer.valueOf(i10))) {
            return false;
        }
        synchronized (this.Sudtry) {
            try {
                if (this.Sudtry.contains(Integer.valueOf(i10))) {
                    return false;
                }
                this.Sudtry.add(Integer.valueOf(i10));
                return true;
            } finally {
            }
        }
    }

    @Override // o0.d
    public final boolean Suddo(g gVar) {
        String str = gVar.Sudtry.f46915Suddo;
        if (gVar.Sudcase && str != null) {
            this.f33993Sudif.put(gVar.f33987Sudif, str);
        }
        g gVar2 = (g) this.f33992Suddo.get(gVar.f33986Suddo);
        if (gVar2 == null) {
            return false;
        }
        if (gVar2 == gVar) {
            return true;
        }
        synchronized (this) {
            this.f33992Suddo.put(gVar.f33986Suddo, gVar.Suddo());
        }
        return true;
    }

    public final g Suddo(k0.e eVar, g gVar) {
        SparseArray sparseArrayClone;
        synchronized (this) {
            sparseArrayClone = this.f33992Suddo.clone();
        }
        int size = sparseArrayClone.size();
        for (int i10 = 0; i10 < size; i10++) {
            g gVar2 = (g) sparseArrayClone.valueAt(i10);
            if (gVar2 != gVar && gVar2.Suddo(eVar)) {
                return gVar2;
            }
        }
        return null;
    }

    @Override // o0.d
    public final g Suddo(k0.e eVar) {
        int i10 = eVar.f29824Sudif;
        g gVar = new g(i10, eVar.Sudfor, eVar.Sudshort, eVar.Sudfinal.f46915Suddo);
        synchronized (this) {
            this.f33992Suddo.put(i10, gVar);
            this.Sudint.remove(i10);
        }
        return gVar;
    }
}
