package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class a extends h {
    public static final int BOTTOM = 3;
    public static final int LEFT = 0;
    public static final int RIGHT = 1;
    public static final int TOP = 2;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f11289a0 = 0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f11290b0 = true;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f11291c0 = 0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f11292d0 = false;

    public a() {
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void addToSolver(androidx.constraintlayout.core.d dVar, boolean z10) {
        ConstraintAnchor[] constraintAnchorArr;
        boolean z11;
        int i10;
        int i11;
        int i12;
        ConstraintAnchor[] constraintAnchorArr2 = this.mListAnchors;
        constraintAnchorArr2[0] = this.mLeft;
        constraintAnchorArr2[2] = this.mTop;
        constraintAnchorArr2[1] = this.mRight;
        constraintAnchorArr2[3] = this.mBottom;
        int i13 = 0;
        while (true) {
            constraintAnchorArr = this.mListAnchors;
            if (i13 >= constraintAnchorArr.length) {
                break;
            }
            ConstraintAnchor constraintAnchor = constraintAnchorArr[i13];
            constraintAnchor.f11255e = dVar.createObjectVariable(constraintAnchor);
            i13++;
        }
        int i14 = this.f11289a0;
        if (i14 < 0 || i14 >= 4) {
            return;
        }
        ConstraintAnchor constraintAnchor2 = constraintAnchorArr[i14];
        if (!this.f11292d0) {
            allSolved();
        }
        if (this.f11292d0) {
            this.f11292d0 = false;
            int i15 = this.f11289a0;
            if (i15 == 0 || i15 == 1) {
                dVar.addEquality(this.mLeft.f11255e, this.mX);
                dVar.addEquality(this.mRight.f11255e, this.mX);
                return;
            } else {
                if (i15 == 2 || i15 == 3) {
                    dVar.addEquality(this.mTop.f11255e, this.mY);
                    dVar.addEquality(this.mBottom.f11255e, this.mY);
                    return;
                }
                return;
            }
        }
        for (int i16 = 0; i16 < this.mWidgetsCount; i16++) {
            ConstraintWidget constraintWidget = this.mWidgets[i16];
            if ((this.f11290b0 || constraintWidget.allowedInBarrier()) && ((((i11 = this.f11289a0) == 0 || i11 == 1) && constraintWidget.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.mLeft.mTarget != null && constraintWidget.mRight.mTarget != null) || (((i12 = this.f11289a0) == 2 || i12 == 3) && constraintWidget.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.mTop.mTarget != null && constraintWidget.mBottom.mTarget != null))) {
                z11 = true;
                break;
            }
        }
        z11 = false;
        boolean z12 = this.mLeft.hasCenteredDependents() || this.mRight.hasCenteredDependents();
        boolean z13 = this.mTop.hasCenteredDependents() || this.mBottom.hasCenteredDependents();
        int i17 = !(!z11 && (((i10 = this.f11289a0) == 0 && z12) || ((i10 == 2 && z13) || ((i10 == 1 && z12) || (i10 == 3 && z13))))) ? 4 : 5;
        for (int i18 = 0; i18 < this.mWidgetsCount; i18++) {
            ConstraintWidget constraintWidget2 = this.mWidgets[i18];
            if (this.f11290b0 || constraintWidget2.allowedInBarrier()) {
                SolverVariable solverVariableCreateObjectVariable = dVar.createObjectVariable(constraintWidget2.mListAnchors[this.f11289a0]);
                ConstraintAnchor[] constraintAnchorArr3 = constraintWidget2.mListAnchors;
                int i19 = this.f11289a0;
                ConstraintAnchor constraintAnchor3 = constraintAnchorArr3[i19];
                constraintAnchor3.f11255e = solverVariableCreateObjectVariable;
                ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
                int i20 = (constraintAnchor4 == null || constraintAnchor4.mOwner != this) ? 0 : constraintAnchor3.mMargin;
                if (i19 == 0 || i19 == 2) {
                    dVar.addLowerBarrier(constraintAnchor2.f11255e, solverVariableCreateObjectVariable, this.f11291c0 - i20, z11);
                } else {
                    dVar.addGreaterBarrier(constraintAnchor2.f11255e, solverVariableCreateObjectVariable, this.f11291c0 + i20, z11);
                }
                dVar.addEquality(constraintAnchor2.f11255e, solverVariableCreateObjectVariable, this.f11291c0 + i20, i17);
            }
        }
        int i21 = this.f11289a0;
        if (i21 == 0) {
            dVar.addEquality(this.mRight.f11255e, this.mLeft.f11255e, 0, 8);
            dVar.addEquality(this.mLeft.f11255e, this.mParent.mRight.f11255e, 0, 4);
            dVar.addEquality(this.mLeft.f11255e, this.mParent.mLeft.f11255e, 0, 0);
            return;
        }
        if (i21 == 1) {
            dVar.addEquality(this.mLeft.f11255e, this.mRight.f11255e, 0, 8);
            dVar.addEquality(this.mLeft.f11255e, this.mParent.mLeft.f11255e, 0, 4);
            dVar.addEquality(this.mLeft.f11255e, this.mParent.mRight.f11255e, 0, 0);
        } else if (i21 == 2) {
            dVar.addEquality(this.mBottom.f11255e, this.mTop.f11255e, 0, 8);
            dVar.addEquality(this.mTop.f11255e, this.mParent.mBottom.f11255e, 0, 4);
            dVar.addEquality(this.mTop.f11255e, this.mParent.mTop.f11255e, 0, 0);
        } else if (i21 == 3) {
            dVar.addEquality(this.mTop.f11255e, this.mBottom.f11255e, 0, 8);
            dVar.addEquality(this.mTop.f11255e, this.mParent.mTop.f11255e, 0, 4);
            dVar.addEquality(this.mTop.f11255e, this.mParent.mBottom.f11255e, 0, 0);
        }
    }

    public boolean allSolved() {
        int i10;
        int i11;
        int i12;
        boolean z10 = true;
        int i13 = 0;
        while (true) {
            i10 = this.mWidgetsCount;
            if (i13 >= i10) {
                break;
            }
            ConstraintWidget constraintWidget = this.mWidgets[i13];
            if ((this.f11290b0 || constraintWidget.allowedInBarrier()) && ((((i11 = this.f11289a0) == 0 || i11 == 1) && !constraintWidget.isResolvedHorizontally()) || (((i12 = this.f11289a0) == 2 || i12 == 3) && !constraintWidget.isResolvedVertically()))) {
                z10 = false;
            }
            i13++;
        }
        if (!z10 || i10 <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z11 = false;
        for (int i14 = 0; i14 < this.mWidgetsCount; i14++) {
            ConstraintWidget constraintWidget2 = this.mWidgets[i14];
            if (this.f11290b0 || constraintWidget2.allowedInBarrier()) {
                if (!z11) {
                    int i15 = this.f11289a0;
                    if (i15 == 0) {
                        iMax = constraintWidget2.getAnchor(ConstraintAnchor.Type.LEFT).getFinalValue();
                    } else if (i15 == 1) {
                        iMax = constraintWidget2.getAnchor(ConstraintAnchor.Type.RIGHT).getFinalValue();
                    } else if (i15 == 2) {
                        iMax = constraintWidget2.getAnchor(ConstraintAnchor.Type.TOP).getFinalValue();
                    } else if (i15 == 3) {
                        iMax = constraintWidget2.getAnchor(ConstraintAnchor.Type.BOTTOM).getFinalValue();
                    }
                    z11 = true;
                }
                int i16 = this.f11289a0;
                if (i16 == 0) {
                    iMax = Math.min(iMax, constraintWidget2.getAnchor(ConstraintAnchor.Type.LEFT).getFinalValue());
                } else if (i16 == 1) {
                    iMax = Math.max(iMax, constraintWidget2.getAnchor(ConstraintAnchor.Type.RIGHT).getFinalValue());
                } else if (i16 == 2) {
                    iMax = Math.min(iMax, constraintWidget2.getAnchor(ConstraintAnchor.Type.TOP).getFinalValue());
                } else if (i16 == 3) {
                    iMax = Math.max(iMax, constraintWidget2.getAnchor(ConstraintAnchor.Type.BOTTOM).getFinalValue());
                }
            }
        }
        int i17 = iMax + this.f11291c0;
        int i18 = this.f11289a0;
        if (i18 == 0 || i18 == 1) {
            setFinalHorizontal(i17, i17);
        } else {
            setFinalVertical(i17, i17);
        }
        this.f11292d0 = true;
        return true;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public boolean allowedInBarrier() {
        return true;
    }

    @Deprecated
    public boolean allowsGoneWidget() {
        return this.f11290b0;
    }

    @Override // androidx.constraintlayout.core.widgets.h, androidx.constraintlayout.core.widgets.ConstraintWidget
    public void copy(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> map) {
        super.copy(constraintWidget, map);
        a aVar = (a) constraintWidget;
        this.f11289a0 = aVar.f11289a0;
        this.f11290b0 = aVar.f11290b0;
        this.f11291c0 = aVar.f11291c0;
    }

    public boolean getAllowsGoneWidget() {
        return this.f11290b0;
    }

    public int getBarrierType() {
        return this.f11289a0;
    }

    public int getMargin() {
        return this.f11291c0;
    }

    public int getOrientation() {
        int i10 = this.f11289a0;
        if (i10 == 0 || i10 == 1) {
            return 0;
        }
        return (i10 == 2 || i10 == 3) ? 1 : -1;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public boolean isResolvedHorizontally() {
        return this.f11292d0;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public boolean isResolvedVertically() {
        return this.f11292d0;
    }

    public void markWidgets() {
        for (int i10 = 0; i10 < this.mWidgetsCount; i10++) {
            ConstraintWidget constraintWidget = this.mWidgets[i10];
            if (this.f11290b0 || constraintWidget.allowedInBarrier()) {
                int i11 = this.f11289a0;
                if (i11 == 0 || i11 == 1) {
                    constraintWidget.setInBarrier(0, true);
                } else if (i11 == 2 || i11 == 3) {
                    constraintWidget.setInBarrier(1, true);
                }
            }
        }
    }

    public void setAllowsGoneWidget(boolean z10) {
        this.f11290b0 = z10;
    }

    public void setBarrierType(int i10) {
        this.f11289a0 = i10;
    }

    public void setMargin(int i10) {
        this.f11291c0 = i10;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public String toString() {
        String str = "[Barrier] " + getDebugName() + " {";
        for (int i10 = 0; i10 < this.mWidgetsCount; i10++) {
            ConstraintWidget constraintWidget = this.mWidgets[i10];
            if (i10 > 0) {
                str = str + ", ";
            }
            str = str + constraintWidget.getDebugName();
        }
        return str + "}";
    }

    public a(String str) {
        setDebugName(str);
    }
}
