package fn;

import java.util.Observable;
import java.util.Observer;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements Observer {
    public abstract void update(b bVar, Object obj);

    @Override // java.util.Observer
    public void update(Observable observable, Object obj) {
        if (observable instanceof b) {
            try {
                b bVar = (b) observable;
                update(bVar, bVar.get());
            } catch (ClassCastException unused) {
            }
        }
    }
}
