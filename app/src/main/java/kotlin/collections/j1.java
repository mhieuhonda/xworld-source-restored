package kotlin.collections;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class j1 extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f30314a;

    public static final class a implements ListIterator, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ListIterator f30315a;

        public a(int i10) {
            this.f30315a = j1.this.f30314a.listIterator(l0.g(j1.this, i10));
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final ListIterator<Object> getDelegateIterator() {
            return this.f30315a;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f30315a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f30315a.hasNext();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            return this.f30315a.previous();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return l0.f(j1.this, this.f30315a.previousIndex());
        }

        @Override // java.util.ListIterator
        public Object previous() {
            return this.f30315a.next();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return l0.f(j1.this, this.f30315a.nextIndex());
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public j1(@NotNull List<Object> delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f30314a = delegate;
    }

    @Override // kotlin.collections.d, java.util.List
    public Object get(int i10) {
        return this.f30314a.get(l0.e(this, i10));
    }

    @Override // kotlin.collections.d, kotlin.collections.b
    public int getSize() {
        return this.f30314a.size();
    }

    @Override // kotlin.collections.d, kotlin.collections.b, java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public Iterator<Object> iterator() {
        return listIterator(0);
    }

    @Override // kotlin.collections.d, java.util.List
    @NotNull
    public ListIterator<Object> listIterator() {
        return listIterator(0);
    }

    @Override // kotlin.collections.d, java.util.List
    @NotNull
    public ListIterator<Object> listIterator(int i10) {
        return new a(i10);
    }
}
