package com.airbnb.lottie.value;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.airbnb.lottie.h;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f17543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f17544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f17545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17547e;
    public Float endFrame;
    public Object endValue;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f17548f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f17549g;
    public final Interpolator interpolator;
    public PointF pathCp1;
    public PointF pathCp2;
    public final float startFrame;
    public final Object startValue;
    public final Interpolator xInterpolator;
    public final Interpolator yInterpolator;

    public a(h hVar, Object obj, Object obj2, Interpolator interpolator, float f10, Float f11) {
        this.f17544b = -3987645.8f;
        this.f17545c = -3987645.8f;
        this.f17546d = 784923401;
        this.f17547e = 784923401;
        this.f17548f = Float.MIN_VALUE;
        this.f17549g = Float.MIN_VALUE;
        this.pathCp1 = null;
        this.pathCp2 = null;
        this.f17543a = hVar;
        this.startValue = obj;
        this.endValue = obj2;
        this.interpolator = interpolator;
        this.xInterpolator = null;
        this.yInterpolator = null;
        this.startFrame = f10;
        this.endFrame = f11;
    }

    public boolean containsProgress(float f10) {
        return f10 >= getStartProgress() && f10 < getEndProgress();
    }

    public a copyWith(Object obj, Object obj2) {
        return new a(obj, obj2);
    }

    public float getEndProgress() {
        if (this.f17543a == null) {
            return 1.0f;
        }
        if (this.f17549g == Float.MIN_VALUE) {
            if (this.endFrame == null) {
                this.f17549g = 1.0f;
            } else {
                float startProgress = getStartProgress();
                this.f17549g = (float) (((double) startProgress) + (((double) (this.endFrame.floatValue() - this.startFrame)) / ((double) this.f17543a.getDurationFrames())));
            }
        }
        return this.f17549g;
    }

    public float getEndValueFloat() {
        if (this.f17545c == -3987645.8f) {
            this.f17545c = ((Float) this.endValue).floatValue();
        }
        return this.f17545c;
    }

    public int getEndValueInt() {
        if (this.f17547e == 784923401) {
            this.f17547e = ((Integer) this.endValue).intValue();
        }
        return this.f17547e;
    }

    public float getStartProgress() {
        h hVar = this.f17543a;
        if (hVar == null) {
            return 0.0f;
        }
        if (this.f17548f == Float.MIN_VALUE) {
            this.f17548f = (this.startFrame - hVar.getStartFrame()) / this.f17543a.getDurationFrames();
        }
        return this.f17548f;
    }

    public float getStartValueFloat() {
        if (this.f17544b == -3987645.8f) {
            this.f17544b = ((Float) this.startValue).floatValue();
        }
        return this.f17544b;
    }

    public int getStartValueInt() {
        if (this.f17546d == 784923401) {
            this.f17546d = ((Integer) this.startValue).intValue();
        }
        return this.f17546d;
    }

    public boolean isStatic() {
        return this.interpolator == null && this.xInterpolator == null && this.yInterpolator == null;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.startValue + ", endValue=" + this.endValue + ", startFrame=" + this.startFrame + ", endFrame=" + this.endFrame + ", interpolator=" + this.interpolator + kotlinx.serialization.json.internal.b.END_OBJ;
    }

    public a(h hVar, Object obj, Object obj2, Interpolator interpolator, Interpolator interpolator2, float f10, Float f11) {
        this.f17544b = -3987645.8f;
        this.f17545c = -3987645.8f;
        this.f17546d = 784923401;
        this.f17547e = 784923401;
        this.f17548f = Float.MIN_VALUE;
        this.f17549g = Float.MIN_VALUE;
        this.pathCp1 = null;
        this.pathCp2 = null;
        this.f17543a = hVar;
        this.startValue = obj;
        this.endValue = obj2;
        this.interpolator = null;
        this.xInterpolator = interpolator;
        this.yInterpolator = interpolator2;
        this.startFrame = f10;
        this.endFrame = f11;
    }

    public a(h hVar, Object obj, Object obj2, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f10, Float f11) {
        this.f17544b = -3987645.8f;
        this.f17545c = -3987645.8f;
        this.f17546d = 784923401;
        this.f17547e = 784923401;
        this.f17548f = Float.MIN_VALUE;
        this.f17549g = Float.MIN_VALUE;
        this.pathCp1 = null;
        this.pathCp2 = null;
        this.f17543a = hVar;
        this.startValue = obj;
        this.endValue = obj2;
        this.interpolator = interpolator;
        this.xInterpolator = interpolator2;
        this.yInterpolator = interpolator3;
        this.startFrame = f10;
        this.endFrame = f11;
    }

    public a(Object obj) {
        this.f17544b = -3987645.8f;
        this.f17545c = -3987645.8f;
        this.f17546d = 784923401;
        this.f17547e = 784923401;
        this.f17548f = Float.MIN_VALUE;
        this.f17549g = Float.MIN_VALUE;
        this.pathCp1 = null;
        this.pathCp2 = null;
        this.f17543a = null;
        this.startValue = obj;
        this.endValue = obj;
        this.interpolator = null;
        this.xInterpolator = null;
        this.yInterpolator = null;
        this.startFrame = Float.MIN_VALUE;
        this.endFrame = Float.valueOf(Float.MAX_VALUE);
    }

    public a(Object obj, Object obj2) {
        this.f17544b = -3987645.8f;
        this.f17545c = -3987645.8f;
        this.f17546d = 784923401;
        this.f17547e = 784923401;
        this.f17548f = Float.MIN_VALUE;
        this.f17549g = Float.MIN_VALUE;
        this.pathCp1 = null;
        this.pathCp2 = null;
        this.f17543a = null;
        this.startValue = obj;
        this.endValue = obj2;
        this.interpolator = null;
        this.xInterpolator = null;
        this.yInterpolator = null;
        this.startFrame = Float.MIN_VALUE;
        this.endFrame = Float.valueOf(Float.MAX_VALUE);
    }
}
