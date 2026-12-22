package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes3.dex */
public class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f11077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f11078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f11079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f11080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f11081e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f11082f;

    public void applyTransform(float f10, float f11, int i10, int i11, float[] fArr) {
        float f12 = fArr[0];
        float f13 = fArr[1];
        float f14 = (f10 - 0.5f) * 2.0f;
        float f15 = (f11 - 0.5f) * 2.0f;
        float f16 = f12 + this.f11079c;
        float f17 = f13 + this.f11080d;
        float f18 = f16 + (this.f11077a * f14);
        float f19 = f17 + (this.f11078b * f15);
        float radians = (float) Math.toRadians(this.f11082f);
        float radians2 = (float) Math.toRadians(this.f11081e);
        double d10 = radians;
        double d11 = i11 * f15;
        float fSin = f18 + (((float) ((((double) ((-i10) * f14)) * Math.sin(d10)) - (Math.cos(d10) * d11))) * radians2);
        float fCos = f19 + (radians2 * ((float) ((((double) (i10 * f14)) * Math.cos(d10)) - (d11 * Math.sin(d10)))));
        fArr[0] = fSin;
        fArr[1] = fCos;
    }

    public void clear() {
        this.f11081e = 0.0f;
        this.f11080d = 0.0f;
        this.f11079c = 0.0f;
        this.f11078b = 0.0f;
        this.f11077a = 0.0f;
    }

    public void setRotationVelocity(p pVar, float f10) {
        if (pVar != null) {
            this.f11081e = pVar.getSlope(f10);
            this.f11082f = pVar.get(f10);
        }
    }

    public void setScaleVelocity(p pVar, p pVar2, float f10) {
        if (pVar != null) {
            this.f11077a = pVar.getSlope(f10);
        }
        if (pVar2 != null) {
            this.f11078b = pVar2.getSlope(f10);
        }
    }

    public void setTranslationVelocity(p pVar, p pVar2, float f10) {
        if (pVar != null) {
            this.f11079c = pVar.getSlope(f10);
        }
        if (pVar2 != null) {
            this.f11080d = pVar2.getSlope(f10);
        }
    }

    public void setRotationVelocity(g gVar, float f10) {
        if (gVar != null) {
            this.f11081e = gVar.getSlope(f10);
        }
    }

    public void setScaleVelocity(g gVar, g gVar2, float f10) {
        if (gVar != null) {
            this.f11077a = gVar.getSlope(f10);
        }
        if (gVar2 != null) {
            this.f11078b = gVar2.getSlope(f10);
        }
    }

    public void setTranslationVelocity(g gVar, g gVar2, float f10) {
        if (gVar != null) {
            this.f11079c = gVar.getSlope(f10);
        }
        if (gVar2 != null) {
            this.f11080d = gVar2.getSlope(f10);
        }
    }
}
