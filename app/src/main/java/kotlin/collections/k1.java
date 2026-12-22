package kotlin.collections;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class k1 extends d implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f30317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30320d;

    public static final class a extends c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f30321c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f30322d;

        public a() {
            this.f30321c = k1.this.size();
            this.f30322d = k1.this.f30319c;
        }

        @Override // kotlin.collections.c
        public void computeNext() {
            if (this.f30321c == 0) {
                done();
                return;
            }
            setNext(k1.this.f30317a[this.f30322d]);
            this.f30322d = (this.f30322d + 1) % k1.this.f30318b;
            this.f30321c--;
        }
    }

    public k1(@NotNull Object[] buffer, int i10) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        this.f30317a = buffer;
        if (i10 < 0) {
            throw new IllegalArgumentException(("ring buffer filled size should not be negative but it is " + i10).toString());
        }
        if (i10 <= buffer.length) {
            this.f30318b = buffer.length;
            this.f30320d = i10;
            return;
        }
        throw new IllegalArgumentException(("ring buffer filled size: " + i10 + " cannot be larger than the buffer size: " + buffer.length).toString());
    }

    @Override // java.util.Collection, java.util.List
    public final void add(Object obj) {
        if (isFull()) {
            throw new IllegalStateException("ring buffer is full");
        }
        this.f30317a[(this.f30319c + size()) % this.f30318b] = obj;
        this.f30320d = size() + 1;
    }

    @NotNull
    public final k1 expanded(int i10) {
        Object[] array;
        int i11 = this.f30318b;
        int iCoerceAtMost = kotlin.ranges.f.coerceAtMost(i11 + (i11 >> 1) + 1, i10);
        if (this.f30319c == 0) {
            array = Arrays.copyOf(this.f30317a, iCoerceAtMost);
            Intrinsics.checkNotNullExpressionValue(array, "copyOf(...)");
        } else {
            array = toArray(new Object[iCoerceAtMost]);
        }
        return new k1(array, size());
    }

    @Override // kotlin.collections.d, java.util.List
    public Object get(int i10) {
        d.INSTANCE.checkElementIndex$kotlin_stdlib(i10, size());
        return this.f30317a[(this.f30319c + i10) % this.f30318b];
    }

    @Override // kotlin.collections.d, kotlin.collections.b
    public int getSize() {
        return this.f30320d;
    }

    public final boolean isFull() {
        return size() == this.f30318b;
    }

    @Override // kotlin.collections.d, kotlin.collections.b, java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public Iterator<Object> iterator() {
        return new a();
    }

    public final void removeFirst(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(("n shouldn't be negative but it is " + i10).toString());
        }
        if (i10 > size()) {
            throw new IllegalArgumentException(("n shouldn't be greater than the buffer size: n = " + i10 + ", size = " + size()).toString());
        }
        if (i10 > 0) {
            int i11 = this.f30319c;
            int i12 = (i11 + i10) % this.f30318b;
            if (i11 > i12) {
                p.fill(this.f30317a, (Object) null, i11, this.f30318b);
                p.fill(this.f30317a, (Object) null, 0, i12);
            } else {
                p.fill(this.f30317a, (Object) null, i11, i12);
            }
            this.f30319c = i12;
            this.f30320d = size() - i10;
        }
    }

    @Override // kotlin.collections.b, java.util.Collection
    @NotNull
    public <T> T[] toArray(@NotNull T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        int length = array.length;
        Object[] objArr = array;
        if (length < size()) {
            Object[] objArr2 = (T[]) Arrays.copyOf(array, size());
            Intrinsics.checkNotNullExpressionValue(objArr2, "copyOf(...)");
            objArr = objArr2;
        }
        int size = size();
        int i10 = 0;
        int i11 = 0;
        for (int i12 = this.f30319c; i11 < size && i12 < this.f30318b; i12++) {
            objArr[i11] = this.f30317a[i12];
            i11++;
        }
        while (i11 < size) {
            objArr[i11] = this.f30317a[i10];
            i11++;
            i10++;
        }
        return (T[]) e0.terminateCollectionToArray(size, objArr);
    }

    public k1(int i10) {
        this(new Object[i10], 0);
    }

    @Override // kotlin.collections.b, java.util.Collection
    @NotNull
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
