package com.airbnb.lottie.animation.keyframe;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class b extends g {
    public b(List<com.airbnb.lottie.value.a> list) {
        super(list);
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Integer getValue(com.airbnb.lottie.value.a aVar, float f10) {
        return Integer.valueOf(getIntValue(aVar, f10));
    }

    public int getIntValue(com.airbnb.lottie.value.a aVar, float f10) {
        float f11;
        Float f12;
        if (aVar.startValue == null || aVar.endValue == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        com.airbnb.lottie.value.c cVar = this.valueCallback;
        if (cVar == null || (f12 = aVar.endFrame) == null) {
            f11 = f10;
        } else {
            f11 = f10;
            Integer num = (Integer) cVar.getValueInternal(aVar.startFrame, f12.floatValue(), (Integer) aVar.startValue, (Integer) aVar.endValue, f11, b(), getProgress());
            if (num != null) {
                return num.intValue();
            }
        }
        return com.airbnb.lottie.utils.e.evaluate(com.airbnb.lottie.utils.l.clamp(f11, 0.0f, 1.0f), ((Integer) aVar.startValue).intValue(), ((Integer) aVar.endValue).intValue());
    }

    public int getIntValue() {
        return getIntValue(getCurrentKeyframe(), getInterpolatedCurrentKeyframeProgress());
    }
}
