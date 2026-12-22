package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.y;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends c implements y.b, RandomAccess, d1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l f13438d = new l(new double[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double[] f13439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13440c;

    public l() {
        this(new double[10], 0, true);
    }

    private void c(int i10) {
        if (i10 < 0 || i10 >= this.f13440c) {
            throw new IndexOutOfBoundsException(d(i10));
        }
    }

    private String d(int i10) {
        return "Index:" + i10 + ", Size:" + this.f13440c;
    }

    public static l emptyList() {
        return f13438d;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Double> collection) {
        ensureIsMutable();
        y.a(collection);
        if (!(collection instanceof l)) {
            return super.addAll(collection);
        }
        l lVar = (l) collection;
        int i10 = lVar.f13440c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f13440c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        double[] dArr = this.f13439b;
        if (i12 > dArr.length) {
            this.f13439b = Arrays.copyOf(dArr, i12);
        }
        System.arraycopy(lVar.f13439b, 0, this.f13439b, this.f13440c, lVar.f13440c);
        this.f13440c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.y.b
    public void addDouble(double d10) {
        ensureIsMutable();
        int i10 = this.f13440c;
        double[] dArr = this.f13439b;
        if (i10 == dArr.length) {
            double[] dArr2 = new double[((i10 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            this.f13439b = dArr2;
        }
        double[] dArr3 = this.f13439b;
        int i11 = this.f13440c;
        this.f13440c = i11 + 1;
        dArr3[i11] = d10;
    }

    public final void b(int i10, double d10) {
        int i11;
        ensureIsMutable();
        if (i10 < 0 || i10 > (i11 = this.f13440c)) {
            throw new IndexOutOfBoundsException(d(i10));
        }
        double[] dArr = this.f13439b;
        if (i11 < dArr.length) {
            System.arraycopy(dArr, i10, dArr, i10 + 1, i11 - i10);
        } else {
            double[] dArr2 = new double[((i11 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            System.arraycopy(this.f13439b, i10, dArr2, i10 + 1, this.f13440c - i10);
            this.f13439b = dArr2;
        }
        this.f13439b[i10] = d10;
        this.f13440c++;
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
        if (!(obj instanceof l)) {
            return super.equals(obj);
        }
        l lVar = (l) obj;
        if (this.f13440c != lVar.f13440c) {
            return false;
        }
        double[] dArr = lVar.f13439b;
        for (int i10 = 0; i10 < this.f13440c; i10++) {
            if (Double.doubleToLongBits(this.f13439b[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.y.b
    public double getDouble(int i10) {
        c(i10);
        return this.f13439b[i10];
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iHashLong = 1;
        for (int i10 = 0; i10 < this.f13440c; i10++) {
            iHashLong = (iHashLong * 31) + y.hashLong(Double.doubleToLongBits(this.f13439b[i10]));
        }
        return iHashLong;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f13439b[i10] == dDoubleValue) {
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
        double[] dArr = this.f13439b;
        System.arraycopy(dArr, i11, dArr, i10, this.f13440c - i11);
        this.f13440c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.y.b
    public double setDouble(int i10, double d10) {
        ensureIsMutable();
        c(i10);
        double[] dArr = this.f13439b;
        double d11 = dArr[i10];
        dArr[i10] = d10;
        return d11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f13440c;
    }

    public l(double[] dArr, int i10, boolean z10) {
        super(z10);
        this.f13439b = dArr;
        this.f13440c = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public Double get(int i10) {
        return Double.valueOf(getDouble(i10));
    }

    @Override // androidx.datastore.preferences.protobuf.c, androidx.datastore.preferences.protobuf.y.i
    public y.b mutableCopyWithCapacity(int i10) {
        if (i10 >= this.f13440c) {
            return new l(Arrays.copyOf(this.f13439b, i10), this.f13440c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    public Double remove(int i10) {
        ensureIsMutable();
        c(i10);
        double[] dArr = this.f13439b;
        double d10 = dArr[i10];
        if (i10 < this.f13440c - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (r3 - i10) - 1);
        }
        this.f13440c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    public Double set(int i10, Double d10) {
        return Double.valueOf(setDouble(i10, d10.doubleValue()));
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Double d10) {
        addDouble(d10.doubleValue());
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    public void add(int i10, Double d10) {
        b(i10, d10.doubleValue());
    }
}
