package gf;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes7.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f25249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f25250b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedList f25251c = new LinkedList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedList f25252d = new LinkedList();

    public g(Object obj) {
        this.f25249a = obj;
    }

    public e add(Object obj) {
        e eVarCreateEntry = createEntry(obj);
        this.f25250b.add(eVarCreateEntry);
        return eVarCreateEntry;
    }

    public abstract e createEntry(Object obj);

    public void free(e eVar, boolean z10) {
        jf.a.notNull(eVar, "Pool entry");
        jf.b.check(this.f25250b.remove(eVar), "Entry %s has not been leased from this pool", eVar);
        if (z10) {
            this.f25251c.addFirst(eVar);
        }
    }

    public int getAllocatedCount() {
        return this.f25251c.size() + this.f25250b.size();
    }

    public int getAvailableCount() {
        return this.f25251c.size();
    }

    public e getFree(Object obj) {
        if (this.f25251c.isEmpty()) {
            return null;
        }
        if (obj != null) {
            Iterator it = this.f25251c.iterator();
            while (it.hasNext()) {
                e eVar = (e) it.next();
                if (obj.equals(eVar.getState())) {
                    it.remove();
                    this.f25250b.add(eVar);
                    return eVar;
                }
            }
        }
        Iterator it2 = this.f25251c.iterator();
        while (it2.hasNext()) {
            e eVar2 = (e) it2.next();
            if (eVar2.getState() == null) {
                it2.remove();
                this.f25250b.add(eVar2);
                return eVar2;
            }
        }
        return null;
    }

    public e getLastUsed() {
        if (this.f25251c.isEmpty()) {
            return null;
        }
        return (e) this.f25251c.getLast();
    }

    public int getLeasedCount() {
        return this.f25250b.size();
    }

    public int getPendingCount() {
        return this.f25252d.size();
    }

    public final Object getRoute() {
        return this.f25249a;
    }

    public Future<e> nextPending() {
        return (Future) this.f25252d.poll();
    }

    public void queue(Future<e> future) {
        if (future == null) {
            return;
        }
        this.f25252d.add(future);
    }

    public boolean remove(e eVar) {
        jf.a.notNull(eVar, "Pool entry");
        return this.f25251c.remove(eVar) || this.f25250b.remove(eVar);
    }

    public void shutdown() {
        Iterator it = this.f25252d.iterator();
        while (it.hasNext()) {
            ((Future) it.next()).cancel(true);
        }
        this.f25252d.clear();
        Iterator it2 = this.f25251c.iterator();
        while (it2.hasNext()) {
            ((e) it2.next()).close();
        }
        this.f25251c.clear();
        Iterator it3 = this.f25250b.iterator();
        while (it3.hasNext()) {
            ((e) it3.next()).close();
        }
        this.f25250b.clear();
    }

    public String toString() {
        return "[route: " + this.f25249a + "][leased: " + this.f25250b.size() + "][available: " + this.f25251c.size() + "][pending: " + this.f25252d.size() + "]";
    }

    public void unqueue(Future<e> future) {
        if (future == null) {
            return;
        }
        this.f25252d.remove(future);
    }
}
