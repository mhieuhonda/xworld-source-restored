package androidx.constraintlayout.core.widgets.analyzer;

/* JADX INFO: loaded from: classes3.dex */
public class a extends f {
    public a(WidgetRun widgetRun) {
        super(widgetRun);
    }

    public void update(DependencyNode dependencyNode) {
        WidgetRun widgetRun = this.f11293a;
        ((m) widgetRun).baseline.f11295c = widgetRun.f11300a.getBaselineDistance();
        this.resolved = true;
    }
}
