package com.nineoldandroids.animation;

/* JADX INFO: loaded from: classes5.dex */
public class c implements l {
    @Override // com.nineoldandroids.animation.l
    public Float evaluate(float f10, Number number, Number number2) {
        float fFloatValue = number.floatValue();
        return Float.valueOf(fFloatValue + (f10 * (number2.floatValue() - fFloatValue)));
    }
}
