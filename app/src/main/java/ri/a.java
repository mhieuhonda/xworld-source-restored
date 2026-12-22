package ri;

import java.lang.reflect.Array;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class a implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f45262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f45263b = 0;

    public a(Object obj) {
        if (!obj.getClass().isArray()) {
            throw new IllegalArgumentException("not an array");
        }
        this.f45262a = obj;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f45263b < Array.getLength(this.f45262a);
    }

    @Override // java.util.Iterator
    public Object next() {
        Object obj = this.f45262a;
        int i10 = this.f45263b;
        this.f45263b = i10 + 1;
        return Array.get(obj, i10);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("cannot remove items from an array");
    }
}
