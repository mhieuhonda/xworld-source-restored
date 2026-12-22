package androidx.compose.material3.carousel;

import j$.lang.Iterable;
import j$.util.Collection;
import j$.util.List;
import j$.util.Spliterator;
import j$.util.stream.Stream;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;
import kotlin.collections.f0;
import kotlin.collections.p0;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c implements List, KMappedMarker, j$.util.List {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f7375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f7377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f7379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f7380f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f7381g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f7382h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f7383i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f7384j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f7385k;

    public c(@NotNull List<a> list) {
        int iNextIndex;
        int iNextIndex2;
        this.f7375a = list;
        Iterator it = iterator();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            iNextIndex = -1;
            if (!it.hasNext()) {
                i11 = -1;
                break;
            } else if (((a) it.next()).isPivot()) {
                break;
            } else {
                i11++;
            }
        }
        this.f7376b = i11;
        this.f7377c = get(i11);
        Iterator it2 = iterator();
        int i12 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i12 = -1;
                break;
            } else if (!((a) it2.next()).isAnchor()) {
                break;
            } else {
                i12++;
            }
        }
        this.f7378d = i12;
        this.f7379e = get(i12);
        ListIterator listIterator = listIterator(size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex2 = -1;
                break;
            } else if (!((a) listIterator.previous()).isAnchor()) {
                iNextIndex2 = listIterator.nextIndex();
                break;
            }
        }
        this.f7380f = iNextIndex2;
        this.f7381g = get(iNextIndex2);
        Iterator it3 = iterator();
        while (true) {
            if (!it3.hasNext()) {
                i10 = -1;
                break;
            } else if (((a) it3.next()).isFocal()) {
                break;
            } else {
                i10++;
            }
        }
        this.f7382h = i10;
        a aVar = (a) p0.getOrNull(this, i10);
        if (aVar == null) {
            throw new NoSuchElementException("All KeylineLists must have at least one focal keyline");
        }
        this.f7383i = aVar;
        ListIterator listIterator2 = listIterator(size());
        while (true) {
            if (!listIterator2.hasPrevious()) {
                break;
            } else if (((a) listIterator2.previous()).isFocal()) {
                iNextIndex = listIterator2.nextIndex();
                break;
            }
        }
        this.f7384j = iNextIndex;
        a aVar2 = (a) p0.getOrNull(this, iNextIndex);
        if (aVar2 == null) {
            throw new NoSuchElementException("All KeylineLists must have at least one focal keyline");
        }
        this.f7385k = aVar2;
    }

    public void add(int i10, a aVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i10, Collection<? extends a> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean contains(@NotNull a aVar) {
        return this.f7375a.contains(aVar);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(@NotNull Collection<? extends Object> collection) {
        return this.f7375a.containsAll(collection);
    }

    public final int firstIndexAfterFocalRangeWithSize(float f10) {
        Integer next;
        Iterator<Integer> it = new IntRange(this.f7384j, f0.getLastIndex(this)).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (get(next.intValue()).getSize() == f10) {
                break;
            }
        }
        Integer num = next;
        return num != null ? num.intValue() : f0.getLastIndex(this);
    }

    @Override // java.lang.Iterable, j$.util.Collection, j$.lang.Iterable
    public /* synthetic */ void forEach(Consumer consumer) {
        Iterable.CC.$default$forEach(this, consumer);
    }

    @Override // java.util.List
    @NotNull
    public a get(int i10) {
        return (a) this.f7375a.get(i10);
    }

    @NotNull
    public final a getFirstFocal() {
        return this.f7383i;
    }

    public final int getFirstFocalIndex() {
        return this.f7382h;
    }

    @NotNull
    public final a getFirstNonAnchor() {
        return this.f7379e;
    }

    public final int getFirstNonAnchorIndex() {
        return this.f7378d;
    }

    @NotNull
    public final a getKeylineAfter(float f10) {
        Object obj;
        int size = size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                obj = null;
                break;
            }
            obj = get(i10);
            if (((a) obj).getUnadjustedOffset() >= f10) {
                break;
            }
            i10++;
        }
        a aVar = (a) obj;
        return aVar == null ? (a) p0.last((List) this) : aVar;
    }

    @NotNull
    public final a getKeylineBefore(float f10) {
        int size = size() - 1;
        if (size >= 0) {
            while (true) {
                int i10 = size - 1;
                a aVar = get(size);
                if (aVar.getUnadjustedOffset() < f10) {
                    return aVar;
                }
                if (i10 < 0) {
                    break;
                }
                size = i10;
            }
        }
        return (a) p0.first((List) this);
    }

    @NotNull
    public final a getLastFocal() {
        return this.f7385k;
    }

    public final int getLastFocalIndex() {
        return this.f7384j;
    }

    @NotNull
    public final a getLastNonAnchor() {
        return this.f7381g;
    }

    public final int getLastNonAnchorIndex() {
        return this.f7380f;
    }

    @NotNull
    public final a getPivot() {
        return this.f7377c;
    }

    public final int getPivotIndex() {
        return this.f7376b;
    }

    public int getSize() {
        return this.f7375a.size();
    }

    public int indexOf(@NotNull a aVar) {
        return this.f7375a.indexOf(aVar);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.f7375a.isEmpty();
    }

    public final boolean isFirstFocalItemAtStartOfContainer() {
        return this.f7383i.getOffset() - (this.f7383i.getSize() / ((float) 2)) >= 0.0f && Intrinsics.areEqual(this.f7383i, this.f7379e);
    }

    public final boolean isLastFocalItemAtEndOfContainer(float f10) {
        return this.f7385k.getOffset() + (this.f7385k.getSize() / ((float) 2)) <= f10 && Intrinsics.areEqual(this.f7385k, this.f7381g);
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    @NotNull
    public Iterator<a> iterator() {
        return this.f7375a.iterator();
    }

    public final int lastIndexBeforeFocalRangeWithSize(float f10) {
        Integer next;
        Iterator<Integer> it = kotlin.ranges.f.downTo(this.f7382h - 1, 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (get(next.intValue()).getSize() == f10) {
                break;
            }
        }
        Integer num = next;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public int lastIndexOf(@NotNull a aVar) {
        return this.f7375a.lastIndexOf(aVar);
    }

    @Override // java.util.List
    @NotNull
    public ListIterator<a> listIterator() {
        return this.f7375a.listIterator();
    }

    @Override // java.util.Collection
    public /* synthetic */ Stream parallelStream() {
        return Stream.Wrapper.convert(parallelStream());
    }

    @Override // java.util.List
    public a remove(int i10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, j$.util.Collection
    public /* synthetic */ boolean removeIf(Predicate predicate) {
        return Collection.CC.$default$removeIf(this, predicate);
    }

    @Override // java.util.List, j$.util.List
    public void replaceAll(UnaryOperator<a> unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(java.util.Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public a set(int i10, a aVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.List, j$.util.List
    public void sort(Comparator<? super a> comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public /* synthetic */ Spliterator spliterator() {
        return Spliterator.Wrapper.convert(spliterator());
    }

    @Override // java.util.Collection
    public /* synthetic */ java.util.stream.Stream stream() {
        return Stream.Wrapper.convert(stream());
    }

    @Override // java.util.List
    @NotNull
    public List<a> subList(int i10, int i11) {
        return this.f7375a.subList(i10, i11);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ void add(int i10, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(java.util.Collection<? extends a> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof a) {
            return contains((a) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof a) {
            return indexOf((a) obj);
        }
        return -1;
    }

    @Override // java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof a) {
            return lastIndexOf((a) obj);
        }
        return -1;
    }

    @Override // java.util.List
    @NotNull
    public ListIterator<a> listIterator(int i10) {
        return this.f7375a.listIterator(i10);
    }

    @Override // java.util.Collection, j$.util.Collection
    public /* synthetic */ j$.util.stream.Stream parallelStream() {
        return Collection.CC.$default$parallelStream(this);
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ Object remove(int i10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable, j$.util.List, j$.util.Collection, j$.lang.Iterable
    public /* synthetic */ j$.util.Spliterator spliterator() {
        return List.CC.$default$spliterator(this);
    }

    @Override // java.util.Collection, j$.util.Collection
    public /* synthetic */ j$.util.stream.Stream stream() {
        return Collection.CC.$default$stream(this);
    }

    @Override // java.util.Collection, j$.util.Collection
    public /* synthetic */ Object[] toArray(IntFunction intFunction) {
        return toArray((Object[]) intFunction.apply(0));
    }

    public boolean add(a aVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) CollectionToArray.toArray(this, tArr);
    }

    @Override // java.util.List, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
