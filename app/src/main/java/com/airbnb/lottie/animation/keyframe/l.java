package com.airbnb.lottie.animation.keyframe;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class l extends g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.airbnb.lottie.value.d f17160g;

    public l(List<com.airbnb.lottie.value.a> list) {
        super(list);
        this.f17160g = new com.airbnb.lottie.value.d();
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    public com.airbnb.lottie.value.d getValue(com.airbnb.lottie.value.a aVar, float f10) {
        Object obj;
        float f11;
        Object obj2 = aVar.startValue;
        if (obj2 == null || (obj = aVar.endValue) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        com.airbnb.lottie.value.d dVar = (com.airbnb.lottie.value.d) obj2;
        com.airbnb.lottie.value.d dVar2 = (com.airbnb.lottie.value.d) obj;
        com.airbnb.lottie.value.c cVar = this.valueCallback;
        if (cVar != null) {
            f11 = f10;
            com.airbnb.lottie.value.d dVar3 = (com.airbnb.lottie.value.d) cVar.getValueInternal(aVar.startFrame, aVar.endFrame.floatValue(), dVar, dVar2, f11, b(), getProgress());
            if (dVar3 != null) {
                return dVar3;
            }
        } else {
            f11 = f10;
        }
        this.f17160g.set(com.airbnb.lottie.utils.l.lerp(dVar.getScaleX(), dVar2.getScaleX(), f11), com.airbnb.lottie.utils.l.lerp(dVar.getScaleY(), dVar2.getScaleY(), f11));
        return this.f17160g;
    }
}
