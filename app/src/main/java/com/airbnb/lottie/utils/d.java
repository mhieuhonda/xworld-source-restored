package com.airbnb.lottie.utils;

import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import com.airbnb.lottie.utils.OffscreenLayer;

/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f17508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f17509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f17510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f17512e;

    public d() {
        this.f17508a = 0.0f;
        this.f17509b = 0.0f;
        this.f17510c = 0.0f;
        this.f17511d = 0;
    }

    public void applyTo(Paint paint) {
        if (Color.alpha(this.f17511d) > 0) {
            paint.setShadowLayer(Math.max(this.f17508a, Float.MIN_VALUE), this.f17509b, this.f17510c, this.f17511d);
        } else {
            paint.clearShadowLayer();
        }
    }

    public void applyWithAlpha(int i10, Paint paint) {
        int iMixOpacities = o.mixOpacities(Color.alpha(this.f17511d), l.clamp(i10, 0, 255));
        if (iMixOpacities <= 0) {
            paint.clearShadowLayer();
        } else {
            paint.setShadowLayer(Math.max(this.f17508a, Float.MIN_VALUE), this.f17509b, this.f17510c, Color.argb(iMixOpacities, Color.red(this.f17511d), Color.green(this.f17511d), Color.blue(this.f17511d)));
        }
    }

    public int getColor() {
        return this.f17511d;
    }

    public float getDx() {
        return this.f17509b;
    }

    public float getDy() {
        return this.f17510c;
    }

    public float getRadius() {
        return this.f17508a;
    }

    public void multiplyOpacity(int i10) {
        this.f17511d = Color.argb(Math.round((Color.alpha(this.f17511d) * l.clamp(i10, 0, 255)) / 255.0f), Color.red(this.f17511d), Color.green(this.f17511d), Color.blue(this.f17511d));
    }

    public boolean sameAs(d dVar) {
        return this.f17508a == dVar.f17508a && this.f17509b == dVar.f17509b && this.f17510c == dVar.f17510c && this.f17511d == dVar.f17511d;
    }

    public void setColor(int i10) {
        this.f17511d = i10;
    }

    public void setDx(float f10) {
        this.f17509b = f10;
    }

    public void setDy(float f10) {
        this.f17510c = f10;
    }

    public void setRadius(float f10) {
        this.f17508a = f10;
    }

    public void transformBy(Matrix matrix) {
        if (this.f17512e == null) {
            this.f17512e = new float[2];
        }
        float[] fArr = this.f17512e;
        fArr[0] = this.f17509b;
        fArr[1] = this.f17510c;
        matrix.mapVectors(fArr);
        float[] fArr2 = this.f17512e;
        this.f17509b = fArr2[0];
        this.f17510c = fArr2[1];
        this.f17508a = matrix.mapRadius(this.f17508a);
    }

    public void applyTo(OffscreenLayer.a aVar) {
        if (Color.alpha(this.f17511d) > 0) {
            aVar.shadow = this;
        } else {
            aVar.shadow = null;
        }
    }

    public void applyWithAlpha(int i10, OffscreenLayer.a aVar) {
        d dVar = new d(this);
        aVar.shadow = dVar;
        dVar.multiplyOpacity(i10);
    }

    public d(float f10, float f11, float f12, int i10) {
        this.f17508a = f10;
        this.f17509b = f11;
        this.f17510c = f12;
        this.f17511d = i10;
        this.f17512e = null;
    }

    public d(d dVar) {
        this.f17508a = 0.0f;
        this.f17509b = 0.0f;
        this.f17510c = 0.0f;
        this.f17511d = 0;
        this.f17508a = dVar.f17508a;
        this.f17509b = dVar.f17509b;
        this.f17510c = dVar.f17510c;
        this.f17511d = dVar.f17511d;
        this.f17512e = null;
    }
}
