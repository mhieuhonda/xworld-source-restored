package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.x3;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class v {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f8311b = new int[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public x3[] f8312c = new x3[16];

    public final int a(Object obj, int i10) {
        int i11 = this.f8310a - 1;
        int i12 = 0;
        while (i12 <= i11) {
            int i13 = (i12 + i11) >>> 1;
            int i14 = this.f8311b[i13];
            if (i14 < i10) {
                i12 = i13 + 1;
            } else {
                if (i14 <= i10) {
                    x3 x3Var = this.f8312c[i13];
                    return obj == (x3Var != null ? x3Var.get() : null) ? i13 : b(i13, obj, i10);
                }
                i11 = i13 - 1;
            }
        }
        return -(i12 + 1);
    }

    public final boolean add(@NotNull Object obj) {
        int iA;
        int i10 = this.f8310a;
        int iIdentityHashCode = androidx.compose.runtime.b.identityHashCode(obj);
        if (i10 > 0) {
            iA = a(obj, iIdentityHashCode);
            if (iA >= 0) {
                return false;
            }
        } else {
            iA = -1;
        }
        int i11 = -(iA + 1);
        x3[] x3VarArr = this.f8312c;
        int length = x3VarArr.length;
        if (i10 == length) {
            int i12 = length * 2;
            x3[] x3VarArr2 = new x3[i12];
            int[] iArr = new int[i12];
            int i13 = i11 + 1;
            kotlin.collections.p.copyInto(x3VarArr, x3VarArr2, i13, i11, i10);
            kotlin.collections.p.copyInto$default(this.f8312c, x3VarArr2, 0, 0, i11, 6, (Object) null);
            kotlin.collections.p.copyInto(this.f8311b, iArr, i13, i11, i10);
            kotlin.collections.p.copyInto$default(this.f8311b, iArr, 0, 0, i11, 6, (Object) null);
            this.f8312c = x3VarArr2;
            this.f8311b = iArr;
        } else {
            int i14 = i11 + 1;
            kotlin.collections.p.copyInto(x3VarArr, x3VarArr, i14, i11, i10);
            int[] iArr2 = this.f8311b;
            kotlin.collections.p.copyInto(iArr2, iArr2, i14, i11, i10);
        }
        this.f8312c[i11] = new x3(obj);
        this.f8311b[i11] = iIdentityHashCode;
        this.f8310a++;
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001d, code lost:
    
        r4 = r4 + 1;
        r0 = r3.f8310a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0021, code lost:
    
        if (r4 >= r0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0027, code lost:
    
        if (r3.f8311b[r4] == r6) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x002c, code lost:
    
        return -(r4 + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x002d, code lost:
    
        r2 = r3.f8312c[r4];
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0031, code lost:
    
        if (r2 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0033, code lost:
    
        r2 = r2.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0038, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0039, code lost:
    
        if (r2 != r5) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x003b, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003c, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003f, code lost:
    
        r4 = r3.f8310a;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int b(int r4, java.lang.Object r5, int r6) {
        /*
            r3 = this;
            int r0 = r4 + (-1)
        L2:
            r1 = 0
            r2 = -1
            if (r2 >= r0) goto L1d
            int[] r2 = r3.f8311b
            r2 = r2[r0]
            if (r2 == r6) goto Ld
            goto L1d
        Ld:
            androidx.compose.runtime.x3[] r2 = r3.f8312c
            r2 = r2[r0]
            if (r2 == 0) goto L17
            java.lang.Object r1 = r2.get()
        L17:
            if (r1 != r5) goto L1a
            return r0
        L1a:
            int r0 = r0 + (-1)
            goto L2
        L1d:
            int r4 = r4 + 1
            int r0 = r3.f8310a
        L21:
            if (r4 >= r0) goto L3f
            int[] r2 = r3.f8311b
            r2 = r2[r4]
            if (r2 == r6) goto L2d
        L29:
            int r4 = r4 + 1
            int r4 = -r4
            return r4
        L2d:
            androidx.compose.runtime.x3[] r2 = r3.f8312c
            r2 = r2[r4]
            if (r2 == 0) goto L38
            java.lang.Object r2 = r2.get()
            goto L39
        L38:
            r2 = r1
        L39:
            if (r2 != r5) goto L3c
            return r4
        L3c:
            int r4 = r4 + 1
            goto L21
        L3f:
            int r4 = r3.f8310a
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.v.b(int, java.lang.Object, int):int");
    }

    @NotNull
    public final int[] getHashes$runtime_release() {
        return this.f8311b;
    }

    public final int getSize$runtime_release() {
        return this.f8310a;
    }

    @NotNull
    public final x3[] getValues$runtime_release() {
        return this.f8312c;
    }

    public final boolean isValid$runtime_release() {
        x3 x3Var;
        int i10 = this.f8310a;
        x3[] x3VarArr = this.f8312c;
        int[] iArr = this.f8311b;
        int length = x3VarArr.length;
        if (i10 > length) {
            return false;
        }
        int i11 = Integer.MIN_VALUE;
        int i12 = 0;
        while (i12 < i10) {
            int i13 = iArr[i12];
            if (i13 < i11 || (x3Var = x3VarArr[i12]) == null) {
                return false;
            }
            T t10 = x3Var.get();
            if (t10 != 0 && i13 != androidx.compose.runtime.b.identityHashCode(t10)) {
                return false;
            }
            i12++;
            i11 = i13;
        }
        while (i10 < length) {
            if (iArr[i10] != 0 || x3VarArr[i10] != null) {
                return false;
            }
            i10++;
        }
        return true;
    }

    public final void removeIf(@NotNull Function1<Object, Boolean> function1) {
        int size$runtime_release = getSize$runtime_release();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i10 >= size$runtime_release) {
                break;
            }
            x3 x3Var = getValues$runtime_release()[i10];
            Object obj = x3Var != null ? x3Var.get() : null;
            if (obj != null && !function1.invoke(obj).booleanValue()) {
                if (i11 != i10) {
                    getValues$runtime_release()[i11] = x3Var;
                    getHashes$runtime_release()[i11] = getHashes$runtime_release()[i10];
                }
                i11++;
            }
            i10++;
        }
        for (int i12 = i11; i12 < size$runtime_release; i12++) {
            getValues$runtime_release()[i12] = null;
            getHashes$runtime_release()[i12] = 0;
        }
        if (i11 != size$runtime_release) {
            setSize$runtime_release(i11);
        }
    }

    public final void setHashes$runtime_release(@NotNull int[] iArr) {
        this.f8311b = iArr;
    }

    public final void setSize$runtime_release(int i10) {
        this.f8310a = i10;
    }

    public final void setValues$runtime_release(@NotNull x3[] x3VarArr) {
        this.f8312c = x3VarArr;
    }
}
