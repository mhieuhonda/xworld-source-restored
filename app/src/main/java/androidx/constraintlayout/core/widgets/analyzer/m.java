package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.core.widgets.analyzer.WidgetRun;

/* JADX INFO: loaded from: classes3.dex */
public class m extends WidgetRun {
    public DependencyNode baseline;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f f11329e;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11330a;

        static {
            int[] iArr = new int[WidgetRun.RunType.values().length];
            f11330a = iArr;
            try {
                iArr[WidgetRun.RunType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11330a[WidgetRun.RunType.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11330a[WidgetRun.RunType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public m(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        DependencyNode dependencyNode = new DependencyNode(this);
        this.baseline = dependencyNode;
        this.f11329e = null;
        this.start.f11294b = DependencyNode.Type.TOP;
        this.end.f11294b = DependencyNode.Type.BOTTOM;
        dependencyNode.f11294b = DependencyNode.Type.BASELINE;
        this.orientation = 1;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void a() {
        ConstraintWidget parent;
        ConstraintWidget parent2;
        ConstraintWidget constraintWidget = this.f11300a;
        if (constraintWidget.measured) {
            this.f11302c.resolve(constraintWidget.getHeight());
        }
        if (!this.f11302c.resolved) {
            this.dimensionBehavior = this.f11300a.getVerticalDimensionBehaviour();
            if (this.f11300a.hasBaseline()) {
                this.f11329e = new androidx.constraintlayout.core.widgets.analyzer.a(this);
            }
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = this.dimensionBehavior;
            if (dimensionBehaviour != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (parent2 = this.f11300a.getParent()) != null && parent2.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.FIXED) {
                    int height = (parent2.getHeight() - this.f11300a.mTop.getMargin()) - this.f11300a.mBottom.getMargin();
                    addTarget(this.start, parent2.verticalRun.start, this.f11300a.mTop.getMargin());
                    addTarget(this.end, parent2.verticalRun.end, -this.f11300a.mBottom.getMargin());
                    this.f11302c.resolve(height);
                    return;
                }
                if (this.dimensionBehavior == ConstraintWidget.DimensionBehaviour.FIXED) {
                    this.f11302c.resolve(this.f11300a.getHeight());
                }
            }
        } else if (this.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (parent = this.f11300a.getParent()) != null && parent.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.FIXED) {
            addTarget(this.start, parent.verticalRun.start, this.f11300a.mTop.getMargin());
            addTarget(this.end, parent.verticalRun.end, -this.f11300a.mBottom.getMargin());
            return;
        }
        f fVar = this.f11302c;
        boolean z10 = fVar.resolved;
        if (z10) {
            ConstraintWidget constraintWidget2 = this.f11300a;
            if (constraintWidget2.measured) {
                ConstraintAnchor[] constraintAnchorArr = constraintWidget2.mListAnchors;
                ConstraintAnchor constraintAnchor = constraintAnchorArr[2];
                ConstraintAnchor constraintAnchor2 = constraintAnchor.mTarget;
                if (constraintAnchor2 != null && constraintAnchorArr[3].mTarget != null) {
                    if (constraintWidget2.isInVerticalChain()) {
                        this.start.f11295c = this.f11300a.mListAnchors[2].getMargin();
                        this.end.f11295c = -this.f11300a.mListAnchors[3].getMargin();
                    } else {
                        DependencyNode target = getTarget(this.f11300a.mListAnchors[2]);
                        if (target != null) {
                            addTarget(this.start, target, this.f11300a.mListAnchors[2].getMargin());
                        }
                        DependencyNode target2 = getTarget(this.f11300a.mListAnchors[3]);
                        if (target2 != null) {
                            addTarget(this.end, target2, -this.f11300a.mListAnchors[3].getMargin());
                        }
                        this.start.delegateToWidgetRun = true;
                        this.end.delegateToWidgetRun = true;
                    }
                    if (this.f11300a.hasBaseline()) {
                        addTarget(this.baseline, this.start, this.f11300a.getBaselineDistance());
                        return;
                    }
                    return;
                }
                if (constraintAnchor2 != null) {
                    DependencyNode target3 = getTarget(constraintAnchor);
                    if (target3 != null) {
                        addTarget(this.start, target3, this.f11300a.mListAnchors[2].getMargin());
                        addTarget(this.end, this.start, this.f11302c.value);
                        if (this.f11300a.hasBaseline()) {
                            addTarget(this.baseline, this.start, this.f11300a.getBaselineDistance());
                            return;
                        }
                        return;
                    }
                    return;
                }
                ConstraintAnchor constraintAnchor3 = constraintAnchorArr[3];
                if (constraintAnchor3.mTarget != null) {
                    DependencyNode target4 = getTarget(constraintAnchor3);
                    if (target4 != null) {
                        addTarget(this.end, target4, -this.f11300a.mListAnchors[3].getMargin());
                        addTarget(this.start, this.end, -this.f11302c.value);
                    }
                    if (this.f11300a.hasBaseline()) {
                        addTarget(this.baseline, this.start, this.f11300a.getBaselineDistance());
                        return;
                    }
                    return;
                }
                ConstraintAnchor constraintAnchor4 = constraintAnchorArr[4];
                if (constraintAnchor4.mTarget != null) {
                    DependencyNode target5 = getTarget(constraintAnchor4);
                    if (target5 != null) {
                        addTarget(this.baseline, target5, 0);
                        addTarget(this.start, this.baseline, -this.f11300a.getBaselineDistance());
                        addTarget(this.end, this.start, this.f11302c.value);
                        return;
                    }
                    return;
                }
                if ((constraintWidget2 instanceof androidx.constraintlayout.core.widgets.g) || constraintWidget2.getParent() == null || this.f11300a.getAnchor(ConstraintAnchor.Type.CENTER).mTarget != null) {
                    return;
                }
                addTarget(this.start, this.f11300a.getParent().verticalRun.start, this.f11300a.getY());
                addTarget(this.end, this.start, this.f11302c.value);
                if (this.f11300a.hasBaseline()) {
                    addTarget(this.baseline, this.start, this.f11300a.getBaselineDistance());
                    return;
                }
                return;
            }
        }
        if (z10 || this.dimensionBehavior != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            fVar.addDependency(this);
        } else {
            ConstraintWidget constraintWidget3 = this.f11300a;
            int i10 = constraintWidget3.mMatchConstraintDefaultHeight;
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
            } else if (i10 == 3 && !constraintWidget3.isInVerticalChain()) {
                ConstraintWidget constraintWidget4 = this.f11300a;
                if (constraintWidget4.mMatchConstraintDefaultWidth != 3) {
                    f fVar4 = constraintWidget4.horizontalRun.f11302c;
                    this.f11302c.f11299g.add(fVar4);
                    fVar4.f11298f.add(this.f11302c);
                    f fVar5 = this.f11302c;
                    fVar5.delegateToWidgetRun = true;
                    fVar5.f11298f.add(this.start);
                    this.f11302c.f11298f.add(this.end);
                }
            }
        }
        ConstraintWidget constraintWidget5 = this.f11300a;
        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget5.mListAnchors;
        ConstraintAnchor constraintAnchor5 = constraintAnchorArr2[2];
        ConstraintAnchor constraintAnchor6 = constraintAnchor5.mTarget;
        if (constraintAnchor6 != null && constraintAnchorArr2[3].mTarget != null) {
            if (constraintWidget5.isInVerticalChain()) {
                this.start.f11295c = this.f11300a.mListAnchors[2].getMargin();
                this.end.f11295c = -this.f11300a.mListAnchors[3].getMargin();
            } else {
                DependencyNode target6 = getTarget(this.f11300a.mListAnchors[2]);
                DependencyNode target7 = getTarget(this.f11300a.mListAnchors[3]);
                if (target6 != null) {
                    target6.addDependency(this);
                }
                if (target7 != null) {
                    target7.addDependency(this);
                }
                this.mRunType = WidgetRun.RunType.CENTER;
            }
            if (this.f11300a.hasBaseline()) {
                addTarget(this.baseline, this.start, 1, this.f11329e);
            }
        } else if (constraintAnchor6 != null) {
            DependencyNode target8 = getTarget(constraintAnchor5);
            if (target8 != null) {
                addTarget(this.start, target8, this.f11300a.mListAnchors[2].getMargin());
                addTarget(this.end, this.start, 1, this.f11302c);
                if (this.f11300a.hasBaseline()) {
                    addTarget(this.baseline, this.start, 1, this.f11329e);
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = this.dimensionBehavior;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour2 == dimensionBehaviour3 && this.f11300a.getDimensionRatio() > 0.0f) {
                    k kVar = this.f11300a.horizontalRun;
                    if (kVar.dimensionBehavior == dimensionBehaviour3) {
                        kVar.f11302c.f11298f.add(this.f11302c);
                        this.f11302c.f11299g.add(this.f11300a.horizontalRun.f11302c);
                        this.f11302c.updateDelegate = this;
                    }
                }
            }
        } else {
            ConstraintAnchor constraintAnchor7 = constraintAnchorArr2[3];
            if (constraintAnchor7.mTarget != null) {
                DependencyNode target9 = getTarget(constraintAnchor7);
                if (target9 != null) {
                    addTarget(this.end, target9, -this.f11300a.mListAnchors[3].getMargin());
                    addTarget(this.start, this.end, -1, this.f11302c);
                    if (this.f11300a.hasBaseline()) {
                        addTarget(this.baseline, this.start, 1, this.f11329e);
                    }
                }
            } else {
                ConstraintAnchor constraintAnchor8 = constraintAnchorArr2[4];
                if (constraintAnchor8.mTarget != null) {
                    DependencyNode target10 = getTarget(constraintAnchor8);
                    if (target10 != null) {
                        addTarget(this.baseline, target10, 0);
                        addTarget(this.start, this.baseline, -1, this.f11329e);
                        addTarget(this.end, this.start, 1, this.f11302c);
                    }
                } else if (!(constraintWidget5 instanceof androidx.constraintlayout.core.widgets.g) && constraintWidget5.getParent() != null) {
                    addTarget(this.start, this.f11300a.getParent().verticalRun.start, this.f11300a.getY());
                    addTarget(this.end, this.start, 1, this.f11302c);
                    if (this.f11300a.hasBaseline()) {
                        addTarget(this.baseline, this.start, 1, this.f11329e);
                    }
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = this.dimensionBehavior;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviour4 == dimensionBehaviour5 && this.f11300a.getDimensionRatio() > 0.0f) {
                        k kVar2 = this.f11300a.horizontalRun;
                        if (kVar2.dimensionBehavior == dimensionBehaviour5) {
                            kVar2.f11302c.f11298f.add(this.f11302c);
                            this.f11302c.f11299g.add(this.f11300a.horizontalRun.f11302c);
                            this.f11302c.updateDelegate = this;
                        }
                    }
                }
            }
        }
        if (this.f11302c.f11299g.size() == 0) {
            this.f11302c.readyToSolve = true;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void applyToWidget() {
        DependencyNode dependencyNode = this.start;
        if (dependencyNode.resolved) {
            this.f11300a.setY(dependencyNode.value);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void b() {
        this.f11301b = null;
        this.start.clear();
        this.end.clear();
        this.baseline.clear();
        this.f11302c.clear();
        this.f11303d = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public boolean d() {
        return this.dimensionBehavior != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f11300a.mMatchConstraintDefaultHeight == 0;
    }

    public void e() {
        this.f11303d = false;
        this.start.clear();
        this.start.resolved = false;
        this.end.clear();
        this.end.resolved = false;
        this.baseline.clear();
        this.baseline.resolved = false;
        this.f11302c.resolved = false;
    }

    public String toString() {
        return "VerticalRun " + this.f11300a.getDebugName();
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, androidx.constraintlayout.core.widgets.analyzer.d
    public void update(d dVar) {
        float f10;
        float dimensionRatio;
        float dimensionRatio2;
        int i10;
        int i11 = a.f11330a[this.mRunType.ordinal()];
        if (i11 == 1) {
            updateRunStart(dVar);
        } else if (i11 == 2) {
            updateRunEnd(dVar);
        } else if (i11 == 3) {
            ConstraintWidget constraintWidget = this.f11300a;
            updateRunCenter(dVar, constraintWidget.mTop, constraintWidget.mBottom, 1);
            return;
        }
        f fVar = this.f11302c;
        if (fVar.readyToSolve && !fVar.resolved && this.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget2 = this.f11300a;
            int i12 = constraintWidget2.mMatchConstraintDefaultHeight;
            if (i12 == 2) {
                ConstraintWidget parent = constraintWidget2.getParent();
                if (parent != null) {
                    if (parent.verticalRun.f11302c.resolved) {
                        this.f11302c.resolve((int) ((r7.value * this.f11300a.mMatchConstraintPercentHeight) + 0.5f));
                    }
                }
            } else if (i12 == 3 && constraintWidget2.horizontalRun.f11302c.resolved) {
                int dimensionRatioSide = constraintWidget2.getDimensionRatioSide();
                if (dimensionRatioSide == -1) {
                    ConstraintWidget constraintWidget3 = this.f11300a;
                    f10 = constraintWidget3.horizontalRun.f11302c.value;
                    dimensionRatio = constraintWidget3.getDimensionRatio();
                } else if (dimensionRatioSide == 0) {
                    dimensionRatio2 = r7.horizontalRun.f11302c.value * this.f11300a.getDimensionRatio();
                    i10 = (int) (dimensionRatio2 + 0.5f);
                    this.f11302c.resolve(i10);
                } else if (dimensionRatioSide != 1) {
                    i10 = 0;
                    this.f11302c.resolve(i10);
                } else {
                    ConstraintWidget constraintWidget4 = this.f11300a;
                    f10 = constraintWidget4.horizontalRun.f11302c.value;
                    dimensionRatio = constraintWidget4.getDimensionRatio();
                }
                dimensionRatio2 = f10 / dimensionRatio;
                i10 = (int) (dimensionRatio2 + 0.5f);
                this.f11302c.resolve(i10);
            }
        }
        DependencyNode dependencyNode = this.start;
        if (dependencyNode.readyToSolve) {
            DependencyNode dependencyNode2 = this.end;
            if (dependencyNode2.readyToSolve) {
                if (dependencyNode.resolved && dependencyNode2.resolved && this.f11302c.resolved) {
                    return;
                }
                if (!this.f11302c.resolved && this.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    ConstraintWidget constraintWidget5 = this.f11300a;
                    if (constraintWidget5.mMatchConstraintDefaultWidth == 0 && !constraintWidget5.isInVerticalChain()) {
                        DependencyNode dependencyNode3 = (DependencyNode) this.start.f11299g.get(0);
                        DependencyNode dependencyNode4 = (DependencyNode) this.end.f11299g.get(0);
                        int i13 = dependencyNode3.value;
                        DependencyNode dependencyNode5 = this.start;
                        int i14 = i13 + dependencyNode5.f11295c;
                        int i15 = dependencyNode4.value + this.end.f11295c;
                        dependencyNode5.resolve(i14);
                        this.end.resolve(i15);
                        this.f11302c.resolve(i15 - i14);
                        return;
                    }
                }
                if (!this.f11302c.resolved && this.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.matchConstraintsType == 1 && this.start.f11299g.size() > 0 && this.end.f11299g.size() > 0) {
                    DependencyNode dependencyNode6 = (DependencyNode) this.start.f11299g.get(0);
                    int i16 = (((DependencyNode) this.end.f11299g.get(0)).value + this.end.f11295c) - (dependencyNode6.value + this.start.f11295c);
                    f fVar2 = this.f11302c;
                    int i17 = fVar2.wrapValue;
                    if (i16 < i17) {
                        fVar2.resolve(i16);
                    } else {
                        fVar2.resolve(i17);
                    }
                }
                if (this.f11302c.resolved && this.start.f11299g.size() > 0 && this.end.f11299g.size() > 0) {
                    DependencyNode dependencyNode7 = (DependencyNode) this.start.f11299g.get(0);
                    DependencyNode dependencyNode8 = (DependencyNode) this.end.f11299g.get(0);
                    int i18 = dependencyNode7.value + this.start.f11295c;
                    int i19 = dependencyNode8.value + this.end.f11295c;
                    float verticalBiasPercent = this.f11300a.getVerticalBiasPercent();
                    if (dependencyNode7 == dependencyNode8) {
                        i18 = dependencyNode7.value;
                        i19 = dependencyNode8.value;
                        verticalBiasPercent = 0.5f;
                    }
                    this.start.resolve((int) (i18 + 0.5f + (((i19 - i18) - this.f11302c.value) * verticalBiasPercent)));
                    this.end.resolve(this.start.value + this.f11302c.value);
                }
            }
        }
    }
}
