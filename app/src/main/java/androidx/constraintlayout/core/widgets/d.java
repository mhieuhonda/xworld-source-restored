package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class d extends l {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public androidx.constraintlayout.core.widgets.analyzer.b f11353a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f11354b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f11355c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f11356d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f11357e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f11358f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f11359g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public c[] f11360h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public c[] f11361i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f11362j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f11363k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f11364l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f11365m0;
    public androidx.constraintlayout.core.widgets.analyzer.e mDependencyGraph;
    public boolean mGroupsWrapOptimized;
    public int mHorizontalChainsSize;
    public boolean mHorizontalWrapOptimized;
    public b.a mMeasure;
    protected b.InterfaceC0162b mMeasurer;
    public androidx.constraintlayout.core.e mMetrics;
    public boolean mSkipSolver;
    protected androidx.constraintlayout.core.d mSystem;
    public int mVerticalChainsSize;
    public boolean mVerticalWrapOptimized;
    public int mWrapFixedHeight;
    public int mWrapFixedWidth;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public WeakReference f11366n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public WeakReference f11367o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public WeakReference f11368p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public WeakReference f11369q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public HashSet f11370r0;

    public d() {
        this.f11353a0 = new androidx.constraintlayout.core.widgets.analyzer.b(this);
        this.mDependencyGraph = new androidx.constraintlayout.core.widgets.analyzer.e(this);
        this.mMeasurer = null;
        this.f11355c0 = false;
        this.mSystem = new androidx.constraintlayout.core.d();
        this.mHorizontalChainsSize = 0;
        this.mVerticalChainsSize = 0;
        this.f11360h0 = new c[4];
        this.f11361i0 = new c[4];
        this.mGroupsWrapOptimized = false;
        this.mHorizontalWrapOptimized = false;
        this.mVerticalWrapOptimized = false;
        this.mWrapFixedWidth = 0;
        this.mWrapFixedHeight = 0;
        this.f11362j0 = i.OPTIMIZATION_STANDARD;
        this.mSkipSolver = false;
        this.f11363k0 = false;
        this.f11364l0 = false;
        this.f11365m0 = 0;
        this.f11366n0 = null;
        this.f11367o0 = null;
        this.f11368p0 = null;
        this.f11369q0 = null;
        this.f11370r0 = new HashSet();
        this.mMeasure = new b.a();
    }

    public boolean addChildrenToSolver(androidx.constraintlayout.core.d dVar) {
        d dVar2;
        androidx.constraintlayout.core.d dVar3;
        boolean zOptimizeFor = optimizeFor(64);
        addToSolver(dVar, zOptimizeFor);
        int size = this.mChildren.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            ConstraintWidget constraintWidget = this.mChildren.get(i10);
            constraintWidget.setInBarrier(0, false);
            constraintWidget.setInBarrier(1, false);
            if (constraintWidget instanceof a) {
                z10 = true;
            }
        }
        if (z10) {
            for (int i11 = 0; i11 < size; i11++) {
                ConstraintWidget constraintWidget2 = this.mChildren.get(i11);
                if (constraintWidget2 instanceof a) {
                    ((a) constraintWidget2).markWidgets();
                }
            }
        }
        this.f11370r0.clear();
        for (int i12 = 0; i12 < size; i12++) {
            ConstraintWidget constraintWidget3 = this.mChildren.get(i12);
            if (constraintWidget3.b()) {
                if (constraintWidget3 instanceof k) {
                    this.f11370r0.add(constraintWidget3);
                } else {
                    constraintWidget3.addToSolver(dVar, zOptimizeFor);
                }
            }
        }
        while (this.f11370r0.size() > 0) {
            int size2 = this.f11370r0.size();
            Iterator it = this.f11370r0.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                k kVar = (k) ((ConstraintWidget) it.next());
                if (kVar.contains(this.f11370r0)) {
                    kVar.addToSolver(dVar, zOptimizeFor);
                    this.f11370r0.remove(kVar);
                    break;
                }
            }
            if (size2 == this.f11370r0.size()) {
                Iterator it2 = this.f11370r0.iterator();
                while (it2.hasNext()) {
                    ((ConstraintWidget) it2.next()).addToSolver(dVar, zOptimizeFor);
                }
                this.f11370r0.clear();
            }
        }
        if (androidx.constraintlayout.core.d.USE_DEPENDENCY_ORDERING) {
            HashSet<ConstraintWidget> hashSet = new HashSet<>();
            for (int i13 = 0; i13 < size; i13++) {
                ConstraintWidget constraintWidget4 = this.mChildren.get(i13);
                if (!constraintWidget4.b()) {
                    hashSet.add(constraintWidget4);
                }
            }
            dVar2 = this;
            dVar3 = dVar;
            dVar2.addChildrenToSolverByDependency(this, dVar3, hashSet, getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT ? 0 : 1, false);
            for (ConstraintWidget constraintWidget5 : hashSet) {
                i.a(this, dVar3, constraintWidget5);
                constraintWidget5.addToSolver(dVar3, zOptimizeFor);
            }
        } else {
            dVar2 = this;
            dVar3 = dVar;
            for (int i14 = 0; i14 < size; i14++) {
                ConstraintWidget constraintWidget6 = dVar2.mChildren.get(i14);
                if (constraintWidget6 instanceof d) {
                    ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget6.mListDimensionBehaviors;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    if (dimensionBehaviour == dimensionBehaviour3) {
                        constraintWidget6.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
                    }
                    if (dimensionBehaviour2 == dimensionBehaviour3) {
                        constraintWidget6.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
                    }
                    constraintWidget6.addToSolver(dVar3, zOptimizeFor);
                    if (dimensionBehaviour == dimensionBehaviour3) {
                        constraintWidget6.setHorizontalDimensionBehaviour(dimensionBehaviour);
                    }
                    if (dimensionBehaviour2 == dimensionBehaviour3) {
                        constraintWidget6.setVerticalDimensionBehaviour(dimensionBehaviour2);
                    }
                } else {
                    i.a(this, dVar3, constraintWidget6);
                    if (!constraintWidget6.b()) {
                        constraintWidget6.addToSolver(dVar3, zOptimizeFor);
                    }
                }
            }
        }
        if (dVar2.mHorizontalChainsSize > 0) {
            b.applyChainConstraints(this, dVar3, null, 0);
        }
        if (dVar2.mVerticalChainsSize > 0) {
            b.applyChainConstraints(this, dVar3, null, 1);
        }
        return true;
    }

    public void addHorizontalWrapMaxVariable(ConstraintAnchor constraintAnchor) {
        WeakReference weakReference = this.f11369q0;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.getFinalValue() > ((ConstraintAnchor) this.f11369q0.get()).getFinalValue()) {
            this.f11369q0 = new WeakReference(constraintAnchor);
        }
    }

    public void addHorizontalWrapMinVariable(ConstraintAnchor constraintAnchor) {
        WeakReference weakReference = this.f11367o0;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.getFinalValue() > ((ConstraintAnchor) this.f11367o0.get()).getFinalValue()) {
            this.f11367o0 = new WeakReference(constraintAnchor);
        }
    }

    public void defineTerminalWidgets() {
        this.mDependencyGraph.defineTerminalWidgets(getHorizontalDimensionBehaviour(), getVerticalDimensionBehaviour());
    }

    public boolean directMeasure(boolean z10) {
        return this.mDependencyGraph.directMeasure(z10);
    }

    public boolean directMeasureSetup(boolean z10) {
        return this.mDependencyGraph.directMeasureSetup(z10);
    }

    public boolean directMeasureWithOrientation(boolean z10, int i10) {
        return this.mDependencyGraph.directMeasureWithOrientation(z10, i10);
    }

    public void fillMetrics(androidx.constraintlayout.core.e eVar) {
        this.mMetrics = eVar;
        this.mSystem.fillMetrics(eVar);
    }

    public ArrayList<f> getHorizontalGuidelines() {
        ArrayList<f> arrayList = new ArrayList<>();
        int size = this.mChildren.size();
        for (int i10 = 0; i10 < size; i10++) {
            ConstraintWidget constraintWidget = this.mChildren.get(i10);
            if (constraintWidget instanceof f) {
                f fVar = (f) constraintWidget;
                if (fVar.getOrientation() == 0) {
                    arrayList.add(fVar);
                }
            }
        }
        return arrayList;
    }

    public b.InterfaceC0162b getMeasurer() {
        return this.mMeasurer;
    }

    public int getOptimizationLevel() {
        return this.f11362j0;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void getSceneString(StringBuilder sb2) {
        sb2.append(this.stringId + ":{\n");
        sb2.append("  actualWidth:" + this.f11284x);
        sb2.append(he.f.LINE_SEPARATOR_UNIX);
        sb2.append("  actualHeight:" + this.f11285y);
        sb2.append(he.f.LINE_SEPARATOR_UNIX);
        Iterator<ConstraintWidget> it = getChildren().iterator();
        while (it.hasNext()) {
            it.next().getSceneString(sb2);
            sb2.append(",\n");
        }
        sb2.append("}");
    }

    public androidx.constraintlayout.core.d getSystem() {
        return this.mSystem;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public String getType() {
        return "ConstraintLayout";
    }

    public ArrayList<f> getVerticalGuidelines() {
        ArrayList<f> arrayList = new ArrayList<>();
        int size = this.mChildren.size();
        for (int i10 = 0; i10 < size; i10++) {
            ConstraintWidget constraintWidget = this.mChildren.get(i10);
            if (constraintWidget instanceof f) {
                f fVar = (f) constraintWidget;
                if (fVar.getOrientation() == 1) {
                    arrayList.add(fVar);
                }
            }
        }
        return arrayList;
    }

    public boolean handlesInternalConstraints() {
        return false;
    }

    public void invalidateGraph() {
        this.mDependencyGraph.invalidateGraph();
    }

    public void invalidateMeasures() {
        this.mDependencyGraph.invalidateMeasures();
    }

    public boolean isHeightMeasuredTooSmall() {
        return this.f11364l0;
    }

    public boolean isRtl() {
        return this.f11355c0;
    }

    public boolean isWidthMeasuredTooSmall() {
        return this.f11363k0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0334 A[PHI: r13 r19
      0x0334: PHI (r13v9 ??) = (r13v8 ??), (r13v11 ??), (r13v11 ??), (r13v11 ??) binds: [B:153:0x02f0, B:162:0x0319, B:163:0x031b, B:165:0x0321] A[DONT_GENERATE, DONT_INLINE]
      0x0334: PHI (r19v4 ??) = (r19v3 ??), (r19v6 ??), (r19v6 ??), (r19v6 ??) binds: [B:153:0x02f0, B:162:0x0319, B:163:0x031b, B:165:0x0321] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x033b  */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v85 */
    /* JADX WARN: Type inference failed for: r0v86 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v10 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v11 */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v13 */
    /* JADX WARN: Type inference failed for: r19v14 */
    /* JADX WARN: Type inference failed for: r19v15 */
    /* JADX WARN: Type inference failed for: r19v17 */
    /* JADX WARN: Type inference failed for: r19v18 */
    /* JADX WARN: Type inference failed for: r19v19 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v20 */
    /* JADX WARN: Type inference failed for: r19v21 */
    /* JADX WARN: Type inference failed for: r19v22 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v6, types: [boolean] */
    @Override // androidx.constraintlayout.core.widgets.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void layout() {
        /*
            Method dump skipped, instruction units count: 861
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.d.layout():void");
    }

    public void m(ConstraintWidget constraintWidget, int i10) {
        if (i10 == 0) {
            n(constraintWidget);
        } else if (i10 == 1) {
            q(constraintWidget);
        }
    }

    public long measure(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.f11356d0 = i17;
        this.f11357e0 = i18;
        return this.f11353a0.solverMeasure(this, i10, i17, i18, i11, i12, i13, i14, i15, i16);
    }

    public final void n(ConstraintWidget constraintWidget) {
        int i10 = this.mHorizontalChainsSize + 1;
        c[] cVarArr = this.f11361i0;
        if (i10 >= cVarArr.length) {
            this.f11361i0 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.f11361i0[this.mHorizontalChainsSize] = new c(constraintWidget, 0, isRtl());
        this.mHorizontalChainsSize++;
    }

    public final void o(ConstraintAnchor constraintAnchor, SolverVariable solverVariable) {
        this.mSystem.addGreaterThan(solverVariable, this.mSystem.createObjectVariable(constraintAnchor), 0, 5);
    }

    public boolean optimizeFor(int i10) {
        return (this.f11362j0 & i10) == i10;
    }

    public final void p(ConstraintAnchor constraintAnchor, SolverVariable solverVariable) {
        this.mSystem.addGreaterThan(this.mSystem.createObjectVariable(constraintAnchor), solverVariable, 0, 5);
    }

    public final void q(ConstraintWidget constraintWidget) {
        int i10 = this.mVerticalChainsSize + 1;
        c[] cVarArr = this.f11360h0;
        if (i10 >= cVarArr.length) {
            this.f11360h0 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.f11360h0[this.mVerticalChainsSize] = new c(constraintWidget, 1, isRtl());
        this.mVerticalChainsSize++;
    }

    public void r(ConstraintAnchor constraintAnchor) {
        WeakReference weakReference = this.f11368p0;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.getFinalValue() > ((ConstraintAnchor) this.f11368p0.get()).getFinalValue()) {
            this.f11368p0 = new WeakReference(constraintAnchor);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.l, androidx.constraintlayout.core.widgets.ConstraintWidget
    public void reset() {
        this.mSystem.reset();
        this.f11356d0 = 0;
        this.f11358f0 = 0;
        this.f11357e0 = 0;
        this.f11359g0 = 0;
        this.mSkipSolver = false;
        super.reset();
    }

    public void s(ConstraintAnchor constraintAnchor) {
        WeakReference weakReference = this.f11366n0;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.getFinalValue() > ((ConstraintAnchor) this.f11366n0.get()).getFinalValue()) {
            this.f11366n0 = new WeakReference(constraintAnchor);
        }
    }

    public void setMeasurer(b.InterfaceC0162b interfaceC0162b) {
        this.mMeasurer = interfaceC0162b;
        this.mDependencyGraph.setMeasurer(interfaceC0162b);
    }

    public void setOptimizationLevel(int i10) {
        this.f11362j0 = i10;
        androidx.constraintlayout.core.d.USE_DEPENDENCY_ORDERING = optimizeFor(512);
    }

    public void setPadding(int i10, int i11, int i12, int i13) {
        this.f11356d0 = i10;
        this.f11357e0 = i11;
        this.f11358f0 = i12;
        this.f11359g0 = i13;
    }

    public void setPass(int i10) {
        this.f11354b0 = i10;
    }

    public void setRtl(boolean z10) {
        this.f11355c0 = z10;
    }

    public final void t() {
        this.mHorizontalChainsSize = 0;
        this.mVerticalChainsSize = 0;
    }

    public boolean updateChildrenFromSolver(androidx.constraintlayout.core.d dVar, boolean[] zArr) {
        zArr[2] = false;
        boolean zOptimizeFor = optimizeFor(64);
        updateFromSolver(dVar, zOptimizeFor);
        int size = this.mChildren.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            ConstraintWidget constraintWidget = this.mChildren.get(i10);
            constraintWidget.updateFromSolver(dVar, zOptimizeFor);
            if (constraintWidget.hasDimensionOverride()) {
                z10 = true;
            }
        }
        return z10;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void updateFromRuns(boolean z10, boolean z11) {
        super.updateFromRuns(z10, z11);
        int size = this.mChildren.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.mChildren.get(i10).updateFromRuns(z10, z11);
        }
    }

    public void updateHierarchy() {
        this.f11353a0.updateHierarchy(this);
    }

    public static boolean measure(int i10, ConstraintWidget constraintWidget, b.InterfaceC0162b interfaceC0162b, b.a aVar, int i11) {
        int i12;
        int i13;
        if (interfaceC0162b == null) {
            return false;
        }
        if (constraintWidget.getVisibility() != 8 && !(constraintWidget instanceof f) && !(constraintWidget instanceof a)) {
            aVar.horizontalBehavior = constraintWidget.getHorizontalDimensionBehaviour();
            aVar.verticalBehavior = constraintWidget.getVerticalDimensionBehaviour();
            aVar.horizontalDimension = constraintWidget.getWidth();
            aVar.verticalDimension = constraintWidget.getHeight();
            aVar.measuredNeedsSolverPass = false;
            aVar.measureStrategy = i11;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = aVar.horizontalBehavior;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            boolean z10 = dimensionBehaviour == dimensionBehaviour2;
            boolean z11 = aVar.verticalBehavior == dimensionBehaviour2;
            boolean z12 = z10 && constraintWidget.mDimensionRatio > 0.0f;
            boolean z13 = z11 && constraintWidget.mDimensionRatio > 0.0f;
            if (z10 && constraintWidget.hasDanglingDimension(0) && constraintWidget.mMatchConstraintDefaultWidth == 0 && !z12) {
                aVar.horizontalBehavior = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if (z11 && constraintWidget.mMatchConstraintDefaultHeight == 0) {
                    aVar.horizontalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
                }
                z10 = false;
            }
            if (z11 && constraintWidget.hasDanglingDimension(1) && constraintWidget.mMatchConstraintDefaultHeight == 0 && !z13) {
                aVar.verticalBehavior = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if (z10 && constraintWidget.mMatchConstraintDefaultWidth == 0) {
                    aVar.verticalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
                }
                z11 = false;
            }
            if (constraintWidget.isResolvedHorizontally()) {
                aVar.horizontalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
                z10 = false;
            }
            if (constraintWidget.isResolvedVertically()) {
                aVar.verticalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
                z11 = false;
            }
            if (z12) {
                if (constraintWidget.mResolvedMatchConstraintDefault[0] == 4) {
                    aVar.horizontalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
                } else if (!z11) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = aVar.verticalBehavior;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
                    if (dimensionBehaviour3 == dimensionBehaviour4) {
                        i13 = aVar.verticalDimension;
                    } else {
                        aVar.horizontalBehavior = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                        interfaceC0162b.measure(constraintWidget, aVar);
                        i13 = aVar.measuredHeight;
                    }
                    aVar.horizontalBehavior = dimensionBehaviour4;
                    aVar.horizontalDimension = (int) (constraintWidget.getDimensionRatio() * i13);
                }
            }
            if (z13) {
                if (constraintWidget.mResolvedMatchConstraintDefault[1] == 4) {
                    aVar.verticalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
                } else if (!z10) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = aVar.horizontalBehavior;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.FIXED;
                    if (dimensionBehaviour5 == dimensionBehaviour6) {
                        i12 = aVar.horizontalDimension;
                    } else {
                        aVar.verticalBehavior = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                        interfaceC0162b.measure(constraintWidget, aVar);
                        i12 = aVar.measuredWidth;
                    }
                    aVar.verticalBehavior = dimensionBehaviour6;
                    if (constraintWidget.getDimensionRatioSide() == -1) {
                        aVar.verticalDimension = (int) (i12 / constraintWidget.getDimensionRatio());
                    } else {
                        aVar.verticalDimension = (int) (constraintWidget.getDimensionRatio() * i12);
                    }
                }
            }
            interfaceC0162b.measure(constraintWidget, aVar);
            constraintWidget.setWidth(aVar.measuredWidth);
            constraintWidget.setHeight(aVar.measuredHeight);
            constraintWidget.setHasBaseline(aVar.measuredHasBaseline);
            constraintWidget.setBaselineDistance(aVar.measuredBaseline);
            aVar.measureStrategy = b.a.SELF_DIMENSIONS;
            return aVar.measuredNeedsSolverPass;
        }
        aVar.measuredWidth = 0;
        aVar.measuredHeight = 0;
        return false;
    }

    public d(int i10, int i11, int i12, int i13) {
        super(i10, i11, i12, i13);
        this.f11353a0 = new androidx.constraintlayout.core.widgets.analyzer.b(this);
        this.mDependencyGraph = new androidx.constraintlayout.core.widgets.analyzer.e(this);
        this.mMeasurer = null;
        this.f11355c0 = false;
        this.mSystem = new androidx.constraintlayout.core.d();
        this.mHorizontalChainsSize = 0;
        this.mVerticalChainsSize = 0;
        this.f11360h0 = new c[4];
        this.f11361i0 = new c[4];
        this.mGroupsWrapOptimized = false;
        this.mHorizontalWrapOptimized = false;
        this.mVerticalWrapOptimized = false;
        this.mWrapFixedWidth = 0;
        this.mWrapFixedHeight = 0;
        this.f11362j0 = i.OPTIMIZATION_STANDARD;
        this.mSkipSolver = false;
        this.f11363k0 = false;
        this.f11364l0 = false;
        this.f11365m0 = 0;
        this.f11366n0 = null;
        this.f11367o0 = null;
        this.f11368p0 = null;
        this.f11369q0 = null;
        this.f11370r0 = new HashSet();
        this.mMeasure = new b.a();
    }

    public d(int i10, int i11) {
        super(i10, i11);
        this.f11353a0 = new androidx.constraintlayout.core.widgets.analyzer.b(this);
        this.mDependencyGraph = new androidx.constraintlayout.core.widgets.analyzer.e(this);
        this.mMeasurer = null;
        this.f11355c0 = false;
        this.mSystem = new androidx.constraintlayout.core.d();
        this.mHorizontalChainsSize = 0;
        this.mVerticalChainsSize = 0;
        this.f11360h0 = new c[4];
        this.f11361i0 = new c[4];
        this.mGroupsWrapOptimized = false;
        this.mHorizontalWrapOptimized = false;
        this.mVerticalWrapOptimized = false;
        this.mWrapFixedWidth = 0;
        this.mWrapFixedHeight = 0;
        this.f11362j0 = i.OPTIMIZATION_STANDARD;
        this.mSkipSolver = false;
        this.f11363k0 = false;
        this.f11364l0 = false;
        this.f11365m0 = 0;
        this.f11366n0 = null;
        this.f11367o0 = null;
        this.f11368p0 = null;
        this.f11369q0 = null;
        this.f11370r0 = new HashSet();
        this.mMeasure = new b.a();
    }

    public d(String str, int i10, int i11) {
        super(i10, i11);
        this.f11353a0 = new androidx.constraintlayout.core.widgets.analyzer.b(this);
        this.mDependencyGraph = new androidx.constraintlayout.core.widgets.analyzer.e(this);
        this.mMeasurer = null;
        this.f11355c0 = false;
        this.mSystem = new androidx.constraintlayout.core.d();
        this.mHorizontalChainsSize = 0;
        this.mVerticalChainsSize = 0;
        this.f11360h0 = new c[4];
        this.f11361i0 = new c[4];
        this.mGroupsWrapOptimized = false;
        this.mHorizontalWrapOptimized = false;
        this.mVerticalWrapOptimized = false;
        this.mWrapFixedWidth = 0;
        this.mWrapFixedHeight = 0;
        this.f11362j0 = i.OPTIMIZATION_STANDARD;
        this.mSkipSolver = false;
        this.f11363k0 = false;
        this.f11364l0 = false;
        this.f11365m0 = 0;
        this.f11366n0 = null;
        this.f11367o0 = null;
        this.f11368p0 = null;
        this.f11369q0 = null;
        this.f11370r0 = new HashSet();
        this.mMeasure = new b.a();
        setDebugName(str);
    }
}
