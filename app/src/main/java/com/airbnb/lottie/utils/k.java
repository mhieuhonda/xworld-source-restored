package com.airbnb.lottie.utils;

/* JADX INFO: loaded from: classes3.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f17533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17534b;

    public void add(float f10) {
        float f11 = this.f17533a + f10;
        this.f17533a = f11;
        int i10 = this.f17534b + 1;
        this.f17534b = i10;
        if (i10 == Integer.MAX_VALUE) {
            this.f17533a = f11 / 2.0f;
            this.f17534b = i10 / 2;
        }
    }

    public float getMean() {
        int i10 = this.f17534b;
        if (i10 == 0) {
            return 0.0f;
        }
        return this.f17533a / i10;
    }
}
