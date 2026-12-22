package androidx.collection;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class i implements Iterator, KMutableIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4199c;

    public i(int i10) {
        this.f4197a = i10;
    }

    public abstract Object elementAt(int i10);

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4198b < this.f4197a;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objElementAt = elementAt(this.f4198b);
        this.f4198b++;
        this.f4199c = true;
        return objElementAt;
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.f4199c) {
            throw new IllegalStateException("Call next() before removing an element.");
        }
        int i10 = this.f4198b - 1;
        this.f4198b = i10;
        removeAt(i10);
        this.f4197a--;
        this.f4199c = false;
    }

    public abstract void removeAt(int i10);
}
