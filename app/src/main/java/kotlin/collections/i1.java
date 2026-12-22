package kotlin.collections;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableListIterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class i1 extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f30311a;

    public static final class a implements ListIterator, KMutableListIterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ListIterator f30312a;

        public a(int i10) {
            this.f30312a = i1.this.f30311a.listIterator(l0.g(i1.this, i10));
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            this.f30312a.add(obj);
            this.f30312a.previous();
        }

        public final ListIterator<Object> getDelegateIterator() {
            return this.f30312a;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f30312a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f30312a.hasNext();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            return this.f30312a.previous();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return l0.f(i1.this, this.f30312a.previousIndex());
        }

        @Override // java.util.ListIterator
        public Object previous() {
            return this.f30312a.next();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return l0.f(i1.this, this.f30312a.nextIndex());
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            this.f30312a.remove();
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            this.f30312a.set(obj);
        }
    }

    public i1(@NotNull List<Object> delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f30311a = delegate;
    }

    @Override // kotlin.collections.h, java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        this.f30311a.add(l0.g(this, i10), obj);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f30311a.clear();
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        return this.f30311a.get(l0.e(this, i10));
    }

    @Override // kotlin.collections.h
    /* JADX INFO: renamed from: getSize */
    public int getLength() {
        return this.f30311a.size();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public Iterator<Object> iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public ListIterator<Object> listIterator() {
        return listIterator(0);
    }

    @Override // kotlin.collections.h
    public Object removeAt(int i10) {
        return this.f30311a.remove(l0.e(this, i10));
    }

    @Override // kotlin.collections.h, java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        return this.f30311a.set(l0.e(this, i10), obj);
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public ListIterator<Object> listIterator(int i10) {
        return new a(i10);
    }
}
