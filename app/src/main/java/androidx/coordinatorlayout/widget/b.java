package androidx.coordinatorlayout.widget;

import androidx.annotation.NonNull;
import androidx.collection.l0;
import androidx.core.util.f;
import androidx.core.util.g;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f12191a = new g(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0 f12192b = new l0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f12193c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet f12194d = new HashSet();

    public final void a(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) this.f12192b.get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i10 = 0; i10 < size; i10++) {
                a(arrayList2.get(i10), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    public void addEdge(@NonNull Object obj, @NonNull Object obj2) {
        if (!this.f12192b.containsKey(obj) || !this.f12192b.containsKey(obj2)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList arrayListB = (ArrayList) this.f12192b.get(obj);
        if (arrayListB == null) {
            arrayListB = b();
            this.f12192b.put(obj, arrayListB);
        }
        arrayListB.add(obj2);
    }

    public void addNode(@NonNull Object obj) {
        if (this.f12192b.containsKey(obj)) {
            return;
        }
        this.f12192b.put(obj, null);
    }

    public final ArrayList b() {
        ArrayList arrayList = (ArrayList) this.f12191a.acquire();
        return arrayList == null ? new ArrayList() : arrayList;
    }

    public final void c(ArrayList arrayList) {
        arrayList.clear();
        this.f12191a.release(arrayList);
    }

    public void clear() {
        int size = this.f12192b.size();
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList arrayList = (ArrayList) this.f12192b.valueAt(i10);
            if (arrayList != null) {
                c(arrayList);
            }
        }
        this.f12192b.clear();
    }

    public boolean contains(@NonNull Object obj) {
        return this.f12192b.containsKey(obj);
    }

    public List getIncomingEdges(@NonNull Object obj) {
        return (List) this.f12192b.get(obj);
    }

    public List<Object> getOutgoingEdges(@NonNull Object obj) {
        int size = this.f12192b.size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList arrayList2 = (ArrayList) this.f12192b.valueAt(i10);
            if (arrayList2 != null && arrayList2.contains(obj)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f12192b.keyAt(i10));
            }
        }
        return arrayList;
    }

    @NonNull
    public ArrayList<Object> getSortedList() {
        this.f12193c.clear();
        this.f12194d.clear();
        int size = this.f12192b.size();
        for (int i10 = 0; i10 < size; i10++) {
            a(this.f12192b.keyAt(i10), this.f12193c, this.f12194d);
        }
        return this.f12193c;
    }

    public boolean hasOutgoingEdges(@NonNull Object obj) {
        int size = this.f12192b.size();
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList arrayList = (ArrayList) this.f12192b.valueAt(i10);
            if (arrayList != null && arrayList.contains(obj)) {
                return true;
            }
        }
        return false;
    }
}
