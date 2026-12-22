package com.airbnb.lottie.animation.keyframe;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class e extends g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e7.d f17148g;

    public e(List<com.airbnb.lottie.value.a> list) {
        super(list);
        int iMax = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            e7.d dVar = (e7.d) list.get(i10).startValue;
            if (dVar != null) {
                iMax = Math.max(iMax, dVar.getSize());
            }
        }
        this.f17148g = new e7.d(new float[iMax], new int[iMax]);
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public e7.d getValue(com.airbnb.lottie.value.a aVar, float f10) {
        this.f17148g.lerp((e7.d) aVar.startValue, (e7.d) aVar.endValue, f10);
        return this.f17148g;
    }
}
