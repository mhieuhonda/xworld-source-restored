package j$.util;

/* JADX INFO: renamed from: j$.util.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1367y extends C1365w implements java.util.SortedSet, SortedSet {
    private static final long serialVersionUID = -4929149591599911165L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.SortedSet f29642b;

    public C1367y(java.util.SortedSet sortedSet) {
        super(sortedSet);
        this.f29642b = sortedSet;
    }

    @Override // java.util.SortedSet
    public final java.util.Comparator comparator() {
        return this.f29642b.comparator();
    }

    @Override // java.util.SortedSet
    public final java.util.SortedSet subSet(Object obj, Object obj2) {
        return new C1367y(this.f29642b.subSet(obj, obj2));
    }

    @Override // java.util.SortedSet
    public final java.util.SortedSet headSet(Object obj) {
        return new C1367y(this.f29642b.headSet(obj));
    }

    @Override // java.util.SortedSet
    public final java.util.SortedSet tailSet(Object obj) {
        return new C1367y(this.f29642b.tailSet(obj));
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return this.f29642b.first();
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return this.f29642b.last();
    }
}
