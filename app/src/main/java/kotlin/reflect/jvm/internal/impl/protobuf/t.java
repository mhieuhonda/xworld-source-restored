package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes6.dex */
public class t extends AbstractList implements RandomAccess, l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f31847a;

    public class a implements ListIterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ListIterator f31848a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f31849b;

        public a(int i10) {
            this.f31849b = i10;
            this.f31848a = t.this.f31847a.listIterator(i10);
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f31848a.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f31848a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f31848a.nextIndex();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f31848a.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator
        public void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public String next() {
            return (String) this.f31848a.next();
        }

        @Override // java.util.ListIterator
        public String previous() {
            return (String) this.f31848a.previous();
        }

        @Override // java.util.ListIterator
        public void set(String str) {
            throw new UnsupportedOperationException();
        }
    }

    public class b implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Iterator f31851a;

        public b() {
            this.f31851a = t.this.f31847a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f31851a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public String next() {
            return (String) this.f31851a.next();
        }
    }

    public t(l lVar) {
        this.f31847a = lVar;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.l
    public void add(d dVar) {
        throw new UnsupportedOperationException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.l
    public d getByteString(int i10) {
        return this.f31847a.getByteString(i10);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.l
    public List<?> getUnderlyingElements() {
        return this.f31847a.getUnderlyingElements();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.l
    public l getUnmodifiableView() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<String> iterator() {
        return new b();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<String> listIterator(int i10) {
        return new a(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f31847a.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public String get(int i10) {
        return (String) this.f31847a.get(i10);
    }
}
