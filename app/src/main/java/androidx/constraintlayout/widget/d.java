package androidx.constraintlayout.widget;

import android.util.SparseIntArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class d {
    public static final int UNSET = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SparseIntArray f12157a = new SparseIntArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HashMap f12158b = new HashMap();

    public interface a {
        void onNewValue(int i10, int i11, int i12);
    }

    public void addListener(int i10, a aVar) {
        HashSet hashSet = (HashSet) this.f12158b.get(Integer.valueOf(i10));
        if (hashSet == null) {
            hashSet = new HashSet();
            this.f12158b.put(Integer.valueOf(i10), hashSet);
        }
        hashSet.add(new WeakReference(aVar));
    }

    public void clearListeners() {
        this.f12158b.clear();
    }

    public void fireNewValue(int i10, int i11) {
        int i12 = this.f12157a.get(i10, -1);
        if (i12 == i11) {
            return;
        }
        this.f12157a.put(i10, i11);
        HashSet<WeakReference> hashSet = (HashSet) this.f12158b.get(Integer.valueOf(i10));
        if (hashSet == null) {
            return;
        }
        Iterator it = hashSet.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            a aVar = (a) ((WeakReference) it.next()).get();
            if (aVar != null) {
                aVar.onNewValue(i10, i11, i12);
            } else {
                z10 = true;
            }
        }
        if (z10) {
            ArrayList arrayList = new ArrayList();
            for (WeakReference weakReference : hashSet) {
                if (((a) weakReference.get()) == null) {
                    arrayList.add(weakReference);
                }
            }
            hashSet.removeAll(arrayList);
        }
    }

    public int getValue(int i10) {
        return this.f12157a.get(i10, -1);
    }

    public void removeListener(int i10, a aVar) {
        HashSet<WeakReference> hashSet = (HashSet) this.f12158b.get(Integer.valueOf(i10));
        if (hashSet == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (WeakReference weakReference : hashSet) {
            a aVar2 = (a) weakReference.get();
            if (aVar2 == null || aVar2 == aVar) {
                arrayList.add(weakReference);
            }
        }
        hashSet.removeAll(arrayList);
    }

    public void removeListener(a aVar) {
        Iterator it = this.f12158b.keySet().iterator();
        while (it.hasNext()) {
            removeListener(((Integer) it.next()).intValue(), aVar);
        }
    }
}
