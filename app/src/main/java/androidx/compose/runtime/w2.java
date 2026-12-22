package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class w2 implements androidx.compose.runtime.tooling.b, Iterable, KMappedMarker {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8359b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8361d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8362e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8363f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8364g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public HashMap f8366i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public androidx.collection.a0 f8367j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f8358a = new int[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f8360c = new Object[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f8365h = new ArrayList();

    public static final int c(w2 w2Var, int i10) {
        return i10 >= w2Var.f8359b ? w2Var.f8361d : y2.g(w2Var.f8358a, i10);
    }

    public static final void e(v2 v2Var, androidx.collection.b0 b0Var, List list, Ref.BooleanRef booleanRef, w2 w2Var, List list2) {
        RecomposeScopeImpl recomposeScopeImplD;
        int groupKey = v2Var.getGroupKey();
        if (!b0Var.contains(groupKey)) {
            v2Var.startGroup();
            while (!v2Var.isGroupEnd()) {
                e(v2Var, b0Var, list, booleanRef, w2Var, list2);
            }
            v2Var.endGroup();
            return;
        }
        if (groupKey != -3) {
            list.add(v2.anchor$default(v2Var, 0, 1, null));
        }
        if (booleanRef.element) {
            RecomposeScopeImpl recomposeScopeImplD2 = w2Var.d(v2Var.getCurrentGroup());
            if (recomposeScopeImplD2 != null) {
                list2.add(recomposeScopeImplD2);
                c anchor = recomposeScopeImplD2.getAnchor();
                if (anchor != null && anchor.getLocation$runtime_release() == v2Var.getCurrentGroup() && (recomposeScopeImplD = w2Var.d(v2Var.getParent())) != null) {
                    list2.add(recomposeScopeImplD);
                }
            } else {
                booleanRef.element = false;
                list2.clear();
            }
        }
        v2Var.skipGroup();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v8 */
    public static final int g(Ref.IntRef intRef, w2 w2Var, int i10, int i11) {
        int i12 = intRef.element;
        int i13 = i12 + 1;
        intRef.element = i13;
        int iY = y2.y(w2Var.f8358a, i12);
        if ((iY == i10) == false) {
            y1.throwIllegalStateException("Invalid parent index detected at " + i12 + ", expected parent index to be " + i10 + " found " + iY);
        }
        int iK = y2.k(w2Var.f8358a, i12) + i12;
        if ((iK <= w2Var.f8359b) == false) {
            y1.throwIllegalStateException("A group extends past the end of the table at " + i12);
        }
        if ((iK <= i11) == false) {
            y1.throwIllegalStateException("A group extends past its parent group at " + i12);
        }
        int iG = y2.g(w2Var.f8358a, i12);
        int iG2 = i12 >= w2Var.f8359b - 1 ? w2Var.f8361d : y2.g(w2Var.f8358a, i13);
        if ((iG2 <= w2Var.f8360c.length) == false) {
            y1.throwIllegalStateException("Slots for " + i12 + " extend past the end of the slot table");
        }
        if ((iG <= iG2) == false) {
            y1.throwIllegalStateException("Invalid data anchor at " + i12);
        }
        if ((y2.C(w2Var.f8358a, i12) <= iG2) == false) {
            y1.throwIllegalStateException("Slots start out of range at " + i12);
        }
        if ((iG2 - iG >= ((y2.q(w2Var.f8358a, i12) ? 1 : 0) + (y2.o(w2Var.f8358a, i12) ? 1 : 0)) + (y2.m(w2Var.f8358a, i12) ? 1 : 0)) == false) {
            y1.throwIllegalStateException("Not enough slots added for group " + i12);
        }
        boolean zQ = y2.q(w2Var.f8358a, i12);
        if (((zQ && w2Var.f8360c[y2.w(w2Var.f8358a, i12)] == null) ? false : true) == false) {
            y1.throwIllegalStateException("No node recorded for a node group at " + i12);
        }
        int iG3 = 0;
        while (intRef.element < iK) {
            iG3 += g(intRef, w2Var, i12, iK);
        }
        int iU = y2.u(w2Var.f8358a, i12);
        int iK2 = y2.k(w2Var.f8358a, i12);
        if ((iU == iG3) == false) {
            y1.throwIllegalStateException("Incorrect node count detected at " + i12 + ", expected " + iU + ", received " + iG3);
        }
        int i14 = intRef.element - i12;
        if ((iK2 == i14) == false) {
            y1.throwIllegalStateException("Incorrect slot count detected at " + i12 + ", expected " + iK2 + ", received " + i14);
        }
        if (y2.d(w2Var.f8358a, i12)) {
            if (!(i12 <= 0 || y2.e(w2Var.f8358a, i10))) {
                y1.throwIllegalStateException("Expected group " + i10 + " to record it contains a mark because " + i12 + " does");
            }
        }
        if (zQ) {
            return 1;
        }
        return iG3;
    }

    public static final void h(w2 w2Var, t0 t0Var) {
        ArrayList<Object> groups = t0Var.getGroups();
        if (groups != null) {
            int size = groups.size();
            for (int i10 = 0; i10 < size; i10++) {
                Object obj = groups.get(i10);
                if (obj instanceof c) {
                    c cVar = (c) obj;
                    if (!cVar.getValid()) {
                        y1.throwIllegalArgumentException("Source map contains invalid anchor");
                    }
                    if (!w2Var.ownsAnchor(cVar)) {
                        y1.throwIllegalArgumentException("Source map anchor is not owned by the slot table");
                    }
                } else if (obj instanceof t0) {
                    h(w2Var, (t0) obj);
                }
            }
        }
    }

    @NotNull
    public final c anchor(int i10) {
        if (this.f8363f) {
            m.composeImmediateRuntimeError("use active SlotWriter to create an anchor location instead");
        }
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.f8359b) {
            z10 = true;
        }
        if (!z10) {
            y1.throwIllegalArgumentException("Parameter index is out of range");
        }
        ArrayList arrayList = this.f8365h;
        int iA = y2.A(arrayList, i10, this.f8359b);
        if (iA >= 0) {
            return (c) arrayList.get(iA);
        }
        c cVar = new c(i10);
        arrayList.add(-(iA + 1), cVar);
        return cVar;
    }

    public final int anchorIndex(@NotNull c cVar) {
        if (this.f8363f) {
            m.composeImmediateRuntimeError("Use active SlotWriter to determine anchor location instead");
        }
        if (!cVar.getValid()) {
            y1.throwIllegalArgumentException("Anchor refers to a group that was removed");
        }
        return cVar.getLocation$runtime_release();
    }

    public final int b(StringBuilder sb2, int i10, int i11) {
        String sourceInformation;
        for (int i12 = 0; i12 < i11; i12++) {
            sb2.append(org.apache.http.message.r.SP);
        }
        sb2.append("Group(");
        sb2.append(i10);
        sb2.append(")");
        t0 t0VarSourceInformationOf = sourceInformationOf(i10);
        if (t0VarSourceInformationOf != null && (sourceInformation = t0VarSourceInformationOf.getSourceInformation()) != null && (kotlin.text.z.startsWith$default(sourceInformation, "C(", false, 2, null) || kotlin.text.z.startsWith$default(sourceInformation, "CC(", false, 2, null))) {
            int iIndexOf$default = kotlin.text.e0.indexOf$default((CharSequence) sourceInformation, "(", 0, false, 6, (Object) null) + 1;
            int iIndexOf$default2 = kotlin.text.e0.indexOf$default((CharSequence) sourceInformation, ')', 0, false, 6, (Object) null);
            sb2.append(" ");
            String strSubstring = sourceInformation.substring(iIndexOf$default, iIndexOf$default2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            sb2.append(strSubstring);
            sb2.append("()");
        }
        sb2.append(" key=");
        sb2.append(y2.r(this.f8358a, i10));
        int iK = y2.k(this.f8358a, i10);
        sb2.append(", nodes=");
        sb2.append(y2.u(this.f8358a, i10));
        sb2.append(", size=");
        sb2.append(iK);
        if (y2.n(this.f8358a, i10)) {
            sb2.append(", mark");
        }
        if (y2.e(this.f8358a, i10)) {
            sb2.append(", contains mark");
        }
        int iC = c(this, i10);
        int iB = i10 + 1;
        int iC2 = c(this, iB);
        if (iC < 0 || iC > iC2 || iC2 > this.f8361d) {
            sb2.append(", *invalid data offsets " + iC + '-' + iC2 + '*');
        } else {
            if (y2.o(this.f8358a, i10)) {
                sb2.append(" objectKey=" + y2.D(String.valueOf(this.f8360c[y2.x(this.f8358a, i10)]), 10));
            }
            if (y2.q(this.f8358a, i10)) {
                sb2.append(" node=" + y2.D(String.valueOf(this.f8360c[y2.w(this.f8358a, i10)]), 10));
            }
            if (y2.m(this.f8358a, i10)) {
                sb2.append(" aux=" + y2.D(String.valueOf(this.f8360c[y2.c(this.f8358a, i10)]), 10));
            }
            int iC3 = y2.C(this.f8358a, i10);
            if (iC3 < iC2) {
                sb2.append(", slots=[");
                sb2.append(iC3);
                sb2.append(": ");
                for (int i13 = iC3; i13 < iC2; i13++) {
                    if (i13 != iC3) {
                        sb2.append(", ");
                    }
                    sb2.append(y2.D(String.valueOf(this.f8360c[i13]), 10));
                }
                sb2.append("]");
            }
        }
        sb2.append('\n');
        int i14 = i10 + iK;
        while (iB < i14) {
            iB += b(sb2, iB, i11 + 1);
        }
        return iK;
    }

    public final void close$runtime_release(@NotNull v2 v2Var, HashMap<c, t0> map) {
        if (!(v2Var.getTable$runtime_release() == this && this.f8362e > 0)) {
            m.composeImmediateRuntimeError("Unexpected reader close()");
        }
        this.f8362e--;
        if (map != null) {
            synchronized (this) {
                try {
                    HashMap map2 = this.f8366i;
                    if (map2 != null) {
                        map2.putAll(map);
                    } else {
                        this.f8366i = map;
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void collectCalledByInformation() {
        this.f8367j = new androidx.collection.a0(0, 1, null);
    }

    public final void collectSourceInformation() {
        this.f8366i = new HashMap();
    }

    public final boolean containsMark() {
        return this.f8359b > 0 && y2.e(this.f8358a, 0);
    }

    public final RecomposeScopeImpl d(int i10) {
        int iY = i10;
        while (iY > 0) {
            for (Object obj : new e0(this, iY)) {
                if (obj instanceof RecomposeScopeImpl) {
                    RecomposeScopeImpl recomposeScopeImpl = (RecomposeScopeImpl) obj;
                    if (recomposeScopeImpl.getUsed() && iY != i10) {
                        return recomposeScopeImpl;
                    }
                    recomposeScopeImpl.setForcedRecompose(true);
                }
            }
            iY = y2.y(this.f8358a, iY);
        }
        return null;
    }

    public final c f(int i10) {
        int i11;
        if (this.f8363f) {
            m.composeImmediateRuntimeError("use active SlotWriter to crate an anchor for location instead");
        }
        if (i10 < 0 || i10 >= (i11 = this.f8359b)) {
            return null;
        }
        return y2.i(this.f8365h, i10, i11);
    }

    @Override // androidx.compose.runtime.tooling.b
    public androidx.compose.runtime.tooling.d find(@NotNull Object obj) {
        return new x2(this, 0, 0, 4, null).find(obj);
    }

    @NotNull
    public final ArrayList<c> getAnchors$runtime_release() {
        return this.f8365h;
    }

    public final androidx.collection.a0 getCalledByMap$runtime_release() {
        return this.f8367j;
    }

    @Override // androidx.compose.runtime.tooling.b
    @NotNull
    public Iterable<androidx.compose.runtime.tooling.d> getCompositionGroups() {
        return this;
    }

    @NotNull
    public final int[] getGroups() {
        return this.f8358a;
    }

    public final int getGroupsSize() {
        return this.f8359b;
    }

    @NotNull
    public final Object[] getSlots() {
        return this.f8360c;
    }

    public final int getSlotsSize() {
        return this.f8361d;
    }

    public final HashMap<c, t0> getSourceInformationMap$runtime_release() {
        return this.f8366i;
    }

    public final int getVersion$runtime_release() {
        return this.f8364g;
    }

    public final boolean getWriter$runtime_release() {
        return this.f8363f;
    }

    public final boolean groupContainsAnchor(int i10, @NotNull c cVar) {
        if (this.f8363f) {
            m.composeImmediateRuntimeError("Writer is active");
        }
        if (!(i10 >= 0 && i10 < this.f8359b)) {
            m.composeImmediateRuntimeError("Invalid group index");
        }
        if (ownsAnchor(cVar)) {
            int iK = y2.k(this.f8358a, i10) + i10;
            int location$runtime_release = cVar.getLocation$runtime_release();
            if (i10 <= location$runtime_release && location$runtime_release < iK) {
                return true;
            }
        }
        return false;
    }

    public final List<RecomposeScopeImpl> invalidateGroupsWithKey$runtime_release(int i10) {
        androidx.collection.b0 b0Var;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        androidx.collection.b0 b0Var2 = new androidx.collection.b0(0, 1, null);
        b0Var2.add(i10);
        b0Var2.add(-3);
        androidx.collection.a0 a0Var = this.f8367j;
        if (a0Var != null && (b0Var = (androidx.collection.b0) a0Var.get(i10)) != null) {
            b0Var2.addAll(b0Var);
        }
        v2 v2VarOpenReader = openReader();
        try {
            e(v2VarOpenReader, b0Var2, arrayList, booleanRef, this, arrayList2);
            Unit unit = Unit.INSTANCE;
            v2VarOpenReader.close();
            z2 z2VarOpenWriter = openWriter();
            try {
                z2VarOpenWriter.startGroup();
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    c cVar = (c) arrayList.get(i11);
                    if (cVar.toIndexFor(z2VarOpenWriter) >= z2VarOpenWriter.getCurrentGroup()) {
                        z2VarOpenWriter.seek(cVar);
                        z2VarOpenWriter.bashCurrentGroup();
                    }
                }
                z2VarOpenWriter.skipToGroupEnd();
                z2VarOpenWriter.endGroup();
                z2VarOpenWriter.close(true);
                if (booleanRef.element) {
                    return arrayList2;
                }
                return null;
            } catch (Throwable th2) {
                z2VarOpenWriter.close(false);
                throw th2;
            }
        } catch (Throwable th3) {
            v2VarOpenReader.close();
            throw th3;
        }
    }

    @Override // androidx.compose.runtime.tooling.b
    public boolean isEmpty() {
        return this.f8359b == 0;
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<androidx.compose.runtime.tooling.d> iterator() {
        return new r0(this, 0, this.f8359b);
    }

    @NotNull
    public final v2 openReader() {
        if (this.f8363f) {
            throw new IllegalStateException("Cannot read while a writer is pending");
        }
        this.f8362e++;
        return new v2(this);
    }

    @NotNull
    public final z2 openWriter() {
        if (this.f8363f) {
            m.composeImmediateRuntimeError("Cannot start a writer when another writer is pending");
        }
        if (!(this.f8362e <= 0)) {
            m.composeImmediateRuntimeError("Cannot start a writer when a reader is pending");
        }
        this.f8363f = true;
        this.f8364g++;
        return new z2(this);
    }

    public final boolean ownsAnchor(@NotNull c cVar) {
        int iA;
        return cVar.getValid() && (iA = y2.A(this.f8365h, cVar.getLocation$runtime_release(), this.f8359b)) >= 0 && Intrinsics.areEqual(this.f8365h.get(iA), cVar);
    }

    public final <T> T read(@NotNull Function1<? super v2, ? extends T> function1) {
        v2 v2VarOpenReader = openReader();
        try {
            return function1.invoke(v2VarOpenReader);
        } finally {
            InlineMarker.finallyStart(1);
            v2VarOpenReader.close();
            InlineMarker.finallyEnd(1);
        }
    }

    public final void setAnchors$runtime_release(@NotNull ArrayList<c> arrayList) {
        this.f8365h = arrayList;
    }

    public final void setCalledByMap$runtime_release(androidx.collection.a0 a0Var) {
        this.f8367j = a0Var;
    }

    public final void setSourceInformationMap$runtime_release(HashMap<c, t0> map) {
        this.f8366i = map;
    }

    public final void setTo$runtime_release(@NotNull int[] iArr, int i10, @NotNull Object[] objArr, int i11, @NotNull ArrayList<c> arrayList, HashMap<c, t0> map, androidx.collection.a0 a0Var) {
        this.f8358a = iArr;
        this.f8359b = i10;
        this.f8360c = objArr;
        this.f8361d = i11;
        this.f8365h = arrayList;
        this.f8366i = map;
        this.f8367j = a0Var;
    }

    public final void setVersion$runtime_release(int i10) {
        this.f8364g = i10;
    }

    public final Object slot$runtime_release(int i10, int i11) {
        int iC = y2.C(this.f8358a, i10);
        int i12 = i10 + 1;
        return (i11 < 0 || i11 >= (i12 < this.f8359b ? y2.g(this.f8358a, i12) : this.f8360c.length) - iC) ? k.Companion.getEmpty() : this.f8360c[iC + i11];
    }

    @NotNull
    public final List<Object> slotsOf$runtime_release(int i10) {
        int iG = y2.g(this.f8358a, i10);
        int i11 = i10 + 1;
        return kotlin.collections.z.toList(this.f8360c).subList(iG, i11 < this.f8359b ? y2.g(this.f8358a, i11) : this.f8360c.length);
    }

    public final t0 sourceInformationOf(int i10) {
        c cVarF;
        HashMap map = this.f8366i;
        if (map == null || (cVarF = f(i10)) == null) {
            return null;
        }
        return (t0) map.get(cVarF);
    }

    @NotNull
    public final String toDebugString() {
        if (this.f8363f) {
            return super.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append('\n');
        int i10 = this.f8359b;
        if (i10 > 0) {
            int iB = 0;
            while (iB < i10) {
                iB += b(sb2, iB, 0);
            }
        } else {
            sb2.append("<EMPTY>");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final void verifyWellFormed() {
        int i10;
        int i11;
        Ref.IntRef intRef = new Ref.IntRef();
        int i12 = -1;
        if (this.f8359b > 0) {
            while (true) {
                i10 = intRef.element;
                i11 = this.f8359b;
                if (i10 >= i11) {
                    break;
                } else {
                    g(intRef, this, -1, i10 + y2.k(this.f8358a, i10));
                }
            }
            if (!(i10 == i11)) {
                y1.throwIllegalStateException("Incomplete group at root " + intRef.element + " expected to be " + this.f8359b);
            }
        }
        int length = this.f8360c.length;
        for (int i13 = this.f8361d; i13 < length; i13++) {
            if (!(this.f8360c[i13] == null)) {
                y1.throwIllegalStateException("Non null value in the slot gap at index " + i13);
            }
        }
        ArrayList arrayList = this.f8365h;
        int size = arrayList.size();
        int i14 = 0;
        while (i14 < size) {
            int indexFor = ((c) arrayList.get(i14)).toIndexFor(this);
            if (!(indexFor >= 0 && indexFor <= this.f8359b)) {
                y1.throwIllegalArgumentException("Invalid anchor, location out of bound");
            }
            if (!(i12 < indexFor)) {
                y1.throwIllegalArgumentException("Anchor is out of order");
            }
            i14++;
            i12 = indexFor;
        }
        HashMap map = this.f8366i;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                c cVar = (c) entry.getKey();
                t0 t0Var = (t0) entry.getValue();
                if (!cVar.getValid()) {
                    y1.throwIllegalArgumentException("Source map contains invalid anchor");
                }
                if (!ownsAnchor(cVar)) {
                    y1.throwIllegalArgumentException("Source map anchor is not owned by the slot table");
                }
                h(this, t0Var);
            }
        }
    }

    public final <T> T write(@NotNull Function1<? super z2, ? extends T> function1) {
        z2 z2VarOpenWriter = openWriter();
        try {
            T tInvoke = function1.invoke(z2VarOpenWriter);
            InlineMarker.finallyStart(1);
            z2VarOpenWriter.close(true);
            InlineMarker.finallyEnd(1);
            return tInvoke;
        } catch (Throwable th2) {
            InlineMarker.finallyStart(1);
            z2VarOpenWriter.close(false);
            InlineMarker.finallyEnd(1);
            throw th2;
        }
    }

    public final void close$runtime_release(@NotNull z2 z2Var, @NotNull int[] iArr, int i10, @NotNull Object[] objArr, int i11, @NotNull ArrayList<c> arrayList, HashMap<c, t0> map, androidx.collection.a0 a0Var) {
        if (!(z2Var.getTable$runtime_release() == this && this.f8363f)) {
            y1.throwIllegalArgumentException("Unexpected writer close()");
        }
        this.f8363f = false;
        setTo$runtime_release(iArr, i10, objArr, i11, arrayList, map, a0Var);
    }
}
