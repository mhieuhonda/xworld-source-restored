package com.airbnb.lottie.value;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f17550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f17551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f17552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f17553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f17554e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f17555f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f17556g;

    public float getEndFrame() {
        return this.f17551b;
    }

    public Object getEndValue() {
        return this.f17553d;
    }

    public float getInterpolatedKeyframeProgress() {
        return this.f17555f;
    }

    public float getLinearKeyframeProgress() {
        return this.f17554e;
    }

    public float getOverallProgress() {
        return this.f17556g;
    }

    public float getStartFrame() {
        return this.f17550a;
    }

    public Object getStartValue() {
        return this.f17552c;
    }

    public b set(float f10, float f11, Object obj, Object obj2, float f12, float f13, float f14) {
        this.f17550a = f10;
        this.f17551b = f11;
        this.f17552c = obj;
        this.f17553d = obj2;
        this.f17554e = f12;
        this.f17555f = f13;
        this.f17556g = f14;
        return this;
    }
}
