package kotlin.collections;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u001c\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b!\b\u0007\u0018\u0000 _*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001VB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0007B\u0017\b\u0016\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\u0005\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00028\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0010\u0010\u000fJ\r\u0010\u0011\u001a\u00028\u0000¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0012\u0010\u000fJ\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00028\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00028\u0000¢\u0006\u0004\b\u0017\u0010\u0016J\r\u0010\u0018\u001a\u00028\u0000¢\u0006\u0004\b\u0018\u0010\u000fJ\u000f\u0010\u0019\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0019\u0010\u000fJ\r\u0010\u001a\u001a\u00028\u0000¢\u0006\u0004\b\u001a\u0010\u000fJ\u000f\u0010\u001b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u001b\u0010\u000fJ\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001c\u0010\u001fJ\u001d\u0010 \u001a\u00020\u000b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b \u0010!J%\u0010 \u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b \u0010\"J\u0018\u0010#\u001a\u00028\u00002\u0006\u0010\u001e\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b#\u0010$J \u0010%\u001a\u00028\u00002\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b%\u0010&J\u0018\u0010'\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b'\u0010\u001dJ\u0017\u0010(\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b*\u0010)J\u0017\u0010+\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b+\u0010\u001dJ\u0017\u0010,\u001a\u00028\u00002\u0006\u0010\u001e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b,\u0010$J\u001d\u0010-\u001a\u00020\u000b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b-\u0010!J\u001d\u0010.\u001a\u00020\u000b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b.\u0010!J\u000f\u0010/\u001a\u00020\u0014H\u0016¢\u0006\u0004\b/\u0010\u0007J)\u00103\u001a\b\u0012\u0004\u0012\u00028\u000101\"\u0004\b\u0001\u001002\f\u00102\u001a\b\u0012\u0004\u0012\u00028\u000101H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010501H\u0016¢\u0006\u0004\b3\u00106J\u001f\u00109\u001a\u00020\u00142\u0006\u00107\u001a\u00020\u00032\u0006\u00108\u001a\u00020\u0003H\u0014¢\u0006\u0004\b9\u0010:J)\u0010<\u001a\b\u0012\u0004\u0012\u00028\u000101\"\u0004\b\u0001\u001002\f\u00102\u001a\b\u0012\u0004\u0012\u00028\u000101H\u0000¢\u0006\u0004\b;\u00104J\u0017\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010501H\u0000¢\u0006\u0004\b;\u00106J\u001f\u0010>\u001a\u00020\u00142\u0006\u00107\u001a\u00020\u00032\u0006\u00108\u001a\u00020\u0003H\u0000¢\u0006\u0004\b=\u0010:J1\u0010C\u001a\u00020\u00142 \u0010@\u001a\u001c\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010501\u0012\u0004\u0012\u00020\u00140?H\u0000¢\u0006\u0004\bA\u0010BJ\u0017\u0010E\u001a\u00020\u00142\u0006\u0010D\u001a\u00020\u0003H\u0002¢\u0006\u0004\bE\u0010\u0006J\u0017\u0010G\u001a\u00020\u00142\u0006\u0010F\u001a\u00020\u0003H\u0002¢\u0006\u0004\bG\u0010\u0006J\u0017\u0010H\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0003H\u0002¢\u0006\u0004\bH\u0010IJ\u0017\u0010J\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0003H\u0002¢\u0006\u0004\bJ\u0010IJ\u0017\u0010K\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0003H\u0002¢\u0006\u0004\bK\u0010IJ\u0017\u0010L\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0003H\u0002¢\u0006\u0004\bL\u0010IJ%\u0010N\u001a\u00020\u00142\u0006\u0010M\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0002¢\u0006\u0004\bN\u0010OJ\u001f\u0010P\u001a\u00020\u00142\u0006\u00107\u001a\u00020\u00032\u0006\u00108\u001a\u00020\u0003H\u0002¢\u0006\u0004\bP\u0010:J\u001f\u0010Q\u001a\u00020\u00142\u0006\u00107\u001a\u00020\u00032\u0006\u00108\u001a\u00020\u0003H\u0002¢\u0006\u0004\bQ\u0010:J\u001f\u0010T\u001a\u00020\u00142\u0006\u0010R\u001a\u00020\u00032\u0006\u0010S\u001a\u00020\u0003H\u0002¢\u0006\u0004\bT\u0010:J\u000f\u0010U\u001a\u00020\u0014H\u0002¢\u0006\u0004\bU\u0010\u0007R\u0016\u0010X\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u001e\u0010Z\u001a\n\u0012\u0006\u0012\u0004\u0018\u000105018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010YR$\u0010^\u001a\u00020\u00032\u0006\u0010[\u001a\u00020\u00038\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bG\u0010W\u001a\u0004\b\\\u0010]¨\u0006`"}, d2 = {"Lkotlin/collections/m;", o5.a.LONGITUDE_EAST, "Lkotlin/collections/h;", "", "initialCapacity", "<init>", "(I)V", "()V", "", "elements", "(Ljava/util/Collection;)V", "", "isEmpty", "()Z", "first", "()Ljava/lang/Object;", "firstOrNull", "last", "lastOrNull", "element", "", "addFirst", "(Ljava/lang/Object;)V", "addLast", "removeFirst", "removeFirstOrNull", "removeLast", "removeLastOrNull", "add", "(Ljava/lang/Object;)Z", FirebaseAnalytics.Param.INDEX, "(ILjava/lang/Object;)V", "addAll", "(Ljava/util/Collection;)Z", "(ILjava/util/Collection;)Z", "get", "(I)Ljava/lang/Object;", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "contains", "indexOf", "(Ljava/lang/Object;)I", "lastIndexOf", "remove", "removeAt", "removeAll", "retainAll", "clear", o5.a.GPS_DIRECTION_TRUE, "", "array", "toArray", "([Ljava/lang/Object;)[Ljava/lang/Object;", "", "()[Ljava/lang/Object;", "fromIndex", "toIndex", "removeRange", "(II)V", "testToArray$kotlin_stdlib", "testToArray", "testRemoveRange$kotlin_stdlib", "testRemoveRange", "Lkotlin/Function2;", "structure", "internalStructure$kotlin_stdlib", "(Lkotlin/jvm/functions/Function2;)V", "internalStructure", "minCapacity", "e", "newCapacity", "c", "i", "(I)I", "g", "f", "d", "internalIndex", "b", "(ILjava/util/Collection;)V", "j", "k", "internalFromIndex", "internalToIndex", "h", "registerModification", "a", "I", "head", "[Ljava/lang/Object;", "elementData", "value", "getSize", "()I", "size", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nArrayDeque.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArrayDeque.kt\nkotlin/collections/ArrayDeque\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,660:1\n476#1,53:663\n476#1,53:716\n37#2,2:661\n*S KotlinDebug\n*F\n+ 1 ArrayDeque.kt\nkotlin/collections/ArrayDeque\n*L\n471#1:663,53\n473#1:716,53\n46#1:661,2\n*E\n"})
public final class m<E> extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object[] f30326d = new Object[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public int head;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public Object[] elementData;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public int size;

    public m(int i10) {
        Object[] objArr;
        if (i10 == 0) {
            objArr = f30326d;
        } else {
            if (i10 <= 0) {
                throw new IllegalArgumentException("Illegal Capacity: " + i10);
            }
            objArr = new Object[i10];
        }
        this.elementData = objArr;
    }

    private final void e(int minCapacity) {
        if (minCapacity < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.elementData;
        if (minCapacity <= objArr.length) {
            return;
        }
        if (objArr == f30326d) {
            this.elementData = new Object[kotlin.ranges.f.coerceAtLeast(minCapacity, 10)];
        } else {
            c(d.INSTANCE.newCapacity$kotlin_stdlib(objArr.length, minCapacity));
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E element) {
        addLast(element);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(@NotNull Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        registerModification();
        e(size() + elements.size());
        b(i(this.head + size()), elements);
        return true;
    }

    public final void addFirst(E element) {
        registerModification();
        e(size() + 1);
        int iD = d(this.head);
        this.head = iD;
        this.elementData[iD] = element;
        this.size = size() + 1;
    }

    public final void addLast(E element) {
        registerModification();
        e(size() + 1);
        this.elementData[i(this.head + size())] = element;
        this.size = size() + 1;
    }

    public final void b(int internalIndex, Collection elements) {
        Iterator<E> it = elements.iterator();
        int length = this.elementData.length;
        while (internalIndex < length && it.hasNext()) {
            this.elementData[internalIndex] = it.next();
            internalIndex++;
        }
        int i10 = this.head;
        for (int i11 = 0; i11 < i10 && it.hasNext(); i11++) {
            this.elementData[i11] = it.next();
        }
        this.size = size() + elements.size();
    }

    public final void c(int newCapacity) {
        Object[] objArr = new Object[newCapacity];
        Object[] objArr2 = this.elementData;
        p.copyInto(objArr2, objArr, 0, this.head, objArr2.length);
        Object[] objArr3 = this.elementData;
        int length = objArr3.length;
        int i10 = this.head;
        p.copyInto(objArr3, objArr, length - i10, 0, i10);
        this.head = 0;
        this.elementData = objArr;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (!isEmpty()) {
            registerModification();
            h(this.head, i(this.head + size()));
        }
        this.head = 0;
        this.size = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object element) {
        return indexOf(element) != -1;
    }

    public final int d(int index) {
        return index == 0 ? z.getLastIndex(this.elementData) : index - 1;
    }

    public final int f(int index) {
        if (index == z.getLastIndex(this.elementData)) {
            return 0;
        }
        return index + 1;
    }

    public final E first() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return (E) this.elementData[this.head];
    }

    public final E firstOrNull() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.elementData[this.head];
    }

    public final int g(int index) {
        return index < 0 ? index + this.elementData.length : index;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int index) {
        d.INSTANCE.checkElementIndex$kotlin_stdlib(index, size());
        return (E) this.elementData[i(this.head + index)];
    }

    @Override // kotlin.collections.h
    /* JADX INFO: renamed from: getSize, reason: from getter */
    public int getLength() {
        return this.size;
    }

    public final void h(int internalFromIndex, int internalToIndex) {
        if (internalFromIndex < internalToIndex) {
            p.fill(this.elementData, (Object) null, internalFromIndex, internalToIndex);
            return;
        }
        Object[] objArr = this.elementData;
        p.fill(objArr, (Object) null, internalFromIndex, objArr.length);
        p.fill(this.elementData, (Object) null, 0, internalToIndex);
    }

    public final int i(int index) {
        Object[] objArr = this.elementData;
        return index >= objArr.length ? index - objArr.length : index;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object element) {
        int i10;
        int i11 = i(this.head + size());
        int length = this.head;
        if (length < i11) {
            while (length < i11) {
                if (Intrinsics.areEqual(element, this.elementData[length])) {
                    i10 = this.head;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < i11) {
            return -1;
        }
        int length2 = this.elementData.length;
        while (true) {
            if (length >= length2) {
                for (int i12 = 0; i12 < i11; i12++) {
                    if (Intrinsics.areEqual(element, this.elementData[i12])) {
                        length = i12 + this.elementData.length;
                        i10 = this.head;
                    }
                }
                return -1;
            }
            if (Intrinsics.areEqual(element, this.elementData[length])) {
                i10 = this.head;
                break;
            }
            length++;
        }
        return length - i10;
    }

    public final void internalStructure$kotlin_stdlib(@NotNull Function2<? super Integer, ? super Object[], Unit> structure) {
        int i10;
        Intrinsics.checkNotNullParameter(structure, "structure");
        structure.invoke(Integer.valueOf((isEmpty() || (i10 = this.head) < i(this.head + size())) ? this.head : i10 - this.elementData.length), toArray());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return size() == 0;
    }

    public final void j(int fromIndex, int toIndex) {
        int i10 = i(this.head + (fromIndex - 1));
        int i11 = i(this.head + (toIndex - 1));
        while (fromIndex > 0) {
            int i12 = i10 + 1;
            int iMin = Math.min(fromIndex, Math.min(i12, i11 + 1));
            Object[] objArr = this.elementData;
            int i13 = i11 - iMin;
            int i14 = i10 - iMin;
            p.copyInto(objArr, objArr, i13 + 1, i14 + 1, i12);
            i10 = g(i14);
            i11 = g(i13);
            fromIndex -= iMin;
        }
    }

    public final void k(int fromIndex, int toIndex) {
        int i10 = i(this.head + toIndex);
        int i11 = i(this.head + fromIndex);
        int size = size();
        while (true) {
            size -= toIndex;
            if (size <= 0) {
                return;
            }
            Object[] objArr = this.elementData;
            toIndex = Math.min(size, Math.min(objArr.length - i10, objArr.length - i11));
            Object[] objArr2 = this.elementData;
            int i12 = i10 + toIndex;
            p.copyInto(objArr2, objArr2, i11, i10, i12);
            i10 = i(i12);
            i11 = i(i11 + toIndex);
        }
    }

    public final E last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return (E) this.elementData[i(this.head + f0.getLastIndex(this))];
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object element) {
        int lastIndex;
        int i10;
        int i11 = i(this.head + size());
        int i12 = this.head;
        if (i12 < i11) {
            lastIndex = i11 - 1;
            if (i12 <= lastIndex) {
                while (!Intrinsics.areEqual(element, this.elementData[lastIndex])) {
                    if (lastIndex != i12) {
                        lastIndex--;
                    }
                }
                i10 = this.head;
                return lastIndex - i10;
            }
            return -1;
        }
        if (i12 > i11) {
            int i13 = i11 - 1;
            while (true) {
                if (-1 >= i13) {
                    lastIndex = z.getLastIndex(this.elementData);
                    int i14 = this.head;
                    if (i14 <= lastIndex) {
                        while (!Intrinsics.areEqual(element, this.elementData[lastIndex])) {
                            if (lastIndex != i14) {
                                lastIndex--;
                            }
                        }
                        i10 = this.head;
                    }
                } else {
                    if (Intrinsics.areEqual(element, this.elementData[i13])) {
                        lastIndex = i13 + this.elementData.length;
                        i10 = this.head;
                        break;
                    }
                    i13--;
                }
            }
        }
        return -1;
    }

    public final E lastOrNull() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.elementData[i(this.head + f0.getLastIndex(this))];
    }

    public final void registerModification() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object element) {
        int iIndexOf = indexOf(element);
        if (iIndexOf == -1) {
            return false;
        }
        removeAt(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(@NotNull Collection<?> elements) {
        int i10;
        Intrinsics.checkNotNullParameter(elements, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.elementData.length != 0) {
            int i11 = i(this.head + size());
            int i12 = this.head;
            if (i12 < i11) {
                i10 = i12;
                while (i12 < i11) {
                    Object obj = this.elementData[i12];
                    if (elements.contains(obj)) {
                        z10 = true;
                    } else {
                        this.elementData[i10] = obj;
                        i10++;
                    }
                    i12++;
                }
                p.fill(this.elementData, (Object) null, i10, i11);
            } else {
                int length = this.elementData.length;
                boolean z11 = false;
                int i13 = i12;
                while (i12 < length) {
                    Object[] objArr = this.elementData;
                    Object obj2 = objArr[i12];
                    objArr[i12] = null;
                    if (elements.contains(obj2)) {
                        z11 = true;
                    } else {
                        this.elementData[i13] = obj2;
                        i13++;
                    }
                    i12++;
                }
                i10 = i(i13);
                for (int i14 = 0; i14 < i11; i14++) {
                    Object[] objArr2 = this.elementData;
                    Object obj3 = objArr2[i14];
                    objArr2[i14] = null;
                    if (elements.contains(obj3)) {
                        z11 = true;
                    } else {
                        this.elementData[i10] = obj3;
                        i10 = f(i10);
                    }
                }
                z10 = z11;
            }
            if (z10) {
                registerModification();
                this.size = g(i10 - this.head);
            }
        }
        return z10;
    }

    @Override // kotlin.collections.h
    public E removeAt(int index) {
        d.INSTANCE.checkElementIndex$kotlin_stdlib(index, size());
        if (index == f0.getLastIndex(this)) {
            return removeLast();
        }
        if (index == 0) {
            return removeFirst();
        }
        registerModification();
        int i10 = i(this.head + index);
        E e10 = (E) this.elementData[i10];
        if (index < (size() >> 1)) {
            int i11 = this.head;
            if (i10 >= i11) {
                Object[] objArr = this.elementData;
                p.copyInto(objArr, objArr, i11 + 1, i11, i10);
            } else {
                Object[] objArr2 = this.elementData;
                p.copyInto(objArr2, objArr2, 1, 0, i10);
                Object[] objArr3 = this.elementData;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i12 = this.head;
                p.copyInto(objArr3, objArr3, i12 + 1, i12, objArr3.length - 1);
            }
            Object[] objArr4 = this.elementData;
            int i13 = this.head;
            objArr4[i13] = null;
            this.head = f(i13);
        } else {
            int i14 = i(this.head + f0.getLastIndex(this));
            if (i10 <= i14) {
                Object[] objArr5 = this.elementData;
                p.copyInto(objArr5, objArr5, i10, i10 + 1, i14 + 1);
            } else {
                Object[] objArr6 = this.elementData;
                p.copyInto(objArr6, objArr6, i10, i10 + 1, objArr6.length);
                Object[] objArr7 = this.elementData;
                objArr7[objArr7.length - 1] = objArr7[0];
                p.copyInto(objArr7, objArr7, 0, 1, i14 + 1);
            }
            this.elementData[i14] = null;
        }
        this.size = size() - 1;
        return e10;
    }

    public final E removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        registerModification();
        Object[] objArr = this.elementData;
        int i10 = this.head;
        E e10 = (E) objArr[i10];
        objArr[i10] = null;
        this.head = f(i10);
        this.size = size() - 1;
        return e10;
    }

    public final E removeFirstOrNull() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    public final E removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        registerModification();
        int i10 = i(this.head + f0.getLastIndex(this));
        Object[] objArr = this.elementData;
        E e10 = (E) objArr[i10];
        objArr[i10] = null;
        this.size = size() - 1;
        return e10;
    }

    public final E removeLastOrNull() {
        if (isEmpty()) {
            return null;
        }
        return removeLast();
    }

    @Override // java.util.AbstractList
    public void removeRange(int fromIndex, int toIndex) {
        d.INSTANCE.checkRangeIndexes$kotlin_stdlib(fromIndex, toIndex, size());
        int i10 = toIndex - fromIndex;
        if (i10 == 0) {
            return;
        }
        if (i10 == size()) {
            clear();
            return;
        }
        if (i10 == 1) {
            removeAt(fromIndex);
            return;
        }
        registerModification();
        if (fromIndex < size() - toIndex) {
            j(fromIndex, toIndex);
            int i11 = i(this.head + i10);
            h(this.head, i11);
            this.head = i11;
        } else {
            k(fromIndex, toIndex);
            int i12 = i(this.head + size());
            h(g(i12 - i10), i12);
        }
        this.size = size() - i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(@NotNull Collection<?> elements) {
        int i10;
        Intrinsics.checkNotNullParameter(elements, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.elementData.length != 0) {
            int i11 = i(this.head + size());
            int i12 = this.head;
            if (i12 < i11) {
                i10 = i12;
                while (i12 < i11) {
                    Object obj = this.elementData[i12];
                    if (elements.contains(obj)) {
                        this.elementData[i10] = obj;
                        i10++;
                    } else {
                        z10 = true;
                    }
                    i12++;
                }
                p.fill(this.elementData, (Object) null, i10, i11);
            } else {
                int length = this.elementData.length;
                boolean z11 = false;
                int i13 = i12;
                while (i12 < length) {
                    Object[] objArr = this.elementData;
                    Object obj2 = objArr[i12];
                    objArr[i12] = null;
                    if (elements.contains(obj2)) {
                        this.elementData[i13] = obj2;
                        i13++;
                    } else {
                        z11 = true;
                    }
                    i12++;
                }
                i10 = i(i13);
                for (int i14 = 0; i14 < i11; i14++) {
                    Object[] objArr2 = this.elementData;
                    Object obj3 = objArr2[i14];
                    objArr2[i14] = null;
                    if (elements.contains(obj3)) {
                        this.elementData[i10] = obj3;
                        i10 = f(i10);
                    } else {
                        z11 = true;
                    }
                }
                z10 = z11;
            }
            if (z10) {
                registerModification();
                this.size = g(i10 - this.head);
            }
        }
        return z10;
    }

    @Override // kotlin.collections.h, java.util.AbstractList, java.util.List
    public E set(int index, E element) {
        d.INSTANCE.checkElementIndex$kotlin_stdlib(index, size());
        int i10 = i(this.head + index);
        Object[] objArr = this.elementData;
        E e10 = (E) objArr[i10];
        objArr[i10] = element;
        return e10;
    }

    public final void testRemoveRange$kotlin_stdlib(int fromIndex, int toIndex) {
        removeRange(fromIndex, toIndex);
    }

    @NotNull
    public final <T> T[] testToArray$kotlin_stdlib(@NotNull T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return (T[]) toArray(array);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public <T> T[] toArray(@NotNull T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        if (array.length < size()) {
            array = (T[]) n.arrayOfNulls(array, size());
        }
        T[] tArr = array;
        int i10 = i(this.head + size());
        int i11 = this.head;
        if (i11 < i10) {
            p.copyInto$default(this.elementData, tArr, 0, i11, i10, 2, (Object) null);
        } else if (!isEmpty()) {
            Object[] objArr = this.elementData;
            p.copyInto(objArr, tArr, 0, this.head, objArr.length);
            Object[] objArr2 = this.elementData;
            p.copyInto(objArr2, tArr, objArr2.length - this.head, 0, i10);
        }
        return (T[]) e0.terminateCollectionToArray(size(), tArr);
    }

    @Override // kotlin.collections.h, java.util.AbstractList, java.util.List
    public void add(int index, E element) {
        d.INSTANCE.checkPositionIndex$kotlin_stdlib(index, size());
        if (index == size()) {
            addLast(element);
            return;
        }
        if (index == 0) {
            addFirst(element);
            return;
        }
        registerModification();
        e(size() + 1);
        int i10 = i(this.head + index);
        if (index < ((size() + 1) >> 1)) {
            int iD = d(i10);
            int iD2 = d(this.head);
            int i11 = this.head;
            if (iD >= i11) {
                Object[] objArr = this.elementData;
                objArr[iD2] = objArr[i11];
                p.copyInto(objArr, objArr, i11, i11 + 1, iD + 1);
            } else {
                Object[] objArr2 = this.elementData;
                p.copyInto(objArr2, objArr2, i11 - 1, i11, objArr2.length);
                Object[] objArr3 = this.elementData;
                objArr3[objArr3.length - 1] = objArr3[0];
                p.copyInto(objArr3, objArr3, 0, 1, iD + 1);
            }
            this.elementData[iD] = element;
            this.head = iD2;
        } else {
            int i12 = i(this.head + size());
            if (i10 < i12) {
                Object[] objArr4 = this.elementData;
                p.copyInto(objArr4, objArr4, i10 + 1, i10, i12);
            } else {
                Object[] objArr5 = this.elementData;
                p.copyInto(objArr5, objArr5, 1, 0, i12);
                Object[] objArr6 = this.elementData;
                objArr6[0] = objArr6[objArr6.length - 1];
                p.copyInto(objArr6, objArr6, i10 + 1, i10, objArr6.length - 1);
            }
            this.elementData[i10] = element;
        }
        this.size = size() + 1;
    }

    @NotNull
    public final Object[] testToArray$kotlin_stdlib() {
        return toArray();
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int index, @NotNull Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        d.INSTANCE.checkPositionIndex$kotlin_stdlib(index, size());
        if (elements.isEmpty()) {
            return false;
        }
        if (index == size()) {
            return addAll(elements);
        }
        registerModification();
        e(size() + elements.size());
        int i10 = i(this.head + size());
        int i11 = i(this.head + index);
        int size = elements.size();
        if (index < ((size() + 1) >> 1)) {
            int i12 = this.head;
            int length = i12 - size;
            if (i11 < i12) {
                Object[] objArr = this.elementData;
                p.copyInto(objArr, objArr, length, i12, objArr.length);
                if (size >= i11) {
                    Object[] objArr2 = this.elementData;
                    p.copyInto(objArr2, objArr2, objArr2.length - size, 0, i11);
                } else {
                    Object[] objArr3 = this.elementData;
                    p.copyInto(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.elementData;
                    p.copyInto(objArr4, objArr4, 0, size, i11);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.elementData;
                p.copyInto(objArr5, objArr5, length, i12, i11);
            } else {
                Object[] objArr6 = this.elementData;
                length += objArr6.length;
                int i13 = i11 - i12;
                int length2 = objArr6.length - length;
                if (length2 >= i13) {
                    p.copyInto(objArr6, objArr6, length, i12, i11);
                } else {
                    p.copyInto(objArr6, objArr6, length, i12, i12 + length2);
                    Object[] objArr7 = this.elementData;
                    p.copyInto(objArr7, objArr7, 0, this.head + length2, i11);
                }
            }
            this.head = length;
            b(g(i11 - size), elements);
        } else {
            int i14 = i11 + size;
            if (i11 < i10) {
                int i15 = size + i10;
                Object[] objArr8 = this.elementData;
                if (i15 <= objArr8.length) {
                    p.copyInto(objArr8, objArr8, i14, i11, i10);
                } else if (i14 >= objArr8.length) {
                    p.copyInto(objArr8, objArr8, i14 - objArr8.length, i11, i10);
                } else {
                    int length3 = i10 - (i15 - objArr8.length);
                    p.copyInto(objArr8, objArr8, 0, length3, i10);
                    Object[] objArr9 = this.elementData;
                    p.copyInto(objArr9, objArr9, i14, i11, length3);
                }
            } else {
                Object[] objArr10 = this.elementData;
                p.copyInto(objArr10, objArr10, size, 0, i10);
                Object[] objArr11 = this.elementData;
                if (i14 >= objArr11.length) {
                    p.copyInto(objArr11, objArr11, i14 - objArr11.length, i11, objArr11.length);
                } else {
                    p.copyInto(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.elementData;
                    p.copyInto(objArr12, objArr12, i14, i11, objArr12.length - size);
                }
            }
            b(i11, elements);
        }
        return true;
    }

    public m() {
        this.elementData = f30326d;
    }

    public m(@NotNull Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Object[] array = elements.toArray(new Object[0]);
        this.elementData = array;
        this.size = array.length;
        if (array.length == 0) {
            this.elementData = f30326d;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
