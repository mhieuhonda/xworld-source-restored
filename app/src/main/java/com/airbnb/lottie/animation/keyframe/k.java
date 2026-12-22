package com.airbnb.lottie.animation.keyframe;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class k extends g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final PointF f17159g;

    public k(List<com.airbnb.lottie.value.a> list) {
        super(list);
        this.f17159g = new PointF();
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    public PointF getValue(com.airbnb.lottie.value.a aVar, float f10) {
        return getValue(aVar, f10, f10, f10);
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    public PointF getValue(com.airbnb.lottie.value.a aVar, float f10, float f11, float f12) {
        Object obj;
        PointF pointF;
        Object obj2 = aVar.startValue;
        if (obj2 != null && (obj = aVar.endValue) != null) {
            PointF pointF2 = (PointF) obj2;
            PointF pointF3 = (PointF) obj;
            com.airbnb.lottie.value.c cVar = this.valueCallback;
            if (cVar != null && (pointF = (PointF) cVar.getValueInternal(aVar.startFrame, aVar.endFrame.floatValue(), pointF2, pointF3, f10, b(), getProgress())) != null) {
                return pointF;
            }
            PointF pointF4 = this.f17159g;
            float f13 = pointF2.x;
            float f14 = f13 + (f11 * (pointF3.x - f13));
            float f15 = pointF2.y;
            pointF4.set(f14, f15 + (f12 * (pointF3.y - f15)));
            return this.f17159g;
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }
}
