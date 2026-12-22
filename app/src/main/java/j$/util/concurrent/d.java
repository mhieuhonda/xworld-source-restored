package j$.util.concurrent;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends a implements Iterator {
    @Override // java.util.Iterator
    public final Object next() {
        k kVar = this.f29100b;
        if (kVar == null) {
            throw new NoSuchElementException();
        }
        Object obj = kVar.f29092b;
        Object obj2 = kVar.f29093c;
        this.f29080j = kVar;
        a();
        return new j(obj, obj2, this.f29079i);
    }
}
