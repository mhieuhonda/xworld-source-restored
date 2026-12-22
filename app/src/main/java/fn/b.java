package fn;

import java.util.Observable;

/* JADX INFO: loaded from: classes7.dex */
public class b extends Observable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f24919a;

    public b() {
    }

    public void addFieldObserver(a aVar) {
        addObserver(aVar);
    }

    public void deleteAllFieldObservers() {
        deleteObservers();
    }

    public Object get() {
        return this.f24919a;
    }

    public void set(Object obj) {
        this.f24919a = obj;
        setChanged();
        notifyObservers();
    }

    public b(Object obj) {
        this.f24919a = obj;
    }
}
