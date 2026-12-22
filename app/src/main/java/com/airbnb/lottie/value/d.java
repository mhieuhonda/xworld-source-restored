package com.airbnb.lottie.value;

/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f17559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f17560b;

    public d(float f10, float f11) {
        this.f17559a = f10;
        this.f17560b = f11;
    }

    public boolean equals(float f10, float f11) {
        return this.f17559a == f10 && this.f17560b == f11;
    }

    public float getScaleX() {
        return this.f17559a;
    }

    public float getScaleY() {
        return this.f17560b;
    }

    public void set(float f10, float f11) {
        this.f17559a = f10;
        this.f17560b = f11;
    }

    public String toString() {
        return getScaleX() + "x" + getScaleY();
    }

    public d() {
        this(1.0f, 1.0f);
    }
}
