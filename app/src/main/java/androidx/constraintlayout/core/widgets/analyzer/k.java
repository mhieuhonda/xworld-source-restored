package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.core.widgets.analyzer.WidgetRun;

/* JADX INFO: loaded from: classes3.dex */
public class k extends WidgetRun {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int[] f11322e = new int[2];

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11323a;

        static {
            int[] iArr = new int[WidgetRun.RunType.values().length];
            f11323a = iArr;
            try {
                iArr[WidgetRun.RunType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11323a[WidgetRun.RunType.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11323a[WidgetRun.RunType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public k(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        this.start.f11294b = DependencyNode.Type.LEFT;
        this.end.f11294b = DependencyNode.Type.RIGHT;
        this.orientation = 0;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void a() {
        ConstraintWidget parent;
        ConstraintWidget parent2;
        ConstraintWidget constraintWidget = this.f11300a;
        if (constraintWidget.measured) {
            this.f11302c.resolve(constraintWidget.getWidth());
        }
        if (this.f11302c.resolved) {
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = this.dimensionBehavior;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
            if (dimensionBehaviour == dimensionBehaviour2 && (parent = this.f11300a.getParent()) != null && (parent.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.FIXED || parent.getHorizontalDimensionBehaviour() == dimensionBehaviour2)) {
                addTarget(this.start, parent.horizontalRun.start, this.f11300a.mLeft.getMargin());
                addTarget(this.end, parent.horizontalRun.end, -this.f11300a.mRight.getMargin());
                return;
            }
        } else {
            ConstraintWidget.DimensionBehaviour horizontalDimensionBehaviour = this.f11300a.getHorizontalDimensionBehaviour();
            this.dimensionBehavior = horizontalDimensionBehaviour;
            if (horizontalDimensionBehaviour != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                if (horizontalDimensionBehaviour == dimensionBehaviour3 && (parent2 = this.f11300a.getParent()) != null && (parent2.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.FIXED || parent2.getHorizontalDimensionBehaviour() == dimensionBehaviour3)) {
                    int width = (parent2.getWidth() - this.f11300a.mLeft.getMargin()) - this.f11300a.mRight.getMargin();
                    addTarget(this.start, parent2.horizontalRun.start, this.f11300a.mLeft.getMargin());
                    addTarget(this.end, parent2.horizontalRun.end, -this.f11300a.mRight.getMargin());
                    this.f11302c.resolve(width);
                    return;
                }
                if (this.dimensionBehavior == ConstraintWidget.DimensionBehaviour.FIXED) {
                    this.f11302c.resolve(this.f11300a.getWidth());
                }
            }
        }
        f fVar = this.f11302c;
        if (fVar.resolved) {
            ConstraintWidget constraintWidget2 = this.f11300a;
            if (constraintWidget2.measured) {
                ConstraintAnchor[] constraintAnchorArr = constraintWidget2.mListAnchors;
                ConstraintAnchor constraintAnchor = constraintAnchorArr[0];
                ConstraintAnchor constraintAnchor2 = constraintAnchor.mTarget;
                if (constraintAnchor2 != null && constraintAnchorArr[1].mTarget != null) {
                    if (constraintWidget2.isInHorizontalChain()) {
                        this.start.f11295c = this.f11300a.mListAnchors[0].getMargin();
                        this.end.f11295c = -this.f11300a.mListAnchors[1].getMargin();
                        return;
                    }
                    DependencyNode target = getTarget(this.f11300a.mListAnchors[0]);
                    if (target != null) {
                        addTarget(this.start, target, this.f11300a.mListAnchors[0].getMargin());
                    }
                    DependencyNode target2 = getTarget(this.f11300a.mListAnchors[1]);
                    if (target2 != null) {
                        addTarget(this.end, target2, -this.f11300a.mListAnchors[1].getMargin());
                    }
                    this.start.delegateToWidgetRun = true;
                    this.end.delegateToWidgetRun = true;
                    return;
                }
                if (constraintAnchor2 != null) {
                    DependencyNode target3 = getTarget(constraintAnchor);
                    if (target3 != null) {
                        addTarget(this.start, target3, this.f11300a.mListAnchors[0].getMargin());
                        addTarget(this.end, this.start, this.f11302c.value);
                        return;
                    }
                    return;
                }
                ConstraintAnchor constraintAnchor3 = constraintAnchorArr[1];
                if (constraintAnchor3.mTarget != null) {
                    DependencyNode target4 = getTarget(constraintAnchor3);
                    if (target4 != null) {
                        addTarget(this.end, target4, -this.f11300a.mListAnchors[1].getMargin());
                        addTarget(this.start, this.end, -this.f11302c.value);
                        return;
                    }
                    return;
                }
                if ((constraintWidget2 instanceof androidx.constraintlayout.core.widgets.g) || constraintWidget2.getParent() == null || this.f11300a.getAnchor(ConstraintAnchor.Type.CENTER).mTarget != null) {
                    return;
                }
                addTarget(this.start, this.f11300a.getParent().horizontalRun.start, this.f11300a.getX());
                addTarget(this.end, this.start, this.f11302c.value);
                return;
            }
        }
        if (this.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget3 = this.f11300a;
            int i10 = constraintWidget3.mMatchConstraintDefaultWidth;
            if (i10 == 2) {
                ConstraintWidget parent3 = constraintWidget3.getParent();
                if (parent3 != null) {
                    f fVar2 = parent3.verticalRun.f11302c;
                    this.f11302c.f11299g.add(fVar2);
                    fVar2.f11298f.add(this.f11302c);
                    f fVar3 = this.f11302c;
                    fVar3.delegateToWidgetRun = true;
                    fVar3.f11298f.add(this.start);
                    this.f11302c.f11298f.add(this.end);
                }
            } else if (i10 == 3) {
                if (constraintWidget3.mMatchConstraintDefaultHeight == 3) {
                    this.start.updateDelegate = this;
                    this.end.updateDelegate = this;
                    m mVar = constraintWidget3.verticalRun;
                    mVar.start.updateDelegate = this;
                    mVar.end.updateDelegate = this;
                    fVar.updateDelegate = this;
                    if (constraintWidget3.isInVerticalChain()) {
                        this.f11302c.f11299g.add(this.f11300a.verticalRun.f11302c);
                        this.f11300a.verticalRun.f11302c.f11298f.add(this.f11302c);
                        m mVar2 = this.f11300a.verticalRun;
                        mVar2.f11302c.updateDelegate = this;
                        this.f11302c.f11299g.add(mVar2.start);
                        this.f11302c.f11299g.add(this.f11300a.verticalRun.end);
                        this.f11300a.verticalRun.start.f11298f.add(this.f11302c);
                        this.f11300a.verticalRun.end.f11298f.add(this.f11302c);
                    } else if (this.f11300a.isInHorizontalChain()) {
                        this.f11300a.verticalRun.f11302c.f11299g.add(this.f11302c);
                        this.f11302c.f11298f.add(this.f11300a.verticalRun.f11302c);
                    } else {
                        this.f11300a.verticalRun.f11302c.f11299g.add(this.f11302c);
                    }
                } else {
                    f fVar4 = constraintWidget3.verticalRun.f11302c;
                    fVar.f11299g.add(fVar4);
                    fVar4.f11298f.add(this.f11302c);
                    this.f11300a.verticalRun.start.f11298f.add(this.f11302c);
                    this.f11300a.verticalRun.end.f11298f.add(this.f11302c);
                    f fVar5 = this.f11302c;
                    fVar5.delegateToWidgetRun = true;
                    fVar5.f11298f.add(this.start);
                    this.f11302c.f11298f.add(this.end);
                    this.start.f11299g.add(this.f11302c);
                    this.end.f11299g.add(this.f11302c);
                }
            }
        }
        ConstraintWidget constraintWidget4 = this.f11300a;
        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget4.mListAnchors;
        ConstraintAnchor constraintAnchor4 = constraintAnchorArr2[0];
        ConstraintAnchor constraintAnchor5 = constraintAnchor4.mTarget;
        if (constraintAnchor5 != null && constraintAnchorArr2[1].mTarget != null) {
            if (constraintWidget4.isInHorizontalChain()) {
                this.start.f11295c = this.f11300a.mListAnchors[0].getMargin();
                this.end.f11295c = -this.f11300a.mListAnchors[1].getMargin();
                return;
            }
            DependencyNode target5 = getTarget(this.f11300a.mListAnchors[0]);
            DependencyNode target6 = getTarget(this.f11300a.mListAnchors[1]);
            if (target5 != null) {
                target5.addDependency(this);
            }
            if (target6 != null) {
                target6.addDependency(this);
            }
            this.mRunType = WidgetRun.RunType.CENTER;
            return;
        }
        if (constraintAnchor5 != null) {
            DependencyNode target7 = getTarget(constraintAnchor4);
            if (target7 != null) {
                addTarget(this.start, target7, this.f11300a.mListAnchors[0].getMargin());
                addTarget(this.end, this.start, 1, this.f11302c);
                return;
            }
            return;
        }
        ConstraintAnchor constraintAnchor6 = constraintAnchorArr2[1];
        if (constraintAnchor6.mTarget != null) {
            DependencyNode target8 = getTarget(constraintAnchor6);
            if (target8 != null) {
                addTarget(this.end, target8, -this.f11300a.mListAnchors[1].getMargin());
                addTarget(this.start, this.end, -1, this.f11302c);
                return;
            }
            return;
        }
        if ((constraintWidget4 instanceof androidx.constraintlayout.core.widgets.g) || constraintWidget4.getParent() == null) {
            return;
        }
        addTarget(this.start, this.f11300a.getParent().horizontalRun.start, this.f11300a.getX());
        addTarget(this.end, this.start, 1, this.f11302c);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void applyToWidget() {
        DependencyNode dependencyNode = this.start;
        if (dependencyNode.resolved) {
            this.f11300a.setX(dependencyNode.value);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void b() {
        this.f11301b = null;
        this.start.clear();
        this.end.clear();
        this.f11302c.clear();
        this.f11303d = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public boolean d() {
        return this.dimensionBehavior != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f11300a.mMatchConstraintDefaultWidth == 0;
    }

    public final void e(int[] iArr, int i10, int i11, int i12, int i13, float f10, int i14) {
        int i15 = i11 - i10;
        int i16 = i13 - i12;
        if (i14 != -1) {
            if (i14 == 0) {
                iArr[0] = (int) ((i16 * f10) + 0.5f);
                iArr[1] = i16;
                return;
            } else {
                if (i14 != 1) {
                    return;
                }
                iArr[0] = i15;
                iArr[1] = (int) ((i15 * f10) + 0.5f);
                return;
            }
        }
        int i17 = (int) ((i16 * f10) + 0.5f);
        int i18 = (int) ((i15 / f10) + 0.5f);
        if (i17 <= i15) {
            iArr[0] = i17;
            iArr[1] = i16;
        } else if (i18 <= i16) {
            iArr[0] = i15;
            iArr[1] = i18;
        }
    }

    public void f() {
        this.f11303d = false;
        this.start.clear();
        this.start.resolved = false;
        this.end.clear();
        this.end.resolved = false;
        this.f11302c.resolved = false;
    }

    public String toString() {
        return "HorizontalRun " + this.f11300a.getDebugName();
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x02ca  */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, androidx.constraintlayout.core.widgets.analyzer.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void update(androidx.constraintlayout.core.widgets.analyzer.d r14) {
        /*
            Method dump skipped, instruction units count: 1067
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.k.update(androidx.constraintlayout.core.widgets.analyzer.d):void");
    }
}
