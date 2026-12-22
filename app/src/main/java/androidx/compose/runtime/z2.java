package androidx.compose.runtime;

import androidx.compose.runtime.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class z2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w2 f8383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f8384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f8385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f8386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HashMap f8387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.collection.a0 f8388f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8389g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8390h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8391i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f8392j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8393k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8394l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f8395m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f8396n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f8397o;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8401s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f8402t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f8404v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public b2 f8405w;

    @NotNull
    public static final a Companion = new a(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final u0 f8398p = new u0();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final u0 f8399q = new u0();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final u0 f8400r = new u0();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f8403u = -1;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ List b(a aVar, z2 z2Var, int i10, z2 z2Var2, boolean z10, boolean z11, boolean z12, int i11, Object obj) {
            if ((i11 & 32) != 0) {
                z12 = true;
            }
            return aVar.a(z2Var, i10, z2Var2, z10, z11, z12);
        }

        public final List a(z2 z2Var, int i10, z2 z2Var2, boolean z10, boolean z11, boolean z12) {
            boolean zB;
            List listEmptyList;
            int i11;
            int iGroupSize = z2Var.groupSize(i10);
            int i12 = i10 + iGroupSize;
            int iG = z2Var.g(i10);
            int iG2 = z2Var.g(i12);
            int i13 = iG2 - iG;
            boolean zD = z2Var.d(i10);
            z2Var2.q(iGroupSize);
            z2Var2.r(i13, z2Var2.getCurrentGroup());
            if (z2Var.f8389g < i12) {
                z2Var.t(i12);
            }
            if (z2Var.f8393k < iG2) {
                z2Var.u(iG2, i12);
            }
            int[] iArr = z2Var2.f8384b;
            int currentGroup = z2Var2.getCurrentGroup();
            kotlin.collections.p.copyInto(z2Var.f8384b, iArr, currentGroup * 5, i10 * 5, i12 * 5);
            Object[] objArr = z2Var2.f8385c;
            int i14 = z2Var2.f8391i;
            kotlin.collections.p.copyInto(z2Var.f8385c, objArr, i14, iG, iG2);
            int parent = z2Var2.getParent();
            y2.K(iArr, currentGroup, parent);
            int i15 = currentGroup - i10;
            int i16 = currentGroup + iGroupSize;
            int iH = i14 - z2Var2.h(iArr, currentGroup);
            int i17 = z2Var2.f8395m;
            int i18 = z2Var2.f8394l;
            int length = objArr.length;
            int i19 = i17;
            int i20 = currentGroup;
            while (true) {
                zB = false;
                if (i20 >= i16) {
                    break;
                }
                if (i20 != currentGroup) {
                    i11 = iH;
                    y2.K(iArr, i20, y2.y(iArr, i20) + i15);
                } else {
                    i11 = iH;
                }
                int i21 = i16;
                y2.F(iArr, i20, z2Var2.j(z2Var2.h(iArr, i20) + i11, i19 >= i20 ? z2Var2.f8393k : 0, i18, length));
                if (i20 == i19) {
                    i19++;
                }
                i20++;
                i16 = i21;
                iH = i11;
            }
            int i22 = i16;
            z2Var2.f8395m = i19;
            int iT = y2.t(z2Var.f8386d, i10, z2Var.getSize$runtime_release());
            int iT2 = y2.t(z2Var.f8386d, i12, z2Var.getSize$runtime_release());
            if (iT < iT2) {
                ArrayList arrayList = z2Var.f8386d;
                ArrayList arrayList2 = new ArrayList(iT2 - iT);
                for (int i23 = iT; i23 < iT2; i23++) {
                    c cVar = (c) arrayList.get(i23);
                    cVar.setLocation$runtime_release(cVar.getLocation$runtime_release() + i15);
                    arrayList2.add(cVar);
                }
                z2Var2.f8386d.addAll(y2.t(z2Var2.f8386d, z2Var2.getCurrentGroup(), z2Var2.getSize$runtime_release()), arrayList2);
                arrayList.subList(iT, iT2).clear();
                listEmptyList = arrayList2;
            } else {
                listEmptyList = kotlin.collections.f0.emptyList();
            }
            if (!listEmptyList.isEmpty()) {
                HashMap map = z2Var.f8387e;
                HashMap map2 = z2Var2.f8387e;
                if (map != null && map2 != null) {
                    int size = listEmptyList.size();
                    for (int i24 = 0; i24 < size; i24++) {
                        c cVar2 = (c) listEmptyList.get(i24);
                        t0 t0Var = (t0) map.get(cVar2);
                        if (t0Var != null) {
                            map.remove(cVar2);
                            map2.put(cVar2, t0Var);
                        }
                    }
                }
            }
            int parent2 = z2Var2.getParent();
            t0 t0VarG = z2Var2.G(parent);
            if (t0VarG != null) {
                int iK = parent2 + 1;
                int currentGroup2 = z2Var2.getCurrentGroup();
                int i25 = -1;
                while (iK < currentGroup2) {
                    i25 = iK;
                    iK = y2.k(z2Var2.f8384b, iK) + iK;
                }
                t0VarG.addGroupAfter(z2Var2, i25, currentGroup2);
            }
            int iParent = z2Var.parent(i10);
            if (z12) {
                if (z10) {
                    boolean z13 = iParent >= 0;
                    if (z13) {
                        z2Var.startGroup();
                        z2Var.advanceBy(iParent - z2Var.getCurrentGroup());
                        z2Var.startGroup();
                    }
                    z2Var.advanceBy(i10 - z2Var.getCurrentGroup());
                    boolean zRemoveGroup = z2Var.removeGroup();
                    if (z13) {
                        z2Var.skipToGroupEnd();
                        z2Var.endGroup();
                        z2Var.skipToGroupEnd();
                        z2Var.endGroup();
                    }
                    zB = zRemoveGroup;
                } else {
                    zB = z2Var.B(i10, iGroupSize);
                    z2Var.C(iG, i13, i10 - 1);
                }
            }
            if (zB) {
                m.composeImmediateRuntimeError("Unexpectedly removed anchors");
            }
            z2Var2.f8397o += y2.q(iArr, currentGroup) ? 1 : y2.u(iArr, currentGroup);
            if (z11) {
                z2Var2.f8401s = i22;
                z2Var2.f8391i = i14 + i13;
            }
            if (zD) {
                z2Var2.J(parent);
            }
            return listEmptyList;
        }

        public a() {
        }
    }

    public static final class b implements Iterator, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8406a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f8407b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ z2 f8408c;

        public b(int i10, int i11, z2 z2Var) {
            this.f8407b = i11;
            this.f8408c = z2Var;
            this.f8406a = i10;
        }

        public final int getCurrent() {
            return this.f8406a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f8406a < this.f8407b;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                return null;
            }
            Object[] objArr = this.f8408c.f8385c;
            z2 z2Var = this.f8408c;
            int i10 = this.f8406a;
            this.f8406a = i10 + 1;
            return objArr[z2Var.i(i10)];
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setCurrent(int i10) {
            this.f8406a = i10;
        }
    }

    public z2(@NotNull w2 w2Var) {
        this.f8383a = w2Var;
        this.f8384b = w2Var.getGroups();
        this.f8385c = w2Var.getSlots();
        this.f8386d = w2Var.getAnchors$runtime_release();
        this.f8387e = w2Var.getSourceInformationMap$runtime_release();
        this.f8388f = w2Var.getCalledByMap$runtime_release();
        this.f8389g = w2Var.getGroupsSize();
        this.f8390h = (this.f8384b.length / 5) - w2Var.getGroupsSize();
        this.f8393k = w2Var.getSlotsSize();
        this.f8394l = this.f8385c.length - w2Var.getSlotsSize();
        this.f8395m = w2Var.getGroupsSize();
        this.f8402t = w2Var.getGroupsSize();
    }

    public static /* synthetic */ c anchor$default(z2 z2Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = z2Var.f8401s;
        }
        return z2Var.anchor(i10);
    }

    public static /* synthetic */ void markGroup$default(z2 z2Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = z2Var.f8403u;
        }
        z2Var.markGroup(i10);
    }

    public static /* synthetic */ List moveFrom$default(z2 z2Var, w2 w2Var, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z10 = true;
        }
        return z2Var.moveFrom(w2Var, i10, z10);
    }

    public final boolean A(int i10, int i11, HashMap map) {
        int i12 = i11 + i10;
        int iT = y2.t(this.f8386d, i12, l() - this.f8390h);
        if (iT >= this.f8386d.size()) {
            iT--;
        }
        int i13 = iT + 1;
        int i14 = 0;
        while (iT >= 0) {
            c cVar = (c) this.f8386d.get(iT);
            int iAnchorIndex = anchorIndex(cVar);
            if (iAnchorIndex < i10) {
                break;
            }
            if (iAnchorIndex < i12) {
                cVar.setLocation$runtime_release(Integer.MIN_VALUE);
                if (map != null) {
                }
                if (i14 == 0) {
                    i14 = iT + 1;
                }
                i13 = iT;
            }
            iT--;
        }
        boolean z10 = i13 < i14;
        if (z10) {
            this.f8386d.subList(i13, i14).clear();
        }
        return z10;
    }

    public final boolean B(int i10, int i11) {
        if (i11 > 0) {
            ArrayList arrayList = this.f8386d;
            t(i10);
            zA = arrayList.isEmpty() ? false : A(i10, i11, this.f8387e);
            this.f8389g = i10;
            this.f8390h += i11;
            int i12 = this.f8395m;
            if (i12 > i10) {
                this.f8395m = Math.max(i10, i12 - i11);
            }
            int i13 = this.f8402t;
            if (i13 >= this.f8389g) {
                this.f8402t = i13 - i11;
            }
            int i14 = this.f8403u;
            if (e(i14)) {
                J(i14);
            }
        }
        return zA;
    }

    public final void C(int i10, int i11, int i12) {
        if (i11 > 0) {
            int i13 = this.f8394l;
            int i14 = i10 + i11;
            u(i14, i12);
            this.f8393k = i10;
            this.f8394l = i13 + i11;
            kotlin.collections.p.fill(this.f8385c, (Object) null, i10, i14);
            int i15 = this.f8392j;
            if (i15 >= i10) {
                this.f8392j = i15 - i11;
            }
        }
    }

    public final int D() {
        int iL = (l() - this.f8390h) - this.f8399q.pop();
        this.f8402t = iL;
        return iL;
    }

    public final void E() {
        this.f8399q.push((l() - this.f8390h) - this.f8402t);
    }

    public final int F(int[] iArr, int i10) {
        return i10 >= l() ? this.f8385c.length - this.f8394l : f(y2.C(iArr, i10), this.f8394l, this.f8385c.length);
    }

    public final t0 G(int i10) {
        c cVarTryAnchor$runtime_release;
        HashMap map = this.f8387e;
        if (map == null || (cVarTryAnchor$runtime_release = tryAnchor$runtime_release(i10)) == null) {
            return null;
        }
        return (t0) map.get(cVarTryAnchor$runtime_release);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v2 */
    public final void H(int i10, Object obj, boolean z10, Object obj2) {
        int iK;
        t0 t0VarG;
        int i11 = this.f8403u;
        Object[] objArr = this.f8396n > 0;
        this.f8400r.push(this.f8397o);
        if (objArr == true) {
            int i12 = this.f8401s;
            int iH = h(this.f8384b, o(i12));
            q(1);
            this.f8391i = iH;
            this.f8392j = iH;
            int iO = o(i12);
            k.a aVar = k.Companion;
            ?? r12 = obj != aVar.getEmpty() ? 1 : 0;
            ?? r13 = (z10 || obj2 == aVar.getEmpty()) ? 0 : 1;
            int iJ = j(iH, this.f8393k, this.f8394l, this.f8385c.length);
            if (iJ >= 0 && this.f8395m < i12) {
                iJ = -(((this.f8385c.length - this.f8394l) - iJ) + 1);
            }
            y2.p(this.f8384b, iO, i10, z10, r12, r13, this.f8403u, iJ);
            int i13 = (z10 ? 1 : 0) + r12 + r13;
            if (i13 > 0) {
                r(i13, i12);
                Object[] objArr2 = this.f8385c;
                int i14 = this.f8391i;
                if (z10) {
                    objArr2[i14] = obj2;
                    i14++;
                }
                if (r12 != 0) {
                    objArr2[i14] = obj;
                    i14++;
                }
                if (r13 != 0) {
                    objArr2[i14] = obj2;
                    i14++;
                }
                this.f8391i = i14;
            }
            this.f8397o = 0;
            iK = i12 + 1;
            this.f8403u = i12;
            this.f8401s = iK;
            if (i11 >= 0 && (t0VarG = G(i11)) != null) {
                t0VarG.reportGroup(this, i12);
            }
        } else {
            this.f8398p.push(i11);
            E();
            int i15 = this.f8401s;
            int iO2 = o(i15);
            if (!Intrinsics.areEqual(obj2, k.Companion.getEmpty())) {
                if (z10) {
                    updateNode(obj2);
                } else {
                    updateAux(obj2);
                }
            }
            this.f8391i = F(this.f8384b, iO2);
            this.f8392j = h(this.f8384b, o(this.f8401s + 1));
            this.f8397o = y2.u(this.f8384b, iO2);
            this.f8403u = i15;
            this.f8401s = i15 + 1;
            iK = i15 + y2.k(this.f8384b, iO2);
        }
        this.f8402t = iK;
    }

    public final void I(int i10, int i11) {
        c cVar;
        int location$runtime_release;
        c cVar2;
        int location$runtime_release2;
        int i12;
        int iL = l() - this.f8390h;
        if (i10 >= i11) {
            for (int iT = y2.t(this.f8386d, i11, iL); iT < this.f8386d.size() && (location$runtime_release = (cVar = (c) this.f8386d.get(iT)).getLocation$runtime_release()) >= 0; iT++) {
                cVar.setLocation$runtime_release(-(iL - location$runtime_release));
            }
            return;
        }
        for (int iT2 = y2.t(this.f8386d, i10, iL); iT2 < this.f8386d.size() && (location$runtime_release2 = (cVar2 = (c) this.f8386d.get(iT2)).getLocation$runtime_release()) < 0 && (i12 = location$runtime_release2 + iL) < i11; iT2++) {
            cVar2.setLocation$runtime_release(i12);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J(int i10) {
        if (i10 >= 0) {
            b2 b2Var = this.f8405w;
            if (b2Var == null) {
                b2Var = new b2(null, 1, 0 == true ? 1 : 0);
                this.f8405w = b2Var;
            }
            b2Var.add(i10);
        }
    }

    public final void K(int i10, b2 b2Var) {
        int iO = o(i10);
        boolean zB = b(i10);
        if (y2.e(this.f8384b, iO) != zB) {
            y2.E(this.f8384b, iO, zB);
            int iParent = parent(i10);
            if (iParent >= 0) {
                b2Var.add(iParent);
            }
        }
    }

    public final void L(int[] iArr, int i10, int i11) {
        y2.F(iArr, i10, j(i11, this.f8393k, this.f8394l, this.f8385c.length));
    }

    public final void M(int i10, Object obj) {
        int iO = o(i10);
        int[] iArr = this.f8384b;
        if (!(iO < iArr.length && y2.q(iArr, iO))) {
            m.composeImmediateRuntimeError("Updating the node of a group at " + i10 + " that was not created with as a node group");
        }
        this.f8385c[i(v(this.f8384b, iO))] = obj;
    }

    public final int a(int[] iArr, int i10) {
        return h(iArr, i10) + y2.f(y2.j(iArr, i10) >> 29);
    }

    public final void advanceBy(int i10) {
        boolean z10 = false;
        if (!(i10 >= 0)) {
            m.composeImmediateRuntimeError("Cannot seek backwards");
        }
        if (!(this.f8396n <= 0)) {
            y1.throwIllegalStateException("Cannot call seek() while inserting");
        }
        if (i10 == 0) {
            return;
        }
        int i11 = this.f8401s + i10;
        if (i11 >= this.f8403u && i11 <= this.f8402t) {
            z10 = true;
        }
        if (!z10) {
            m.composeImmediateRuntimeError("Cannot seek outside the current group (" + this.f8403u + '-' + this.f8402t + ')');
        }
        this.f8401s = i11;
        int iH = h(this.f8384b, o(i11));
        this.f8391i = iH;
        this.f8392j = iH;
    }

    @NotNull
    public final c anchor(int i10) {
        ArrayList arrayList = this.f8386d;
        int iA = y2.A(arrayList, i10, getSize$runtime_release());
        if (iA >= 0) {
            return (c) arrayList.get(iA);
        }
        if (i10 > this.f8389g) {
            i10 = -(getSize$runtime_release() - i10);
        }
        c cVar = new c(i10);
        arrayList.add(-(iA + 1), cVar);
        return cVar;
    }

    public final int anchorIndex(@NotNull c cVar) {
        int location$runtime_release = cVar.getLocation$runtime_release();
        return location$runtime_release < 0 ? getSize$runtime_release() + location$runtime_release : location$runtime_release;
    }

    public final void appendSlot(@NotNull c cVar, Object obj) {
        if (!(this.f8396n == 0)) {
            m.composeImmediateRuntimeError("Can only append a slot if not current inserting");
        }
        int i10 = this.f8391i;
        int i11 = this.f8392j;
        int iAnchorIndex = anchorIndex(cVar);
        int iH = h(this.f8384b, o(iAnchorIndex + 1));
        this.f8391i = iH;
        this.f8392j = iH;
        r(1, iAnchorIndex);
        if (i10 >= iH) {
            i10++;
            i11++;
        }
        this.f8385c[iH] = obj;
        this.f8391i = i10;
        this.f8392j = i11;
    }

    public final boolean b(int i10) {
        int iGroupSize = i10 + 1;
        int iGroupSize2 = i10 + groupSize(i10);
        while (iGroupSize < iGroupSize2) {
            if (y2.d(this.f8384b, o(iGroupSize))) {
                return true;
            }
            iGroupSize += groupSize(iGroupSize);
        }
        return false;
    }

    public final void bashCurrentGroup() {
        y2.G(this.f8384b, this.f8401s, -3);
    }

    public final void beginInsert() {
        int i10 = this.f8396n;
        this.f8396n = i10 + 1;
        if (i10 == 0) {
            E();
        }
    }

    public final void c() {
        int i10 = this.f8393k;
        kotlin.collections.p.fill(this.f8385c, (Object) null, i10, this.f8394l + i10);
    }

    public final void close(boolean z10) {
        this.f8404v = true;
        if (z10 && this.f8398p.isEmpty()) {
            t(getSize$runtime_release());
            u(this.f8385c.length - this.f8394l, this.f8389g);
            c();
            z();
        }
        this.f8383a.close$runtime_release(this, this.f8384b, this.f8389g, this.f8385c, this.f8393k, this.f8386d, this.f8387e, this.f8388f);
    }

    public final boolean d(int i10) {
        return i10 >= 0 && y2.d(this.f8384b, o(i10));
    }

    public final boolean e(int i10) {
        return i10 >= 0 && y2.e(this.f8384b, o(i10));
    }

    public final int endGroup() {
        boolean z10 = this.f8396n > 0;
        int i10 = this.f8401s;
        int i11 = this.f8402t;
        int i12 = this.f8403u;
        int iO = o(i12);
        int i13 = this.f8397o;
        int i14 = i10 - i12;
        boolean zQ = y2.q(this.f8384b, iO);
        if (z10) {
            y2.H(this.f8384b, iO, i14);
            y2.J(this.f8384b, iO, i13);
            this.f8397o = this.f8400r.pop() + (zQ ? 1 : i13);
            int iW = w(this.f8384b, i12);
            this.f8403u = iW;
            int size$runtime_release = iW < 0 ? getSize$runtime_release() : o(iW + 1);
            int iH = size$runtime_release >= 0 ? h(this.f8384b, size$runtime_release) : 0;
            this.f8391i = iH;
            this.f8392j = iH;
            return i13;
        }
        if (!(i10 == i11)) {
            m.composeImmediateRuntimeError("Expected to be at the end of a group");
        }
        int iK = y2.k(this.f8384b, iO);
        int iU = y2.u(this.f8384b, iO);
        y2.H(this.f8384b, iO, i14);
        y2.J(this.f8384b, iO, i13);
        int iPop = this.f8398p.pop();
        D();
        this.f8403u = iPop;
        int iW2 = w(this.f8384b, i12);
        int iPop2 = this.f8400r.pop();
        this.f8397o = iPop2;
        if (iW2 == iPop) {
            this.f8397o = iPop2 + (zQ ? 0 : i13 - iU);
            return i13;
        }
        int i15 = i14 - iK;
        int i16 = zQ ? 0 : i13 - iU;
        if (i15 != 0 || i16 != 0) {
            while (iW2 != 0 && iW2 != iPop && (i16 != 0 || i15 != 0)) {
                int iO2 = o(iW2);
                if (i15 != 0) {
                    y2.H(this.f8384b, iO2, y2.k(this.f8384b, iO2) + i15);
                }
                if (i16 != 0) {
                    int[] iArr = this.f8384b;
                    y2.J(iArr, iO2, y2.u(iArr, iO2) + i16);
                }
                if (y2.q(this.f8384b, iO2)) {
                    i16 = 0;
                }
                iW2 = w(this.f8384b, iW2);
            }
        }
        this.f8397o += i16;
        return i13;
    }

    public final void endInsert() {
        if (!(this.f8396n > 0)) {
            y1.throwIllegalStateException("Unbalanced begin/end insert");
        }
        int i10 = this.f8396n - 1;
        this.f8396n = i10;
        if (i10 == 0) {
            if (!(this.f8400r.getSize() == this.f8398p.getSize())) {
                m.composeImmediateRuntimeError("startGroup/endGroup mismatch while inserting");
            }
            D();
        }
    }

    public final void ensureStarted(int i10) {
        boolean z10 = false;
        if (!(this.f8396n <= 0)) {
            m.composeImmediateRuntimeError("Cannot call ensureStarted() while inserting");
        }
        int i11 = this.f8403u;
        if (i11 != i10) {
            if (i10 >= i11 && i10 < this.f8402t) {
                z10 = true;
            }
            if (!z10) {
                m.composeImmediateRuntimeError("Started group at " + i10 + " must be a subgroup of the group at " + i11);
            }
            int i12 = this.f8401s;
            int i13 = this.f8391i;
            int i14 = this.f8392j;
            this.f8401s = i10;
            startGroup();
            this.f8401s = i12;
            this.f8391i = i13;
            this.f8392j = i14;
        }
    }

    public final int f(int i10, int i11, int i12) {
        return i10 < 0 ? (i12 - i11) + i10 + 1 : i10;
    }

    public final void forAllData(int i10, @NotNull Function2<? super Integer, Object, Unit> function2) {
        int iH = h(this.f8384b, o(getCurrentGroup() + groupSize(getCurrentGroup())));
        for (int iH2 = h(this.f8384b, o(i10)); iH2 < iH; iH2++) {
            function2.invoke(Integer.valueOf(iH2), this.f8385c[i(iH2)]);
        }
    }

    public final void forEachData(int i10, @NotNull Function2<? super Integer, Object, Unit> function2) {
        int iF = F(this.f8384b, o(i10));
        int iH = h(this.f8384b, o(i10 + 1));
        for (int i11 = iF; i11 < iH; i11++) {
            function2.invoke(Integer.valueOf(i11 - iF), this.f8385c[i(i11)]);
        }
    }

    public final void forEachTailSlot(int i10, int i11, @NotNull Function2<? super Integer, Object, Unit> function2) {
        int iSlotsStartIndex$runtime_release = slotsStartIndex$runtime_release(i10);
        int iSlotsEndIndex$runtime_release = slotsEndIndex$runtime_release(i10);
        for (int iMax = Math.max(iSlotsStartIndex$runtime_release, iSlotsEndIndex$runtime_release - i11); iMax < iSlotsEndIndex$runtime_release; iMax++) {
            function2.invoke(Integer.valueOf(iMax), this.f8385c[i(iMax)]);
        }
    }

    public final int g(int i10) {
        return h(this.f8384b, o(i10));
    }

    public final boolean getClosed() {
        return this.f8404v;
    }

    public final boolean getCollectingCalledInformation() {
        return this.f8388f != null;
    }

    public final boolean getCollectingSourceInformation() {
        return this.f8387e != null;
    }

    public final int getCurrentGroup() {
        return this.f8401s;
    }

    public final int getCurrentGroupEnd() {
        return this.f8402t;
    }

    public final int getParent() {
        return this.f8403u;
    }

    public final int getSize$runtime_release() {
        return l() - this.f8390h;
    }

    public final int getSlotsSize() {
        return this.f8385c.length - this.f8394l;
    }

    @NotNull
    public final w2 getTable$runtime_release() {
        return this.f8383a;
    }

    public final Object groupAux(int i10) {
        int iO = o(i10);
        return y2.m(this.f8384b, iO) ? this.f8385c[a(this.f8384b, iO)] : k.Companion.getEmpty();
    }

    public final int groupKey(int i10) {
        return y2.r(this.f8384b, o(i10));
    }

    public final Object groupObjectKey(int i10) {
        int iO = o(i10);
        if (y2.o(this.f8384b, iO)) {
            return this.f8385c[y2.x(this.f8384b, iO)];
        }
        return null;
    }

    public final int groupSize(int i10) {
        return y2.k(this.f8384b, o(i10));
    }

    @NotNull
    public final Iterator<Object> groupSlots() {
        int iH = h(this.f8384b, o(this.f8401s));
        int[] iArr = this.f8384b;
        int i10 = this.f8401s;
        return new b(iH, h(iArr, o(i10 + groupSize(i10))), this);
    }

    public final int h(int[] iArr, int i10) {
        return i10 >= l() ? this.f8385c.length - this.f8394l : f(y2.g(iArr, i10), this.f8394l, this.f8385c.length);
    }

    public final int i(int i10) {
        return i10 < this.f8393k ? i10 : i10 + this.f8394l;
    }

    public final boolean indexInCurrentGroup(int i10) {
        return indexInGroup(i10, this.f8401s);
    }

    public final boolean indexInGroup(int i10, int i11) {
        int iIndexOf;
        int iL;
        if (i11 == this.f8403u) {
            iL = this.f8402t;
        } else if (i11 <= this.f8398p.peekOr(0) && (iIndexOf = this.f8398p.indexOf(i11)) >= 0) {
            iL = (l() - this.f8390h) - this.f8399q.peek(iIndexOf);
        } else {
            int iGroupSize = groupSize(i11);
            iL = iGroupSize + i11;
        }
        return i10 > i11 && i10 < iL;
    }

    public final boolean indexInParent(int i10) {
        int i11 = this.f8403u;
        if (i10 <= i11 || i10 >= this.f8402t) {
            return i11 == 0 && i10 == 0;
        }
        return true;
    }

    public final void insertAux(Object obj) {
        if (!(this.f8396n >= 0)) {
            m.composeImmediateRuntimeError("Cannot insert auxiliary data when not inserting");
        }
        int i10 = this.f8403u;
        int iO = o(i10);
        if (y2.m(this.f8384b, iO)) {
            m.composeImmediateRuntimeError("Group already has auxiliary data");
        }
        r(1, i10);
        int iA = a(this.f8384b, iO);
        int i11 = i(iA);
        int i12 = this.f8391i;
        if (i12 > iA) {
            int i13 = i12 - iA;
            if (!(i13 < 3)) {
                y1.throwIllegalStateException("Moving more than two slot not supported");
            }
            if (i13 > 1) {
                Object[] objArr = this.f8385c;
                objArr[i11 + 2] = objArr[i11 + 1];
            }
            Object[] objArr2 = this.f8385c;
            objArr2[i11 + 1] = objArr2[i11];
        }
        y2.b(this.f8384b, iO);
        this.f8385c[i11] = obj;
        this.f8391i++;
    }

    public final boolean isGroupEnd() {
        return this.f8401s == this.f8402t;
    }

    public final boolean isNode() {
        int i10 = this.f8401s;
        return i10 < this.f8402t && y2.q(this.f8384b, o(i10));
    }

    public final int j(int i10, int i11, int i12, int i13) {
        return i10 > i11 ? -(((i13 - i12) - i10) + 1) : i10;
    }

    public final void k(int i10, int i11, int i12) {
        int iY = y(i10, this.f8389g);
        while (i12 < i11) {
            y2.K(this.f8384b, o(i12), iY);
            int iK = y2.k(this.f8384b, o(i12)) + i12;
            k(i12, iK, i12 + 1);
            i12 = iK;
        }
    }

    public final int l() {
        return this.f8384b.length / 5;
    }

    public final int m() {
        return this.f8391i - slotsStartIndex$runtime_release(this.f8403u);
    }

    public final void markGroup(int i10) {
        int iO = o(i10);
        if (y2.n(this.f8384b, iO)) {
            return;
        }
        y2.I(this.f8384b, iO, true);
        if (y2.e(this.f8384b, iO)) {
            return;
        }
        J(parent(i10));
    }

    @NotNull
    public final List<c> moveFrom(@NotNull w2 w2Var, int i10, boolean z10) {
        m.runtimeCheck(this.f8396n > 0);
        if (i10 != 0 || this.f8401s != 0 || this.f8383a.getGroupsSize() != 0 || y2.k(w2Var.getGroups(), i10) != w2Var.getGroupsSize()) {
            z2 z2VarOpenWriter = w2Var.openWriter();
            try {
                List<c> listA = Companion.a(z2VarOpenWriter, i10, this, true, true, z10);
                z2VarOpenWriter.close(true);
                return listA;
            } catch (Throwable th2) {
                z2VarOpenWriter.close(false);
                throw th2;
            }
        }
        int[] iArr = this.f8384b;
        Object[] objArr = this.f8385c;
        ArrayList<c> arrayList = this.f8386d;
        HashMap<c, t0> map = this.f8387e;
        androidx.collection.a0 a0Var = this.f8388f;
        int[] groups = w2Var.getGroups();
        int groupsSize = w2Var.getGroupsSize();
        Object[] slots = w2Var.getSlots();
        int slotsSize = w2Var.getSlotsSize();
        HashMap<c, t0> sourceInformationMap$runtime_release = w2Var.getSourceInformationMap$runtime_release();
        androidx.collection.a0 calledByMap$runtime_release = w2Var.getCalledByMap$runtime_release();
        this.f8384b = groups;
        this.f8385c = slots;
        this.f8386d = w2Var.getAnchors$runtime_release();
        this.f8389g = groupsSize;
        this.f8390h = (groups.length / 5) - groupsSize;
        this.f8393k = slotsSize;
        this.f8394l = slots.length - slotsSize;
        this.f8395m = groupsSize;
        this.f8387e = sourceInformationMap$runtime_release;
        this.f8388f = calledByMap$runtime_release;
        w2Var.setTo$runtime_release(iArr, 0, objArr, 0, arrayList, map, a0Var);
        return this.f8386d;
    }

    public final void moveGroup(int i10) {
        boolean z10 = true;
        if (!(this.f8396n == 0)) {
            m.composeImmediateRuntimeError("Cannot move a group while inserting");
        }
        if (!(i10 >= 0)) {
            m.composeImmediateRuntimeError("Parameter offset is out of bounds");
        }
        if (i10 == 0) {
            return;
        }
        int i11 = this.f8401s;
        int i12 = this.f8403u;
        int i13 = this.f8402t;
        int iK = i11;
        for (int i14 = i10; i14 > 0; i14--) {
            iK += y2.k(this.f8384b, o(iK));
            if (!(iK <= i13)) {
                m.composeImmediateRuntimeError("Parameter offset is out of bounds");
            }
        }
        int iK2 = y2.k(this.f8384b, o(iK));
        int iH = h(this.f8384b, o(this.f8401s));
        int iH2 = h(this.f8384b, o(iK));
        int i15 = iK + iK2;
        int iH3 = h(this.f8384b, o(i15));
        int i16 = iH3 - iH2;
        r(i16, Math.max(this.f8401s - 1, 0));
        q(iK2);
        int[] iArr = this.f8384b;
        int iO = o(i15) * 5;
        kotlin.collections.p.copyInto(iArr, iArr, o(i11) * 5, iO, (iK2 * 5) + iO);
        if (i16 > 0) {
            Object[] objArr = this.f8385c;
            kotlin.collections.p.copyInto(objArr, objArr, iH, i(iH2 + i16), i(iH3 + i16));
        }
        int i17 = iH2 + i16;
        int i18 = i17 - iH;
        int i19 = this.f8393k;
        int i20 = this.f8394l;
        int length = this.f8385c.length;
        int i21 = this.f8395m;
        int i22 = i11 + iK2;
        int i23 = i11;
        while (i23 < i22) {
            boolean z11 = z10;
            int iO2 = o(i23);
            int i24 = i23;
            int i25 = i18;
            L(iArr, iO2, j(h(iArr, iO2) - i18, i21 < iO2 ? 0 : i19, i20, length));
            i23 = i24 + 1;
            z10 = z11;
            i18 = i25;
        }
        s(i15, i11, iK2);
        if (B(i15, iK2)) {
            m.composeImmediateRuntimeError("Unexpectedly removed anchors");
        }
        k(i12, this.f8402t, i11);
        if (i16 > 0) {
            C(i17, i16, i15 - 1);
        }
    }

    @NotNull
    public final List<c> moveIntoGroupFrom(int i10, @NotNull w2 w2Var, int i11) {
        m.runtimeCheck(this.f8396n <= 0 && groupSize(this.f8401s + i10) == 1);
        int i12 = this.f8401s;
        int i13 = this.f8391i;
        int i14 = this.f8392j;
        advanceBy(i10);
        startGroup();
        beginInsert();
        z2 z2VarOpenWriter = w2Var.openWriter();
        try {
            List<c> listB = a.b(Companion, z2VarOpenWriter, i11, this, false, true, false, 32, null);
            z2VarOpenWriter.close(true);
            endInsert();
            endGroup();
            this.f8401s = i12;
            this.f8391i = i13;
            this.f8392j = i14;
            return listB;
        } catch (Throwable th2) {
            z2VarOpenWriter.close(false);
            throw th2;
        }
    }

    @NotNull
    public final List<c> moveTo(@NotNull c cVar, int i10, @NotNull z2 z2Var) {
        m.runtimeCheck(z2Var.f8396n > 0);
        m.runtimeCheck(this.f8396n == 0);
        m.runtimeCheck(cVar.getValid());
        int iAnchorIndex = anchorIndex(cVar) + i10;
        int i11 = this.f8401s;
        m.runtimeCheck(i11 <= iAnchorIndex && iAnchorIndex < this.f8402t);
        int iParent = parent(iAnchorIndex);
        int iGroupSize = groupSize(iAnchorIndex);
        int iNodeCount = isNode(iAnchorIndex) ? 1 : nodeCount(iAnchorIndex);
        List<c> listB = a.b(Companion, this, iAnchorIndex, z2Var, false, false, false, 32, null);
        J(iParent);
        boolean z10 = iNodeCount > 0;
        while (iParent >= i11) {
            int iO = o(iParent);
            int[] iArr = this.f8384b;
            y2.H(iArr, iO, y2.k(iArr, iO) - iGroupSize);
            if (z10) {
                if (y2.q(this.f8384b, iO)) {
                    z10 = false;
                } else {
                    int[] iArr2 = this.f8384b;
                    y2.J(iArr2, iO, y2.u(iArr2, iO) - iNodeCount);
                }
            }
            iParent = parent(iParent);
        }
        if (z10) {
            m.runtimeCheck(this.f8397o >= iNodeCount);
            this.f8397o -= iNodeCount;
        }
        return listB;
    }

    public final void n(StringBuilder sb2, int i10) {
        int iO = o(i10);
        sb2.append("Group(");
        if (i10 < 10) {
            sb2.append(org.apache.http.message.r.SP);
        }
        if (i10 < 100) {
            sb2.append(org.apache.http.message.r.SP);
        }
        if (i10 < 1000) {
            sb2.append(org.apache.http.message.r.SP);
        }
        sb2.append(i10);
        if (iO != i10) {
            sb2.append("(");
            sb2.append(iO);
            sb2.append(")");
        }
        sb2.append('#');
        sb2.append(y2.k(this.f8384b, iO));
        sb2.append('^');
        sb2.append(x(y2.y(this.f8384b, iO)));
        sb2.append(": key=");
        sb2.append(y2.r(this.f8384b, iO));
        sb2.append(", nodes=");
        sb2.append(y2.u(this.f8384b, iO));
        sb2.append(", dataAnchor=");
        sb2.append(y2.g(this.f8384b, iO));
        sb2.append(", parentAnchor=");
        sb2.append(y2.y(this.f8384b, iO));
        if (y2.q(this.f8384b, iO)) {
            sb2.append(", node=" + y2.D(String.valueOf(this.f8385c[i(v(this.f8384b, iO))]), 10));
        }
        int iF = F(this.f8384b, iO);
        int iH = h(this.f8384b, o(i10 + 1));
        if (iH > iF) {
            sb2.append(", [");
            for (int i11 = iF; i11 < iH; i11++) {
                if (i11 != iF) {
                    sb2.append(", ");
                }
                sb2.append(String.valueOf(y2.D(String.valueOf(this.f8385c[i(i11)]), 10)));
            }
            sb2.append(kotlinx.serialization.json.internal.b.END_LIST);
        }
        sb2.append(")");
    }

    public final Object node(int i10) {
        int iO = o(i10);
        if (y2.q(this.f8384b, iO)) {
            return this.f8385c[i(v(this.f8384b, iO))];
        }
        return null;
    }

    public final int nodeCount(int i10) {
        return y2.u(this.f8384b, o(i10));
    }

    public final int o(int i10) {
        return i10 < this.f8389g ? i10 : i10 + this.f8390h;
    }

    public final t0 p(int i10, String str) {
        HashMap map = this.f8387e;
        if (map == null) {
            return null;
        }
        c cVarAnchor = anchor(i10);
        Object obj = map.get(cVarAnchor);
        Object obj2 = obj;
        if (obj == null) {
            t0 t0Var = new t0(0, str, 0);
            if (str == null) {
                int iK = i10 + 1;
                int i11 = this.f8401s;
                while (iK < i11) {
                    t0Var.reportGroup(this, iK);
                    iK += y2.k(this.f8384b, iK);
                }
            }
            map.put(cVarAnchor, t0Var);
            obj2 = t0Var;
        }
        return (t0) obj2;
    }

    public final int parent(int i10) {
        return w(this.f8384b, i10);
    }

    public final void q(int i10) {
        if (i10 > 0) {
            int i11 = this.f8401s;
            t(i11);
            int i12 = this.f8389g;
            int i13 = this.f8390h;
            int[] iArr = this.f8384b;
            int length = iArr.length / 5;
            int i14 = length - i13;
            if (i13 < i10) {
                int iMax = Math.max(Math.max(length * 2, i14 + i10), 32);
                int[] iArr2 = new int[iMax * 5];
                int i15 = iMax - i14;
                kotlin.collections.p.copyInto(iArr, iArr2, 0, 0, i12 * 5);
                kotlin.collections.p.copyInto(iArr, iArr2, (i12 + i15) * 5, (i13 + i12) * 5, length * 5);
                this.f8384b = iArr2;
                i13 = i15;
            }
            int i16 = this.f8402t;
            if (i16 >= i12) {
                this.f8402t = i16 + i10;
            }
            int i17 = i12 + i10;
            this.f8389g = i17;
            this.f8390h = i13 - i10;
            int iJ = j(i14 > 0 ? g(i11 + i10) : 0, this.f8395m >= i12 ? this.f8393k : 0, this.f8394l, this.f8385c.length);
            for (int i18 = i12; i18 < i17; i18++) {
                y2.F(this.f8384b, i18, iJ);
            }
            int i19 = this.f8395m;
            if (i19 >= i12) {
                this.f8395m = i19 + i10;
            }
        }
    }

    public final void r(int i10, int i11) {
        if (i10 > 0) {
            u(this.f8391i, i11);
            int i12 = this.f8393k;
            int i13 = this.f8394l;
            if (i13 < i10) {
                Object[] objArr = this.f8385c;
                int length = objArr.length;
                int i14 = length - i13;
                int iMax = Math.max(Math.max(length * 2, i14 + i10), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i15 = 0; i15 < iMax; i15++) {
                    objArr2[i15] = null;
                }
                int i16 = iMax - i14;
                kotlin.collections.p.copyInto(objArr, objArr2, 0, 0, i12);
                kotlin.collections.p.copyInto(objArr, objArr2, i12 + i16, i13 + i12, length);
                this.f8385c = objArr2;
                i13 = i16;
            }
            int i17 = this.f8392j;
            if (i17 >= i12) {
                this.f8392j = i17 + i10;
            }
            this.f8393k = i12 + i10;
            this.f8394l = i13 - i10;
        }
    }

    public final void recordGroupSourceInformation(@NotNull String str) {
        if (this.f8396n > 0) {
            p(this.f8403u, str);
        }
    }

    public final void recordGrouplessCallSourceInformationEnd() {
        t0 t0VarP;
        if (this.f8396n <= 0 || (t0VarP = p(this.f8403u, null)) == null) {
            return;
        }
        t0VarP.endGrouplessCall(m());
    }

    public final void recordGrouplessCallSourceInformationStart(int i10, @NotNull String str) {
        if (this.f8396n > 0) {
            androidx.collection.a0 a0Var = this.f8388f;
            if (a0Var != null) {
                y2.a(a0Var, i10, groupKey(this.f8403u));
            }
            t0 t0VarP = p(this.f8403u, null);
            if (t0VarP != null) {
                t0VarP.startGrouplessCall(i10, str, m());
            }
        }
    }

    public final boolean removeGroup() {
        c cVarTryAnchor$runtime_release;
        if (!(this.f8396n == 0)) {
            m.composeImmediateRuntimeError("Cannot remove group while inserting");
        }
        int i10 = this.f8401s;
        int i11 = this.f8391i;
        int iH = h(this.f8384b, o(i10));
        int iSkipGroup = skipGroup();
        t0 t0VarG = G(this.f8403u);
        if (t0VarG != null && (cVarTryAnchor$runtime_release = tryAnchor$runtime_release(i10)) != null) {
            t0VarG.removeAnchor(cVarTryAnchor$runtime_release);
        }
        b2 b2Var = this.f8405w;
        if (b2Var != null) {
            while (b2Var.isNotEmpty() && b2Var.peek() >= i10) {
                b2Var.takeMax();
            }
        }
        boolean zB = B(i10, this.f8401s - i10);
        C(iH, this.f8391i - iH, i10 - 1);
        this.f8401s = i10;
        this.f8391i = i11;
        this.f8397o -= iSkipGroup;
        return zB;
    }

    public final void reset() {
        if (!(this.f8396n == 0)) {
            m.composeImmediateRuntimeError("Cannot reset when inserting");
        }
        z();
        this.f8401s = 0;
        this.f8402t = l() - this.f8390h;
        this.f8391i = 0;
        this.f8392j = 0;
        this.f8397o = 0;
    }

    public final void s(int i10, int i11, int i12) {
        c cVar;
        int iAnchorIndex;
        int i13 = i12 + i10;
        int size$runtime_release = getSize$runtime_release();
        int iT = y2.t(this.f8386d, i10, size$runtime_release);
        ArrayList arrayList = new ArrayList();
        if (iT >= 0) {
            while (iT < this.f8386d.size() && (iAnchorIndex = anchorIndex((cVar = (c) this.f8386d.get(iT)))) >= i10 && iAnchorIndex < i13) {
                arrayList.add(cVar);
                this.f8386d.remove(iT);
            }
        }
        int i14 = i11 - i10;
        int size = arrayList.size();
        for (int i15 = 0; i15 < size; i15++) {
            c cVar2 = (c) arrayList.get(i15);
            int iAnchorIndex2 = anchorIndex(cVar2) + i14;
            if (iAnchorIndex2 >= this.f8389g) {
                cVar2.setLocation$runtime_release(-(size$runtime_release - iAnchorIndex2));
            } else {
                cVar2.setLocation$runtime_release(iAnchorIndex2);
            }
            this.f8386d.add(y2.t(this.f8386d, iAnchorIndex2, size$runtime_release), cVar2);
        }
    }

    public final void seek(@NotNull c cVar) {
        advanceBy(cVar.toIndexFor(this) - this.f8401s);
    }

    public final void set(Object obj) {
        if (!(this.f8391i <= this.f8392j)) {
            m.composeImmediateRuntimeError("Writing to an invalid slot");
        }
        this.f8385c[i(this.f8391i - 1)] = obj;
    }

    public final Object skip() {
        if (this.f8396n > 0) {
            r(1, this.f8403u);
        }
        Object[] objArr = this.f8385c;
        int i10 = this.f8391i;
        this.f8391i = i10 + 1;
        return objArr[i(i10)];
    }

    public final int skipGroup() {
        int iO = o(this.f8401s);
        int iK = this.f8401s + y2.k(this.f8384b, iO);
        this.f8401s = iK;
        this.f8391i = h(this.f8384b, o(iK));
        if (y2.q(this.f8384b, iO)) {
            return 1;
        }
        return y2.u(this.f8384b, iO);
    }

    public final void skipToGroupEnd() {
        int i10 = this.f8402t;
        this.f8401s = i10;
        this.f8391i = h(this.f8384b, o(i10));
    }

    public final Object slot(@NotNull c cVar, int i10) {
        return slot(anchorIndex(cVar), i10);
    }

    public final int slotIndexOfGroupSlotIndex(int i10, int i11) {
        int iF = F(this.f8384b, o(i10));
        int i12 = iF + i11;
        if (!(i12 >= iF && i12 < h(this.f8384b, o(i10 + 1)))) {
            m.composeImmediateRuntimeError("Write to an invalid slot index " + i11 + " for group " + i10);
        }
        return i12;
    }

    public final int slotsEndAllIndex$runtime_release(int i10) {
        return h(this.f8384b, o(i10 + groupSize(i10)));
    }

    public final int slotsEndIndex$runtime_release(int i10) {
        return h(this.f8384b, o(i10 + 1));
    }

    public final int slotsStartIndex$runtime_release(int i10) {
        return F(this.f8384b, o(i10));
    }

    public final void startData(int i10, Object obj, Object obj2) {
        H(i10, obj, false, obj2);
    }

    public final void startGroup() {
        if (!(this.f8396n == 0)) {
            m.composeImmediateRuntimeError("Key must be supplied when inserting");
        }
        k.a aVar = k.Companion;
        H(0, aVar.getEmpty(), false, aVar.getEmpty());
    }

    public final void startNode(int i10, Object obj) {
        H(i10, obj, true, k.Companion.getEmpty());
    }

    public final void t(int i10) {
        int i11 = this.f8390h;
        int i12 = this.f8389g;
        if (i12 != i10) {
            if (!this.f8386d.isEmpty()) {
                I(i12, i10);
            }
            if (i11 > 0) {
                int[] iArr = this.f8384b;
                int i13 = i10 * 5;
                int i14 = i11 * 5;
                int i15 = i12 * 5;
                if (i10 < i12) {
                    kotlin.collections.p.copyInto(iArr, iArr, i14 + i13, i13, i15);
                } else {
                    kotlin.collections.p.copyInto(iArr, iArr, i15, i15 + i14, i13 + i14);
                }
            }
            if (i10 < i12) {
                i12 = i10 + i11;
            }
            int iL = l();
            m.runtimeCheck(i12 < iL);
            while (i12 < iL) {
                int iY = y2.y(this.f8384b, i12);
                int iY2 = y(x(iY), i10);
                if (iY2 != iY) {
                    y2.K(this.f8384b, i12, iY2);
                }
                i12++;
                if (i12 == i10) {
                    i12 += i11;
                }
            }
        }
        this.f8389g = i10;
    }

    @NotNull
    public final String toDebugString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(toString());
        Intrinsics.checkNotNullExpressionValue(sb2, "append(value)");
        sb2.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb2, "append('\\n')");
        sb2.append("  parent:    " + this.f8403u);
        Intrinsics.checkNotNullExpressionValue(sb2, "append(value)");
        sb2.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb2, "append('\\n')");
        sb2.append("  current:   " + this.f8401s);
        Intrinsics.checkNotNullExpressionValue(sb2, "append(value)");
        sb2.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb2, "append('\\n')");
        sb2.append("  group gap: " + this.f8389g + '-' + (this.f8389g + this.f8390h) + '(' + this.f8390h + ')');
        Intrinsics.checkNotNullExpressionValue(sb2, "append(value)");
        sb2.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb2, "append('\\n')");
        sb2.append("  slots gap: " + this.f8393k + '-' + (this.f8393k + this.f8394l) + '(' + this.f8394l + ')');
        Intrinsics.checkNotNullExpressionValue(sb2, "append(value)");
        sb2.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb2, "append('\\n')");
        StringBuilder sb3 = new StringBuilder();
        sb3.append("  gap owner: ");
        sb3.append(this.f8395m);
        sb2.append(sb3.toString());
        Intrinsics.checkNotNullExpressionValue(sb2, "append(value)");
        sb2.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb2, "append('\\n')");
        int size$runtime_release = getSize$runtime_release();
        for (int i10 = 0; i10 < size$runtime_release; i10++) {
            n(sb2, i10);
            sb2.append('\n');
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @NotNull
    public String toString() {
        return "SlotWriter(current = " + this.f8401s + " end=" + this.f8402t + " size = " + getSize$runtime_release() + " gap=" + this.f8389g + '-' + (this.f8389g + this.f8390h) + ')';
    }

    public final void trimTailSlots(int i10) {
        m.runtimeCheck(i10 > 0);
        int i11 = this.f8403u;
        int iF = F(this.f8384b, o(i11));
        int iH = h(this.f8384b, o(i11 + 1)) - i10;
        m.runtimeCheck(iH >= iF);
        C(iH, i10, i11);
        int i12 = this.f8391i;
        if (i12 >= iF) {
            this.f8391i = i12 - i10;
        }
    }

    public final c tryAnchor$runtime_release(int i10) {
        if (i10 < 0 || i10 >= getSize$runtime_release()) {
            return null;
        }
        return y2.i(this.f8386d, i10, getSize$runtime_release());
    }

    public final void u(int i10, int i11) {
        int i12 = this.f8394l;
        int i13 = this.f8393k;
        int i14 = this.f8395m;
        if (i13 != i10) {
            Object[] objArr = this.f8385c;
            if (i10 < i13) {
                kotlin.collections.p.copyInto(objArr, objArr, i10 + i12, i10, i13);
            } else {
                kotlin.collections.p.copyInto(objArr, objArr, i13, i13 + i12, i10 + i12);
            }
        }
        int iMin = Math.min(i11 + 1, getSize$runtime_release());
        if (i14 != iMin) {
            int length = this.f8385c.length - i12;
            if (iMin < i14) {
                int iO = o(iMin);
                int iO2 = o(i14);
                int i15 = this.f8389g;
                while (iO < iO2) {
                    int iG = y2.g(this.f8384b, iO);
                    if (!(iG >= 0)) {
                        m.composeImmediateRuntimeError("Unexpected anchor value, expected a positive anchor");
                    }
                    y2.F(this.f8384b, iO, -((length - iG) + 1));
                    iO++;
                    if (iO == i15) {
                        iO += this.f8390h;
                    }
                }
            } else {
                int iO3 = o(i14);
                int iO4 = o(iMin);
                while (iO3 < iO4) {
                    int iG2 = y2.g(this.f8384b, iO3);
                    if (!(iG2 < 0)) {
                        m.composeImmediateRuntimeError("Unexpected anchor value, expected a negative anchor");
                    }
                    y2.F(this.f8384b, iO3, iG2 + length + 1);
                    iO3++;
                    if (iO3 == this.f8389g) {
                        iO3 += this.f8390h;
                    }
                }
            }
            this.f8395m = iMin;
        }
        this.f8393k = i10;
    }

    public final Object update(Object obj) {
        Object objSkip = skip();
        set(obj);
        return objSkip;
    }

    public final void updateAux(Object obj) {
        int iO = o(this.f8401s);
        if (!y2.m(this.f8384b, iO)) {
            m.composeImmediateRuntimeError("Updating the data of a group that was not created with a data slot");
        }
        this.f8385c[i(a(this.f8384b, iO))] = obj;
    }

    public final void updateNode(Object obj) {
        M(this.f8401s, obj);
    }

    public final void updateParentNode(Object obj) {
        M(this.f8403u, obj);
    }

    public final void updateToTableMaps() {
        this.f8387e = this.f8383a.getSourceInformationMap$runtime_release();
        this.f8388f = this.f8383a.getCalledByMap$runtime_release();
    }

    public final int v(int[] iArr, int i10) {
        return h(iArr, i10);
    }

    public final void verifyDataAnchors$runtime_release() {
        int i10 = this.f8395m;
        int length = this.f8385c.length - this.f8394l;
        int size$runtime_release = getSize$runtime_release();
        int i11 = 0;
        int i12 = 0;
        boolean z10 = false;
        while (i11 < size$runtime_release) {
            int iO = o(i11);
            int iG = y2.g(this.f8384b, iO);
            int iH = h(this.f8384b, iO);
            if (!(iH >= i12)) {
                y1.throwIllegalStateException("Data index out of order at " + i11 + ", previous = " + i12 + ", current = " + iH);
            }
            if (!(iH <= length)) {
                y1.throwIllegalStateException("Data index, " + iH + ", out of bound at " + i11);
            }
            if (iG < 0 && !z10) {
                if (!(i10 == i11)) {
                    y1.throwIllegalStateException("Expected the slot gap owner to be " + i10 + " found gap at " + i11);
                }
                z10 = true;
            }
            i11++;
            i12 = iH;
        }
    }

    public final void verifyParentAnchors$runtime_release() {
        int i10 = this.f8389g;
        int i11 = this.f8390h;
        int iL = l();
        int i12 = 0;
        while (true) {
            if (i12 >= i10) {
                break;
            }
            if (!(y2.y(this.f8384b, i12) > -2)) {
                y1.throwIllegalStateException("Expected a start relative anchor at " + i12);
            }
            i12++;
        }
        for (int i13 = i11 + i10; i13 < iL; i13++) {
            int iY = y2.y(this.f8384b, i13);
            if (x(iY) < i10) {
                if (!(iY > -2)) {
                    y1.throwIllegalStateException("Expected a start relative anchor at " + i13);
                }
            } else if (!(iY <= -2)) {
                y1.throwIllegalStateException("Expected an end relative anchor at " + i13);
            }
        }
    }

    public final int w(int[] iArr, int i10) {
        return x(y2.y(iArr, o(i10)));
    }

    public final int x(int i10) {
        return i10 > -2 ? i10 : (getSize$runtime_release() + i10) - (-2);
    }

    public final int y(int i10, int i11) {
        return i10 < i11 ? i10 : -((getSize$runtime_release() - i10) + 2);
    }

    public final void z() {
        b2 b2Var = this.f8405w;
        if (b2Var != null) {
            while (b2Var.isNotEmpty()) {
                K(b2Var.takeMax(), b2Var);
            }
        }
    }

    public final boolean isNode(int i10) {
        return y2.q(this.f8384b, o(i10));
    }

    public final int parent(@NotNull c cVar) {
        if (cVar.getValid()) {
            return w(this.f8384b, anchorIndex(cVar));
        }
        return -1;
    }

    public final Object slot(int i10, int i11) {
        int iF = F(this.f8384b, o(i10));
        int iH = h(this.f8384b, o(i10 + 1));
        int i12 = i11 + iF;
        if (iF > i12 || i12 >= iH) {
            return k.Companion.getEmpty();
        }
        return this.f8385c[i(i12)];
    }

    public final void startData(int i10, Object obj) {
        H(i10, k.Companion.getEmpty(), false, obj);
    }

    public final void startNode(int i10, Object obj, Object obj2) {
        H(i10, obj, true, obj2);
    }

    public final void updateNode(@NotNull c cVar, Object obj) {
        M(cVar.toIndexFor(this), obj);
    }

    public final Object node(@NotNull c cVar) {
        return node(cVar.toIndexFor(this));
    }

    public final void startGroup(int i10) {
        k.a aVar = k.Companion;
        H(i10, aVar.getEmpty(), false, aVar.getEmpty());
    }

    public final Object set(int i10, Object obj) {
        return set(this.f8401s, i10, obj);
    }

    public final void startGroup(int i10, Object obj) {
        H(i10, obj, false, k.Companion.getEmpty());
    }

    public final Object set(int i10, int i11, Object obj) {
        int i12 = i(slotIndexOfGroupSlotIndex(i10, i11));
        Object[] objArr = this.f8385c;
        Object obj2 = objArr[i12];
        objArr[i12] = obj;
        return obj2;
    }

    public final void ensureStarted(@NotNull c cVar) {
        ensureStarted(cVar.toIndexFor(this));
    }
}
