package androidx.compose.runtime;

import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {
    public static final int compositionLocalMapKey = 202;
    public static final int invocationKey = 200;
    public static final int providerKey = 201;
    public static final int providerMapsKey = 204;
    public static final int providerValuesKey = 203;
    public static final int referenceKey = 206;
    public static final int reuseKey = 207;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f8101a = new v1("provider");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f8102b = new v1("provider");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f8103c = new v1("compositionLocalMap");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f8104d = new v1("providerValues");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f8105e = new v1("providers");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f8106f = new v1("reference");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Comparator f8107g = new Comparator() { // from class: androidx.compose.runtime.l
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return m.b((x0) obj, (x0) obj2);
        }
    };

    public static final /* synthetic */ void access$setCompositionTracer$p(b0 b0Var) {
    }

    public static final int b(x0 x0Var, x0 x0Var2) {
        return Intrinsics.compare(x0Var.getLocation(), x0Var2.getLocation());
    }

    public static final boolean c(int i10) {
        return i10 != 0;
    }

    public static final <T> T cache(@NotNull k kVar, boolean z10, @NotNull Function0<? extends T> function0) {
        T t10 = (T) kVar.rememberedValue();
        if (!z10 && t10 != k.Companion.getEmpty()) {
            return t10;
        }
        T tInvoke = function0.invoke();
        kVar.updateRememberedValue(tInvoke);
        return tInvoke;
    }

    public static final void composeImmediateRuntimeError(@NotNull String str) {
        throw new ComposeRuntimeError("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (" + str + "). Please report to Google or use https://goo.gle/compose-feedback");
    }

    @NotNull
    public static final Void composeRuntimeError(@NotNull String str) {
        throw new ComposeRuntimeError("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (" + str + "). Please report to Google or use https://goo.gle/compose-feedback");
    }

    public static final int d(boolean z10) {
        return z10 ? 1 : 0;
    }

    public static final void deactivateCurrentGroup(@NotNull z2 z2Var, @NotNull n2 n2Var) {
        int iAnchorIndex;
        int slotsSize;
        int currentGroup = z2Var.getCurrentGroup();
        int currentGroupEnd = z2Var.getCurrentGroupEnd();
        while (currentGroup < currentGroupEnd) {
            Object objNode = z2Var.node(currentGroup);
            if (objNode instanceof i) {
                n2Var.deactivating((i) objNode, z2Var.getSlotsSize() - z2Var.slotsStartIndex$runtime_release(currentGroup), -1, -1);
            }
            int iF = z2Var.F(z2Var.f8384b, z2Var.o(currentGroup));
            int i10 = currentGroup + 1;
            int iH = z2Var.h(z2Var.f8384b, z2Var.o(i10));
            for (int i11 = iF; i11 < iH; i11++) {
                int i12 = i11 - iF;
                Object obj = z2Var.f8385c[z2Var.i(i11)];
                if (obj instanceof p2) {
                    p2 p2Var = (p2) obj;
                    o2 wrapped = p2Var.getWrapped();
                    if (!(wrapped instanceof r2)) {
                        q(z2Var, currentGroup, i12, obj);
                        int slotsSize2 = z2Var.getSlotsSize() - i12;
                        c after = p2Var.getAfter();
                        if (after == null || !after.getValid()) {
                            iAnchorIndex = -1;
                            slotsSize = -1;
                        } else {
                            iAnchorIndex = z2Var.anchorIndex(after);
                            slotsSize = z2Var.getSlotsSize() - z2Var.slotsEndAllIndex$runtime_release(iAnchorIndex);
                        }
                        n2Var.forgetting(wrapped, slotsSize2, iAnchorIndex, slotsSize);
                    }
                } else if (obj instanceof RecomposeScopeImpl) {
                    q(z2Var, currentGroup, i12, obj);
                    ((RecomposeScopeImpl) obj).release();
                }
            }
            currentGroup = i10;
        }
    }

    public static final List e(w2 w2Var, c cVar) {
        ArrayList arrayList = new ArrayList();
        v2 v2VarOpenReader = w2Var.openReader();
        try {
            f(v2VarOpenReader, arrayList, w2Var.anchorIndex(cVar));
            Unit unit = Unit.INSTANCE;
            return arrayList;
        } finally {
            v2VarOpenReader.close();
        }
    }

    public static final void f(v2 v2Var, List list, int i10) {
        if (v2Var.isNode(i10)) {
            list.add(v2Var.node(i10));
            return;
        }
        int iGroupSize = i10 + 1;
        int iGroupSize2 = i10 + v2Var.groupSize(i10);
        while (iGroupSize < iGroupSize2) {
            f(v2Var, list, iGroupSize);
            iGroupSize += v2Var.groupSize(iGroupSize);
        }
    }

    public static final int g(v2 v2Var, int i10, int i11) {
        int i12 = 0;
        while (i10 > 0 && i10 != i11) {
            i10 = v2Var.parent(i10);
            i12++;
        }
        return i12;
    }

    @NotNull
    public static final Object getCompositionLocalMap() {
        return f8103c;
    }

    public static /* synthetic */ void getCompositionLocalMap$annotations() {
    }

    public static /* synthetic */ void getCompositionLocalMapKey$annotations() {
    }

    @NotNull
    public static final Object getInvocation() {
        return f8101a;
    }

    public static /* synthetic */ void getInvocation$annotations() {
    }

    public static /* synthetic */ void getInvocationKey$annotations() {
    }

    @NotNull
    public static final Object getProvider() {
        return f8102b;
    }

    public static /* synthetic */ void getProvider$annotations() {
    }

    public static /* synthetic */ void getProviderKey$annotations() {
    }

    @NotNull
    public static final Object getProviderMaps() {
        return f8105e;
    }

    public static /* synthetic */ void getProviderMaps$annotations() {
    }

    public static /* synthetic */ void getProviderMapsKey$annotations() {
    }

    @NotNull
    public static final Object getProviderValues() {
        return f8104d;
    }

    public static /* synthetic */ void getProviderValues$annotations() {
    }

    public static /* synthetic */ void getProviderValuesKey$annotations() {
    }

    @NotNull
    public static final Object getReference() {
        return f8106f;
    }

    public static /* synthetic */ void getReference$annotations() {
    }

    public static /* synthetic */ void getReferenceKey$annotations() {
    }

    public static /* synthetic */ void getReuseKey$annotations() {
    }

    public static final List h(List list, int i10, int i11) {
        ArrayList arrayList = new ArrayList();
        for (int i12 = i(list, i10); i12 < list.size(); i12++) {
            x0 x0Var = (x0) list.get(i12);
            if (x0Var.getLocation() >= i11) {
                break;
            }
            arrayList.add(x0Var);
        }
        return arrayList;
    }

    public static final int i(List list, int i10) {
        int iJ = j(list, i10);
        return iJ < 0 ? -(iJ + 1) : iJ;
    }

    public static final boolean isAfterFirstChild(@NotNull z2 z2Var) {
        return z2Var.getCurrentGroup() > z2Var.getParent() + 1;
    }

    public static final boolean isTraceInProgress() {
        return false;
    }

    public static final int j(List list, int i10) {
        int size = list.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) >>> 1;
            int iCompare = Intrinsics.compare(((x0) list.get(i12)).getLocation(), i10);
            if (iCompare < 0) {
                i11 = i12 + 1;
            } else {
                if (iCompare <= 0) {
                    return i12;
                }
                size = i12 - 1;
            }
        }
        return -(i11 + 1);
    }

    public static final x0 k(List list, int i10, int i11) {
        int i12 = i(list, i10);
        if (i12 >= list.size()) {
            return null;
        }
        x0 x0Var = (x0) list.get(i12);
        if (x0Var.getLocation() < i11) {
            return x0Var;
        }
        return null;
    }

    public static final Object l(z0 z0Var) {
        return z0Var.getObjectKey() != null ? new y0(Integer.valueOf(z0Var.getKey()), z0Var.getObjectKey()) : Integer.valueOf(z0Var.getKey());
    }

    public static final Object m(Object obj, Object obj2, Object obj3) {
        y0 y0Var = obj instanceof y0 ? (y0) obj : null;
        if (y0Var == null) {
            return null;
        }
        if (Intrinsics.areEqual(y0Var.getLeft(), obj2) && Intrinsics.areEqual(y0Var.getRight(), obj3)) {
            return obj;
        }
        Object objM = m(y0Var.getLeft(), obj2, obj3);
        return objM == null ? m(y0Var.getRight(), obj2, obj3) : objM;
    }

    public static final void n(List list, int i10, RecomposeScopeImpl recomposeScopeImpl, Object obj) {
        int iJ = j(list, i10);
        if (iJ < 0) {
            int i11 = -(iJ + 1);
            if (!(obj instanceof f0)) {
                obj = null;
            }
            list.add(i11, new x0(recomposeScopeImpl, i10, obj));
            return;
        }
        x0 x0Var = (x0) list.get(iJ);
        if (!(obj instanceof f0)) {
            x0Var.setInstances(null);
            return;
        }
        Object instances = x0Var.getInstances();
        if (instances == null) {
            x0Var.setInstances(obj);
        } else if (instances instanceof MutableScatterSet) {
            ((MutableScatterSet) instances).add(obj);
        } else {
            x0Var.setInstances(androidx.collection.k0.mutableScatterSetOf(instances, obj));
        }
    }

    public static final MutableScatterMap o(int i10) {
        return r1.m2157constructorimpl(new MutableScatterMap(i10));
    }

    public static final int p(v2 v2Var, int i10, int i11, int i12) {
        if (i10 != i11) {
            if (i10 == i12 || i11 == i12) {
                return i12;
            }
            if (v2Var.parent(i10) == i11) {
                return i11;
            }
            if (v2Var.parent(i11) != i10) {
                if (v2Var.parent(i10) == v2Var.parent(i11)) {
                    return v2Var.parent(i10);
                }
                int iG = g(v2Var, i10, i12);
                int iG2 = g(v2Var, i11, i12);
                int i13 = iG - iG2;
                for (int i14 = 0; i14 < i13; i14++) {
                    i10 = v2Var.parent(i10);
                }
                int i15 = iG2 - iG;
                for (int i16 = 0; i16 < i15; i16++) {
                    i11 = v2Var.parent(i11);
                }
                while (i10 != i11) {
                    i10 = v2Var.parent(i10);
                    i11 = v2Var.parent(i11);
                }
                return i10;
            }
        }
        return i10;
    }

    public static final void q(z2 z2Var, int i10, int i11, Object obj) {
        if (obj == z2Var.set(i10, i11, k.Companion.getEmpty())) {
            return;
        }
        composeImmediateRuntimeError("Slot table is out of sync");
    }

    public static final x0 r(List list, int i10) {
        int iJ = j(list, i10);
        if (iJ >= 0) {
            return (x0) list.remove(iJ);
        }
        return null;
    }

    public static final void removeCurrentGroup(@NotNull z2 z2Var, @NotNull n2 n2Var) {
        int slotsSize;
        int iH = z2Var.h(z2Var.f8384b, z2Var.o(z2Var.getCurrentGroup() + z2Var.groupSize(z2Var.getCurrentGroup())));
        for (int iH2 = z2Var.h(z2Var.f8384b, z2Var.o(z2Var.getCurrentGroup())); iH2 < iH; iH2++) {
            Object obj = z2Var.f8385c[z2Var.i(iH2)];
            int iAnchorIndex = -1;
            if (obj instanceof i) {
                n2Var.releasing((i) obj, z2Var.getSlotsSize() - iH2, -1, -1);
            }
            if (obj instanceof p2) {
                int slotsSize2 = z2Var.getSlotsSize() - iH2;
                p2 p2Var = (p2) obj;
                c after = p2Var.getAfter();
                if (after == null || !after.getValid()) {
                    slotsSize = -1;
                } else {
                    iAnchorIndex = z2Var.anchorIndex(after);
                    slotsSize = z2Var.getSlotsSize() - z2Var.slotsEndAllIndex$runtime_release(iAnchorIndex);
                }
                n2Var.forgetting(p2Var.getWrapped(), slotsSize2, iAnchorIndex, slotsSize);
            }
            if (obj instanceof RecomposeScopeImpl) {
                ((RecomposeScopeImpl) obj).release();
            }
        }
        z2Var.removeGroup();
    }

    public static final void runtimeCheck(boolean z10, @NotNull Function0<String> function0) {
        if (z10) {
            return;
        }
        composeImmediateRuntimeError(function0.invoke());
    }

    public static final void s(List list, int i10, int i11) {
        int i12 = i(list, i10);
        while (i12 < list.size() && ((x0) list.get(i12)).getLocation() < i11) {
            list.remove(i12);
        }
    }

    public static final void sourceInformation(@NotNull k kVar, @NotNull String str) {
        kVar.sourceInformation(str);
    }

    public static final void sourceInformationMarkerEnd(@NotNull k kVar) {
        kVar.sourceInformationMarkerEnd();
    }

    public static final void sourceInformationMarkerStart(@NotNull k kVar, int i10, @NotNull String str) {
        kVar.sourceInformationMarkerStart(i10, str);
    }

    public static final void traceEventEnd() {
    }

    public static final void traceEventStart(int i10, int i11, int i12, @NotNull String str) {
    }

    public static final <R> void withAfterAnchorInfo(@NotNull z2 z2Var, c cVar, @NotNull Function2<? super Integer, ? super Integer, ? extends R> function2) {
        int iAnchorIndex;
        int slotsSize;
        if (cVar == null || !cVar.getValid()) {
            iAnchorIndex = -1;
            slotsSize = -1;
        } else {
            iAnchorIndex = z2Var.anchorIndex(cVar);
            slotsSize = z2Var.getSlotsSize() - z2Var.slotsEndAllIndex$runtime_release(iAnchorIndex);
        }
        function2.invoke(Integer.valueOf(iAnchorIndex), Integer.valueOf(slotsSize));
    }

    public static final boolean isAfterFirstChild(@NotNull v2 v2Var) {
        return v2Var.getCurrentGroup() > v2Var.getParent() + 1;
    }

    public static final void runtimeCheck(boolean z10) {
        if (z10) {
            return;
        }
        composeImmediateRuntimeError("Check failed");
    }
}
