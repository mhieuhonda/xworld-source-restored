package androidx.camera.core;

import android.graphics.PointF;
import android.util.Rational;

/* JADX INFO: loaded from: classes.dex */
public abstract class j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Rational f3072a;

    public j2() {
        this(null);
    }

    public static float getDefaultPointSize() {
        return 0.15f;
    }

    public abstract PointF convertPoint(float f10, float f11);

    public final i2 createPoint(float f10, float f11) {
        return createPoint(f10, f11, getDefaultPointSize());
    }

    public void setSurfaceAspectRatio(Rational rational) {
        this.f3072a = rational;
    }

    public j2(Rational rational) {
        this.f3072a = rational;
    }

    public final i2 createPoint(float f10, float f11, float f12) {
        PointF pointFConvertPoint = convertPoint(f10, f11);
        return new i2(pointFConvertPoint.x, pointFConvertPoint.y, f12, this.f3072a);
    }
}
