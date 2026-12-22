package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import androidx.compose.runtime.y1;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.p;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s3.i;

/* JADX INFO: loaded from: classes.dex */
public final class PersistentVectorBuilder extends kotlin.collections.h implements i.a {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s3.i f7995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f7996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f7997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public x3.e f7999e = new x3.e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object[] f8000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object[] f8001g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8002h;

    public PersistentVectorBuilder(@NotNull s3.i iVar, Object[] objArr, @NotNull Object[] objArr2, int i10) {
        this.f7995a = iVar;
        this.f7996b = objArr;
        this.f7997c = objArr2;
        this.f7998d = i10;
        this.f8000f = this.f7996b;
        this.f8001g = this.f7997c;
        this.f8002h = this.f7995a.size();
    }

    private final int B() {
        if (size() <= 32) {
            return 0;
        }
        return j.rootSize(size());
    }

    private final Object[] c(int i10) {
        if (B() <= i10) {
            return this.f8001g;
        }
        Object[] objArr = this.f8000f;
        Intrinsics.checkNotNull(objArr);
        for (int i11 = this.f7998d; i11 > 0; i11 -= 5) {
            Object[] objArr2 = objArr[j.indexSegment(i10, i11)];
            Intrinsics.checkNotNull(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr = objArr2;
        }
        return objArr;
    }

    private final Object[] f(Object[] objArr, int i10, int i11, Object obj, c cVar) {
        Object obj2;
        int iIndexSegment = j.indexSegment(i11, i10);
        if (i10 == 0) {
            cVar.setValue(objArr[31]);
            Object[] objArrCopyInto = p.copyInto(objArr, j(objArr), iIndexSegment + 1, iIndexSegment, 31);
            objArrCopyInto[iIndexSegment] = obj;
            return objArrCopyInto;
        }
        Object[] objArrJ = j(objArr);
        int i12 = i10 - 5;
        Object obj3 = objArrJ[iIndexSegment];
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrJ[iIndexSegment] = f((Object[]) obj3, i12, i11, obj, cVar);
        while (true) {
            iIndexSegment++;
            if (iIndexSegment >= 32 || (obj2 = objArrJ[iIndexSegment]) == null) {
                break;
            }
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrJ[iIndexSegment] = f((Object[]) obj2, i12, 0, cVar.getValue(), cVar);
        }
        return objArrJ;
    }

    private final Object[] o(Object[] objArr, int i10, int i11, c cVar) {
        Object[] objArrO;
        int iIndexSegment = j.indexSegment(i11 - 1, i10);
        if (i10 == 5) {
            cVar.setValue(objArr[iIndexSegment]);
            objArrO = null;
        } else {
            Object obj = objArr[iIndexSegment];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrO = o((Object[]) obj, i10 - 5, i11, cVar);
        }
        if (objArrO == null && iIndexSegment == 0) {
            return null;
        }
        Object[] objArrJ = j(objArr);
        objArrJ[iIndexSegment] = objArrO;
        return objArrJ;
    }

    private final boolean w(Function1 function1) {
        Object[] objArrQ;
        int iF = F();
        c cVar = new c(null);
        if (this.f8000f == null) {
            return x(function1, iF, cVar) != iF;
        }
        ListIterator listIteratorI = i(0);
        int iV = 32;
        while (iV == 32 && listIteratorI.hasNext()) {
            iV = v(function1, (Object[]) listIteratorI.next(), 32, cVar);
        }
        if (iV == 32) {
            x3.a.m6811assert(!listIteratorI.hasNext());
            int iX = x(function1, iF, cVar);
            if (iX == 0) {
                p(this.f8000f, size(), this.f7998d);
            }
            return iX != iF;
        }
        int iPreviousIndex = listIteratorI.previousIndex() << 5;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int iU = iV;
        while (listIteratorI.hasNext()) {
            iU = u(function1, (Object[]) listIteratorI.next(), 32, iU, cVar, arrayList2, arrayList);
        }
        int iU2 = u(function1, this.f8001g, iF, iU, cVar, arrayList2, arrayList);
        Object value = cVar.getValue();
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) value;
        p.fill(objArr, (Object) null, iU2, 32);
        if (arrayList.isEmpty()) {
            objArrQ = this.f8000f;
            Intrinsics.checkNotNull(objArrQ);
        } else {
            objArrQ = q(this.f8000f, iPreviousIndex, this.f7998d, arrayList.iterator());
        }
        int size = iPreviousIndex + (arrayList.size() << 5);
        this.f8000f = A(objArrQ, size);
        this.f8001g = objArr;
        this.f8002h = size + iU2;
        return true;
    }

    private final Object[] y(Object[] objArr, int i10, int i11, c cVar) {
        int iIndexSegment = j.indexSegment(i11, i10);
        if (i10 == 0) {
            Object obj = objArr[iIndexSegment];
            Object[] objArrCopyInto = p.copyInto(objArr, j(objArr), iIndexSegment, iIndexSegment + 1, 32);
            objArrCopyInto[31] = cVar.getValue();
            cVar.setValue(obj);
            return objArrCopyInto;
        }
        int iIndexSegment2 = objArr[31] == null ? j.indexSegment(B() - 1, i10) : 31;
        Object[] objArrJ = j(objArr);
        int i12 = i10 - 5;
        int i13 = iIndexSegment + 1;
        if (i13 <= iIndexSegment2) {
            while (true) {
                Object obj2 = objArrJ[iIndexSegment2];
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrJ[iIndexSegment2] = y((Object[]) obj2, i12, 0, cVar);
                if (iIndexSegment2 == i13) {
                    break;
                }
                iIndexSegment2--;
            }
        }
        Object obj3 = objArrJ[iIndexSegment];
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrJ[iIndexSegment] = y((Object[]) obj3, i12, i11, cVar);
        return objArrJ;
    }

    public final Object[] A(Object[] objArr, int i10) {
        if (!((i10 & 31) == 0)) {
            y1.throwIllegalArgumentException("invalid size");
        }
        if (i10 == 0) {
            this.f7998d = 0;
            return null;
        }
        int i11 = i10 - 1;
        while (true) {
            int i12 = this.f7998d;
            if ((i11 >> i12) != 0) {
                return n(objArr, i11, i12);
            }
            this.f7998d = i12 - 5;
            Object[] objArr2 = objArr[0];
            Intrinsics.checkNotNull(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr = objArr2;
        }
    }

    public final Object[] C(Object[] objArr, int i10, int i11, Object obj, c cVar) {
        int iIndexSegment = j.indexSegment(i11, i10);
        Object[] objArrJ = j(objArr);
        if (i10 != 0) {
            Object obj2 = objArrJ[iIndexSegment];
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrJ[iIndexSegment] = C((Object[]) obj2, i10 - 5, i11, obj, cVar);
            return objArrJ;
        }
        if (objArrJ != objArr) {
            ((AbstractList) this).modCount++;
        }
        cVar.setValue(objArrJ[iIndexSegment]);
        objArrJ[iIndexSegment] = obj;
        return objArrJ;
    }

    public final Object[] D(int i10, int i11, Object[][] objArr, int i12, Object[] objArr2) {
        if (this.f8000f == null) {
            throw new IllegalStateException("root is null");
        }
        ListIterator listIteratorI = i(B() >> 5);
        while (listIteratorI.previousIndex() != i10) {
            Object[] objArr3 = (Object[]) listIteratorI.previous();
            p.copyInto(objArr3, objArr2, 0, 32 - i11, 32);
            objArr2 = k(objArr3, i11);
            i12--;
            objArr[i12] = objArr2;
        }
        return (Object[]) listIteratorI.previous();
    }

    public final void E(Collection collection, int i10, Object[] objArr, int i11, Object[][] objArr2, int i12, Object[] objArr3) {
        Object[] objArrL;
        if (!(i12 >= 1)) {
            y1.throwIllegalArgumentException("requires at least one nullBuffer");
        }
        Object[] objArrJ = j(objArr);
        objArr2[0] = objArrJ;
        int i13 = i10 & 31;
        int size = ((i10 + collection.size()) - 1) & 31;
        int i14 = (i11 - i13) + size;
        if (i14 < 32) {
            p.copyInto(objArrJ, objArr3, size + 1, i13, i11);
        } else {
            int i15 = i14 - 31;
            if (i12 == 1) {
                objArrL = objArrJ;
            } else {
                objArrL = l();
                i12--;
                objArr2[i12] = objArrL;
            }
            int i16 = i11 - i15;
            p.copyInto(objArrJ, objArr3, 0, i16, i11);
            p.copyInto(objArrJ, objArrL, size + 1, i13, i16);
            objArr3 = objArrL;
        }
        Iterator it = collection.iterator();
        d(objArrJ, i13, it);
        for (int i17 = 1; i17 < i12; i17++) {
            objArr2[i17] = d(l(), 0, it);
        }
        d(objArr3, 0, it);
    }

    public final int F() {
        return G(size());
    }

    public final int G(int i10) {
        return i10 <= 32 ? i10 : i10 - j.rootSize(i10);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int iF = F();
        if (iF < 32) {
            Object[] objArrJ = j(this.f8001g);
            objArrJ[iF] = obj;
            this.f8001g = objArrJ;
            this.f8002h = size() + 1;
        } else {
            s(this.f8000f, this.f8001g, m(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(@NotNull Collection<Object> collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iF = F();
        Iterator<Object> it = collection.iterator();
        if (32 - iF >= collection.size()) {
            this.f8001g = d(j(this.f8001g), iF, it);
            this.f8002h = size() + collection.size();
        } else {
            int size = ((collection.size() + iF) - 1) / 32;
            Object[][] objArr = new Object[size][];
            objArr[0] = d(j(this.f8001g), iF, it);
            for (int i10 = 1; i10 < size; i10++) {
                objArr[i10] = d(l(), 0, it);
            }
            this.f8000f = r(this.f8000f, B(), objArr);
            this.f8001g = d(l(), 0, it);
            this.f8002h = size() + collection.size();
        }
        return true;
    }

    public final Object[] d(Object[] objArr, int i10, Iterator it) {
        while (i10 < 32 && it.hasNext()) {
            objArr[i10] = it.next();
            i10++;
        }
        return objArr;
    }

    public final void e(Collection collection, int i10, int i11, Object[][] objArr, int i12, Object[] objArr2) {
        Object[] objArr3;
        if (this.f8000f == null) {
            throw new IllegalStateException("root is null");
        }
        int i13 = i10 >> 5;
        Object[] objArrD = D(i13, i11, objArr, i12, objArr2);
        int iB = i12 - (((B() >> 5) - 1) - i13);
        if (iB < i12) {
            Object[] objArr4 = objArr[iB];
            Intrinsics.checkNotNull(objArr4);
            objArr3 = objArr4;
        } else {
            objArr3 = objArr2;
        }
        E(collection, i10, objArrD, 32, objArr, iB, objArr3);
    }

    public final void g(Object[] objArr, int i10, Object obj) {
        int iF = F();
        Object[] objArrJ = j(this.f8001g);
        if (iF < 32) {
            p.copyInto(this.f8001g, objArrJ, i10 + 1, i10, iF);
            objArrJ[i10] = obj;
            this.f8000f = objArr;
            this.f8001g = objArrJ;
            this.f8002h = size() + 1;
            return;
        }
        Object[] objArr2 = this.f8001g;
        Object obj2 = objArr2[31];
        p.copyInto(objArr2, objArrJ, i10 + 1, i10, 31);
        objArrJ[i10] = obj;
        s(objArr, objArrJ, m(obj2));
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        x3.d.checkElementIndex$runtime_release(i10, size());
        return c(i10)[i10 & 31];
    }

    public final int getModCount$runtime_release() {
        return ((AbstractList) this).modCount;
    }

    public final Object[] getRoot$runtime_release() {
        return this.f8000f;
    }

    public final int getRootShift$runtime_release() {
        return this.f7998d;
    }

    @Override // kotlin.collections.h
    public int getSize() {
        return this.f8002h;
    }

    @NotNull
    public final Object[] getTail$runtime_release() {
        return this.f8001g;
    }

    public final boolean h(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.f7999e;
    }

    public final ListIterator i(int i10) {
        Object[] objArr = this.f8000f;
        if (objArr == null) {
            throw new IllegalStateException("Invalid root");
        }
        int iB = B() >> 5;
        x3.d.checkPositionIndex$runtime_release(i10, iB);
        int i11 = this.f7998d;
        return i11 == 0 ? new g(objArr, i10) : new i(objArr, i10, iB, i11 / 5);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public Iterator<Object> iterator() {
        return listIterator();
    }

    public final Object[] j(Object[] objArr) {
        return objArr == null ? l() : h(objArr) ? objArr : p.copyInto$default(objArr, l(), 0, 0, kotlin.ranges.f.coerceAtMost(objArr.length, 32), 6, (Object) null);
    }

    public final Object[] k(Object[] objArr, int i10) {
        return h(objArr) ? p.copyInto(objArr, objArr, i10, 0, 32 - i10) : p.copyInto(objArr, l(), i10, 0, 32 - i10);
    }

    public final Object[] l() {
        Object[] objArr = new Object[33];
        objArr[32] = this.f7999e;
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public ListIterator<Object> listIterator() {
        return listIterator(0);
    }

    public final Object[] m(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.f7999e;
        return objArr;
    }

    public final Object[] n(Object[] objArr, int i10, int i11) {
        if (!(i11 >= 0)) {
            y1.throwIllegalArgumentException("shift should be positive");
        }
        if (i11 == 0) {
            return objArr;
        }
        int iIndexSegment = j.indexSegment(i10, i11);
        Object obj = objArr[iIndexSegment];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object objN = n((Object[]) obj, i10, i11 - 5);
        if (iIndexSegment < 31) {
            int i12 = iIndexSegment + 1;
            if (objArr[i12] != null) {
                if (h(objArr)) {
                    p.fill(objArr, (Object) null, i12, 32);
                }
                objArr = p.copyInto(objArr, l(), 0, 0, i12);
            }
        }
        if (objN == objArr[iIndexSegment]) {
            return objArr;
        }
        Object[] objArrJ = j(objArr);
        objArrJ[iIndexSegment] = objN;
        return objArrJ;
    }

    public final void p(Object[] objArr, int i10, int i11) {
        if (i11 == 0) {
            this.f8000f = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.f8001g = objArr;
            this.f8002h = i10;
            this.f7998d = i11;
            return;
        }
        c cVar = new c(null);
        Intrinsics.checkNotNull(objArr);
        Object[] objArrO = o(objArr, i11, i10, cVar);
        Intrinsics.checkNotNull(objArrO);
        Object value = cVar.getValue();
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        this.f8001g = (Object[]) value;
        this.f8002h = i10;
        if (objArrO[1] == null) {
            this.f8000f = (Object[]) objArrO[0];
            this.f7998d = i11 - 5;
        } else {
            this.f8000f = objArrO;
            this.f7998d = i11;
        }
    }

    public final Object[] q(Object[] objArr, int i10, int i11, Iterator it) {
        if (!it.hasNext()) {
            y1.throwIllegalArgumentException("invalid buffersIterator");
        }
        if (!(i11 >= 0)) {
            y1.throwIllegalArgumentException("negative shift");
        }
        if (i11 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrJ = j(objArr);
        int iIndexSegment = j.indexSegment(i10, i11);
        int i12 = i11 - 5;
        objArrJ[iIndexSegment] = q((Object[]) objArrJ[iIndexSegment], i10, i12, it);
        while (true) {
            iIndexSegment++;
            if (iIndexSegment >= 32 || !it.hasNext()) {
                break;
            }
            objArrJ[iIndexSegment] = q((Object[]) objArrJ[iIndexSegment], 0, i12, it);
        }
        return objArrJ;
    }

    public final Object[] r(Object[] objArr, int i10, Object[][] objArr2) {
        Iterator it = ArrayIteratorKt.iterator(objArr2);
        int i11 = i10 >> 5;
        int i12 = this.f7998d;
        Object[] objArrQ = i11 < (1 << i12) ? q(objArr, i10, i12, it) : j(objArr);
        while (it.hasNext()) {
            this.f7998d += 5;
            objArrQ = m(objArrQ);
            int i13 = this.f7998d;
            q(objArrQ, 1 << i13, i13, it);
        }
        return objArrQ;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(@NotNull final Collection<? extends Object> collection) {
        return removeAllWithPredicate(new Function1<Object, Boolean>() { // from class: androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder.removeAll.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(Object obj) {
                return Boolean.valueOf(collection.contains(obj));
            }
        });
    }

    public final boolean removeAllWithPredicate(@NotNull Function1<Object, Boolean> function1) {
        boolean zW = w(function1);
        if (zW) {
            ((AbstractList) this).modCount++;
        }
        return zW;
    }

    @Override // kotlin.collections.h
    public Object removeAt(int i10) {
        x3.d.checkElementIndex$runtime_release(i10, size());
        ((AbstractList) this).modCount++;
        int iB = B();
        if (i10 >= iB) {
            return z(this.f8000f, iB, this.f7998d, i10 - iB);
        }
        c cVar = new c(this.f8001g[0]);
        Object[] objArr = this.f8000f;
        Intrinsics.checkNotNull(objArr);
        z(y(objArr, this.f7998d, i10, cVar), iB, this.f7998d, 0);
        return cVar.getValue();
    }

    public final void s(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int size = size() >> 5;
        int i10 = this.f7998d;
        if (size > (1 << i10)) {
            this.f8000f = t(m(objArr), objArr2, this.f7998d + 5);
            this.f8001g = objArr3;
            this.f7998d += 5;
            this.f8002h = size() + 1;
            return;
        }
        if (objArr == null) {
            this.f8000f = objArr2;
            this.f8001g = objArr3;
            this.f8002h = size() + 1;
        } else {
            this.f8000f = t(objArr, objArr2, i10);
            this.f8001g = objArr3;
            this.f8002h = size() + 1;
        }
    }

    @Override // kotlin.collections.h, java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        x3.d.checkElementIndex$runtime_release(i10, size());
        if (B() > i10) {
            c cVar = new c(null);
            Object[] objArr = this.f8000f;
            Intrinsics.checkNotNull(objArr);
            this.f8000f = C(objArr, this.f7998d, i10, obj, cVar);
            return cVar.getValue();
        }
        Object[] objArrJ = j(this.f8001g);
        if (objArrJ != this.f8001g) {
            ((AbstractList) this).modCount++;
        }
        int i11 = i10 & 31;
        Object obj2 = objArrJ[i11];
        objArrJ[i11] = obj;
        this.f8001g = objArrJ;
        return obj2;
    }

    public final void setRootShift$runtime_release(int i10) {
        this.f7998d = i10;
    }

    public final Object[] t(Object[] objArr, Object[] objArr2, int i10) {
        int iIndexSegment = j.indexSegment(size() - 1, i10);
        Object[] objArrJ = j(objArr);
        if (i10 == 5) {
            objArrJ[iIndexSegment] = objArr2;
            return objArrJ;
        }
        objArrJ[iIndexSegment] = t((Object[]) objArrJ[iIndexSegment], objArr2, i10 - 5);
        return objArrJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int u(Function1 function1, Object[] objArr, int i10, int i11, c cVar, List list, List list2) {
        if (h(objArr)) {
            list.add(objArr);
        }
        Object value = cVar.getValue();
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr2 = (Object[]) value;
        Object[] objArrL = objArr2;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (!((Boolean) function1.invoke(obj)).booleanValue()) {
                if (i11 == 32) {
                    objArrL = !list.isEmpty() ? (Object[]) list.remove(list.size() - 1) : l();
                    i11 = 0;
                }
                objArrL[i11] = obj;
                i11++;
            }
        }
        cVar.setValue(objArrL);
        if (objArr2 != cVar.getValue()) {
            list2.add(objArr2);
        }
        return i11;
    }

    public final int v(Function1 function1, Object[] objArr, int i10, c cVar) {
        Object[] objArrJ = objArr;
        int i11 = i10;
        boolean z10 = false;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                if (!z10) {
                    objArrJ = j(objArr);
                    z10 = true;
                    i11 = i12;
                }
            } else if (z10) {
                objArrJ[i11] = obj;
                i11++;
            }
        }
        cVar.setValue(objArrJ);
        return i11;
    }

    public final int x(Function1 function1, int i10, c cVar) {
        int iV = v(function1, this.f8001g, i10, cVar);
        if (iV == i10) {
            x3.a.m6811assert(cVar.getValue() == this.f8001g);
            return i10;
        }
        Object value = cVar.getValue();
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) value;
        p.fill(objArr, (Object) null, iV, i10);
        this.f8001g = objArr;
        this.f8002h = size() - (i10 - iV);
        return iV;
    }

    public final Object z(Object[] objArr, int i10, int i11, int i12) {
        int size = size() - i10;
        x3.a.m6811assert(i12 < size);
        if (size == 1) {
            Object obj = this.f8001g[0];
            p(objArr, i10, i11);
            return obj;
        }
        Object[] objArr2 = this.f8001g;
        Object obj2 = objArr2[i12];
        Object[] objArrCopyInto = p.copyInto(objArr2, j(objArr2), i12, i12 + 1, size);
        objArrCopyInto[size - 1] = null;
        this.f8000f = objArr;
        this.f8001g = objArrCopyInto;
        this.f8002h = (i10 + size) - 1;
        this.f7998d = i11;
        return obj2;
    }

    @Override // s3.i.a, s3.g.a
    @NotNull
    public s3.i build() {
        s3.i dVar;
        if (this.f8000f == this.f7996b && this.f8001g == this.f7997c) {
            dVar = this.f7995a;
        } else {
            this.f7999e = new x3.e();
            Object[] objArr = this.f8000f;
            this.f7996b = objArr;
            Object[] objArr2 = this.f8001g;
            this.f7997c = objArr2;
            if (objArr != null) {
                Object[] objArr3 = this.f8000f;
                Intrinsics.checkNotNull(objArr3);
                dVar = new d(objArr3, this.f8001g, size(), this.f7998d);
            } else if (objArr2.length == 0) {
                dVar = j.persistentVectorOf();
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(this.f8001g, size());
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
                dVar = new h(objArrCopyOf);
            }
        }
        this.f7995a = dVar;
        return dVar;
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public ListIterator<Object> listIterator(int i10) {
        x3.d.checkPositionIndex$runtime_release(i10, size());
        return new f(this, i10);
    }

    @Override // kotlin.collections.h, java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        x3.d.checkPositionIndex$runtime_release(i10, size());
        if (i10 == size()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int iB = B();
        if (i10 >= iB) {
            g(this.f8000f, i10 - iB, obj);
            return;
        }
        c cVar = new c(null);
        Object[] objArr = this.f8000f;
        Intrinsics.checkNotNull(objArr);
        g(f(objArr, this.f7998d, i10, obj, cVar), 0, cVar.getValue());
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i10, @NotNull Collection<Object> collection) {
        PersistentVectorBuilder persistentVectorBuilder;
        Collection<Object> collection2;
        Object[] objArrCopyInto;
        Object[][] objArr;
        x3.d.checkPositionIndex$runtime_release(i10, size());
        if (i10 == size()) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i11 = (i10 >> 5) << 5;
        int size = (((size() - i11) + collection.size()) - 1) / 32;
        if (size == 0) {
            x3.a.m6811assert(i10 >= B());
            int i12 = i10 & 31;
            int size2 = ((i10 + collection.size()) - 1) & 31;
            Object[] objArr2 = this.f8001g;
            Object[] objArrCopyInto2 = p.copyInto(objArr2, j(objArr2), size2 + 1, i12, F());
            d(objArrCopyInto2, i12, collection.iterator());
            this.f8001g = objArrCopyInto2;
            this.f8002h = size() + collection.size();
            return true;
        }
        Object[][] objArr3 = new Object[size][];
        int iF = F();
        int iG = G(size() + collection.size());
        if (i10 >= B()) {
            objArrCopyInto = l();
            objArr = objArr3;
            persistentVectorBuilder = this;
            collection2 = collection;
            persistentVectorBuilder.E(collection2, i10, this.f8001g, iF, objArr, size, objArrCopyInto);
        } else {
            persistentVectorBuilder = this;
            collection2 = collection;
            if (iG > iF) {
                int i13 = iG - iF;
                Object[] objArrK = k(persistentVectorBuilder.f8001g, i13);
                persistentVectorBuilder.e(collection2, i10, i13, objArr3, size, objArrK);
                objArr = objArr3;
                objArrCopyInto = objArrK;
            } else {
                int i14 = iF - iG;
                objArrCopyInto = p.copyInto(persistentVectorBuilder.f8001g, l(), 0, i14, iF);
                int i15 = 32 - i14;
                Object[] objArrK2 = k(persistentVectorBuilder.f8001g, i15);
                int i16 = size - 1;
                objArr3[i16] = objArrK2;
                persistentVectorBuilder.e(collection2, i10, i15, objArr3, i16, objArrK2);
                collection2 = collection2;
                objArr = objArr3;
                persistentVectorBuilder = persistentVectorBuilder;
            }
        }
        persistentVectorBuilder.f8000f = r(persistentVectorBuilder.f8000f, i11, objArr);
        persistentVectorBuilder.f8001g = objArrCopyInto;
        persistentVectorBuilder.f8002h = size() + collection2.size();
        return true;
    }
}
