package e7;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f24364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PointF f24365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f24366c;

    public i(PointF pointF, boolean z10, List<c7.a> list) {
        this.f24365b = pointF;
        this.f24366c = z10;
        this.f24364a = new ArrayList(list);
    }

    public List<c7.a> getCurves() {
        return this.f24364a;
    }

    public PointF getInitialPoint() {
        return this.f24365b;
    }

    public void interpolateBetween(i iVar, i iVar2, float f10) {
        if (this.f24365b == null) {
            this.f24365b = new PointF();
        }
        this.f24366c = iVar.isClosed() || iVar2.isClosed();
        if (iVar.getCurves().size() != iVar2.getCurves().size()) {
            com.airbnb.lottie.utils.g.warning("Curves must have the same number of control points. Shape 1: " + iVar.getCurves().size() + "\tShape 2: " + iVar2.getCurves().size());
        }
        int iMin = Math.min(iVar.getCurves().size(), iVar2.getCurves().size());
        if (this.f24364a.size() < iMin) {
            for (int size = this.f24364a.size(); size < iMin; size++) {
                this.f24364a.add(new c7.a());
            }
        } else if (this.f24364a.size() > iMin) {
            for (int size2 = this.f24364a.size() - 1; size2 >= iMin; size2--) {
                List list = this.f24364a;
                list.remove(list.size() - 1);
            }
        }
        PointF initialPoint = iVar.getInitialPoint();
        PointF initialPoint2 = iVar2.getInitialPoint();
        setInitialPoint(com.airbnb.lottie.utils.l.lerp(initialPoint.x, initialPoint2.x, f10), com.airbnb.lottie.utils.l.lerp(initialPoint.y, initialPoint2.y, f10));
        for (int size3 = this.f24364a.size() - 1; size3 >= 0; size3--) {
            c7.a aVar = iVar.getCurves().get(size3);
            c7.a aVar2 = iVar2.getCurves().get(size3);
            PointF controlPoint1 = aVar.getControlPoint1();
            PointF controlPoint2 = aVar.getControlPoint2();
            PointF vertex = aVar.getVertex();
            PointF controlPoint12 = aVar2.getControlPoint1();
            PointF controlPoint22 = aVar2.getControlPoint2();
            PointF vertex2 = aVar2.getVertex();
            ((c7.a) this.f24364a.get(size3)).setControlPoint1(com.airbnb.lottie.utils.l.lerp(controlPoint1.x, controlPoint12.x, f10), com.airbnb.lottie.utils.l.lerp(controlPoint1.y, controlPoint12.y, f10));
            ((c7.a) this.f24364a.get(size3)).setControlPoint2(com.airbnb.lottie.utils.l.lerp(controlPoint2.x, controlPoint22.x, f10), com.airbnb.lottie.utils.l.lerp(controlPoint2.y, controlPoint22.y, f10));
            ((c7.a) this.f24364a.get(size3)).setVertex(com.airbnb.lottie.utils.l.lerp(vertex.x, vertex2.x, f10), com.airbnb.lottie.utils.l.lerp(vertex.y, vertex2.y, f10));
        }
    }

    public boolean isClosed() {
        return this.f24366c;
    }

    public void setClosed(boolean z10) {
        this.f24366c = z10;
    }

    public void setInitialPoint(float f10, float f11) {
        if (this.f24365b == null) {
            this.f24365b = new PointF();
        }
        this.f24365b.set(f10, f11);
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.f24364a.size() + "closed=" + this.f24366c + kotlinx.serialization.json.internal.b.END_OBJ;
    }

    public i() {
        this.f24364a = new ArrayList();
    }
}
