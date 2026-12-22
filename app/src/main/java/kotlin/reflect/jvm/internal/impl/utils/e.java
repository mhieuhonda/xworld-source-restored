package kotlin.reflect.jvm.internal.impl.utils;

import j$.lang.Iterable;
import j$.util.Collection;
import j$.util.List;
import j$.util.Spliterator;
import j$.util.stream.Stream;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class e extends AbstractList implements RandomAccess, List {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f32358b;

    public static class b implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f32359a = new b();

        public static <T> b getInstance() {
            return f32359a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new IllegalStateException();
        }
    }

    public class c extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32360b;

        public c() {
            super();
            this.f32360b = ((AbstractList) e.this).modCount;
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.e.d
        public void checkCoModification() {
            if (((AbstractList) e.this).modCount == this.f32360b) {
                return;
            }
            throw new ConcurrentModificationException("ModCount: " + ((AbstractList) e.this).modCount + "; expected: " + this.f32360b);
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.e.d
        public Object getElement() {
            return e.this.f32358b;
        }

        @Override // java.util.Iterator
        public void remove() {
            checkCoModification();
            e.this.clear();
        }
    }

    public static abstract class d implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f32362a;

        public d() {
        }

        public abstract void checkCoModification();

        public abstract Object getElement();

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return !this.f32362a;
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (this.f32362a) {
                throw new NoSuchElementException();
            }
            this.f32362a = true;
            checkCoModification();
            return getElement();
        }
    }

    public static /* synthetic */ void c(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : 3];
        switch (i10) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
                break;
            case 4:
                objArr[0] = "a";
                break;
            default:
                objArr[0] = "elements";
                break;
        }
        if (i10 == 2 || i10 == 3) {
            objArr[1] = "iterator";
        } else if (i10 == 5 || i10 == 6 || i10 == 7) {
            objArr[1] = "toArray";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
        }
        switch (i10) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                break;
            case 4:
                objArr[2] = "toArray";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 2 && i10 != 3 && i10 != 5 && i10 != 6 && i10 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        int i10 = this.f32357a;
        if (i10 == 0) {
            this.f32358b = obj;
        } else if (i10 == 1) {
            this.f32358b = new Object[]{this.f32358b, obj};
        } else {
            Object[] objArr = (Object[]) this.f32358b;
            int length = objArr.length;
            if (i10 >= length) {
                int i11 = ((length * 3) / 2) + 1;
                int i12 = i10 + 1;
                if (i11 < i12) {
                    i11 = i12;
                }
                Object[] objArr2 = new Object[i11];
                this.f32358b = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, length);
                objArr = objArr2;
            }
            objArr[this.f32357a] = obj;
        }
        this.f32357a++;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f32358b = null;
        this.f32357a = 0;
        ((AbstractList) this).modCount++;
    }

    @Override // java.lang.Iterable, j$.util.Collection, j$.lang.Iterable
    public /* synthetic */ void forEach(Consumer consumer) {
        Iterable.CC.$default$forEach(this, consumer);
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        int i11;
        if (i10 >= 0 && i10 < (i11 = this.f32357a)) {
            return i11 == 1 ? this.f32358b : ((Object[]) this.f32358b)[i10];
        }
        throw new IndexOutOfBoundsException("Index: " + i10 + ", Size: " + this.f32357a);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public Iterator<Object> iterator() {
        int i10 = this.f32357a;
        if (i10 == 0) {
            b bVar = b.getInstance();
            if (bVar == null) {
                c(2);
            }
            return bVar;
        }
        if (i10 == 1) {
            return new c();
        }
        Iterator<Object> it = super.iterator();
        if (it == null) {
            c(3);
        }
        return it;
    }

    @Override // java.util.Collection
    public /* synthetic */ Stream parallelStream() {
        return Stream.Wrapper.convert(parallelStream());
    }

    @Override // java.util.AbstractList, java.util.List
    public Object remove(int i10) {
        int i11;
        Object obj;
        if (i10 < 0 || i10 >= (i11 = this.f32357a)) {
            throw new IndexOutOfBoundsException("Index: " + i10 + ", Size: " + this.f32357a);
        }
        if (i11 == 1) {
            obj = this.f32358b;
            this.f32358b = null;
        } else {
            Object[] objArr = (Object[]) this.f32358b;
            Object obj2 = objArr[i10];
            if (i11 == 2) {
                this.f32358b = objArr[1 - i10];
            } else {
                int i12 = (i11 - i10) - 1;
                if (i12 > 0) {
                    System.arraycopy(objArr, i10 + 1, objArr, i10, i12);
                }
                objArr[this.f32357a - 1] = null;
            }
            obj = obj2;
        }
        this.f32357a--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.Collection, j$.util.Collection
    public /* synthetic */ boolean removeIf(Predicate predicate) {
        return Collection.CC.$default$removeIf(this, predicate);
    }

    @Override // java.util.List, j$.util.List
    public /* synthetic */ void replaceAll(UnaryOperator unaryOperator) {
        List.CC.$default$replaceAll(this, unaryOperator);
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.f32357a)) {
            throw new IndexOutOfBoundsException("Index: " + i10 + ", Size: " + this.f32357a);
        }
        if (i11 == 1) {
            Object obj2 = this.f32358b;
            this.f32358b = obj;
            return obj2;
        }
        Object[] objArr = (Object[]) this.f32358b;
        Object obj3 = objArr[i10];
        objArr[i10] = obj;
        return obj3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f32357a;
    }

    @Override // java.util.List, j$.util.List
    public void sort(Comparator<Object> comparator) {
        int i10 = this.f32357a;
        if (i10 >= 2) {
            Arrays.sort((Object[]) this.f32358b, 0, i10, comparator);
        }
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public /* synthetic */ Spliterator spliterator() {
        return Spliterator.Wrapper.convert(spliterator());
    }

    @Override // java.util.Collection
    public /* synthetic */ java.util.stream.Stream stream() {
        return Stream.Wrapper.convert(stream());
    }

    @Override // java.util.Collection, j$.util.Collection
    public /* synthetic */ Object[] toArray(IntFunction intFunction) {
        return toArray((Object[]) intFunction.apply(0));
    }

    @Override // java.util.Collection, j$.util.Collection
    public /* synthetic */ j$.util.stream.Stream parallelStream() {
        return Collection.CC.$default$parallelStream(this);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List, j$.util.List, j$.util.Collection, j$.lang.Iterable
    public /* synthetic */ j$.util.Spliterator spliterator() {
        return List.CC.$default$spliterator(this);
    }

    @Override // java.util.Collection, j$.util.Collection
    public /* synthetic */ j$.util.stream.Stream stream() {
        return Collection.CC.$default$stream(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public <T> T[] toArray(@NotNull T[] tArr) {
        if (tArr == 0) {
            c(4);
        }
        int length = tArr.length;
        int i10 = this.f32357a;
        if (i10 == 1) {
            if (length == 0) {
                T[] tArr2 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), 1));
                tArr2[0] = this.f32358b;
                return tArr2;
            }
            tArr[0] = this.f32358b;
        } else {
            if (length < i10) {
                T[] tArr3 = (T[]) Arrays.copyOf((Object[]) this.f32358b, i10, tArr.getClass());
                if (tArr3 == null) {
                    c(6);
                }
                return tArr3;
            }
            if (i10 != 0) {
                System.arraycopy(this.f32358b, 0, tArr, 0, i10);
            }
        }
        int i11 = this.f32357a;
        if (length > i11) {
            tArr[i11] = 0;
        }
        return tArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        int i11;
        if (i10 >= 0 && i10 <= (i11 = this.f32357a)) {
            if (i11 == 0) {
                this.f32358b = obj;
            } else if (i11 == 1 && i10 == 0) {
                this.f32358b = new Object[]{obj, this.f32358b};
            } else {
                Object[] objArr = new Object[i11 + 1];
                if (i11 == 1) {
                    objArr[0] = this.f32358b;
                } else {
                    Object[] objArr2 = (Object[]) this.f32358b;
                    System.arraycopy(objArr2, 0, objArr, 0, i10);
                    System.arraycopy(objArr2, i10, objArr, i10 + 1, this.f32357a - i10);
                }
                objArr[i10] = obj;
                this.f32358b = objArr;
            }
            this.f32357a++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("Index: " + i10 + ", Size: " + this.f32357a);
    }
}
