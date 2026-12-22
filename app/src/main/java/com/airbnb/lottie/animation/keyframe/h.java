package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.model.content.Mask;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f17149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f17150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f17151c;

    public h(List<Mask> list) {
        this.f17151c = list;
        this.f17149a = new ArrayList(list.size());
        this.f17150b = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f17149a.add(list.get(i10).getMaskPath().createAnimation());
            this.f17150b.add(list.get(i10).getOpacity().createAnimation());
        }
    }

    public List<a> getMaskAnimations() {
        return this.f17149a;
    }

    public List<Mask> getMasks() {
        return this.f17151c;
    }

    public List<a> getOpacityAnimations() {
        return this.f17150b;
    }
}
