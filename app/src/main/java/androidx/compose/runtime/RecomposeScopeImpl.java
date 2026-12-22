package androidx.compose.runtime;

import androidx.collection.MutableScatterMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class RecomposeScopeImpl implements t2, g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i2 f7885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f7886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Function2 f7887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7888e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.collection.e0 f7889f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public MutableScatterMap f7890g;

    @NotNull
    public static final a Companion = new a(null);
    public static final int $stable = 8;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void adoptAnchoredScopes$runtime_release(@NotNull z2 z2Var, @NotNull List<c> list, @NotNull i2 i2Var) {
            if (list.isEmpty()) {
                return;
            }
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                Object objSlot = z2Var.slot(list.get(i10), 0);
                RecomposeScopeImpl recomposeScopeImpl = objSlot instanceof RecomposeScopeImpl ? (RecomposeScopeImpl) objSlot : null;
                if (recomposeScopeImpl != null) {
                    recomposeScopeImpl.adoptedBy(i2Var);
                }
            }
        }

        public final boolean hasAnchoredRecomposeScopes$runtime_release(@NotNull w2 w2Var, @NotNull List<c> list) {
            if (!list.isEmpty()) {
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    c cVar = list.get(i10);
                    if (w2Var.ownsAnchor(cVar) && (w2Var.slot$runtime_release(w2Var.anchorIndex(cVar), 0) instanceof RecomposeScopeImpl)) {
                        return true;
                    }
                }
            }
            return false;
        }

        public a() {
        }
    }

    public static final class b implements androidx.compose.runtime.tooling.f {
        public b(androidx.compose.runtime.tooling.g gVar) {
        }

        @Override // androidx.compose.runtime.tooling.f
        public void dispose() {
            Object obj = h2.f8060a;
            RecomposeScopeImpl recomposeScopeImpl = RecomposeScopeImpl.this;
            synchronized (obj) {
                try {
                    RecomposeScopeImpl.access$getObserver$p(recomposeScopeImpl);
                    if (Intrinsics.areEqual((Object) null, (Object) null)) {
                        recomposeScopeImpl.getClass();
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public RecomposeScopeImpl(i2 i2Var) {
        this.f7885b = i2Var;
    }

    public static final /* synthetic */ androidx.compose.runtime.tooling.g access$getObserver$p(RecomposeScopeImpl recomposeScopeImpl) {
        recomposeScopeImpl.getClass();
        return null;
    }

    public final boolean a(f0 f0Var, MutableScatterMap mutableScatterMap) {
        Intrinsics.checkNotNull(f0Var, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
        f3 policy = f0Var.getPolicy();
        if (policy == null) {
            policy = g3.structuralEqualityPolicy();
        }
        return !policy.equivalent(f0Var.getCurrentRecord().getCurrentValue(), mutableScatterMap.get(f0Var));
    }

    public final void adoptedBy(@NotNull i2 i2Var) {
        this.f7885b = i2Var;
    }

    public final boolean b() {
        return (this.f7884a & 32) != 0;
    }

    public final void c(boolean z10) {
        if (z10) {
            this.f7884a |= 32;
        } else {
            this.f7884a &= -33;
        }
    }

    public final void compose(@NotNull k kVar) {
        Unit unit;
        Function2 function2 = this.f7887d;
        if (function2 != null) {
            function2.invoke(kVar, 1);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            throw new IllegalStateException("Invalid restart scope");
        }
    }

    public final void d(boolean z10) {
        if (z10) {
            this.f7884a |= 16;
        } else {
            this.f7884a &= -17;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.jvm.functions.Function1<androidx.compose.runtime.n, kotlin.Unit> end(final int r20) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            androidx.collection.e0 r2 = r0.f7889f
            r3 = 0
            if (r2 == 0) goto L5b
            boolean r4 = r0.getSkipped$runtime_release()
            if (r4 != 0) goto L5b
            java.lang.Object[] r4 = r2.keys
            int[] r5 = r2.values
            long[] r6 = r2.metadata
            int r7 = r6.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto L5b
            r8 = 0
            r9 = r8
        L1c:
            r10 = r6[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L56
            int r12 = r9 - r7
            int r12 = ~r12
            int r12 = r12 >>> 31
            r13 = 8
            int r12 = 8 - r12
            r14 = r8
        L36:
            if (r14 >= r12) goto L54
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r10
            r17 = 128(0x80, double:6.3E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto L50
            int r15 = r9 << 3
            int r15 = r15 + r14
            r16 = r4[r15]
            r15 = r5[r15]
            if (r15 == r1) goto L50
            androidx.compose.runtime.RecomposeScopeImpl$end$1$2 r3 = new androidx.compose.runtime.RecomposeScopeImpl$end$1$2
            r3.<init>()
            return r3
        L50:
            long r10 = r10 >> r13
            int r14 = r14 + 1
            goto L36
        L54:
            if (r12 != r13) goto L5b
        L56:
            if (r9 == r7) goto L5b
            int r9 = r9 + 1
            goto L1c
        L5b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.RecomposeScopeImpl.end(int):kotlin.jvm.functions.Function1");
    }

    public final c getAnchor() {
        return this.f7886c;
    }

    public final boolean getCanRecompose() {
        return this.f7887d != null;
    }

    public final boolean getDefaultsInScope() {
        return (this.f7884a & 2) != 0;
    }

    public final boolean getDefaultsInvalid() {
        return (this.f7884a & 4) != 0;
    }

    public final boolean getForcedRecompose() {
        return (this.f7884a & 64) != 0;
    }

    public final boolean getRequiresRecompose() {
        return (this.f7884a & 8) != 0;
    }

    public final boolean getSkipped$runtime_release() {
        return (this.f7884a & 16) != 0;
    }

    public final boolean getUsed() {
        return (this.f7884a & 1) != 0;
    }

    public final boolean getValid() {
        if (this.f7885b != null) {
            c cVar = this.f7886c;
            if (cVar != null ? cVar.getValid() : false) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.runtime.g2
    public void invalidate() {
        i2 i2Var = this.f7885b;
        if (i2Var != null) {
            i2Var.invalidate(this, null);
        }
    }

    @NotNull
    public final InvalidationResult invalidateForResult(Object obj) {
        InvalidationResult invalidationResultInvalidate;
        i2 i2Var = this.f7885b;
        return (i2Var == null || (invalidationResultInvalidate = i2Var.invalidate(this, obj)) == null) ? InvalidationResult.IGNORED : invalidationResultInvalidate;
    }

    public final boolean isConditional() {
        return this.f7890g != null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0065, code lost:
    
        return true;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isInvalidFor(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = 1
            if (r1 != 0) goto L8
            return r2
        L8:
            androidx.collection.MutableScatterMap r3 = r0.f7890g
            if (r3 != 0) goto Ld
            return r2
        Ld:
            boolean r4 = r1 instanceof androidx.compose.runtime.f0
            if (r4 == 0) goto L18
            androidx.compose.runtime.f0 r1 = (androidx.compose.runtime.f0) r1
            boolean r1 = r0.a(r1, r3)
            return r1
        L18:
            boolean r4 = r1 instanceof androidx.collection.ScatterSet
            if (r4 == 0) goto L72
            androidx.collection.ScatterSet r1 = (androidx.collection.ScatterSet) r1
            boolean r4 = r1.isNotEmpty()
            r5 = 0
            if (r4 == 0) goto L71
            java.lang.Object[] r4 = r1.elements
            long[] r1 = r1.metadata
            int r6 = r1.length
            int r6 = r6 + (-2)
            if (r6 < 0) goto L71
            r7 = r5
        L2f:
            r8 = r1[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L6c
            int r10 = r7 - r6
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r5
        L49:
            if (r12 >= r10) goto L6a
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L66
            int r13 = r7 << 3
            int r13 = r13 + r12
            r13 = r4[r13]
            boolean r14 = r13 instanceof androidx.compose.runtime.f0
            if (r14 == 0) goto L65
            androidx.compose.runtime.f0 r13 = (androidx.compose.runtime.f0) r13
            boolean r13 = r0.a(r13, r3)
            if (r13 == 0) goto L66
        L65:
            return r2
        L66:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L49
        L6a:
            if (r10 != r11) goto L71
        L6c:
            if (r7 == r6) goto L71
            int r7 = r7 + 1
            goto L2f
        L71:
            return r5
        L72:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.RecomposeScopeImpl.isInvalidFor(java.lang.Object):boolean");
    }

    @NotNull
    public final androidx.compose.runtime.tooling.f observe$runtime_release(@NotNull androidx.compose.runtime.tooling.g gVar) {
        synchronized (h2.f8060a) {
            Unit unit = Unit.INSTANCE;
        }
        return new b(gVar);
    }

    public final void recordDerivedStateValue(@NotNull f0 f0Var, Object obj) {
        MutableScatterMap mutableScatterMap = this.f7890g;
        if (mutableScatterMap == null) {
            mutableScatterMap = new MutableScatterMap(0, 1, null);
            this.f7890g = mutableScatterMap;
        }
        mutableScatterMap.set(f0Var, obj);
    }

    public final boolean recordRead(@NotNull Object obj) {
        if (b()) {
            return false;
        }
        androidx.collection.e0 e0Var = this.f7889f;
        if (e0Var == null) {
            e0Var = new androidx.collection.e0(0, 1, null);
            this.f7889f = e0Var;
        }
        return e0Var.put(obj, this.f7888e, -1) == this.f7888e;
    }

    public final void release() {
        i2 i2Var = this.f7885b;
        if (i2Var != null) {
            i2Var.recomposeScopeReleased(this);
        }
        this.f7885b = null;
        this.f7889f = null;
        this.f7890g = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void rereadTrackedInstances() {
        /*
            r17 = this;
            r1 = r17
            androidx.compose.runtime.i2 r0 = r1.f7885b
            if (r0 == 0) goto L60
            androidx.collection.e0 r2 = r1.f7889f
            if (r2 == 0) goto L60
            r3 = 1
            r1.c(r3)
            r3 = 0
            java.lang.Object[] r4 = r2.keys     // Catch: java.lang.Throwable -> L4b
            int[] r5 = r2.values     // Catch: java.lang.Throwable -> L4b
            long[] r2 = r2.metadata     // Catch: java.lang.Throwable -> L4b
            int r6 = r2.length     // Catch: java.lang.Throwable -> L4b
            int r6 = r6 + (-2)
            if (r6 < 0) goto L58
            r7 = r3
        L1b:
            r8 = r2[r7]     // Catch: java.lang.Throwable -> L4b
            long r10 = ~r8     // Catch: java.lang.Throwable -> L4b
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L53
            int r10 = r7 - r6
            int r10 = ~r10     // Catch: java.lang.Throwable -> L4b
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r3
        L35:
            if (r12 >= r10) goto L51
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L4d
            int r13 = r7 << 3
            int r13 = r13 + r12
            r14 = r4[r13]     // Catch: java.lang.Throwable -> L4b
            r13 = r5[r13]     // Catch: java.lang.Throwable -> L4b
            r0.recordReadOf(r14)     // Catch: java.lang.Throwable -> L4b
            goto L4d
        L4b:
            r0 = move-exception
            goto L5c
        L4d:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L35
        L51:
            if (r10 != r11) goto L58
        L53:
            if (r7 == r6) goto L58
            int r7 = r7 + 1
            goto L1b
        L58:
            r1.c(r3)
            return
        L5c:
            r1.c(r3)
            throw r0
        L60:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.RecomposeScopeImpl.rereadTrackedInstances():void");
    }

    public final void scopeSkipped() {
        d(true);
    }

    public final void setAnchor(c cVar) {
        this.f7886c = cVar;
    }

    public final void setDefaultsInScope(boolean z10) {
        if (z10) {
            this.f7884a |= 2;
        } else {
            this.f7884a &= -3;
        }
    }

    public final void setDefaultsInvalid(boolean z10) {
        if (z10) {
            this.f7884a |= 4;
        } else {
            this.f7884a &= -5;
        }
    }

    public final void setForcedRecompose(boolean z10) {
        if (z10) {
            this.f7884a |= 64;
        } else {
            this.f7884a &= -65;
        }
    }

    public final void setRequiresRecompose(boolean z10) {
        if (z10) {
            this.f7884a |= 8;
        } else {
            this.f7884a &= -9;
        }
    }

    public final void setUsed(boolean z10) {
        if (z10) {
            this.f7884a |= 1;
        } else {
            this.f7884a &= -2;
        }
    }

    public final void start(int i10) {
        this.f7888e = i10;
        d(false);
    }

    @Override // androidx.compose.runtime.t2
    public void updateScope(@NotNull Function2<? super k, ? super Integer, Unit> function2) {
        this.f7887d = function2;
    }
}
