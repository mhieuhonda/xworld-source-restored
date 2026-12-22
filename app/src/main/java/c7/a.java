package c7;

import android.annotation.SuppressLint;
import android.graphics.PointF;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PointF f16470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PointF f16471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PointF f16472c;

    public a() {
        this.f16470a = new PointF();
        this.f16471b = new PointF();
        this.f16472c = new PointF();
    }

    public PointF getControlPoint1() {
        return this.f16470a;
    }

    public PointF getControlPoint2() {
        return this.f16471b;
    }

    public PointF getVertex() {
        return this.f16472c;
    }

    public void setControlPoint1(float f10, float f11) {
        this.f16470a.set(f10, f11);
    }

    public void setControlPoint2(float f10, float f11) {
        this.f16471b.set(f10, f11);
    }

    public void setFrom(a aVar) {
        PointF pointF = aVar.f16472c;
        setVertex(pointF.x, pointF.y);
        PointF pointF2 = aVar.f16470a;
        setControlPoint1(pointF2.x, pointF2.y);
        PointF pointF3 = aVar.f16471b;
        setControlPoint2(pointF3.x, pointF3.y);
    }

    public void setVertex(float f10, float f11) {
        this.f16472c.set(f10, f11);
    }

    @NonNull
    @SuppressLint({"DefaultLocale"})
    public String toString() {
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", Float.valueOf(this.f16472c.x), Float.valueOf(this.f16472c.y), Float.valueOf(this.f16470a.x), Float.valueOf(this.f16470a.y), Float.valueOf(this.f16471b.x), Float.valueOf(this.f16471b.y));
    }

    public a(PointF pointF, PointF pointF2, PointF pointF3) {
        this.f16470a = pointF;
        this.f16471b = pointF2;
        this.f16472c = pointF3;
    }
}
