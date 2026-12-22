package pro.xworld.app.datacenter;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import fn.b;
import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"LogNotTimber"})
public class ObjectObservable1<T> {
    private final Map<String, List<WeakReference<b>>> mWeakObservables = new ConcurrentHashMap();
    private final String tag = getClass().getSimpleName();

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
        for (String str : (String[]) this.mWeakObservables.keySet().toArray(new String[0])) {
            List<WeakReference<b>> list = this.mWeakObservables.get(str);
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
                    this.mWeakObservables.remove(str);
                }
            }
        }
    }

    public void notifyChanged(String str, T t10) {
        List<WeakReference<b>> list;
        if (TextUtils.isEmpty(str) || (list = this.mWeakObservables.get(str)) == null) {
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

    public void registerObserver(String str, b bVar) {
        clearRegister();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        List<WeakReference<b>> linkedList = this.mWeakObservables.get(str);
        if (linkedList == null) {
            linkedList = new LinkedList<>();
            this.mWeakObservables.put(str, linkedList);
        }
        if (!containObservable(linkedList, bVar)) {
            linkedList.add(new WeakReference<>(bVar));
        }
        linkedList.size();
    }

    public void unregisterObserver(b bVar) {
        for (String str : (String[]) this.mWeakObservables.keySet().toArray(new String[0])) {
            List<WeakReference<b>> list = this.mWeakObservables.get(str);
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
