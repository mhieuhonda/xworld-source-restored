package j$.util;

/* JADX INFO: loaded from: classes2.dex */
public final class N extends k0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.util.SortedSet f29003f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(java.util.SortedSet sortedSet, java.util.Collection collection) {
        super(collection, 21);
        this.f29003f = sortedSet;
    }

    @Override // j$.util.k0, j$.util.Spliterator
    public final java.util.Comparator getComparator() {
        return this.f29003f.comparator();
    }
}
