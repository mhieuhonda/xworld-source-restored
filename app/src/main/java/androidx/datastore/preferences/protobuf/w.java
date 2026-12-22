package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.y;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
public final class w extends c implements y.g, RandomAccess, d1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final w f13567d = new w(new int[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f13568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13569c;

    public w() {
        this(new int[10], 0, true);
    }

    private void c(int i10) {
        if (i10 < 0 || i10 >= this.f13569c) {
            throw new IndexOutOfBoundsException(d(i10));
        }
    }

    private String d(int i10) {
        return "Index:" + i10 + ", Size:" + this.f13569c;
    }

    public static w emptyList() {
        return f13567d;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Integer> collection) {
        ensureIsMutable();
        y.a(collection);
        if (!(collection instanceof w)) {
            return super.addAll(collection);
        }
        w wVar = (w) collection;
        int i10 = wVar.f13569c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f13569c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f13568b;
        if (i12 > iArr.length) {
            this.f13568b = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(wVar.f13568b, 0, this.f13568b, this.f13569c, wVar.f13569c);
        this.f13569c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.y.g
    public void addInt(int i10) {
        ensureIsMutable();
        int i11 = this.f13569c;
        int[] iArr = this.f13568b;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[((i11 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.f13568b = iArr2;
        }
        int[] iArr3 = this.f13568b;
        int i12 = this.f13569c;
        this.f13569c = i12 + 1;
        iArr3[i12] = i10;
    }

    public final void b(int i10, int i11) {
        int i12;
        ensureIsMutable();
        if (i10 < 0 || i10 > (i12 = this.f13569c)) {
            throw new IndexOutOfBoundsException(d(i10));
        }
        int[] iArr = this.f13568b;
        if (i12 < iArr.length) {
            System.arraycopy(iArr, i10, iArr, i10 + 1, i12 - i10);
        } else {
            int[] iArr2 = new int[((i12 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            System.arraycopy(this.f13568b, i10, iArr2, i10 + 1, this.f13569c - i10);
            this.f13568b = iArr2;
        }
        this.f13568b[i10] = i11;
        this.f13569c++;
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
        if (!(obj instanceof w)) {
            return super.equals(obj);
        }
        w wVar = (w) obj;
        if (this.f13569c != wVar.f13569c) {
            return false;
        }
        int[] iArr = wVar.f13568b;
        for (int i10 = 0; i10 < this.f13569c; i10++) {
            if (this.f13568b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.y.g
    public int getInt(int i10) {
        c(i10);
        return this.f13568b[i10];
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f13569c; i11++) {
            i10 = (i10 * 31) + this.f13568b[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f13568b[i10] == iIntValue) {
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
        int[] iArr = this.f13568b;
        System.arraycopy(iArr, i11, iArr, i10, this.f13569c - i11);
        this.f13569c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.y.g
    public int setInt(int i10, int i11) {
        ensureIsMutable();
        c(i10);
        int[] iArr = this.f13568b;
        int i12 = iArr[i10];
        iArr[i10] = i11;
        return i12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f13569c;
    }

    public w(int[] iArr, int i10, boolean z10) {
        super(z10);
        this.f13568b = iArr;
        this.f13569c = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public Integer get(int i10) {
        return Integer.valueOf(getInt(i10));
    }

    @Override // androidx.datastore.preferences.protobuf.c, androidx.datastore.preferences.protobuf.y.i
    public y.g mutableCopyWithCapacity(int i10) {
        if (i10 >= this.f13569c) {
            return new w(Arrays.copyOf(this.f13568b, i10), this.f13569c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    public Integer remove(int i10) {
        ensureIsMutable();
        c(i10);
        int[] iArr = this.f13568b;
        int i11 = iArr[i10];
        if (i10 < this.f13569c - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (r2 - i10) - 1);
        }
        this.f13569c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    public Integer set(int i10, Integer num) {
        return Integer.valueOf(setInt(i10, num.intValue()));
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Integer num) {
        addInt(num.intValue());
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    public void add(int i10, Integer num) {
        b(i10, num.intValue());
    }
}
