package androidx.constraintlayout.core;

/* JADX INFO: loaded from: classes3.dex */
public class g implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f10942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10943b;

    public g(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f10942a = new Object[i10];
    }

    @Override // androidx.constraintlayout.core.f
    public Object acquire() {
        int i10 = this.f10943b;
        if (i10 <= 0) {
            return null;
        }
        int i11 = i10 - 1;
        Object[] objArr = this.f10942a;
        Object obj = objArr[i11];
        objArr[i11] = null;
        this.f10943b = i10 - 1;
        return obj;
    }

    @Override // androidx.constraintlayout.core.f
    public boolean release(Object obj) {
        int i10 = this.f10943b;
        Object[] objArr = this.f10942a;
        if (i10 >= objArr.length) {
            return false;
        }
        objArr[i10] = obj;
        this.f10943b = i10 + 1;
        return true;
    }

    @Override // androidx.constraintlayout.core.f
    public void releaseAll(Object[] objArr, int i10) {
        if (i10 > objArr.length) {
            i10 = objArr.length;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = objArr[i11];
            int i12 = this.f10943b;
            Object[] objArr2 = this.f10942a;
            if (i12 < objArr2.length) {
                objArr2[i12] = obj;
                this.f10943b = i12 + 1;
            }
        }
    }
}
