package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class j extends g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final PointF f17154g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f17155h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f17156i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final PathMeasure f17157j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public i f17158k;

    public j(List<? extends com.airbnb.lottie.value.a> list) {
        super(list);
        this.f17154g = new PointF();
        this.f17155h = new float[2];
        this.f17156i = new float[2];
        this.f17157j = new PathMeasure();
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    public PointF getValue(com.airbnb.lottie.value.a aVar, float f10) {
        float f11;
        i iVar = (i) aVar;
        Path pathA = iVar.a();
        com.airbnb.lottie.value.c cVar = this.valueCallback;
        if (cVar == null || aVar.endFrame == null) {
            f11 = f10;
        } else {
            f11 = f10;
            PointF pointF = (PointF) cVar.getValueInternal(iVar.startFrame, iVar.endFrame.floatValue(), (PointF) iVar.startValue, (PointF) iVar.endValue, b(), f11, getProgress());
            if (pointF != null) {
                return pointF;
            }
        }
        if (pathA == null) {
            return (PointF) aVar.startValue;
        }
        if (this.f17158k != iVar) {
            this.f17157j.setPath(pathA, false);
            this.f17158k = iVar;
        }
        float length = this.f17157j.getLength();
        float f12 = f11 * length;
        this.f17157j.getPosTan(f12, this.f17155h, this.f17156i);
        PointF pointF2 = this.f17154g;
        float[] fArr = this.f17155h;
        pointF2.set(fArr[0], fArr[1]);
        if (f12 < 0.0f) {
            PointF pointF3 = this.f17154g;
            float[] fArr2 = this.f17156i;
            pointF3.offset(fArr2[0] * f12, fArr2[1] * f12);
        } else if (f12 > length) {
            PointF pointF4 = this.f17154g;
            float[] fArr3 = this.f17156i;
            float f13 = f12 - length;
            pointF4.offset(fArr3[0] * f13, fArr3[1] * f13);
        }
        return this.f17154g;
    }
}
