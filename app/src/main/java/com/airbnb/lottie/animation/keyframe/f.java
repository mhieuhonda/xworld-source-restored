package com.airbnb.lottie.animation.keyframe;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class f extends g {
    public f(List<com.airbnb.lottie.value.a> list) {
        super(list);
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Integer getValue(com.airbnb.lottie.value.a aVar, float f10) {
        return Integer.valueOf(getIntValue(aVar, f10));
    }

    public int getIntValue(com.airbnb.lottie.value.a aVar, float f10) {
        float f11;
        if (aVar.startValue == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        int startValueInt = aVar.endValue == null ? aVar.getStartValueInt() : aVar.getEndValueInt();
        com.airbnb.lottie.value.c cVar = this.valueCallback;
        if (cVar != null) {
            f11 = f10;
            Integer num = (Integer) cVar.getValueInternal(aVar.startFrame, aVar.endFrame.floatValue(), (Integer) aVar.startValue, Integer.valueOf(startValueInt), f11, b(), getProgress());
            if (num != null) {
                return num.intValue();
            }
        } else {
            f11 = f10;
        }
        return com.airbnb.lottie.utils.l.lerp(aVar.getStartValueInt(), startValueInt, f11);
    }

    public int getIntValue() {
        return getIntValue(getCurrentKeyframe(), getInterpolatedCurrentKeyframeProgress());
    }
}
