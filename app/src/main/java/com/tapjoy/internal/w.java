package com.tapjoy.internal;

import android.graphics.Camera;
import android.graphics.Matrix;
import android.view.animation.Animation;
import android.view.animation.Transformation;

/* JADX INFO: loaded from: classes6.dex */
public class w extends Animation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f23286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f23287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f23288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f23289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f23290e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f23291f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f23292g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f23293h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f23294i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Camera f23295j;

    public w(boolean z10, float f10, float f11, int i10, float f12, int i11, float f13) {
        this.f23286a = z10;
        this.f23287b = f10;
        this.f23288c = f11;
        this.f23289d = i10;
        this.f23290e = f12;
        this.f23291f = i11;
        this.f23292g = f13;
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f10, Transformation transformation) {
        float f11 = this.f23287b;
        float f12 = ((this.f23288c - f11) * f10) + f11;
        Matrix matrix = transformation.getMatrix();
        Camera camera = this.f23295j;
        camera.save();
        if (this.f23286a) {
            camera.rotateX(f12);
        } else {
            camera.rotateY(f12);
        }
        camera.getMatrix(matrix);
        camera.restore();
        float f13 = this.f23293h;
        float f14 = this.f23294i;
        matrix.preTranslate(-f13, -f14);
        matrix.postTranslate(f13, f14);
    }

    @Override // android.view.animation.Animation
    public void initialize(int i10, int i11, int i12, int i13) {
        super.initialize(i10, i11, i12, i13);
        this.f23293h = resolveSize(this.f23289d, this.f23290e, i10, i12);
        this.f23294i = resolveSize(this.f23291f, this.f23292g, i11, i13);
        this.f23295j = new Camera();
    }
}
