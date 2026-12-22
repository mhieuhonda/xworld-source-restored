package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;

/* JADX INFO: loaded from: classes3.dex */
public class f extends DependencyNode {
    public int wrapValue;

    public f(WidgetRun widgetRun) {
        super(widgetRun);
        if (widgetRun instanceof k) {
            this.f11294b = DependencyNode.Type.HORIZONTAL_DIMENSION;
        } else {
            this.f11294b = DependencyNode.Type.VERTICAL_DIMENSION;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.DependencyNode
    public void resolve(int i10) {
        if (this.resolved) {
            return;
        }
        this.resolved = true;
        this.value = i10;
        for (d dVar : this.f11298f) {
            dVar.update(dVar);
        }
    }
}
