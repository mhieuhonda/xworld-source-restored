package kotlin.collections;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c implements Iterator, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f30289b;

    public final boolean a() {
        this.f30288a = 3;
        computeNext();
        return this.f30288a == 1;
    }

    public abstract void computeNext();

    public final void done() {
        this.f30288a = 2;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i10 = this.f30288a;
        if (i10 == 0) {
            return a();
        }
        if (i10 == 1) {
            return true;
        }
        if (i10 == 2) {
            return false;
        }
        throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
    }

    @Override // java.util.Iterator
    public Object next() {
        int i10 = this.f30288a;
        if (i10 == 1) {
            this.f30288a = 0;
            return this.f30289b;
        }
        if (i10 == 2 || !a()) {
            throw new NoSuchElementException();
        }
        this.f30288a = 0;
        return this.f30289b;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setNext(Object obj) {
        this.f30289b = obj;
        this.f30288a = 1;
    }
}
