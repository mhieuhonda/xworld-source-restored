package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
public final class f1 extends c implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f1 f13365d = new f1(new Object[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f13366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13367c;

    public f1(Object[] objArr, int i10, boolean z10) {
        super(z10);
        this.f13366b = objArr;
        this.f13367c = i10;
    }

    public static Object[] c(int i10) {
        return new Object[i10];
    }

    private void d(int i10) {
        if (i10 < 0 || i10 >= this.f13367c) {
            throw new IndexOutOfBoundsException(e(i10));
        }
    }

    private String e(int i10) {
        return "Index:" + i10 + ", Size:" + this.f13367c;
    }

    public static <E> f1 emptyList() {
        return f13365d;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        ensureIsMutable();
        int i10 = this.f13367c;
        Object[] objArr = this.f13366b;
        if (i10 == objArr.length) {
            this.f13366b = Arrays.copyOf(objArr, ((i10 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f13366b;
        int i11 = this.f13367c;
        this.f13367c = i11 + 1;
        objArr2[i11] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        d(i10);
        return this.f13366b[i10];
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    public Object remove(int i10) {
        ensureIsMutable();
        d(i10);
        Object[] objArr = this.f13366b;
        Object obj = objArr[i10];
        if (i10 < this.f13367c - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (r2 - i10) - 1);
        }
        this.f13367c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        ensureIsMutable();
        d(i10);
        Object[] objArr = this.f13366b;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f13367c;
    }

    @Override // androidx.datastore.preferences.protobuf.c, androidx.datastore.preferences.protobuf.y.i
    public f1 mutableCopyWithCapacity(int i10) {
        if (i10 >= this.f13367c) {
            return new f1(Arrays.copyOf(this.f13366b, i10), this.f13367c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        int i11;
        ensureIsMutable();
        if (i10 >= 0 && i10 <= (i11 = this.f13367c)) {
            Object[] objArr = this.f13366b;
            if (i11 < objArr.length) {
                System.arraycopy(objArr, i10, objArr, i10 + 1, i11 - i10);
            } else {
                Object[] objArrC = c(((i11 * 3) / 2) + 1);
                System.arraycopy(this.f13366b, 0, objArrC, 0, i10);
                System.arraycopy(this.f13366b, i10, objArrC, i10 + 1, this.f13367c - i10);
                this.f13366b = objArrC;
            }
            this.f13366b[i10] = obj;
            this.f13367c++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(e(i10));
    }
}
