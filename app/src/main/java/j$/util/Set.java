package j$.util;

import j$.util.SortedSet;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
public interface Set<E> extends Collection<E> {
    @Override // java.lang.Iterable, java.util.Set, j$.util.Set, j$.util.Collection, j$.lang.Iterable
    Spliterator<E> spliterator();

    /* JADX INFO: renamed from: j$.util.Set$-EL, reason: invalid class name */
    public final /* synthetic */ class EL {
        public static Spliterator spliterator(java.util.Set set) {
            return set instanceof Set ? ((Set) set).spliterator() : set instanceof LinkedHashSet ? Spliterators.spliterator((LinkedHashSet) set, 17) : set instanceof java.util.SortedSet ? SortedSet.CC.$default$spliterator((java.util.SortedSet) set) : CC.$default$spliterator(set);
        }
    }

    /* JADX INFO: renamed from: j$.util.Set$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static Spliterator $default$spliterator(java.util.Set set) {
            return Spliterators.spliterator(set, 1);
        }
    }
}
