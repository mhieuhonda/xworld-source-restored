package androidx.constraintlayout.core.widgets.analyzer;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DependencyNode implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WidgetRun f11293a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11295c;
    public int value;
    public d updateDelegate = null;
    public boolean delegateToWidgetRun = false;
    public boolean readyToSolve = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Type f11294b = Type.UNKNOWN;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11296d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f f11297e = null;
    public boolean resolved = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f11298f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f11299g = new ArrayList();

    public enum Type {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public DependencyNode(WidgetRun widgetRun) {
        this.f11293a = widgetRun;
    }

    public void addDependency(d dVar) {
        this.f11298f.add(dVar);
        if (this.resolved) {
            dVar.update(dVar);
        }
    }

    public void clear() {
        this.f11299g.clear();
        this.f11298f.clear();
        this.resolved = false;
        this.value = 0;
        this.readyToSolve = false;
        this.delegateToWidgetRun = false;
    }

    public String name() {
        String str;
        String debugName = this.f11293a.f11300a.getDebugName();
        Type type = this.f11294b;
        if (type == Type.LEFT || type == Type.RIGHT) {
            str = debugName + "_HORIZONTAL";
        } else {
            str = debugName + "_VERTICAL";
        }
        return str + ":" + this.f11294b.name();
    }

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

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f11293a.f11300a.getDebugName());
        sb2.append(":");
        sb2.append(this.f11294b);
        sb2.append("(");
        sb2.append(this.resolved ? Integer.valueOf(this.value) : "unresolved");
        sb2.append(") <t=");
        sb2.append(this.f11299g.size());
        sb2.append(":d=");
        sb2.append(this.f11298f.size());
        sb2.append(">");
        return sb2.toString();
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.d
    public void update(d dVar) {
        Iterator it = this.f11299g.iterator();
        while (it.hasNext()) {
            if (!((DependencyNode) it.next()).resolved) {
                return;
            }
        }
        this.readyToSolve = true;
        d dVar2 = this.updateDelegate;
        if (dVar2 != null) {
            dVar2.update(this);
        }
        if (this.delegateToWidgetRun) {
            this.f11293a.update(this);
            return;
        }
        DependencyNode dependencyNode = null;
        int i10 = 0;
        for (DependencyNode dependencyNode2 : this.f11299g) {
            if (!(dependencyNode2 instanceof f)) {
                i10++;
                dependencyNode = dependencyNode2;
            }
        }
        if (dependencyNode != null && i10 == 1 && dependencyNode.resolved) {
            f fVar = this.f11297e;
            if (fVar != null) {
                if (!fVar.resolved) {
                    return;
                } else {
                    this.f11295c = this.f11296d * fVar.value;
                }
            }
            resolve(dependencyNode.value + this.f11295c);
        }
        d dVar3 = this.updateDelegate;
        if (dVar3 != null) {
            dVar3.update(this);
        }
    }
}
