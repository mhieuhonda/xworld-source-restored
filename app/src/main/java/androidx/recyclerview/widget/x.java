package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.collection.l0;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l0 f14956a = new l0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.collection.r f14957b = new androidx.collection.r();

    public static class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static androidx.core.util.f f14958d = new androidx.core.util.g(20);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14959a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView.l.c f14960b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public RecyclerView.l.c f14961c;

        public static void a() {
            while (f14958d.acquire() != null) {
            }
        }

        public static a b() {
            a aVar = (a) f14958d.acquire();
            return aVar == null ? new a() : aVar;
        }

        public static void c(a aVar) {
            aVar.f14959a = 0;
            aVar.f14960b = null;
            aVar.f14961c = null;
            f14958d.release(aVar);
        }
    }

    public interface b {
        void processAppeared(RecyclerView.c0 c0Var, RecyclerView.l.c cVar, RecyclerView.l.c cVar2);

        void processDisappeared(RecyclerView.c0 c0Var, @NonNull RecyclerView.l.c cVar, RecyclerView.l.c cVar2);

        void processPersistent(RecyclerView.c0 c0Var, @NonNull RecyclerView.l.c cVar, @NonNull RecyclerView.l.c cVar2);

        void unused(RecyclerView.c0 c0Var);
    }

    public void a(RecyclerView.c0 c0Var, RecyclerView.l.c cVar) {
        a aVarB = (a) this.f14956a.get(c0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.f14956a.put(c0Var, aVarB);
        }
        aVarB.f14959a |= 2;
        aVarB.f14960b = cVar;
    }

    public void b(RecyclerView.c0 c0Var) {
        a aVarB = (a) this.f14956a.get(c0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.f14956a.put(c0Var, aVarB);
        }
        aVarB.f14959a |= 1;
    }

    public void c(long j10, RecyclerView.c0 c0Var) {
        this.f14957b.put(j10, c0Var);
    }

    public void d(RecyclerView.c0 c0Var, RecyclerView.l.c cVar) {
        a aVarB = (a) this.f14956a.get(c0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.f14956a.put(c0Var, aVarB);
        }
        aVarB.f14961c = cVar;
        aVarB.f14959a |= 8;
    }

    public void e(RecyclerView.c0 c0Var, RecyclerView.l.c cVar) {
        a aVarB = (a) this.f14956a.get(c0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.f14956a.put(c0Var, aVarB);
        }
        aVarB.f14960b = cVar;
        aVarB.f14959a |= 4;
    }

    public void f() {
        this.f14956a.clear();
        this.f14957b.clear();
    }

    public RecyclerView.c0 g(long j10) {
        return (RecyclerView.c0) this.f14957b.get(j10);
    }

    public boolean h(RecyclerView.c0 c0Var) {
        a aVar = (a) this.f14956a.get(c0Var);
        return (aVar == null || (aVar.f14959a & 1) == 0) ? false : true;
    }

    public boolean i(RecyclerView.c0 c0Var) {
        a aVar = (a) this.f14956a.get(c0Var);
        return (aVar == null || (aVar.f14959a & 4) == 0) ? false : true;
    }

    public void j() {
        a.a();
    }

    public final RecyclerView.l.c k(RecyclerView.c0 c0Var, int i10) {
        a aVar;
        RecyclerView.l.c cVar;
        int iIndexOfKey = this.f14956a.indexOfKey(c0Var);
        if (iIndexOfKey >= 0 && (aVar = (a) this.f14956a.valueAt(iIndexOfKey)) != null) {
            int i11 = aVar.f14959a;
            if ((i11 & i10) != 0) {
                int i12 = (~i10) & i11;
                aVar.f14959a = i12;
                if (i10 == 4) {
                    cVar = aVar.f14960b;
                } else {
                    if (i10 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    cVar = aVar.f14961c;
                }
                if ((i12 & 12) == 0) {
                    this.f14956a.removeAt(iIndexOfKey);
                    a.c(aVar);
                }
                return cVar;
            }
        }
        return null;
    }

    public RecyclerView.l.c l(RecyclerView.c0 c0Var) {
        return k(c0Var, 8);
    }

    public RecyclerView.l.c m(RecyclerView.c0 c0Var) {
        return k(c0Var, 4);
    }

    public void n(b bVar) {
        for (int size = this.f14956a.size() - 1; size >= 0; size--) {
            RecyclerView.c0 c0Var = (RecyclerView.c0) this.f14956a.keyAt(size);
            a aVar = (a) this.f14956a.removeAt(size);
            int i10 = aVar.f14959a;
            if ((i10 & 3) == 3) {
                bVar.unused(c0Var);
            } else if ((i10 & 1) != 0) {
                RecyclerView.l.c cVar = aVar.f14960b;
                if (cVar == null) {
                    bVar.unused(c0Var);
                } else {
                    bVar.processDisappeared(c0Var, cVar, aVar.f14961c);
                }
            } else if ((i10 & 14) == 14) {
                bVar.processAppeared(c0Var, aVar.f14960b, aVar.f14961c);
            } else if ((i10 & 12) == 12) {
                bVar.processPersistent(c0Var, aVar.f14960b, aVar.f14961c);
            } else if ((i10 & 4) != 0) {
                bVar.processDisappeared(c0Var, aVar.f14960b, null);
            } else if ((i10 & 8) != 0) {
                bVar.processAppeared(c0Var, aVar.f14960b, aVar.f14961c);
            }
            a.c(aVar);
        }
    }

    public void o(RecyclerView.c0 c0Var) {
        a aVar = (a) this.f14956a.get(c0Var);
        if (aVar == null) {
            return;
        }
        aVar.f14959a &= -2;
    }

    public void onViewDetached(RecyclerView.c0 c0Var) {
        o(c0Var);
    }

    public void p(RecyclerView.c0 c0Var) {
        int size = this.f14957b.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            if (c0Var == this.f14957b.valueAt(size)) {
                this.f14957b.removeAt(size);
                break;
            }
            size--;
        }
        a aVar = (a) this.f14956a.remove(c0Var);
        if (aVar != null) {
            a.c(aVar);
        }
    }
}
