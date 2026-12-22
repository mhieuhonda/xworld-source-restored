package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet;

import java.util.Arrays;
import kotlin.Unit;
import kotlin.collections.z;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f8040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public x3.e f8041c;

    @NotNull
    public static final a Companion = new a(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f8038d = new e(0, new Object[0]);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final e getEMPTY$runtime_release() {
            return e.f8038d;
        }

        public a() {
        }
    }

    public e(int i10, @NotNull Object[] objArr, x3.e eVar) {
        this.f8039a = i10;
        this.f8040b = objArr;
        this.f8041c = eVar;
    }

    public final e a(int i10, Object obj) {
        return new e(i10 | this.f8039a, u3.a.a(this.f8040b, indexOfCellAt$runtime_release(i10), obj));
    }

    @NotNull
    public final e add(int i10, Object obj, int i11) {
        int iIndexSegment = 1 << u3.a.indexSegment(i10, i11);
        if (i(iIndexSegment)) {
            return a(iIndexSegment, obj);
        }
        int iIndexOfCellAt$runtime_release = indexOfCellAt$runtime_release(iIndexSegment);
        Object obj2 = this.f8040b[iIndexOfCellAt$runtime_release];
        if (obj2 instanceof e) {
            e eVarW = w(iIndexOfCellAt$runtime_release);
            e eVarC = i11 == 30 ? eVarW.c(obj) : eVarW.add(i10, obj, i11 + 5);
            if (eVarW != eVarC) {
                return y(iIndexOfCellAt$runtime_release, eVarC);
            }
        } else if (!Intrinsics.areEqual(obj, obj2)) {
            return l(iIndexOfCellAt$runtime_release, i10, obj, i11);
        }
        return this;
    }

    public final int b() {
        if (this.f8039a == 0) {
            return this.f8040b.length;
        }
        int iB = 0;
        for (Object obj : this.f8040b) {
            iB += obj instanceof e ? ((e) obj).b() : 1;
        }
        return iB;
    }

    public final e c(Object obj) {
        return d(obj) ? this : new e(0, u3.a.a(this.f8040b, 0, obj));
    }

    public final boolean contains(int i10, Object obj, int i11) {
        int iIndexSegment = 1 << u3.a.indexSegment(i10, i11);
        if (i(iIndexSegment)) {
            return false;
        }
        int iIndexOfCellAt$runtime_release = indexOfCellAt$runtime_release(iIndexSegment);
        Object obj2 = this.f8040b[iIndexOfCellAt$runtime_release];
        if (!(obj2 instanceof e)) {
            return Intrinsics.areEqual(obj, obj2);
        }
        e eVarW = w(iIndexOfCellAt$runtime_release);
        return i11 == 30 ? eVarW.d(obj) : eVarW.contains(i10, obj, i11 + 5);
    }

    public final boolean containsAll(@NotNull e eVar, int i10) {
        if (this == eVar) {
            return true;
        }
        if (i10 > 30) {
            for (Object obj : eVar.f8040b) {
                if (!z.contains(this.f8040b, obj)) {
                    return false;
                }
            }
            return true;
        }
        int i11 = this.f8039a;
        int i12 = eVar.f8039a;
        int i13 = i11 & i12;
        if (i13 != i12) {
            return false;
        }
        while (i13 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i13);
            int iIndexOfCellAt$runtime_release = indexOfCellAt$runtime_release(iLowestOneBit);
            int iIndexOfCellAt$runtime_release2 = eVar.indexOfCellAt$runtime_release(iLowestOneBit);
            Object obj2 = this.f8040b[iIndexOfCellAt$runtime_release];
            Object obj3 = eVar.f8040b[iIndexOfCellAt$runtime_release2];
            boolean z10 = obj2 instanceof e;
            boolean z11 = obj3 instanceof e;
            if (z10 && z11) {
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.containsAll$lambda$13>");
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.containsAll$lambda$13>");
                if (!((e) obj2).containsAll((e) obj3, i10 + 5)) {
                    return false;
                }
            } else if (z10) {
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.containsAll$lambda$13>");
                if (!((e) obj2).contains(obj3 != null ? obj3.hashCode() : 0, obj3, i10 + 5)) {
                    return false;
                }
            } else if (z11 || !Intrinsics.areEqual(obj2, obj3)) {
                return false;
            }
            i13 ^= iLowestOneBit;
        }
        return true;
    }

    public final boolean d(Object obj) {
        return z.contains(this.f8040b, obj);
    }

    public final e e(Object obj) {
        int iIndexOf = z.indexOf(this.f8040b, obj);
        return iIndexOf != -1 ? f(iIndexOf) : this;
    }

    public final e f(int i10) {
        return new e(0, u3.a.b(this.f8040b, i10));
    }

    public final Object g(int i10) {
        return this.f8040b[i10];
    }

    public final int getBitmap() {
        return this.f8039a;
    }

    @NotNull
    public final Object[] getBuffer() {
        return this.f8040b;
    }

    public final x3.e getOwnedBy() {
        return this.f8041c;
    }

    public final boolean h(e eVar) {
        if (this == eVar) {
            return true;
        }
        if (this.f8039a != eVar.f8039a) {
            return false;
        }
        int length = this.f8040b.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (this.f8040b[i10] != eVar.f8040b[i10]) {
                return false;
            }
        }
        return true;
    }

    public final boolean i(int i10) {
        return (i10 & this.f8039a) == 0;
    }

    public final int indexOfCellAt$runtime_release(int i10) {
        return Integer.bitCount((i10 - 1) & this.f8039a);
    }

    public final e j(int i10, Object obj, int i11, Object obj2, int i12, x3.e eVar) {
        if (i12 > 30) {
            return new e(0, new Object[]{obj, obj2}, eVar);
        }
        int iIndexSegment = u3.a.indexSegment(i10, i12);
        int iIndexSegment2 = u3.a.indexSegment(i11, i12);
        if (iIndexSegment != iIndexSegment2) {
            return new e((1 << iIndexSegment) | (1 << iIndexSegment2), iIndexSegment < iIndexSegment2 ? new Object[]{obj, obj2} : new Object[]{obj2, obj}, eVar);
        }
        return new e(1 << iIndexSegment, new Object[]{j(i10, obj, i11, obj2, i12 + 5, eVar)}, eVar);
    }

    public final e k(int i10, int i11, Object obj, int i12, x3.e eVar) {
        Object objG = g(i10);
        return j(objG != null ? objG.hashCode() : 0, objG, i11, obj, i12 + 5, eVar);
    }

    public final e l(int i10, int i11, Object obj, int i12) {
        Object[] objArr = this.f8040b;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i10] = k(i10, i11, obj, i12, null);
        return new e(this.f8039a, objArrCopyOf);
    }

    public final e m(int i10, Object obj, x3.e eVar) {
        int iIndexOfCellAt$runtime_release = indexOfCellAt$runtime_release(i10);
        if (this.f8041c != eVar) {
            return new e(i10 | this.f8039a, u3.a.a(this.f8040b, iIndexOfCellAt$runtime_release, obj), eVar);
        }
        this.f8040b = u3.a.a(this.f8040b, iIndexOfCellAt$runtime_release, obj);
        this.f8039a = i10 | this.f8039a;
        return this;
    }

    @NotNull
    public final e mutableAdd(int i10, Object obj, int i11, @NotNull b bVar) {
        int iIndexSegment = 1 << u3.a.indexSegment(i10, i11);
        if (i(iIndexSegment)) {
            bVar.setSize(bVar.size() + 1);
            return m(iIndexSegment, obj, bVar.getOwnership$runtime_release());
        }
        int iIndexOfCellAt$runtime_release = indexOfCellAt$runtime_release(iIndexSegment);
        Object obj2 = this.f8040b[iIndexOfCellAt$runtime_release];
        if (obj2 instanceof e) {
            e eVarW = w(iIndexOfCellAt$runtime_release);
            e eVarN = i11 == 30 ? eVarW.n(obj, bVar) : eVarW.mutableAdd(i10, obj, i11 + 5, bVar);
            if (eVarW != eVarN) {
                return v(iIndexOfCellAt$runtime_release, eVarN, bVar.getOwnership$runtime_release());
            }
        } else if (!Intrinsics.areEqual(obj, obj2)) {
            bVar.setSize(bVar.size() + 1);
            return t(iIndexOfCellAt$runtime_release, i10, obj, i11, bVar.getOwnership$runtime_release());
        }
        return this;
    }

    @NotNull
    public final e mutableAddAll(@NotNull e eVar, int i10, @NotNull x3.b bVar, @NotNull b bVar2) {
        Object objJ;
        Object[] objArr;
        if (this == eVar) {
            bVar.setCount(bVar.getCount() + b());
            return this;
        }
        if (i10 > 30) {
            return o(eVar, bVar, bVar2.getOwnership$runtime_release());
        }
        int i11 = this.f8039a;
        int i12 = eVar.f8039a | i11;
        e eVar2 = (i12 == i11 && Intrinsics.areEqual(this.f8041c, bVar2.getOwnership$runtime_release())) ? this : new e(i12, new Object[Integer.bitCount(i12)], bVar2.getOwnership$runtime_release());
        int i13 = i12;
        int i14 = 0;
        while (i13 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i13);
            int iIndexOfCellAt$runtime_release = indexOfCellAt$runtime_release(iLowestOneBit);
            int iIndexOfCellAt$runtime_release2 = eVar.indexOfCellAt$runtime_release(iLowestOneBit);
            Object[] objArr2 = eVar2.f8040b;
            if (i(iLowestOneBit)) {
                objJ = eVar.f8040b[iIndexOfCellAt$runtime_release2];
            } else if (eVar.i(iLowestOneBit)) {
                objJ = this.f8040b[iIndexOfCellAt$runtime_release];
            } else {
                objJ = this.f8040b[iIndexOfCellAt$runtime_release];
                Object obj = eVar.f8040b[iIndexOfCellAt$runtime_release2];
                boolean z10 = objJ instanceof e;
                boolean z11 = obj instanceof e;
                if (z10 && z11) {
                    Intrinsics.checkNotNull(objJ, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableAddAll$lambda$6>");
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableAddAll$lambda$6>");
                    objJ = ((e) objJ).mutableAddAll((e) obj, i10 + 5, bVar, bVar2);
                } else if (z10) {
                    Intrinsics.checkNotNull(objJ, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableAddAll$lambda$6>");
                    e eVar3 = (e) objJ;
                    int size = bVar2.size();
                    objJ = eVar3.mutableAdd(obj != null ? obj.hashCode() : 0, obj, i10 + 5, bVar2);
                    if (bVar2.size() == size) {
                        bVar.setCount(bVar.getCount() + 1);
                    }
                    Unit unit = Unit.INSTANCE;
                } else if (z11) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableAddAll$lambda$6>");
                    e eVar4 = (e) obj;
                    int size2 = bVar2.size();
                    objJ = eVar4.mutableAdd(objJ != null ? objJ.hashCode() : 0, objJ, i10 + 5, bVar2);
                    if (bVar2.size() == size2) {
                        bVar.setCount(bVar.getCount() + 1);
                    }
                    Unit unit2 = Unit.INSTANCE;
                } else if (Intrinsics.areEqual(objJ, obj)) {
                    bVar.setCount(bVar.getCount() + 1);
                    Unit unit3 = Unit.INSTANCE;
                } else {
                    objArr = objArr2;
                    objJ = j(objJ != null ? objJ.hashCode() : 0, objJ, obj != null ? obj.hashCode() : 0, obj, i10 + 5, bVar2.getOwnership$runtime_release());
                    objArr[i14] = objJ;
                    i14++;
                    i13 ^= iLowestOneBit;
                }
            }
            objArr = objArr2;
            objArr[i14] = objJ;
            i14++;
            i13 ^= iLowestOneBit;
        }
        return h(eVar2) ? this : eVar.h(eVar2) ? eVar : eVar2;
    }

    @NotNull
    public final e mutableRemove(int i10, Object obj, int i11, @NotNull b bVar) {
        int iIndexSegment = 1 << u3.a.indexSegment(i10, i11);
        if (!i(iIndexSegment)) {
            int iIndexOfCellAt$runtime_release = indexOfCellAt$runtime_release(iIndexSegment);
            Object obj2 = this.f8040b[iIndexOfCellAt$runtime_release];
            if (obj2 instanceof e) {
                e eVarW = w(iIndexOfCellAt$runtime_release);
                e eVarP = i11 == 30 ? eVarW.p(obj, bVar) : eVarW.mutableRemove(i10, obj, i11 + 5, bVar);
                if (this.f8041c == bVar.getOwnership$runtime_release() || eVarW != eVarP) {
                    return v(iIndexOfCellAt$runtime_release, eVarP, bVar.getOwnership$runtime_release());
                }
            } else if (Intrinsics.areEqual(obj, obj2)) {
                bVar.setSize(bVar.size() - 1);
                return u(iIndexOfCellAt$runtime_release, iIndexSegment, bVar.getOwnership$runtime_release());
            }
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mutableRemoveAll(@org.jetbrains.annotations.NotNull androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.e r18, int r19, @org.jetbrains.annotations.NotNull x3.b r20, @org.jetbrains.annotations.NotNull androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.b r21) {
        /*
            Method dump skipped, instruction units count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.e.mutableRemoveAll(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.e, int, x3.b, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.b):java.lang.Object");
    }

    public final Object mutableRetainAll(@NotNull e eVar, int i10, @NotNull x3.b bVar, @NotNull b bVar2) {
        if (this == eVar) {
            bVar.plusAssign(b());
            return this;
        }
        if (i10 > 30) {
            return s(eVar, bVar, bVar2.getOwnership$runtime_release());
        }
        int i11 = this.f8039a & eVar.f8039a;
        if (i11 == 0) {
            return f8038d;
        }
        e eVar2 = (Intrinsics.areEqual(this.f8041c, bVar2.getOwnership$runtime_release()) && i11 == this.f8039a) ? this : new e(i11, new Object[Integer.bitCount(i11)], bVar2.getOwnership$runtime_release());
        int i12 = i11;
        int i13 = 0;
        int i14 = 0;
        while (i12 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i12);
            int iIndexOfCellAt$runtime_release = indexOfCellAt$runtime_release(iLowestOneBit);
            int iIndexOfCellAt$runtime_release2 = eVar.indexOfCellAt$runtime_release(iLowestOneBit);
            Object objMutableRetainAll = this.f8040b[iIndexOfCellAt$runtime_release];
            Object obj = eVar.f8040b[iIndexOfCellAt$runtime_release2];
            boolean z10 = objMutableRetainAll instanceof e;
            boolean z11 = obj instanceof e;
            if (z10 && z11) {
                Intrinsics.checkNotNull(objMutableRetainAll, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableRetainAll$lambda$9$lambda$8>");
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableRetainAll$lambda$9$lambda$8>");
                objMutableRetainAll = ((e) objMutableRetainAll).mutableRetainAll((e) obj, i10 + 5, bVar, bVar2);
            } else if (z10) {
                Intrinsics.checkNotNull(objMutableRetainAll, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableRetainAll$lambda$9$lambda$8>");
                if (((e) objMutableRetainAll).contains(obj != null ? obj.hashCode() : 0, obj, i10 + 5)) {
                    bVar.plusAssign(1);
                    objMutableRetainAll = obj;
                } else {
                    objMutableRetainAll = f8038d;
                }
            } else if (z11) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableRetainAll$lambda$9$lambda$8>");
                if (((e) obj).contains(objMutableRetainAll != null ? objMutableRetainAll.hashCode() : 0, objMutableRetainAll, i10 + 5)) {
                    bVar.plusAssign(1);
                } else {
                    objMutableRetainAll = f8038d;
                }
            } else if (Intrinsics.areEqual(objMutableRetainAll, obj)) {
                bVar.plusAssign(1);
            } else {
                objMutableRetainAll = f8038d;
            }
            if (objMutableRetainAll != f8038d) {
                i13 |= iLowestOneBit;
            }
            eVar2.f8040b[i14] = objMutableRetainAll;
            i14++;
            i12 ^= iLowestOneBit;
        }
        int iBitCount = Integer.bitCount(i13);
        if (i13 == 0) {
            return f8038d;
        }
        if (i13 == i11) {
            return eVar2.h(this) ? this : eVar2.h(eVar) ? eVar : eVar2;
        }
        if (iBitCount == 1 && i10 != 0) {
            Object obj2 = eVar2.f8040b[eVar2.indexOfCellAt$runtime_release(i13)];
            return obj2 instanceof e ? new e(i13, new Object[]{obj2}, bVar2.getOwnership$runtime_release()) : obj2;
        }
        Object[] objArr = new Object[iBitCount];
        Object[] objArr2 = eVar2.f8040b;
        int i15 = 0;
        int i16 = 0;
        while (i15 < objArr2.length) {
            x3.a.m6811assert(i16 <= i15);
            if (objArr2[i15] != Companion.getEMPTY$runtime_release()) {
                objArr[i16] = objArr2[i15];
                i16++;
                x3.a.m6811assert(i16 <= iBitCount);
            }
            i15++;
        }
        return new e(i13, objArr, bVar2.getOwnership$runtime_release());
    }

    public final e n(Object obj, b bVar) {
        if (d(obj)) {
            return this;
        }
        bVar.setSize(bVar.size() + 1);
        if (this.f8041c != bVar.getOwnership$runtime_release()) {
            return new e(0, u3.a.a(this.f8040b, 0, obj), bVar.getOwnership$runtime_release());
        }
        this.f8040b = u3.a.a(this.f8040b, 0, obj);
        return this;
    }

    public final e o(e eVar, x3.b bVar, x3.e eVar2) {
        if (this == eVar) {
            bVar.plusAssign(this.f8040b.length);
            return this;
        }
        Object[] objArr = this.f8040b;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + eVar.f8040b.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        Object[] objArr2 = eVar.f8040b;
        int length = this.f8040b.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < objArr2.length) {
            x3.a.m6811assert(i11 <= i10);
            if (!d(objArr2[i10])) {
                objArrCopyOf[length + i11] = objArr2[i10];
                i11++;
                x3.a.m6811assert(length + i11 <= objArrCopyOf.length);
            }
            i10++;
        }
        int length2 = i11 + this.f8040b.length;
        bVar.plusAssign(objArrCopyOf.length - length2);
        if (length2 == this.f8040b.length) {
            return this;
        }
        if (length2 == eVar.f8040b.length) {
            return eVar;
        }
        if (length2 != objArrCopyOf.length) {
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, length2);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        }
        if (!Intrinsics.areEqual(this.f8041c, eVar2)) {
            return new e(0, objArrCopyOf, eVar2);
        }
        this.f8040b = objArrCopyOf;
        return this;
    }

    public final e p(Object obj, b bVar) {
        int iIndexOf = z.indexOf(this.f8040b, obj);
        if (iIndexOf == -1) {
            return this;
        }
        bVar.setSize(bVar.size() - 1);
        return r(iIndexOf, bVar.getOwnership$runtime_release());
    }

    public final Object q(e eVar, x3.b bVar, x3.e eVar2) {
        if (this == eVar) {
            bVar.plusAssign(this.f8040b.length);
            return f8038d;
        }
        Object[] objArr = Intrinsics.areEqual(eVar2, this.f8041c) ? this.f8040b : new Object[this.f8040b.length];
        Object[] objArr2 = this.f8040b;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i10 >= objArr2.length) {
                break;
            }
            x3.a.m6811assert(i11 <= i10);
            if (!eVar.d(objArr2[i10])) {
                objArr[i11] = objArr2[i10];
                i11++;
                x3.a.m6811assert(i11 <= objArr.length);
            }
            i10++;
        }
        bVar.plusAssign(this.f8040b.length - i11);
        if (i11 == 0) {
            return f8038d;
        }
        if (i11 == 1) {
            return objArr[0];
        }
        if (i11 == this.f8040b.length) {
            return this;
        }
        if (i11 == objArr.length) {
            return new e(0, objArr, eVar2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, i11);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        return new e(0, objArrCopyOf, eVar2);
    }

    public final e r(int i10, x3.e eVar) {
        if (this.f8041c != eVar) {
            return new e(0, u3.a.b(this.f8040b, i10), eVar);
        }
        this.f8040b = u3.a.b(this.f8040b, i10);
        return this;
    }

    @NotNull
    public final e remove(int i10, Object obj, int i11) {
        int iIndexSegment = 1 << u3.a.indexSegment(i10, i11);
        if (!i(iIndexSegment)) {
            int iIndexOfCellAt$runtime_release = indexOfCellAt$runtime_release(iIndexSegment);
            Object obj2 = this.f8040b[iIndexOfCellAt$runtime_release];
            if (obj2 instanceof e) {
                e eVarW = w(iIndexOfCellAt$runtime_release);
                e eVarE = i11 == 30 ? eVarW.e(obj) : eVarW.remove(i10, obj, i11 + 5);
                if (eVarW != eVarE) {
                    return y(iIndexOfCellAt$runtime_release, eVarE);
                }
            } else if (Intrinsics.areEqual(obj, obj2)) {
                return x(iIndexOfCellAt$runtime_release, iIndexSegment);
            }
        }
        return this;
    }

    public final Object s(e eVar, x3.b bVar, x3.e eVar2) {
        if (this == eVar) {
            bVar.plusAssign(this.f8040b.length);
            return this;
        }
        Object[] objArr = Intrinsics.areEqual(eVar2, this.f8041c) ? this.f8040b : new Object[Math.min(this.f8040b.length, eVar.f8040b.length)];
        Object[] objArr2 = this.f8040b;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i10 >= objArr2.length) {
                break;
            }
            x3.a.m6811assert(i11 <= i10);
            if (eVar.d(objArr2[i10])) {
                objArr[i11] = objArr2[i10];
                i11++;
                x3.a.m6811assert(i11 <= objArr.length);
            }
            i10++;
        }
        bVar.plusAssign(i11);
        if (i11 == 0) {
            return f8038d;
        }
        if (i11 == 1) {
            return objArr[0];
        }
        if (i11 == this.f8040b.length) {
            return this;
        }
        if (i11 == eVar.f8040b.length) {
            return eVar;
        }
        if (i11 == objArr.length) {
            return new e(0, objArr, eVar2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, i11);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        return new e(0, objArrCopyOf, eVar2);
    }

    public final void setBitmap(int i10) {
        this.f8039a = i10;
    }

    public final void setBuffer(@NotNull Object[] objArr) {
        this.f8040b = objArr;
    }

    public final void setOwnedBy(x3.e eVar) {
        this.f8041c = eVar;
    }

    public final e t(int i10, int i11, Object obj, int i12, x3.e eVar) {
        if (this.f8041c == eVar) {
            this.f8040b[i10] = k(i10, i11, obj, i12, eVar);
            return this;
        }
        Object[] objArr = this.f8040b;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i10] = k(i10, i11, obj, i12, eVar);
        return new e(this.f8039a, objArrCopyOf, eVar);
    }

    public final e u(int i10, int i11, x3.e eVar) {
        if (this.f8041c != eVar) {
            return new e(i11 ^ this.f8039a, u3.a.b(this.f8040b, i10), eVar);
        }
        this.f8040b = u3.a.b(this.f8040b, i10);
        this.f8039a ^= i11;
        return this;
    }

    public final e v(int i10, e eVar, x3.e eVar2) {
        Object[] objArr = eVar.f8040b;
        Object obj = eVar;
        if (objArr.length == 1) {
            Object obj2 = objArr[0];
            obj = eVar;
            if (!(obj2 instanceof e)) {
                if (this.f8040b.length == 1) {
                    eVar.f8039a = this.f8039a;
                    return eVar;
                }
                obj = obj2;
            }
        }
        if (this.f8041c == eVar2) {
            this.f8040b[i10] = obj;
            return this;
        }
        Object[] objArr2 = this.f8040b;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i10] = obj;
        return new e(this.f8039a, objArrCopyOf, eVar2);
    }

    public final e w(int i10) {
        Object obj = this.f8040b[i10];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode>");
        return (e) obj;
    }

    public final e x(int i10, int i11) {
        return new e(i11 ^ this.f8039a, u3.a.b(this.f8040b, i10));
    }

    public final e y(int i10, e eVar) {
        Object[] objArr = eVar.f8040b;
        Object obj = eVar;
        if (objArr.length == 1) {
            Object obj2 = objArr[0];
            obj = eVar;
            if (!(obj2 instanceof e)) {
                if (this.f8040b.length == 1) {
                    eVar.f8039a = this.f8039a;
                    return eVar;
                }
                obj = obj2;
            }
        }
        Object[] objArr2 = this.f8040b;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i10] = obj;
        return new e(this.f8039a, objArrCopyOf);
    }

    public e(int i10, @NotNull Object[] objArr) {
        this(i10, objArr, null);
    }
}
