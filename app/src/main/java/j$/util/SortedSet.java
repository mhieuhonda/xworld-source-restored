package j$.util;

/* JADX INFO: loaded from: classes2.dex */
public interface SortedSet<E> extends Set<E> {

    /* JADX INFO: renamed from: j$.util.SortedSet$-EL, reason: invalid class name */
    public final /* synthetic */ class EL {
        public static /* synthetic */ Spliterator spliterator(java.util.SortedSet sortedSet) {
            return sortedSet instanceof SortedSet ? ((SortedSet) sortedSet).spliterator() : CC.$default$spliterator(sortedSet);
        }
    }

    @Override // java.lang.Iterable, java.util.Set, java.util.SortedSet, j$.util.SortedSet, j$.util.Set, j$.util.Collection, j$.lang.Iterable
    Spliterator<E> spliterator();

    /* JADX INFO: renamed from: j$.util.SortedSet$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static Spliterator $default$spliterator(java.util.SortedSet sortedSet) {
            return new N(sortedSet, sortedSet);
        }
    }
}
