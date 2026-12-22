package com.airbnb.lottie.animation.keyframe;

import android.graphics.PointF;
import com.airbnb.lottie.animation.keyframe.a;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public class n extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final PointF f17166g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final PointF f17167h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f17168i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f17169j;
    protected com.airbnb.lottie.value.c xValueCallback;
    protected com.airbnb.lottie.value.c yValueCallback;

    public n(a aVar, a aVar2) {
        super(Collections.EMPTY_LIST);
        this.f17166g = new PointF();
        this.f17167h = new PointF();
        this.f17168i = aVar;
        this.f17169j = aVar2;
        setProgress(getProgress());
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    public void setProgress(float f10) {
        this.f17168i.setProgress(f10);
        this.f17169j.setProgress(f10);
        this.f17166g.set(((Float) this.f17168i.getValue()).floatValue(), ((Float) this.f17169j.getValue()).floatValue());
        for (int i10 = 0; i10 < this.f17126a.size(); i10++) {
            ((a.b) this.f17126a.get(i10)).onValueChanged();
        }
    }

    public void setXValueCallback(com.airbnb.lottie.value.c cVar) {
        com.airbnb.lottie.value.c cVar2 = this.xValueCallback;
        if (cVar2 != null) {
            cVar2.setAnimation(null);
        }
        this.xValueCallback = cVar;
        if (cVar != null) {
            cVar.setAnimation(this);
        }
    }

    public void setYValueCallback(com.airbnb.lottie.value.c cVar) {
        com.airbnb.lottie.value.c cVar2 = this.yValueCallback;
        if (cVar2 != null) {
            cVar2.setAnimation(null);
        }
        this.yValueCallback = cVar;
        if (cVar != null) {
            cVar.setAnimation(this);
        }
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    public PointF getValue() {
        return getValue((com.airbnb.lottie.value.a) null, 0.0f);
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    public PointF getValue(com.airbnb.lottie.value.a aVar, float f10) {
        Float f11;
        com.airbnb.lottie.value.a currentKeyframe;
        com.airbnb.lottie.value.a currentKeyframe2;
        Float f12 = null;
        if (this.xValueCallback == null || (currentKeyframe2 = this.f17168i.getCurrentKeyframe()) == null) {
            f11 = null;
        } else {
            Float f13 = currentKeyframe2.endFrame;
            com.airbnb.lottie.value.c cVar = this.xValueCallback;
            float f14 = currentKeyframe2.startFrame;
            f11 = (Float) cVar.getValueInternal(f14, f13 == null ? f14 : f13.floatValue(), (Float) currentKeyframe2.startValue, (Float) currentKeyframe2.endValue, this.f17168i.getInterpolatedCurrentKeyframeProgress(), this.f17168i.b(), this.f17168i.getProgress());
        }
        if (this.yValueCallback != null && (currentKeyframe = this.f17169j.getCurrentKeyframe()) != null) {
            Float f15 = currentKeyframe.endFrame;
            com.airbnb.lottie.value.c cVar2 = this.yValueCallback;
            float f16 = currentKeyframe.startFrame;
            f12 = (Float) cVar2.getValueInternal(f16, f15 == null ? f16 : f15.floatValue(), (Float) currentKeyframe.startValue, (Float) currentKeyframe.endValue, this.f17169j.getInterpolatedCurrentKeyframeProgress(), this.f17169j.b(), this.f17169j.getProgress());
        }
        if (f11 == null) {
            this.f17167h.set(this.f17166g.x, 0.0f);
        } else {
            this.f17167h.set(f11.floatValue(), 0.0f);
        }
        if (f12 == null) {
            PointF pointF = this.f17167h;
            pointF.set(pointF.x, this.f17166g.y);
        } else {
            PointF pointF2 = this.f17167h;
            pointF2.set(pointF2.x, f12.floatValue());
        }
        return this.f17167h;
    }
}
