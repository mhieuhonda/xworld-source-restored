package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidget;

/* JADX INFO: loaded from: classes3.dex */
public class i extends WidgetRun {
    public i(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        constraintWidget.horizontalRun.b();
        constraintWidget.verticalRun.b();
        this.orientation = ((androidx.constraintlayout.core.widgets.f) constraintWidget).getOrientation();
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void a() {
        androidx.constraintlayout.core.widgets.f fVar = (androidx.constraintlayout.core.widgets.f) this.f11300a;
        int relativeBegin = fVar.getRelativeBegin();
        int relativeEnd = fVar.getRelativeEnd();
        fVar.getRelativePercent();
        if (fVar.getOrientation() == 1) {
            if (relativeBegin != -1) {
                this.start.f11299g.add(this.f11300a.mParent.horizontalRun.start);
                this.f11300a.mParent.horizontalRun.start.f11298f.add(this.start);
                this.start.f11295c = relativeBegin;
            } else if (relativeEnd != -1) {
                this.start.f11299g.add(this.f11300a.mParent.horizontalRun.end);
                this.f11300a.mParent.horizontalRun.end.f11298f.add(this.start);
                this.start.f11295c = -relativeEnd;
            } else {
                DependencyNode dependencyNode = this.start;
                dependencyNode.delegateToWidgetRun = true;
                dependencyNode.f11299g.add(this.f11300a.mParent.horizontalRun.end);
                this.f11300a.mParent.horizontalRun.end.f11298f.add(this.start);
            }
            e(this.f11300a.horizontalRun.start);
            e(this.f11300a.horizontalRun.end);
            return;
        }
        if (relativeBegin != -1) {
            this.start.f11299g.add(this.f11300a.mParent.verticalRun.start);
            this.f11300a.mParent.verticalRun.start.f11298f.add(this.start);
            this.start.f11295c = relativeBegin;
        } else if (relativeEnd != -1) {
            this.start.f11299g.add(this.f11300a.mParent.verticalRun.end);
            this.f11300a.mParent.verticalRun.end.f11298f.add(this.start);
            this.start.f11295c = -relativeEnd;
        } else {
            DependencyNode dependencyNode2 = this.start;
            dependencyNode2.delegateToWidgetRun = true;
            dependencyNode2.f11299g.add(this.f11300a.mParent.verticalRun.end);
            this.f11300a.mParent.verticalRun.end.f11298f.add(this.start);
        }
        e(this.f11300a.verticalRun.start);
        e(this.f11300a.verticalRun.end);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void applyToWidget() {
        if (((androidx.constraintlayout.core.widgets.f) this.f11300a).getOrientation() == 1) {
            this.f11300a.setX(this.start.value);
        } else {
            this.f11300a.setY(this.start.value);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void b() {
        this.start.clear();
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public boolean d() {
        return false;
    }

    public final void e(DependencyNode dependencyNode) {
        this.start.f11298f.add(dependencyNode);
        dependencyNode.f11299g.add(this.start);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, androidx.constraintlayout.core.widgets.analyzer.d
    public void update(d dVar) {
        DependencyNode dependencyNode = this.start;
        if (dependencyNode.readyToSolve && !dependencyNode.resolved) {
            this.start.resolve((int) ((((DependencyNode) dependencyNode.f11299g.get(0)).value * ((androidx.constraintlayout.core.widgets.f) this.f11300a).getRelativePercent()) + 0.5f));
        }
    }
}
