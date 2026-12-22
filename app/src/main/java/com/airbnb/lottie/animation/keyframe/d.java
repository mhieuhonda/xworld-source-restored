package com.airbnb.lottie.animation.keyframe;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class d extends g {
    public d(List<com.airbnb.lottie.value.a> list) {
        super(list);
    }

    public float e(com.airbnb.lottie.value.a aVar, float f10) {
        float f11;
        if (aVar.startValue == null || aVar.endValue == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        com.airbnb.lottie.value.c cVar = this.valueCallback;
        if (cVar != null) {
            f11 = f10;
            Float f12 = (Float) cVar.getValueInternal(aVar.startFrame, aVar.endFrame.floatValue(), (Float) aVar.startValue, (Float) aVar.endValue, f11, b(), getProgress());
            if (f12 != null) {
                return f12.floatValue();
            }
        } else {
            f11 = f10;
        }
        return com.airbnb.lottie.utils.l.lerp(aVar.getStartValueFloat(), aVar.getEndValueFloat(), f11);
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Float getValue(com.airbnb.lottie.value.a aVar, float f10) {
        return Float.valueOf(e(aVar, f10));
    }

    public float getFloatValue() {
        return e(getCurrentKeyframe(), getInterpolatedCurrentKeyframeProgress());
    }
}
