package pro.xworld.app.datacenter;

import fn.b;
import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class ObjectObservable<T> {
    private Map<Long, List<WeakReference<b>>> mWeakObservables = new ConcurrentHashMap();
    private String tag = getClass().getSimpleName();

    private boolean containObservable(List<WeakReference<b>> list, b bVar) {
        Iterator<WeakReference<b>> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().get() == bVar) {
                return true;
            }
        }
        return false;
    }

    public void clearRegister() {
        for (Long l10 : (Long[]) this.mWeakObservables.keySet().toArray(new Long[0])) {
            List<WeakReference<b>> list = this.mWeakObservables.get(l10);
            if (list != null) {
                Iterator<WeakReference<b>> it = list.iterator();
                while (it.hasNext()) {
                    WeakReference<b> next = it.next();
                    if (next.get() == null) {
                        next.toString();
                        it.remove();
                    }
                }
                if (list.size() == 0) {
                    this.mWeakObservables.remove(l10);
                }
            }
        }
    }

    public void notifyChanged(long j10, T t10) {
        List<WeakReference<b>> list = this.mWeakObservables.get(Long.valueOf(j10));
        if (list == null) {
            return;
        }
        Iterator<WeakReference<b>> it = list.iterator();
        while (it.hasNext()) {
            b bVar = it.next().get();
            if (bVar != null) {
                bVar.set(t10);
                bVar.toString();
            }
        }
    }

    public void registerObserver(long j10, b bVar) {
        clearRegister();
        List<WeakReference<b>> linkedList = this.mWeakObservables.get(Long.valueOf(j10));
        if (linkedList == null) {
            linkedList = new LinkedList<>();
            this.mWeakObservables.put(Long.valueOf(j10), linkedList);
        }
        if (!containObservable(linkedList, bVar)) {
            linkedList.add(new WeakReference<>(bVar));
        }
        linkedList.size();
    }

    public void unregisterObserver(b bVar) {
        for (Long l10 : (Long[]) this.mWeakObservables.keySet().toArray(new Long[0])) {
            List<WeakReference<b>> list = this.mWeakObservables.get(l10);
            if (list != null) {
                Iterator<WeakReference<b>> it = list.iterator();
                while (it.hasNext()) {
                    WeakReference<b> next = it.next();
                    if (next.get() == bVar) {
                        next.toString();
                        it.remove();
                    }
                }
            }
        }
    }
}
