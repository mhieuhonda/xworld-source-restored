package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;

/* JADX INFO: loaded from: classes3.dex */
public abstract class WidgetRun implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ConstraintWidget f11300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l f11301b;
    protected ConstraintWidget.DimensionBehaviour dimensionBehavior;
    public int matchConstraintsType;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f11302c = new f(this);
    public int orientation = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11303d = false;
    public DependencyNode start = new DependencyNode(this);
    public DependencyNode end = new DependencyNode(this);
    protected RunType mRunType = RunType.NONE;

    public enum RunType {
        NONE,
        START,
        END,
        CENTER
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11304a;

        static {
            int[] iArr = new int[ConstraintAnchor.Type.values().length];
            f11304a = iArr;
            try {
                iArr[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11304a[ConstraintAnchor.Type.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11304a[ConstraintAnchor.Type.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11304a[ConstraintAnchor.Type.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11304a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public WidgetRun(ConstraintWidget constraintWidget) {
        this.f11300a = constraintWidget;
    }

    public abstract void a();

    public final void addTarget(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i10) {
        dependencyNode.f11299g.add(dependencyNode2);
        dependencyNode.f11295c = i10;
        dependencyNode2.f11298f.add(dependencyNode);
    }

    public abstract void applyToWidget();

    public abstract void b();

    public final void c(int i10, int i11) {
        int i12 = this.matchConstraintsType;
        if (i12 == 0) {
            this.f11302c.resolve(getLimitedDimension(i11, i10));
            return;
        }
        if (i12 == 1) {
            this.f11302c.resolve(Math.min(getLimitedDimension(this.f11302c.wrapValue, i10), i11));
            return;
        }
        if (i12 == 2) {
            ConstraintWidget parent = this.f11300a.getParent();
            if (parent != null) {
                if ((i10 == 0 ? parent.horizontalRun : parent.verticalRun).f11302c.resolved) {
                    ConstraintWidget constraintWidget = this.f11300a;
                    this.f11302c.resolve(getLimitedDimension((int) ((r9.value * (i10 == 0 ? constraintWidget.mMatchConstraintPercentWidth : constraintWidget.mMatchConstraintPercentHeight)) + 0.5f), i10));
                    return;
                }
                return;
            }
            return;
        }
        if (i12 != 3) {
            return;
        }
        ConstraintWidget constraintWidget2 = this.f11300a;
        WidgetRun widgetRun = constraintWidget2.horizontalRun;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = widgetRun.dimensionBehavior;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (dimensionBehaviour == dimensionBehaviour2 && widgetRun.matchConstraintsType == 3) {
            m mVar = constraintWidget2.verticalRun;
            if (mVar.dimensionBehavior == dimensionBehaviour2 && mVar.matchConstraintsType == 3) {
                return;
            }
        }
        if (i10 == 0) {
            widgetRun = constraintWidget2.verticalRun;
        }
        if (widgetRun.f11302c.resolved) {
            float dimensionRatio = constraintWidget2.getDimensionRatio();
            this.f11302c.resolve(i10 == 1 ? (int) ((widgetRun.f11302c.value / dimensionRatio) + 0.5f) : (int) ((dimensionRatio * widgetRun.f11302c.value) + 0.5f));
        }
    }

    public abstract boolean d();

    public final int getLimitedDimension(int i10, int i11) {
        if (i11 == 0) {
            ConstraintWidget constraintWidget = this.f11300a;
            int i12 = constraintWidget.mMatchConstraintMaxWidth;
            int iMax = Math.max(constraintWidget.mMatchConstraintMinWidth, i10);
            if (i12 > 0) {
                iMax = Math.min(i12, i10);
            }
            if (iMax != i10) {
                return iMax;
            }
        } else {
            ConstraintWidget constraintWidget2 = this.f11300a;
            int i13 = constraintWidget2.mMatchConstraintMaxHeight;
            int iMax2 = Math.max(constraintWidget2.mMatchConstraintMinHeight, i10);
            if (i13 > 0) {
                iMax2 = Math.min(i13, i10);
            }
            if (iMax2 != i10) {
                return iMax2;
            }
        }
        return i10;
    }

    public final DependencyNode getTarget(ConstraintAnchor constraintAnchor) {
        ConstraintAnchor constraintAnchor2 = constraintAnchor.mTarget;
        if (constraintAnchor2 == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor2.mOwner;
        int i10 = a.f11304a[constraintAnchor2.mType.ordinal()];
        if (i10 == 1) {
            return constraintWidget.horizontalRun.start;
        }
        if (i10 == 2) {
            return constraintWidget.horizontalRun.end;
        }
        if (i10 == 3) {
            return constraintWidget.verticalRun.start;
        }
        if (i10 == 4) {
            return constraintWidget.verticalRun.baseline;
        }
        if (i10 != 5) {
            return null;
        }
        return constraintWidget.verticalRun.end;
    }

    public long getWrapDimension() {
        if (this.f11302c.resolved) {
            return r0.value;
        }
        return 0L;
    }

    public boolean isCenterConnection() {
        int size = this.start.f11299g.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            if (((DependencyNode) this.start.f11299g.get(i11)).f11293a != this) {
                i10++;
            }
        }
        int size2 = this.end.f11299g.size();
        for (int i12 = 0; i12 < size2; i12++) {
            if (((DependencyNode) this.end.f11299g.get(i12)).f11293a != this) {
                i10++;
            }
        }
        return i10 >= 2;
    }

    public boolean isDimensionResolved() {
        return this.f11302c.resolved;
    }

    public boolean isResolved() {
        return this.f11303d;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.d
    public void update(d dVar) {
    }

    public void updateRunCenter(d dVar, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i10) {
        DependencyNode target = getTarget(constraintAnchor);
        DependencyNode target2 = getTarget(constraintAnchor2);
        if (target.resolved && target2.resolved) {
            int margin = target.value + constraintAnchor.getMargin();
            int margin2 = target2.value - constraintAnchor2.getMargin();
            int i11 = margin2 - margin;
            if (!this.f11302c.resolved && this.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                c(i10, i11);
            }
            f fVar = this.f11302c;
            if (fVar.resolved) {
                if (fVar.value == i11) {
                    this.start.resolve(margin);
                    this.end.resolve(margin2);
                    return;
                }
                ConstraintWidget constraintWidget = this.f11300a;
                float horizontalBiasPercent = i10 == 0 ? constraintWidget.getHorizontalBiasPercent() : constraintWidget.getVerticalBiasPercent();
                if (target == target2) {
                    margin = target.value;
                    margin2 = target2.value;
                    horizontalBiasPercent = 0.5f;
                }
                this.start.resolve((int) (margin + 0.5f + (((margin2 - margin) - this.f11302c.value) * horizontalBiasPercent)));
                this.end.resolve(this.start.value + this.f11302c.value);
            }
        }
    }

    public void updateRunEnd(d dVar) {
    }

    public void updateRunStart(d dVar) {
    }

    public long wrapSize(int i10) {
        f fVar = this.f11302c;
        if (!fVar.resolved) {
            return 0L;
        }
        long j10 = fVar.value;
        return isCenterConnection() ? j10 + ((long) (this.start.f11295c - this.end.f11295c)) : i10 == 0 ? j10 + ((long) this.start.f11295c) : j10 - ((long) this.end.f11295c);
    }

    public final void addTarget(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i10, f fVar) {
        dependencyNode.f11299g.add(dependencyNode2);
        dependencyNode.f11299g.add(this.f11302c);
        dependencyNode.f11296d = i10;
        dependencyNode.f11297e = fVar;
        dependencyNode2.f11298f.add(dependencyNode);
        fVar.f11298f.add(dependencyNode);
    }

    public final DependencyNode getTarget(ConstraintAnchor constraintAnchor, int i10) {
        ConstraintAnchor constraintAnchor2 = constraintAnchor.mTarget;
        if (constraintAnchor2 == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor2.mOwner;
        WidgetRun widgetRun = i10 == 0 ? constraintWidget.horizontalRun : constraintWidget.verticalRun;
        int i11 = a.f11304a[constraintAnchor2.mType.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 5) {
                        return null;
                    }
                }
            }
            return widgetRun.end;
        }
        return widgetRun.start;
    }
}
