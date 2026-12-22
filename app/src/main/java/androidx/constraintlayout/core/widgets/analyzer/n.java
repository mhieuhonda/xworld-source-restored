package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import com.facebook.internal.AnalyticsEvents;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class n {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f11331g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11333b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11335d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f11332a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11334c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f11336e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11337f = -1;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference f11338a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f11339b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f11340c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f11341d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f11342e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f11343f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f11344g;

        public a(ConstraintWidget constraintWidget, androidx.constraintlayout.core.d dVar, int i10) {
            this.f11338a = new WeakReference(constraintWidget);
            this.f11339b = dVar.getObjectVariableValue(constraintWidget.mLeft);
            this.f11340c = dVar.getObjectVariableValue(constraintWidget.mTop);
            this.f11341d = dVar.getObjectVariableValue(constraintWidget.mRight);
            this.f11342e = dVar.getObjectVariableValue(constraintWidget.mBottom);
            this.f11343f = dVar.getObjectVariableValue(constraintWidget.mBaseline);
            this.f11344g = i10;
        }

        public void apply() {
            ConstraintWidget constraintWidget = (ConstraintWidget) this.f11338a.get();
            if (constraintWidget != null) {
                constraintWidget.setFinalFrame(this.f11339b, this.f11340c, this.f11341d, this.f11342e, this.f11343f, this.f11344g);
            }
        }
    }

    public n(int i10) {
        int i11 = f11331g;
        f11331g = i11 + 1;
        this.f11333b = i11;
        this.f11335d = i10;
    }

    public final boolean a(ConstraintWidget constraintWidget) {
        return this.f11332a.contains(constraintWidget);
    }

    public boolean add(ConstraintWidget constraintWidget) {
        if (this.f11332a.contains(constraintWidget)) {
            return false;
        }
        this.f11332a.add(constraintWidget);
        return true;
    }

    public void apply() {
        if (this.f11336e != null && this.f11334c) {
            for (int i10 = 0; i10 < this.f11336e.size(); i10++) {
                ((a) this.f11336e.get(i10)).apply();
            }
        }
    }

    public final String b() {
        int i10 = this.f11335d;
        return i10 == 0 ? "Horizontal" : i10 == 1 ? "Vertical" : i10 == 2 ? "Both" : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    }

    public final int c(androidx.constraintlayout.core.d dVar, ArrayList arrayList, int i10) {
        int objectVariableValue;
        int objectVariableValue2;
        androidx.constraintlayout.core.widgets.d dVar2 = (androidx.constraintlayout.core.widgets.d) ((ConstraintWidget) arrayList.get(0)).getParent();
        dVar.reset();
        dVar2.addToSolver(dVar, false);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            ((ConstraintWidget) arrayList.get(i11)).addToSolver(dVar, false);
        }
        if (i10 == 0 && dVar2.mHorizontalChainsSize > 0) {
            androidx.constraintlayout.core.widgets.b.applyChainConstraints(dVar2, dVar, arrayList, 0);
        }
        if (i10 == 1 && dVar2.mVerticalChainsSize > 0) {
            androidx.constraintlayout.core.widgets.b.applyChainConstraints(dVar2, dVar, arrayList, 1);
        }
        try {
            dVar.minimize();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        this.f11336e = new ArrayList();
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            this.f11336e.add(new a((ConstraintWidget) arrayList.get(i12), dVar, i10));
        }
        if (i10 == 0) {
            objectVariableValue = dVar.getObjectVariableValue(dVar2.mLeft);
            objectVariableValue2 = dVar.getObjectVariableValue(dVar2.mRight);
            dVar.reset();
        } else {
            objectVariableValue = dVar.getObjectVariableValue(dVar2.mTop);
            objectVariableValue2 = dVar.getObjectVariableValue(dVar2.mBottom);
            dVar.reset();
        }
        return objectVariableValue2 - objectVariableValue;
    }

    public void cleanup(ArrayList<n> arrayList) {
        int size = this.f11332a.size();
        if (this.f11337f != -1 && size > 0) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                n nVar = arrayList.get(i10);
                if (this.f11337f == nVar.f11333b) {
                    moveTo(this.f11335d, nVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public void clear() {
        this.f11332a.clear();
    }

    public int getId() {
        return this.f11333b;
    }

    public int getOrientation() {
        return this.f11335d;
    }

    public boolean intersectWith(n nVar) {
        for (int i10 = 0; i10 < this.f11332a.size(); i10++) {
            if (nVar.a((ConstraintWidget) this.f11332a.get(i10))) {
                return true;
            }
        }
        return false;
    }

    public boolean isAuthoritative() {
        return this.f11334c;
    }

    public int measureWrap(androidx.constraintlayout.core.d dVar, int i10) {
        if (this.f11332a.size() == 0) {
            return 0;
        }
        return c(dVar, this.f11332a, i10);
    }

    public void moveTo(int i10, n nVar) {
        for (ConstraintWidget constraintWidget : this.f11332a) {
            nVar.add(constraintWidget);
            if (i10 == 0) {
                constraintWidget.horizontalGroup = nVar.getId();
            } else {
                constraintWidget.verticalGroup = nVar.getId();
            }
        }
        this.f11337f = nVar.f11333b;
    }

    public void setAuthoritative(boolean z10) {
        this.f11334c = z10;
    }

    public void setOrientation(int i10) {
        this.f11335d = i10;
    }

    public int size() {
        return this.f11332a.size();
    }

    public String toString() {
        String str = b() + " [" + this.f11333b + "] <";
        Iterator it = this.f11332a.iterator();
        while (it.hasNext()) {
            str = str + " " + ((ConstraintWidget) it.next()).getDebugName();
        }
        return str + " >";
    }
}
