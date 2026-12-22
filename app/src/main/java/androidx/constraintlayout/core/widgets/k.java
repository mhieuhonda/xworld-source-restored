package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.b;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public class k extends h {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f11409a0 = 0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f11410b0 = 0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f11411c0 = 0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f11412d0 = 0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f11413e0 = 0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f11414f0 = 0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f11415g0 = 0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f11416h0 = 0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f11417i0 = false;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f11418j0 = 0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f11419k0 = 0;
    protected b.a mMeasure = new b.a();

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public b.InterfaceC0162b f11420l0 = null;

    public void applyRtl(boolean z10) {
        int i10 = this.f11413e0;
        if (i10 > 0 || this.f11414f0 > 0) {
            if (z10) {
                this.f11415g0 = this.f11414f0;
                this.f11416h0 = i10;
            } else {
                this.f11415g0 = i10;
                this.f11416h0 = this.f11414f0;
            }
        }
    }

    public void captureWidgets() {
        for (int i10 = 0; i10 < this.mWidgetsCount; i10++) {
            ConstraintWidget constraintWidget = this.mWidgets[i10];
            if (constraintWidget != null) {
                constraintWidget.setInVirtualLayout(true);
            }
        }
    }

    public boolean contains(HashSet<ConstraintWidget> hashSet) {
        for (int i10 = 0; i10 < this.mWidgetsCount; i10++) {
            if (hashSet.contains(this.mWidgets[i10])) {
                return true;
            }
        }
        return false;
    }

    public int getMeasuredHeight() {
        return this.f11419k0;
    }

    public int getMeasuredWidth() {
        return this.f11418j0;
    }

    public int getPaddingBottom() {
        return this.f11410b0;
    }

    public int getPaddingLeft() {
        return this.f11415g0;
    }

    public int getPaddingRight() {
        return this.f11416h0;
    }

    public int getPaddingTop() {
        return this.f11409a0;
    }

    public void measure(int i10, int i11, int i12, int i13) {
    }

    public boolean measureChildren() {
        ConstraintWidget constraintWidget = this.mParent;
        b.InterfaceC0162b measurer = constraintWidget != null ? ((d) constraintWidget).getMeasurer() : null;
        if (measurer == null) {
            return false;
        }
        for (int i10 = 0; i10 < this.mWidgetsCount; i10++) {
            ConstraintWidget constraintWidget2 = this.mWidgets[i10];
            if (constraintWidget2 != null && !(constraintWidget2 instanceof f)) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = constraintWidget2.getDimensionBehaviour(0);
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = constraintWidget2.getDimensionBehaviour(1);
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour != dimensionBehaviour3 || constraintWidget2.mMatchConstraintDefaultWidth == 1 || dimensionBehaviour2 != dimensionBehaviour3 || constraintWidget2.mMatchConstraintDefaultHeight == 1) {
                    if (dimensionBehaviour == dimensionBehaviour3) {
                        dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    }
                    if (dimensionBehaviour2 == dimensionBehaviour3) {
                        dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    }
                    b.a aVar = this.mMeasure;
                    aVar.horizontalBehavior = dimensionBehaviour;
                    aVar.verticalBehavior = dimensionBehaviour2;
                    aVar.horizontalDimension = constraintWidget2.getWidth();
                    this.mMeasure.verticalDimension = constraintWidget2.getHeight();
                    measurer.measure(constraintWidget2, this.mMeasure);
                    constraintWidget2.setWidth(this.mMeasure.measuredWidth);
                    constraintWidget2.setHeight(this.mMeasure.measuredHeight);
                    constraintWidget2.setBaselineDistance(this.mMeasure.measuredBaseline);
                }
            }
        }
        return true;
    }

    public boolean needSolverPass() {
        return this.f11417i0;
    }

    public void needsCallbackFromSolver(boolean z10) {
        this.f11417i0 = z10;
    }

    public void setMeasure(int i10, int i11) {
        this.f11418j0 = i10;
        this.f11419k0 = i11;
    }

    public void setPadding(int i10) {
        this.f11411c0 = i10;
        this.f11409a0 = i10;
        this.f11412d0 = i10;
        this.f11410b0 = i10;
        this.f11413e0 = i10;
        this.f11414f0 = i10;
    }

    public void setPaddingBottom(int i10) {
        this.f11410b0 = i10;
    }

    public void setPaddingEnd(int i10) {
        this.f11414f0 = i10;
    }

    public void setPaddingLeft(int i10) {
        this.f11411c0 = i10;
        this.f11415g0 = i10;
    }

    public void setPaddingRight(int i10) {
        this.f11412d0 = i10;
        this.f11416h0 = i10;
    }

    public void setPaddingStart(int i10) {
        this.f11413e0 = i10;
        this.f11415g0 = i10;
        this.f11416h0 = i10;
    }

    public void setPaddingTop(int i10) {
        this.f11409a0 = i10;
    }

    @Override // androidx.constraintlayout.core.widgets.h, androidx.constraintlayout.core.widgets.g
    public void updateConstraints(d dVar) {
        captureWidgets();
    }

    public void measure(ConstraintWidget constraintWidget, ConstraintWidget.DimensionBehaviour dimensionBehaviour, int i10, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, int i11) {
        while (this.f11420l0 == null && getParent() != null) {
            this.f11420l0 = ((d) getParent()).getMeasurer();
        }
        b.a aVar = this.mMeasure;
        aVar.horizontalBehavior = dimensionBehaviour;
        aVar.verticalBehavior = dimensionBehaviour2;
        aVar.horizontalDimension = i10;
        aVar.verticalDimension = i11;
        this.f11420l0.measure(constraintWidget, aVar);
        constraintWidget.setWidth(this.mMeasure.measuredWidth);
        constraintWidget.setHeight(this.mMeasure.measuredHeight);
        constraintWidget.setHasBaseline(this.mMeasure.measuredHasBaseline);
        constraintWidget.setBaselineDistance(this.mMeasure.measuredBaseline);
    }
}
