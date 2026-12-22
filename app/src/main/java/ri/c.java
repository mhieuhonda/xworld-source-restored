package ri;

import java.util.Iterator;
import qi.e;

/* JADX INFO: loaded from: classes7.dex */
public class c implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Iterator f45265a;

    public c(Iterator<Object> it) {
        this.f45265a = it;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f45265a.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f45265a.remove();
    }

    @Override // java.util.Iterator
    public e next() {
        return new b(this.f45265a.next());
    }
}
