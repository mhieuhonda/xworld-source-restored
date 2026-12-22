package androidx.camera.core;

import android.util.Rational;

/* JADX INFO: loaded from: classes.dex */
public class i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f2602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f2603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f2604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Rational f2605d;

    public i2(float f10, float f11, float f12, Rational rational) {
        this.f2602a = f10;
        this.f2603b = f11;
        this.f2604c = f12;
        this.f2605d = rational;
    }

    public float getSize() {
        return this.f2604c;
    }

    public Rational getSurfaceAspectRatio() {
        return this.f2605d;
    }

    public float getX() {
        return this.f2602a;
    }

    public float getY() {
        return this.f2603b;
    }
}
