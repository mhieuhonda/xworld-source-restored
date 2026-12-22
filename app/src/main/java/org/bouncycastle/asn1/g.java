package org.bouncycastle.asn1;

/* JADX INFO: loaded from: classes7.dex */
public class g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f[] f34995d = new f[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f[] f34996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f34998c;

    public g() {
        this(10);
    }

    public static f[] a(f[] fVarArr) {
        return fVarArr.length < 1 ? f34995d : (f[]) fVarArr.clone();
    }

    public void add(f fVar) {
        if (fVar == null) {
            throw new NullPointerException("'element' cannot be null");
        }
        int length = this.f34996a.length;
        int i10 = this.f34997b + 1;
        if (this.f34998c | (i10 > length)) {
            d(i10);
        }
        this.f34996a[this.f34997b] = fVar;
        this.f34997b = i10;
    }

    public void addAll(g gVar) {
        if (gVar == null) {
            throw new NullPointerException("'other' cannot be null");
        }
        c(gVar.f34996a, "'other' elements cannot be null");
    }

    public f[] b() {
        int i10 = this.f34997b;
        if (i10 == 0) {
            return f34995d;
        }
        f[] fVarArr = new f[i10];
        System.arraycopy(this.f34996a, 0, fVarArr, 0, i10);
        return fVarArr;
    }

    public final void c(f[] fVarArr, String str) {
        int length = fVarArr.length;
        if (length < 1) {
            return;
        }
        int length2 = this.f34996a.length;
        int i10 = this.f34997b + length;
        int i11 = 0;
        if ((i10 > length2) | this.f34998c) {
            d(i10);
        }
        do {
            f fVar = fVarArr[i11];
            if (fVar == null) {
                throw new NullPointerException(str);
            }
            this.f34996a[this.f34997b + i11] = fVar;
            i11++;
        } while (i11 < length);
        this.f34997b = i10;
    }

    public final void d(int i10) {
        f[] fVarArr = new f[Math.max(this.f34996a.length, i10 + (i10 >> 1))];
        System.arraycopy(this.f34996a, 0, fVarArr, 0, this.f34997b);
        this.f34996a = fVarArr;
        this.f34998c = false;
    }

    public f[] e() {
        int i10 = this.f34997b;
        if (i10 == 0) {
            return f34995d;
        }
        f[] fVarArr = this.f34996a;
        if (fVarArr.length == i10) {
            this.f34998c = true;
            return fVarArr;
        }
        f[] fVarArr2 = new f[i10];
        System.arraycopy(fVarArr, 0, fVarArr2, 0, i10);
        return fVarArr2;
    }

    public f get(int i10) {
        if (i10 < this.f34997b) {
            return this.f34996a[i10];
        }
        throw new ArrayIndexOutOfBoundsException(i10 + " >= " + this.f34997b);
    }

    public int size() {
        return this.f34997b;
    }

    public g(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("'initialCapacity' must not be negative");
        }
        this.f34996a = i10 == 0 ? f34995d : new f[i10];
        this.f34997b = 0;
        this.f34998c = false;
    }

    public void addAll(f[] fVarArr) {
        if (fVarArr == null) {
            throw new NullPointerException("'others' cannot be null");
        }
        c(fVarArr, "'others' elements cannot be null");
    }
}
