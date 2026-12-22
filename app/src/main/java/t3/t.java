package t3;

import androidx.compose.runtime.y1;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f45895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f45896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x3.e f45897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f45898d;

    @NotNull
    public static final a Companion = new a(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final t f45894e = new t(0, 0, new Object[0]);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final t getEMPTY$runtime_release() {
            return t.f45894e;
        }

        public a() {
        }
    }

    public static final class b {
        public static final int $stable = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public t f45899a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f45900b;

        public b(@NotNull t tVar, int i10) {
            this.f45899a = tVar;
            this.f45900b = i10;
        }

        @NotNull
        public final t getNode() {
            return this.f45899a;
        }

        public final int getSizeDelta() {
            return this.f45900b;
        }

        @NotNull
        public final b replaceNode(@NotNull Function1<? super t, t> function1) {
            setNode(function1.invoke(getNode()));
            return this;
        }

        public final void setNode(@NotNull t tVar) {
            this.f45899a = tVar;
        }
    }

    public t(int i10, int i11, @NotNull Object[] objArr, x3.e eVar) {
        this.f45895a = i10;
        this.f45896b = i11;
        this.f45897c = eVar;
        this.f45898d = objArr;
    }

    public final t A(int i10, int i11, x3.e eVar) {
        Object[] objArr = this.f45898d;
        if (objArr.length == 1) {
            return null;
        }
        if (this.f45897c != eVar) {
            return new t(this.f45895a, i11 ^ this.f45896b, x.c(objArr, i10), eVar);
        }
        this.f45898d = x.c(objArr, i10);
        this.f45896b ^= i11;
        return this;
    }

    public final t B(t tVar, t tVar2, int i10, int i11, x3.e eVar) {
        return tVar2 == null ? A(i10, i11, eVar) : (this.f45897c == eVar || tVar != tVar2) ? C(i10, tVar2, eVar) : this;
    }

    public final t C(int i10, t tVar, x3.e eVar) {
        Object[] objArr = this.f45898d;
        if (objArr.length == 1 && tVar.f45898d.length == 2 && tVar.f45896b == 0) {
            tVar.f45895a = this.f45896b;
            return tVar;
        }
        if (this.f45897c == eVar) {
            objArr[i10] = tVar;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i10] = tVar;
        return new t(this.f45895a, this.f45896b, objArrCopyOf, eVar);
    }

    public final t D(int i10, Object obj, f fVar) {
        if (this.f45897c == fVar.getOwnership()) {
            this.f45898d[i10 + 1] = obj;
            return this;
        }
        fVar.setModCount$runtime_release(fVar.getModCount$runtime_release() + 1);
        Object[] objArr = this.f45898d;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i10 + 1] = obj;
        return new t(this.f45895a, this.f45896b, objArrCopyOf, fVar.getOwnership());
    }

    public final t E(int i10, int i11) {
        Object[] objArr = this.f45898d;
        if (objArr.length == 2) {
            return null;
        }
        return new t(i11 ^ this.f45895a, this.f45896b, x.b(objArr, i10));
    }

    public final t F(int i10, int i11) {
        Object[] objArr = this.f45898d;
        if (objArr.length == 1) {
            return null;
        }
        return new t(this.f45895a, i11 ^ this.f45896b, x.c(objArr, i10));
    }

    public final t G(t tVar, t tVar2, int i10, int i11) {
        return tVar2 == null ? F(i10, i11) : tVar != tVar2 ? H(i10, i11, tVar2) : this;
    }

    public final t H(int i10, int i11, t tVar) {
        Object[] objArr = tVar.f45898d;
        if (objArr.length != 2 || tVar.f45896b != 0) {
            Object[] objArr2 = this.f45898d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            objArrCopyOf[i10] = tVar;
            return new t(this.f45895a, this.f45896b, objArrCopyOf);
        }
        if (this.f45898d.length == 1) {
            tVar.f45895a = this.f45896b;
            return tVar;
        }
        return new t(this.f45895a ^ i11, i11 ^ this.f45896b, x.e(this.f45898d, i10, entryKeyIndex$runtime_release(i11), objArr[0], objArr[1]));
    }

    public final t I(int i10, Object obj) {
        Object[] objArr = this.f45898d;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i10 + 1] = obj;
        return new t(this.f45895a, this.f45896b, objArrCopyOf);
    }

    public final Object J(int i10) {
        return this.f45898d[i10 + 1];
    }

    public final void a(ub.p pVar, int i10, int i11) {
        pVar.invoke(this, Integer.valueOf(i11), Integer.valueOf(i10), Integer.valueOf(this.f45895a), Integer.valueOf(this.f45896b));
        int i12 = this.f45896b;
        while (i12 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i12);
            nodeAtIndex$runtime_release(nodeIndex$runtime_release(iLowestOneBit)).a(pVar, (Integer.numberOfTrailingZeros(iLowestOneBit) << i11) + i10, i11 + 5);
            i12 -= iLowestOneBit;
        }
    }

    public final void accept$runtime_release(@NotNull ub.p pVar) {
        a(pVar, 0, 0);
    }

    public final b b() {
        return new b(this, 1);
    }

    public final b c() {
        return new b(this, 0);
    }

    public final boolean containsKey(int i10, Object obj, int i11) {
        int iIndexSegment = 1 << x.indexSegment(i10, i11);
        if (hasEntryAt$runtime_release(iIndexSegment)) {
            return Intrinsics.areEqual(obj, o(entryKeyIndex$runtime_release(iIndexSegment)));
        }
        if (!m(iIndexSegment)) {
            return false;
        }
        t tVarNodeAtIndex$runtime_release = nodeAtIndex$runtime_release(nodeIndex$runtime_release(iIndexSegment));
        return i11 == 30 ? tVarNodeAtIndex$runtime_release.f(obj) : tVarNodeAtIndex$runtime_release.containsKey(i10, obj, i11 + 5);
    }

    public final Object[] d(int i10, int i11, int i12, Object obj, Object obj2, int i13, x3.e eVar) {
        Object objO = o(i10);
        return x.d(this.f45898d, i10, nodeIndex$runtime_release(i11) + 1, p(objO != null ? objO.hashCode() : 0, objO, J(i10), i12, obj, obj2, i13 + 5, eVar));
    }

    public final int e() {
        if (this.f45896b == 0) {
            return this.f45898d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.f45895a);
        int length = this.f45898d.length;
        for (int i10 = iBitCount * 2; i10 < length; i10++) {
            iBitCount += nodeAtIndex$runtime_release(i10).e();
        }
        return iBitCount;
    }

    public final int entryCount$runtime_release() {
        return Integer.bitCount(this.f45895a);
    }

    public final int entryKeyIndex$runtime_release(int i10) {
        return Integer.bitCount((i10 - 1) & this.f45895a) * 2;
    }

    public final boolean f(Object obj) {
        kotlin.ranges.c cVarStep = kotlin.ranges.f.step(kotlin.ranges.f.until(0, this.f45898d.length), 2);
        int first = cVarStep.getFirst();
        int last = cVarStep.getLast();
        int step = cVarStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (!Intrinsics.areEqual(obj, this.f45898d[first])) {
                if (first != last) {
                    first += step;
                }
            }
            return true;
        }
        return false;
    }

    public final Object g(Object obj) {
        kotlin.ranges.c cVarStep = kotlin.ranges.f.step(kotlin.ranges.f.until(0, this.f45898d.length), 2);
        int first = cVarStep.getFirst();
        int last = cVarStep.getLast();
        int step = cVarStep.getStep();
        if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
            return null;
        }
        while (!Intrinsics.areEqual(obj, o(first))) {
            if (first == last) {
                return null;
            }
            first += step;
        }
        return J(first);
    }

    public final Object get(int i10, Object obj, int i11) {
        int iIndexSegment = 1 << x.indexSegment(i10, i11);
        if (hasEntryAt$runtime_release(iIndexSegment)) {
            int iEntryKeyIndex$runtime_release = entryKeyIndex$runtime_release(iIndexSegment);
            if (Intrinsics.areEqual(obj, o(iEntryKeyIndex$runtime_release))) {
                return J(iEntryKeyIndex$runtime_release);
            }
            return null;
        }
        if (!m(iIndexSegment)) {
            return null;
        }
        t tVarNodeAtIndex$runtime_release = nodeAtIndex$runtime_release(nodeIndex$runtime_release(iIndexSegment));
        return i11 == 30 ? tVarNodeAtIndex$runtime_release.g(obj) : tVarNodeAtIndex$runtime_release.get(i10, obj, i11 + 5);
    }

    @NotNull
    public final Object[] getBuffer$runtime_release() {
        return this.f45898d;
    }

    public final b h(Object obj, Object obj2) {
        kotlin.ranges.c cVarStep = kotlin.ranges.f.step(kotlin.ranges.f.until(0, this.f45898d.length), 2);
        int first = cVarStep.getFirst();
        int last = cVarStep.getLast();
        int step = cVarStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (!Intrinsics.areEqual(obj, o(first))) {
                if (first != last) {
                    first += step;
                }
            }
            if (obj2 == J(first)) {
                return null;
            }
            Object[] objArr = this.f45898d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
            objArrCopyOf[first + 1] = obj2;
            return new t(0, 0, objArrCopyOf).c();
        }
        return new t(0, 0, x.a(this.f45898d, 0, obj, obj2)).b();
    }

    public final boolean hasEntryAt$runtime_release(int i10) {
        return (i10 & this.f45895a) != 0;
    }

    public final t i(Object obj) {
        kotlin.ranges.c cVarStep = kotlin.ranges.f.step(kotlin.ranges.f.until(0, this.f45898d.length), 2);
        int first = cVarStep.getFirst();
        int last = cVarStep.getLast();
        int step = cVarStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (!Intrinsics.areEqual(obj, o(first))) {
                if (first != last) {
                    first += step;
                }
            }
            return k(first);
        }
        return this;
    }

    public final t j(Object obj, Object obj2) {
        kotlin.ranges.c cVarStep = kotlin.ranges.f.step(kotlin.ranges.f.until(0, this.f45898d.length), 2);
        int first = cVarStep.getFirst();
        int last = cVarStep.getLast();
        int step = cVarStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                if (!Intrinsics.areEqual(obj, o(first)) || !Intrinsics.areEqual(obj2, J(first))) {
                    if (first == last) {
                        break;
                    }
                    first += step;
                } else {
                    return k(first);
                }
            }
        }
        return this;
    }

    public final t k(int i10) {
        Object[] objArr = this.f45898d;
        if (objArr.length == 2) {
            return null;
        }
        return new t(0, 0, x.b(objArr, i10));
    }

    public final boolean l(t tVar) {
        if (this == tVar) {
            return true;
        }
        if (this.f45896b != tVar.f45896b || this.f45895a != tVar.f45895a) {
            return false;
        }
        int length = this.f45898d.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (this.f45898d[i10] != tVar.f45898d[i10]) {
                return false;
            }
        }
        return true;
    }

    public final boolean m(int i10) {
        return (i10 & this.f45896b) != 0;
    }

    @NotNull
    public final t mutablePut(int i10, Object obj, Object obj2, int i11, @NotNull f fVar) {
        f fVar2;
        t tVarMutablePut;
        int iIndexSegment = 1 << x.indexSegment(i10, i11);
        if (hasEntryAt$runtime_release(iIndexSegment)) {
            int iEntryKeyIndex$runtime_release = entryKeyIndex$runtime_release(iIndexSegment);
            if (Intrinsics.areEqual(obj, o(iEntryKeyIndex$runtime_release))) {
                fVar.setOperationResult$runtime_release(J(iEntryKeyIndex$runtime_release));
                return J(iEntryKeyIndex$runtime_release) == obj2 ? this : D(iEntryKeyIndex$runtime_release, obj2, fVar);
            }
            fVar.setSize(fVar.size() + 1);
            return x(iEntryKeyIndex$runtime_release, iIndexSegment, i10, obj, obj2, i11, fVar.getOwnership());
        }
        if (!m(iIndexSegment)) {
            fVar.setSize(fVar.size() + 1);
            return w(iIndexSegment, obj, obj2, fVar.getOwnership());
        }
        int iNodeIndex$runtime_release = nodeIndex$runtime_release(iIndexSegment);
        t tVarNodeAtIndex$runtime_release = nodeAtIndex$runtime_release(iNodeIndex$runtime_release);
        if (i11 == 30) {
            tVarMutablePut = tVarNodeAtIndex$runtime_release.r(obj, obj2, fVar);
            fVar2 = fVar;
        } else {
            fVar2 = fVar;
            tVarMutablePut = tVarNodeAtIndex$runtime_release.mutablePut(i10, obj, obj2, i11 + 5, fVar2);
        }
        return tVarNodeAtIndex$runtime_release == tVarMutablePut ? this : C(iNodeIndex$runtime_release, tVarMutablePut, fVar2.getOwnership());
    }

    @NotNull
    public final t mutablePutAll(@NotNull t tVar, int i10, @NotNull x3.b bVar, @NotNull f fVar) {
        if (this == tVar) {
            bVar.plusAssign(e());
            return this;
        }
        int i11 = i10;
        if (i11 > 30) {
            return s(tVar, bVar, fVar.getOwnership());
        }
        int i12 = this.f45896b | tVar.f45896b;
        int i13 = this.f45895a;
        int i14 = tVar.f45895a;
        int i15 = (i13 ^ i14) & (~i12);
        int i16 = i13 & i14;
        while (i16 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i16);
            if (Intrinsics.areEqual(o(entryKeyIndex$runtime_release(iLowestOneBit)), tVar.o(tVar.entryKeyIndex$runtime_release(iLowestOneBit)))) {
                i15 |= iLowestOneBit;
            } else {
                i12 |= iLowestOneBit;
            }
            i16 ^= iLowestOneBit;
        }
        int i17 = 0;
        if (!((i12 & i15) == 0)) {
            y1.throwIllegalStateException("Check failed.");
        }
        t tVar2 = (Intrinsics.areEqual(this.f45897c, fVar.getOwnership()) && this.f45895a == i15 && this.f45896b == i12) ? this : new t(i15, i12, new Object[(Integer.bitCount(i15) * 2) + Integer.bitCount(i12)]);
        int i18 = i12;
        int i19 = 0;
        while (i18 != 0) {
            int iLowestOneBit2 = Integer.lowestOneBit(i18);
            Object[] objArr = tVar2.f45898d;
            objArr[(objArr.length - 1) - i19] = y(tVar, iLowestOneBit2, i11, bVar, fVar);
            i19++;
            i18 ^= iLowestOneBit2;
            i11 = i10;
        }
        while (i15 != 0) {
            int iLowestOneBit3 = Integer.lowestOneBit(i15);
            int i20 = i17 * 2;
            if (tVar.hasEntryAt$runtime_release(iLowestOneBit3)) {
                int iEntryKeyIndex$runtime_release = tVar.entryKeyIndex$runtime_release(iLowestOneBit3);
                tVar2.f45898d[i20] = tVar.o(iEntryKeyIndex$runtime_release);
                tVar2.f45898d[i20 + 1] = tVar.J(iEntryKeyIndex$runtime_release);
                if (hasEntryAt$runtime_release(iLowestOneBit3)) {
                    bVar.setCount(bVar.getCount() + 1);
                }
            } else {
                int iEntryKeyIndex$runtime_release2 = entryKeyIndex$runtime_release(iLowestOneBit3);
                tVar2.f45898d[i20] = o(iEntryKeyIndex$runtime_release2);
                tVar2.f45898d[i20 + 1] = J(iEntryKeyIndex$runtime_release2);
            }
            i17++;
            i15 ^= iLowestOneBit3;
        }
        return l(tVar2) ? this : tVar.l(tVar2) ? tVar : tVar2;
    }

    public final t mutableRemove(int i10, Object obj, int i11, @NotNull f fVar) {
        int iIndexSegment = 1 << x.indexSegment(i10, i11);
        if (hasEntryAt$runtime_release(iIndexSegment)) {
            int iEntryKeyIndex$runtime_release = entryKeyIndex$runtime_release(iIndexSegment);
            if (Intrinsics.areEqual(obj, o(iEntryKeyIndex$runtime_release))) {
                return z(iEntryKeyIndex$runtime_release, iIndexSegment, fVar);
            }
        } else if (m(iIndexSegment)) {
            int iNodeIndex$runtime_release = nodeIndex$runtime_release(iIndexSegment);
            t tVarNodeAtIndex$runtime_release = nodeAtIndex$runtime_release(iNodeIndex$runtime_release);
            return B(tVarNodeAtIndex$runtime_release, i11 == 30 ? tVarNodeAtIndex$runtime_release.u(obj, fVar) : tVarNodeAtIndex$runtime_release.mutableRemove(i10, obj, i11 + 5, fVar), iNodeIndex$runtime_release, iIndexSegment, fVar.getOwnership());
        }
        return this;
    }

    public final t n(int i10, Object obj, Object obj2) {
        return new t(i10 | this.f45895a, this.f45896b, x.a(this.f45898d, entryKeyIndex$runtime_release(i10), obj, obj2));
    }

    @NotNull
    public final t nodeAtIndex$runtime_release(int i10) {
        Object obj = this.f45898d[i10];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (t) obj;
    }

    public final int nodeIndex$runtime_release(int i10) {
        return (this.f45898d.length - 1) - Integer.bitCount((i10 - 1) & this.f45896b);
    }

    public final Object o(int i10) {
        return this.f45898d[i10];
    }

    public final t p(int i10, Object obj, Object obj2, int i11, Object obj3, Object obj4, int i12, x3.e eVar) {
        if (i12 > 30) {
            return new t(0, 0, new Object[]{obj, obj2, obj3, obj4}, eVar);
        }
        int iIndexSegment = x.indexSegment(i10, i12);
        int iIndexSegment2 = x.indexSegment(i11, i12);
        if (iIndexSegment != iIndexSegment2) {
            return new t((1 << iIndexSegment) | (1 << iIndexSegment2), 0, iIndexSegment < iIndexSegment2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, eVar);
        }
        return new t(0, 1 << iIndexSegment, new Object[]{p(i10, obj, obj2, i11, obj3, obj4, i12 + 5, eVar)}, eVar);
    }

    public final b put(int i10, Object obj, Object obj2, int i11) {
        b bVarPut;
        int iIndexSegment = 1 << x.indexSegment(i10, i11);
        if (hasEntryAt$runtime_release(iIndexSegment)) {
            int iEntryKeyIndex$runtime_release = entryKeyIndex$runtime_release(iIndexSegment);
            if (!Intrinsics.areEqual(obj, o(iEntryKeyIndex$runtime_release))) {
                return q(iEntryKeyIndex$runtime_release, iIndexSegment, i10, obj, obj2, i11).b();
            }
            if (J(iEntryKeyIndex$runtime_release) == obj2) {
                return null;
            }
            return I(iEntryKeyIndex$runtime_release, obj2).c();
        }
        if (!m(iIndexSegment)) {
            return n(iIndexSegment, obj, obj2).b();
        }
        int iNodeIndex$runtime_release = nodeIndex$runtime_release(iIndexSegment);
        t tVarNodeAtIndex$runtime_release = nodeAtIndex$runtime_release(iNodeIndex$runtime_release);
        if (i11 == 30) {
            bVarPut = tVarNodeAtIndex$runtime_release.h(obj, obj2);
            if (bVarPut == null) {
                return null;
            }
        } else {
            bVarPut = tVarNodeAtIndex$runtime_release.put(i10, obj, obj2, i11 + 5);
            if (bVarPut == null) {
                return null;
            }
        }
        bVarPut.setNode(H(iNodeIndex$runtime_release, iIndexSegment, bVarPut.getNode()));
        return bVarPut;
    }

    public final t q(int i10, int i11, int i12, Object obj, Object obj2, int i13) {
        return new t(this.f45895a ^ i11, this.f45896b | i11, d(i10, i11, i12, obj, obj2, i13, null));
    }

    public final t r(Object obj, Object obj2, f fVar) {
        kotlin.ranges.c cVarStep = kotlin.ranges.f.step(kotlin.ranges.f.until(0, this.f45898d.length), 2);
        int first = cVarStep.getFirst();
        int last = cVarStep.getLast();
        int step = cVarStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (!Intrinsics.areEqual(obj, o(first))) {
                if (first != last) {
                    first += step;
                }
            }
            fVar.setOperationResult$runtime_release(J(first));
            if (this.f45897c == fVar.getOwnership()) {
                this.f45898d[first + 1] = obj2;
                return this;
            }
            fVar.setModCount$runtime_release(fVar.getModCount$runtime_release() + 1);
            Object[] objArr = this.f45898d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
            objArrCopyOf[first + 1] = obj2;
            return new t(0, 0, objArrCopyOf, fVar.getOwnership());
        }
        fVar.setSize(fVar.size() + 1);
        return new t(0, 0, x.a(this.f45898d, 0, obj, obj2), fVar.getOwnership());
    }

    public final t remove(int i10, Object obj, int i11) {
        int iIndexSegment = 1 << x.indexSegment(i10, i11);
        if (hasEntryAt$runtime_release(iIndexSegment)) {
            int iEntryKeyIndex$runtime_release = entryKeyIndex$runtime_release(iIndexSegment);
            if (Intrinsics.areEqual(obj, o(iEntryKeyIndex$runtime_release))) {
                return E(iEntryKeyIndex$runtime_release, iIndexSegment);
            }
        } else if (m(iIndexSegment)) {
            int iNodeIndex$runtime_release = nodeIndex$runtime_release(iIndexSegment);
            t tVarNodeAtIndex$runtime_release = nodeAtIndex$runtime_release(iNodeIndex$runtime_release);
            return G(tVarNodeAtIndex$runtime_release, i11 == 30 ? tVarNodeAtIndex$runtime_release.i(obj) : tVarNodeAtIndex$runtime_release.remove(i10, obj, i11 + 5), iNodeIndex$runtime_release, iIndexSegment);
        }
        return this;
    }

    public final t s(t tVar, x3.b bVar, x3.e eVar) {
        x3.a.m6811assert(this.f45896b == 0);
        x3.a.m6811assert(this.f45895a == 0);
        x3.a.m6811assert(tVar.f45896b == 0);
        x3.a.m6811assert(tVar.f45895a == 0);
        Object[] objArr = this.f45898d;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + tVar.f45898d.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        int length = this.f45898d.length;
        kotlin.ranges.c cVarStep = kotlin.ranges.f.step(kotlin.ranges.f.until(0, tVar.f45898d.length), 2);
        int first = cVarStep.getFirst();
        int last = cVarStep.getLast();
        int step = cVarStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                if (f(tVar.f45898d[first])) {
                    bVar.setCount(bVar.getCount() + 1);
                } else {
                    Object[] objArr2 = tVar.f45898d;
                    objArrCopyOf[length] = objArr2[first];
                    objArrCopyOf[length + 1] = objArr2[first + 1];
                    length += 2;
                }
                if (first == last) {
                    break;
                }
                first += step;
            }
        }
        if (length == this.f45898d.length) {
            return this;
        }
        if (length == tVar.f45898d.length) {
            return tVar;
        }
        if (length == objArrCopyOf.length) {
            return new t(0, 0, objArrCopyOf, eVar);
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf2, "copyOf(this, newSize)");
        return new t(0, 0, objArrCopyOf2, eVar);
    }

    public final t t(Object obj, Object obj2, f fVar) {
        kotlin.ranges.c cVarStep = kotlin.ranges.f.step(kotlin.ranges.f.until(0, this.f45898d.length), 2);
        int first = cVarStep.getFirst();
        int last = cVarStep.getLast();
        int step = cVarStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                if (!Intrinsics.areEqual(obj, o(first)) || !Intrinsics.areEqual(obj2, J(first))) {
                    if (first == last) {
                        break;
                    }
                    first += step;
                } else {
                    return v(first, fVar);
                }
            }
        }
        return this;
    }

    public final t u(Object obj, f fVar) {
        kotlin.ranges.c cVarStep = kotlin.ranges.f.step(kotlin.ranges.f.until(0, this.f45898d.length), 2);
        int first = cVarStep.getFirst();
        int last = cVarStep.getLast();
        int step = cVarStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (!Intrinsics.areEqual(obj, o(first))) {
                if (first != last) {
                    first += step;
                }
            }
            return v(first, fVar);
        }
        return this;
    }

    public final t v(int i10, f fVar) {
        fVar.setSize(fVar.size() - 1);
        fVar.setOperationResult$runtime_release(J(i10));
        if (this.f45898d.length == 2) {
            return null;
        }
        if (this.f45897c != fVar.getOwnership()) {
            return new t(0, 0, x.b(this.f45898d, i10), fVar.getOwnership());
        }
        this.f45898d = x.b(this.f45898d, i10);
        return this;
    }

    public final t w(int i10, Object obj, Object obj2, x3.e eVar) {
        int iEntryKeyIndex$runtime_release = entryKeyIndex$runtime_release(i10);
        if (this.f45897c != eVar) {
            return new t(i10 | this.f45895a, this.f45896b, x.a(this.f45898d, iEntryKeyIndex$runtime_release, obj, obj2), eVar);
        }
        this.f45898d = x.a(this.f45898d, iEntryKeyIndex$runtime_release, obj, obj2);
        this.f45895a = i10 | this.f45895a;
        return this;
    }

    public final t x(int i10, int i11, int i12, Object obj, Object obj2, int i13, x3.e eVar) {
        if (this.f45897c != eVar) {
            return new t(this.f45895a ^ i11, i11 | this.f45896b, d(i10, i11, i12, obj, obj2, i13, eVar), eVar);
        }
        this.f45898d = d(i10, i11, i12, obj, obj2, i13, eVar);
        this.f45895a ^= i11;
        this.f45896b |= i11;
        return this;
    }

    public final t y(t tVar, int i10, int i11, x3.b bVar, f fVar) {
        if (m(i10)) {
            t tVarNodeAtIndex$runtime_release = nodeAtIndex$runtime_release(nodeIndex$runtime_release(i10));
            if (tVar.m(i10)) {
                return tVarNodeAtIndex$runtime_release.mutablePutAll(tVar.nodeAtIndex$runtime_release(tVar.nodeIndex$runtime_release(i10)), i11 + 5, bVar, fVar);
            }
            if (!tVar.hasEntryAt$runtime_release(i10)) {
                return tVarNodeAtIndex$runtime_release;
            }
            int iEntryKeyIndex$runtime_release = tVar.entryKeyIndex$runtime_release(i10);
            Object objO = tVar.o(iEntryKeyIndex$runtime_release);
            Object objJ = tVar.J(iEntryKeyIndex$runtime_release);
            int size = fVar.size();
            t tVarMutablePut = tVarNodeAtIndex$runtime_release.mutablePut(objO != null ? objO.hashCode() : 0, objO, objJ, i11 + 5, fVar);
            if (fVar.size() == size) {
                bVar.setCount(bVar.getCount() + 1);
            }
            return tVarMutablePut;
        }
        if (!tVar.m(i10)) {
            int iEntryKeyIndex$runtime_release2 = entryKeyIndex$runtime_release(i10);
            Object objO2 = o(iEntryKeyIndex$runtime_release2);
            Object objJ2 = J(iEntryKeyIndex$runtime_release2);
            int iEntryKeyIndex$runtime_release3 = tVar.entryKeyIndex$runtime_release(i10);
            Object objO3 = tVar.o(iEntryKeyIndex$runtime_release3);
            return p(objO2 != null ? objO2.hashCode() : 0, objO2, objJ2, objO3 != null ? objO3.hashCode() : 0, objO3, tVar.J(iEntryKeyIndex$runtime_release3), i11 + 5, fVar.getOwnership());
        }
        t tVarNodeAtIndex$runtime_release2 = tVar.nodeAtIndex$runtime_release(tVar.nodeIndex$runtime_release(i10));
        if (!hasEntryAt$runtime_release(i10)) {
            return tVarNodeAtIndex$runtime_release2;
        }
        int iEntryKeyIndex$runtime_release4 = entryKeyIndex$runtime_release(i10);
        Object objO4 = o(iEntryKeyIndex$runtime_release4);
        int i12 = i11 + 5;
        if (!tVarNodeAtIndex$runtime_release2.containsKey(objO4 != null ? objO4.hashCode() : 0, objO4, i12)) {
            return tVarNodeAtIndex$runtime_release2.mutablePut(objO4 != null ? objO4.hashCode() : 0, objO4, J(iEntryKeyIndex$runtime_release4), i12, fVar);
        }
        bVar.setCount(bVar.getCount() + 1);
        return tVarNodeAtIndex$runtime_release2;
    }

    public final t z(int i10, int i11, f fVar) {
        fVar.setSize(fVar.size() - 1);
        fVar.setOperationResult$runtime_release(J(i10));
        if (this.f45898d.length == 2) {
            return null;
        }
        if (this.f45897c != fVar.getOwnership()) {
            return new t(i11 ^ this.f45895a, this.f45896b, x.b(this.f45898d, i10), fVar.getOwnership());
        }
        this.f45898d = x.b(this.f45898d, i10);
        this.f45895a ^= i11;
        return this;
    }

    public t(int i10, int i11, @NotNull Object[] objArr) {
        this(i10, i11, objArr, null);
    }

    public final t mutableRemove(int i10, Object obj, Object obj2, int i11, @NotNull f fVar) {
        t tVarMutableRemove;
        int iIndexSegment = 1 << x.indexSegment(i10, i11);
        if (hasEntryAt$runtime_release(iIndexSegment)) {
            int iEntryKeyIndex$runtime_release = entryKeyIndex$runtime_release(iIndexSegment);
            if (Intrinsics.areEqual(obj, o(iEntryKeyIndex$runtime_release)) && Intrinsics.areEqual(obj2, J(iEntryKeyIndex$runtime_release))) {
                return z(iEntryKeyIndex$runtime_release, iIndexSegment, fVar);
            }
        } else if (m(iIndexSegment)) {
            int iNodeIndex$runtime_release = nodeIndex$runtime_release(iIndexSegment);
            t tVarNodeAtIndex$runtime_release = nodeAtIndex$runtime_release(iNodeIndex$runtime_release);
            if (i11 == 30) {
                tVarMutableRemove = tVarNodeAtIndex$runtime_release.t(obj, obj2, fVar);
            } else {
                tVarMutableRemove = tVarNodeAtIndex$runtime_release.mutableRemove(i10, obj, obj2, i11 + 5, fVar);
            }
            return B(tVarNodeAtIndex$runtime_release, tVarMutableRemove, iNodeIndex$runtime_release, iIndexSegment, fVar.getOwnership());
        }
        return this;
    }

    public final t remove(int i10, Object obj, Object obj2, int i11) {
        t tVarRemove;
        int iIndexSegment = 1 << x.indexSegment(i10, i11);
        if (hasEntryAt$runtime_release(iIndexSegment)) {
            int iEntryKeyIndex$runtime_release = entryKeyIndex$runtime_release(iIndexSegment);
            if (Intrinsics.areEqual(obj, o(iEntryKeyIndex$runtime_release)) && Intrinsics.areEqual(obj2, J(iEntryKeyIndex$runtime_release))) {
                return E(iEntryKeyIndex$runtime_release, iIndexSegment);
            }
        } else if (m(iIndexSegment)) {
            int iNodeIndex$runtime_release = nodeIndex$runtime_release(iIndexSegment);
            t tVarNodeAtIndex$runtime_release = nodeAtIndex$runtime_release(iNodeIndex$runtime_release);
            if (i11 == 30) {
                tVarRemove = tVarNodeAtIndex$runtime_release.j(obj, obj2);
            } else {
                tVarRemove = tVarNodeAtIndex$runtime_release.remove(i10, obj, obj2, i11 + 5);
            }
            return G(tVarNodeAtIndex$runtime_release, tVarRemove, iNodeIndex$runtime_release, iIndexSegment);
        }
        return this;
    }
}
