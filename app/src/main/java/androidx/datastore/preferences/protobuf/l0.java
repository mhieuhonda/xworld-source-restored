package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.y;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
public final class l0 extends c implements y.h, RandomAccess, d1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l0 f13441d = new l0(new long[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f13442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13443c;

    public l0() {
        this(new long[10], 0, true);
    }

    private void c(int i10) {
        if (i10 < 0 || i10 >= this.f13443c) {
            throw new IndexOutOfBoundsException(d(i10));
        }
    }

    private String d(int i10) {
        return "Index:" + i10 + ", Size:" + this.f13443c;
    }

    public static l0 emptyList() {
        return f13441d;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Long> collection) {
        ensureIsMutable();
        y.a(collection);
        if (!(collection instanceof l0)) {
            return super.addAll(collection);
        }
        l0 l0Var = (l0) collection;
        int i10 = l0Var.f13443c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f13443c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.f13442b;
        if (i12 > jArr.length) {
            this.f13442b = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(l0Var.f13442b, 0, this.f13442b, this.f13443c, l0Var.f13443c);
        this.f13443c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.y.h
    public void addLong(long j10) {
        ensureIsMutable();
        int i10 = this.f13443c;
        long[] jArr = this.f13442b;
        if (i10 == jArr.length) {
            long[] jArr2 = new long[((i10 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            this.f13442b = jArr2;
        }
        long[] jArr3 = this.f13442b;
        int i11 = this.f13443c;
        this.f13443c = i11 + 1;
        jArr3[i11] = j10;
    }

    public final void b(int i10, long j10) {
        int i11;
        ensureIsMutable();
        if (i10 < 0 || i10 > (i11 = this.f13443c)) {
            throw new IndexOutOfBoundsException(d(i10));
        }
        long[] jArr = this.f13442b;
        if (i11 < jArr.length) {
            System.arraycopy(jArr, i10, jArr, i10 + 1, i11 - i10);
        } else {
            long[] jArr2 = new long[((i11 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            System.arraycopy(this.f13442b, i10, jArr2, i10 + 1, this.f13443c - i10);
            this.f13442b = jArr2;
        }
        this.f13442b[i10] = j10;
        this.f13443c++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return super.equals(obj);
        }
        l0 l0Var = (l0) obj;
        if (this.f13443c != l0Var.f13443c) {
            return false;
        }
        long[] jArr = l0Var.f13442b;
        for (int i10 = 0; i10 < this.f13443c; i10++) {
            if (this.f13442b[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.y.h
    public long getLong(int i10) {
        c(i10);
        return this.f13442b[i10];
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iHashLong = 1;
        for (int i10 = 0; i10 < this.f13443c; i10++) {
            iHashLong = (iHashLong * 31) + y.hashLong(this.f13442b[i10]);
        }
        return iHashLong;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f13442b[i10] == jLongValue) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList
    public void removeRange(int i10, int i11) {
        ensureIsMutable();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f13442b;
        System.arraycopy(jArr, i11, jArr, i10, this.f13443c - i11);
        this.f13443c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.y.h
    public long setLong(int i10, long j10) {
        ensureIsMutable();
        c(i10);
        long[] jArr = this.f13442b;
        long j11 = jArr[i10];
        jArr[i10] = j10;
        return j11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f13443c;
    }

    public l0(long[] jArr, int i10, boolean z10) {
        super(z10);
        this.f13442b = jArr;
        this.f13443c = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public Long get(int i10) {
        return Long.valueOf(getLong(i10));
    }

    @Override // androidx.datastore.preferences.protobuf.c, androidx.datastore.preferences.protobuf.y.i
    public y.h mutableCopyWithCapacity(int i10) {
        if (i10 >= this.f13443c) {
            return new l0(Arrays.copyOf(this.f13442b, i10), this.f13443c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    public Long remove(int i10) {
        ensureIsMutable();
        c(i10);
        long[] jArr = this.f13442b;
        long j10 = jArr[i10];
        if (i10 < this.f13443c - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (r3 - i10) - 1);
        }
        this.f13443c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    public Long set(int i10, Long l10) {
        return Long.valueOf(setLong(i10, l10.longValue()));
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Long l10) {
        addLong(l10.longValue());
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    public void add(int i10, Long l10) {
        b(i10, l10.longValue());
    }
}
