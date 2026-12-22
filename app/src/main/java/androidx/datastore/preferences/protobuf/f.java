package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.y;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends c implements y.a, RandomAccess, d1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f13359d = new f(new boolean[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean[] f13360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13361c;

    public f() {
        this(new boolean[10], 0, true);
    }

    public static f emptyList() {
        return f13359d;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Boolean> collection) {
        ensureIsMutable();
        y.a(collection);
        if (!(collection instanceof f)) {
            return super.addAll(collection);
        }
        f fVar = (f) collection;
        int i10 = fVar.f13361c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f13361c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        boolean[] zArr = this.f13360b;
        if (i12 > zArr.length) {
            this.f13360b = Arrays.copyOf(zArr, i12);
        }
        System.arraycopy(fVar.f13360b, 0, this.f13360b, this.f13361c, fVar.f13361c);
        this.f13361c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.y.a
    public void addBoolean(boolean z10) {
        ensureIsMutable();
        int i10 = this.f13361c;
        boolean[] zArr = this.f13360b;
        if (i10 == zArr.length) {
            boolean[] zArr2 = new boolean[((i10 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            this.f13360b = zArr2;
        }
        boolean[] zArr3 = this.f13360b;
        int i11 = this.f13361c;
        this.f13361c = i11 + 1;
        zArr3[i11] = z10;
    }

    public final void b(int i10, boolean z10) {
        int i11;
        ensureIsMutable();
        if (i10 < 0 || i10 > (i11 = this.f13361c)) {
            throw new IndexOutOfBoundsException(d(i10));
        }
        boolean[] zArr = this.f13360b;
        if (i11 < zArr.length) {
            System.arraycopy(zArr, i10, zArr, i10 + 1, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[((i11 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            System.arraycopy(this.f13360b, i10, zArr2, i10 + 1, this.f13361c - i10);
            this.f13360b = zArr2;
        }
        this.f13360b[i10] = z10;
        this.f13361c++;
        ((AbstractList) this).modCount++;
    }

    public final void c(int i10) {
        if (i10 < 0 || i10 >= this.f13361c) {
            throw new IndexOutOfBoundsException(d(i10));
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final String d(int i10) {
        return "Index:" + i10 + ", Size:" + this.f13361c;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return super.equals(obj);
        }
        f fVar = (f) obj;
        if (this.f13361c != fVar.f13361c) {
            return false;
        }
        boolean[] zArr = fVar.f13360b;
        for (int i10 = 0; i10 < this.f13361c; i10++) {
            if (this.f13360b[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.y.a
    public boolean getBoolean(int i10) {
        c(i10);
        return this.f13360b[i10];
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iHashBoolean = 1;
        for (int i10 = 0; i10 < this.f13361c; i10++) {
            iHashBoolean = (iHashBoolean * 31) + y.hashBoolean(this.f13360b[i10]);
        }
        return iHashBoolean;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f13360b[i10] == zBooleanValue) {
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
        boolean[] zArr = this.f13360b;
        System.arraycopy(zArr, i11, zArr, i10, this.f13361c - i11);
        this.f13361c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.y.a
    public boolean setBoolean(int i10, boolean z10) {
        ensureIsMutable();
        c(i10);
        boolean[] zArr = this.f13360b;
        boolean z11 = zArr[i10];
        zArr[i10] = z10;
        return z11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f13361c;
    }

    public f(boolean[] zArr, int i10, boolean z10) {
        super(z10);
        this.f13360b = zArr;
        this.f13361c = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public Boolean get(int i10) {
        return Boolean.valueOf(getBoolean(i10));
    }

    @Override // androidx.datastore.preferences.protobuf.c, androidx.datastore.preferences.protobuf.y.i
    public y.a mutableCopyWithCapacity(int i10) {
        if (i10 >= this.f13361c) {
            return new f(Arrays.copyOf(this.f13360b, i10), this.f13361c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    public Boolean remove(int i10) {
        ensureIsMutable();
        c(i10);
        boolean[] zArr = this.f13360b;
        boolean z10 = zArr[i10];
        if (i10 < this.f13361c - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (r2 - i10) - 1);
        }
        this.f13361c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z10);
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    public Boolean set(int i10, Boolean bool) {
        return Boolean.valueOf(setBoolean(i10, bool.booleanValue()));
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Boolean bool) {
        addBoolean(bool.booleanValue());
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    public void add(int i10, Boolean bool) {
        b(i10, bool.booleanValue());
    }
}
