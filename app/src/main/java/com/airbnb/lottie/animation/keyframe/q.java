package com.airbnb.lottie.animation.keyframe;

import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public class q extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f17189g;

    public q(com.airbnb.lottie.value.c cVar) {
        this(cVar, null);
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    public float a() {
        return 1.0f;
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    public Object getValue() {
        com.airbnb.lottie.value.c cVar = this.valueCallback;
        Object obj = this.f17189g;
        return cVar.getValueInternal(0.0f, 0.0f, obj, obj, getProgress(), getProgress(), getProgress());
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    public void notifyListeners() {
        if (this.valueCallback != null) {
            super.notifyListeners();
        }
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    public void setProgress(float f10) {
        this.progress = f10;
    }

    public q(com.airbnb.lottie.value.c cVar, Object obj) {
        super(Collections.EMPTY_LIST);
        setValueCallback(cVar);
        this.f17189g = obj;
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    public Object getValue(com.airbnb.lottie.value.a aVar, float f10) {
        return getValue();
    }
}
