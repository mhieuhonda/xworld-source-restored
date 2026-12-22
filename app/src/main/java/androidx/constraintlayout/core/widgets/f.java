package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class f extends ConstraintWidget {
    public static final int HORIZONTAL = 0;
    public static final int RELATIVE_BEGIN = 1;
    public static final int RELATIVE_END = 2;
    public static final int RELATIVE_PERCENT = 0;
    public static final int RELATIVE_UNKNOWN = -1;
    public static final int VERTICAL = 1;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f11406d0;
    protected float mRelativePercent = -1.0f;
    protected int mRelativeBegin = -1;
    protected int mRelativeEnd = -1;
    protected boolean guidelineUseRtl = true;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public ConstraintAnchor f11403a0 = this.mTop;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f11404b0 = 0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f11405c0 = 0;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11407a;

        static {
            int[] iArr = new int[ConstraintAnchor.Type.values().length];
            f11407a = iArr;
            try {
                iArr[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11407a[ConstraintAnchor.Type.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11407a[ConstraintAnchor.Type.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11407a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11407a[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11407a[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11407a[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f11407a[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f11407a[ConstraintAnchor.Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public f() {
        this.mAnchors.clear();
        this.mAnchors.add(this.f11403a0);
        int length = this.mListAnchors.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.mListAnchors[i10] = this.f11403a0;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void addToSolver(androidx.constraintlayout.core.d dVar, boolean z10) {
        d dVar2 = (d) getParent();
        if (dVar2 == null) {
            return;
        }
        ConstraintAnchor anchor = dVar2.getAnchor(ConstraintAnchor.Type.LEFT);
        ConstraintAnchor anchor2 = dVar2.getAnchor(ConstraintAnchor.Type.RIGHT);
        ConstraintWidget constraintWidget = this.mParent;
        boolean z11 = constraintWidget != null && constraintWidget.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (this.f11404b0 == 0) {
            anchor = dVar2.getAnchor(ConstraintAnchor.Type.TOP);
            anchor2 = dVar2.getAnchor(ConstraintAnchor.Type.BOTTOM);
            ConstraintWidget constraintWidget2 = this.mParent;
            z11 = constraintWidget2 != null && constraintWidget2.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        }
        if (this.f11406d0 && this.f11403a0.hasFinalValue()) {
            SolverVariable solverVariableCreateObjectVariable = dVar.createObjectVariable(this.f11403a0);
            dVar.addEquality(solverVariableCreateObjectVariable, this.f11403a0.getFinalValue());
            if (this.mRelativeBegin != -1) {
                if (z11) {
                    dVar.addGreaterThan(dVar.createObjectVariable(anchor2), solverVariableCreateObjectVariable, 0, 5);
                }
            } else if (this.mRelativeEnd != -1 && z11) {
                SolverVariable solverVariableCreateObjectVariable2 = dVar.createObjectVariable(anchor2);
                dVar.addGreaterThan(solverVariableCreateObjectVariable, dVar.createObjectVariable(anchor), 0, 5);
                dVar.addGreaterThan(solverVariableCreateObjectVariable2, solverVariableCreateObjectVariable, 0, 5);
            }
            this.f11406d0 = false;
            return;
        }
        if (this.mRelativeBegin != -1) {
            SolverVariable solverVariableCreateObjectVariable3 = dVar.createObjectVariable(this.f11403a0);
            dVar.addEquality(solverVariableCreateObjectVariable3, dVar.createObjectVariable(anchor), this.mRelativeBegin, 8);
            if (z11) {
                dVar.addGreaterThan(dVar.createObjectVariable(anchor2), solverVariableCreateObjectVariable3, 0, 5);
                return;
            }
            return;
        }
        if (this.mRelativeEnd == -1) {
            if (this.mRelativePercent != -1.0f) {
                dVar.addConstraint(androidx.constraintlayout.core.d.createRowDimensionPercent(dVar, dVar.createObjectVariable(this.f11403a0), dVar.createObjectVariable(anchor2), this.mRelativePercent));
                return;
            }
            return;
        }
        SolverVariable solverVariableCreateObjectVariable4 = dVar.createObjectVariable(this.f11403a0);
        SolverVariable solverVariableCreateObjectVariable5 = dVar.createObjectVariable(anchor2);
        dVar.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable5, -this.mRelativeEnd, 8);
        if (z11) {
            dVar.addGreaterThan(solverVariableCreateObjectVariable4, dVar.createObjectVariable(anchor), 0, 5);
            dVar.addGreaterThan(solverVariableCreateObjectVariable5, solverVariableCreateObjectVariable4, 0, 5);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public boolean allowedInBarrier() {
        return true;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void copy(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> map) {
        super.copy(constraintWidget, map);
        f fVar = (f) constraintWidget;
        this.mRelativePercent = fVar.mRelativePercent;
        this.mRelativeBegin = fVar.mRelativeBegin;
        this.mRelativeEnd = fVar.mRelativeEnd;
        this.guidelineUseRtl = fVar.guidelineUseRtl;
        setOrientation(fVar.f11404b0);
    }

    public void cyclePosition() {
        if (this.mRelativeBegin != -1) {
            o();
        } else if (this.mRelativePercent != -1.0f) {
            n();
        } else if (this.mRelativeEnd != -1) {
            m();
        }
    }

    public ConstraintAnchor getAnchor() {
        return this.f11403a0;
    }

    public int getOrientation() {
        return this.f11404b0;
    }

    public int getRelativeBegin() {
        return this.mRelativeBegin;
    }

    public int getRelativeBehaviour() {
        if (this.mRelativePercent != -1.0f) {
            return 0;
        }
        if (this.mRelativeBegin != -1) {
            return 1;
        }
        return this.mRelativeEnd != -1 ? 2 : -1;
    }

    public int getRelativeEnd() {
        return this.mRelativeEnd;
    }

    public float getRelativePercent() {
        return this.mRelativePercent;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public String getType() {
        return "Guideline";
    }

    public boolean isPercent() {
        return this.mRelativePercent != -1.0f && this.mRelativeBegin == -1 && this.mRelativeEnd == -1;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public boolean isResolvedHorizontally() {
        return this.f11406d0;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public boolean isResolvedVertically() {
        return this.f11406d0;
    }

    public void m() {
        int x10 = getX();
        if (this.f11404b0 == 0) {
            x10 = getY();
        }
        setGuideBegin(x10);
    }

    public void n() {
        int width = getParent().getWidth() - getX();
        if (this.f11404b0 == 0) {
            width = getParent().getHeight() - getY();
        }
        setGuideEnd(width);
    }

    public void o() {
        float x10 = getX() / getParent().getWidth();
        if (this.f11404b0 == 0) {
            x10 = getY() / getParent().getHeight();
        }
        setGuidePercent(x10);
    }

    public void setFinalValue(int i10) {
        this.f11403a0.setFinalValue(i10);
        this.f11406d0 = true;
    }

    public void setGuideBegin(int i10) {
        if (i10 > -1) {
            this.mRelativePercent = -1.0f;
            this.mRelativeBegin = i10;
            this.mRelativeEnd = -1;
        }
    }

    public void setGuideEnd(int i10) {
        if (i10 > -1) {
            this.mRelativePercent = -1.0f;
            this.mRelativeBegin = -1;
            this.mRelativeEnd = i10;
        }
    }

    public void setGuidePercent(int i10) {
        setGuidePercent(i10 / 100.0f);
    }

    public void setMinimumPosition(int i10) {
        this.f11405c0 = i10;
    }

    public void setOrientation(int i10) {
        if (this.f11404b0 == i10) {
            return;
        }
        this.f11404b0 = i10;
        this.mAnchors.clear();
        if (this.f11404b0 == 1) {
            this.f11403a0 = this.mLeft;
        } else {
            this.f11403a0 = this.mTop;
        }
        this.mAnchors.add(this.f11403a0);
        int length = this.mListAnchors.length;
        for (int i11 = 0; i11 < length; i11++) {
            this.mListAnchors[i11] = this.f11403a0;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void updateFromSolver(androidx.constraintlayout.core.d dVar, boolean z10) {
        if (getParent() == null) {
            return;
        }
        int objectVariableValue = dVar.getObjectVariableValue(this.f11403a0);
        if (this.f11404b0 == 1) {
            setX(objectVariableValue);
            setY(0);
            setHeight(getParent().getHeight());
            setWidth(0);
            return;
        }
        setX(0);
        setY(objectVariableValue);
        setWidth(getParent().getWidth());
        setHeight(0);
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public ConstraintAnchor getAnchor(ConstraintAnchor.Type type) {
        int i10 = a.f11407a[type.ordinal()];
        if (i10 == 1 || i10 == 2) {
            if (this.f11404b0 == 1) {
                return this.f11403a0;
            }
            return null;
        }
        if ((i10 == 3 || i10 == 4) && this.f11404b0 == 0) {
            return this.f11403a0;
        }
        return null;
    }

    public void setGuidePercent(float f10) {
        if (f10 > -1.0f) {
            this.mRelativePercent = f10;
            this.mRelativeBegin = -1;
            this.mRelativeEnd = -1;
        }
    }
}
